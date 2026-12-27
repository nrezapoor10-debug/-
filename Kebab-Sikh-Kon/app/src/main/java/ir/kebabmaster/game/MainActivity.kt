package ir.kebabmaster.game

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay
import kotlin.math.abs
import kotlin.random.Random

private enum class GameStage { HOME, CUT, SKEWER, GRILL, RESULT }

private data class Food(
    val id: String,
    val title: String,
    val emoji: String
)

private data class Recipe(
    val name: String,
    val emoji: String,
    val subtitle: String,
    val prepIngredients: List<String>,
    val skewerSequence: List<String>,
    val skewerChoices: List<String>,
    val instructions: List<String>,
    val cookSeconds: Int
)

private data class FlyingFood(
    val token: Int,
    val ingredientId: String,
    val x: Float,
    val y: Float,
    val speed: Float
)

private val foods = listOf(
    Food("chicken", "مرغ", "🍗"),
    Food("onion", "پیاز", "🧅"),
    Food("pepper", "فلفل دلمه‌ای", "🫑"),
    Food("lemon", "لیمو", "🍋"),
    Food("saffron", "زعفران", "🌼"),
    Food("minced", "گوشت چرخ‌کرده", "🥩"),
    Food("salt", "نمک", "🧂"),
    Food("blackpepper", "فلفل سیاه", "🌶️"),
    Food("mushroom", "قارچ", "🍄"),
    Food("tomato", "گوجه", "🍅"),
    Food("oil", "روغن زیتون", "🫒"),
    Food("banana", "موز", "🍌"),
    Food("cucumber", "خیار", "🥒"),
    Food("bread", "نان", "🍞"),
    Food("fish", "ماهی", "🐟")
)
private val foodById = foods.associateBy { it.id }
private val distractors = listOf("banana", "cucumber", "bread", "fish", "mushroom", "tomato", "blackpepper")

private val recipes = listOf(
    Recipe(
        name = "جوجه‌کباب زعفرانی",
        emoji = "🍢",
        subtitle = "مرغ نرم با عطر زعفران و لیمو",
        prepIngredients = listOf("chicken", "onion", "pepper", "lemon", "saffron"),
        skewerSequence = listOf("chicken", "onion", "pepper", "chicken", "onion", "pepper", "chicken"),
        skewerChoices = listOf("chicken", "onion", "pepper", "tomato", "mushroom"),
        instructions = listOf(
            "مرغ را مکعبی خرد کن و با پیاز، زعفران دم‌کرده، آبلیمو، نمک و فلفل مزه‌دار کن.",
            "مواد را به ترتیب مرغ، پیاز و فلفل دلمه‌ای روی سیخ بچین.",
            "کباب را روی حرارت متوسط بچرخان تا همه طرف آن طلایی و کاملاً پخته شود."
        ),
        cookSeconds = 20
    ),
    Recipe(
        name = "کباب کوبیده",
        emoji = "🥩",
        subtitle = "کوبیده آبدار با پیاز و ادویه",
        prepIngredients = listOf("minced", "onion", "salt", "blackpepper"),
        skewerSequence = listOf("minced", "minced", "minced", "minced"),
        skewerChoices = listOf("minced", "chicken", "tomato", "mushroom"),
        instructions = listOf(
            "پیاز را رنده کن و آب اضافی آن را بگیر؛ سپس با گوشت، نمک و فلفل ورز بده.",
            "مایه را به چهار قسمت تقسیم کن و هر قسمت را به شکل یکنواخت روی سیخ پهن کن.",
            "کوبیده را با حرارت مناسب مرتب بچرخان تا مغزپخت و برشته شود."
        ),
        cookSeconds = 24
    ),
    Recipe(
        name = "کباب سبزیجات",
        emoji = "🍄",
        subtitle = "رنگارنگ، سبک و خوش‌عطر",
        prepIngredients = listOf("mushroom", "pepper", "onion", "tomato", "oil"),
        skewerSequence = listOf("mushroom", "pepper", "onion", "tomato", "mushroom", "pepper"),
        skewerChoices = listOf("mushroom", "pepper", "onion", "tomato", "chicken"),
        instructions = listOf(
            "قارچ، فلفل دلمه‌ای، پیاز و گوجه را هم‌اندازه خرد کن و با کمی روغن زیتون مزه‌دار کن.",
            "مواد را به ترتیب قارچ، فلفل، پیاز و گوجه روی سیخ قرار بده.",
            "سیخ را روی زغال ملایم بچرخان تا سبزیجات نرم و کمی برشته شوند."
        ),
        cookSeconds = 17
    )
)

private val ink = Color(0xFF342015)
private val cream = Color(0xFFFFF4E2)
private val orange = Color(0xFFFF8A24)
private val darkOrange = Color(0xFFE96B17)
private val green = Color(0xFF477B45)
private val muted = Color(0xFF806B58)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                androidx.compose.runtime.CompositionLocalProvider(
                    LocalLayoutDirection provides LayoutDirection.Rtl
                ) {
                    KebabMasterApp()
                }
            }
        }
    }
}

@Composable
private fun KebabMasterApp() {
    val context = LocalContext.current
    val preferences = remember {
        context.getSharedPreferences("kebab_master_scores", android.content.Context.MODE_PRIVATE)
    }
    var stage by remember { mutableStateOf(GameStage.HOME) }
    var selectedRecipe by remember { mutableIntStateOf(0) }
    var lastScore by remember { mutableIntStateOf(preferences.getInt("last_score", 0)) }
    var bestScore by remember { mutableIntStateOf(preferences.getInt("best_score", 0)) }
    var errors by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }
    var collected by remember { mutableStateOf(setOf<String>()) }
    val skewered = remember { mutableStateListOf<String>() }
    val flyingFoods = remember { mutableStateListOf<FlyingFood>() }
    var nextToken by remember { mutableIntStateOf(0) }
    var helpOpen by remember { mutableStateOf(false) }
    var micLevel by remember { mutableFloatStateOf(0f) }
    var cookProgress by remember { mutableFloatStateOf(0f) }
    var elapsedCook by remember { mutableIntStateOf(0) }
    var gameStartedAt by remember { mutableLongStateOf(0L) }
    var finalElapsed by remember { mutableIntStateOf(0) }
    var finalAccuracy by remember { mutableIntStateOf(100) }
    var micGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    val recipe = recipes[selectedRecipe]
    val micMeter = remember { BlowMeter() }
    val coroutineScope = rememberCoroutineScope()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        micGranted = granted
    }

    fun beginGame() {
        errors = 0
        attempts = 0
        collected = emptySet()
        skewered.clear()
        flyingFoods.clear()
        nextToken = 0
        cookProgress = 0f
        micLevel = 0f
        elapsedCook = 0
        finalElapsed = 0
        finalAccuracy = 100
        gameStartedAt = System.currentTimeMillis()
        stage = GameStage.CUT
    }

    fun finishGame() {
        if (stage == GameStage.RESULT) return
        finalElapsed = ((System.currentTimeMillis() - gameStartedAt) / 1000L)
            .toInt().coerceAtLeast(1)
        val safeAttempts = attempts.coerceAtLeast(1)
        finalAccuracy = ((1f - errors.toFloat() / safeAttempts).coerceIn(0f, 1f) * 100f).toInt()
        val timePoints = (600f * (1f - finalElapsed / 150f).coerceIn(0f, 1f)).toInt()
        val accuracyPoints = (400f * finalAccuracy / 100f).toInt()
        val score = (timePoints + accuracyPoints).coerceIn(0, 1000)
        lastScore = score
        if (score > bestScore) bestScore = score
        preferences.edit()
            .putInt("last_score", lastScore)
            .putInt("best_score", bestScore)
            .apply()
        stage = GameStage.RESULT
    }

    val cutAt: (Float, Float) -> Unit = { x, y ->
        val hit = flyingFoods.firstOrNull {
            abs(it.x - x) < 0.085f && abs(it.y - y) < 0.14f
        }
        if (hit != null) {
            flyingFoods.remove(hit)
            attempts += 1
            if (hit.ingredientId in recipe.prepIngredients && hit.ingredientId !in collected) {
                collected = collected + hit.ingredientId
            } else {
                errors += 1
            }
        }
    }
    val latestCutAt by rememberUpdatedState(cutAt)

    LaunchedEffect(stage, selectedRecipe) {
        if (stage == GameStage.CUT) {
            var ticks = 0
            while (stage == GameStage.CUT && ticks < 560) {
                delay(50)
                ticks += 1

                val moved = flyingFoods.mapNotNull { item ->
                    val newX = item.x + item.speed * 0.05f
                    if (newX > 1.12f) null else item.copy(x = newX)
                }
                flyingFoods.clear()
                flyingFoods.addAll(moved)

                if (ticks % 15 == 0) {
                    val missing = recipe.prepIngredients.filterNot { it in collected }
                    val wrongChoices = distractors.filterNot { it in recipe.prepIngredients }
                    val nextId = if (missing.isNotEmpty() && Random.nextFloat() < 0.62f) {
                        missing.random()
                    } else {
                        wrongChoices.random()
                    }
                    flyingFoods.add(
                        FlyingFood(
                            token = nextToken++,
                            ingredientId = nextId,
                            x = 0.02f,
                            y = Random.nextFloat().coerceIn(0.22f, 0.78f),
                            speed = Random.nextFloat().coerceIn(0.48f, 0.72f)
                        )
                    )
                }

                if (collected.containsAll(recipe.prepIngredients)) {
                    stage = GameStage.SKEWER
                    break
                }
            }

            if (stage == GameStage.CUT) {
                val missing = recipe.prepIngredients.filterNot { it in collected }
                errors += missing.size
                attempts += missing.size
                stage = GameStage.SKEWER
            }
        }
    }

    DisposableEffect(stage, micGranted) {
        if (stage == GameStage.GRILL && micGranted) {
            micMeter.start(coroutineScope) { level ->
                micLevel = level
            }
        } else {
            micMeter.stop()
        }
        onDispose { micMeter.stop() }
    }

    LaunchedEffect(stage, micGranted, selectedRecipe) {
        if (stage == GameStage.GRILL && micGranted) {
            var ticks = 0
            while (stage == GameStage.GRILL && cookProgress < 1f && ticks < 600) {
                delay(100)
                ticks += 1
                elapsedCook = ticks / 10
                val strength = ((micLevel - 0.055f) / 0.72f).coerceIn(0f, 1f)
                val rate = (0.1f / recipe.cookSeconds) * (0.35f + strength * 2.1f)
                cookProgress = (cookProgress + rate).coerceAtMost(1f)
            }
            if (stage == GameStage.GRILL) finishGame()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFFFE8C7), Color(0xFFFFF7EC), Color(0xFFFFDDAE))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (stage) {
                GameStage.HOME -> {
                    HomeScreen(
                        lastScore = lastScore,
                        bestScore = bestScore,
                        selectedRecipe = selectedRecipe,
                        onRecipeChange = { selectedRecipe = it },
                        onStart = { beginGame() },
                        onHelp = { helpOpen = true }
                    )
                }

                GameStage.CUT -> {
                    GameTopBar(
                        title = "مرحله ۱ از ۳ | آماده‌سازی",
                        subtitle = "مواد درست را با حرکت چاقو ببر",
                        onHelp = { helpOpen = true }
                    )
                    ProgressSteps(active = 1)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("سفارش: ${recipe.name}", color = ink, fontWeight = FontWeight.Bold)
                        Text("${collected.size} از ${recipe.prepIngredients.size}", color = green, fontWeight = FontWeight.Bold)
                    }
                    IngredientChecklist(recipe.prepIngredients, collected)
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(350.dp)
                            .clip(RoundedCornerShape(28.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(Color(0xFFFFD49A), Color(0xFFFFF0D6), Color(0xFFEBC08B))
                                )
                            )
                            .border(2.dp, Color(0xFFE5A45B), RoundedCornerShape(28.dp))
                            .pointerInput(stage) {
                                detectDragGestures(
                                    onDragStart = { point ->
                                        latestCutAt(
                                            1f - point.x / size.width.toFloat(),
                                            point.y / size.height.toFloat()
                                        )
                                    },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        latestCutAt(
                                            1f - change.position.x / size.width.toFloat(),
                                            change.position.y / size.height.toFloat()
                                        )
                                    }
                                )
                            }
                    ) {
                        val bob by rememberInfiniteTransition(label = "chef-bob").animateFloat(
                            initialValue = -5f,
                            targetValue = 5f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(700, easing = FastOutSlowInEasing),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = "chef-bob-value"
                        )
                        Text(
                            "👨‍🍳",
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .offset(y = bob.dp)
                                .padding(start = 8.dp),
                            fontSize = 56.sp
                        )
                        Text(
                            "پرتاب مواد ←",
                            modifier = Modifier.align(Alignment.TopCenter).padding(top = 12.dp),
                            color = ink,
                            fontWeight = FontWeight.Bold
                        )
                        flyingFoods.forEach { item ->
                            val food = foodById[item.ingredientId] ?: foods.first()
                            Box(
                                modifier = Modifier
                                    .offset(
                                        x = maxWidth * item.x - 26.dp,
                                        y = maxHeight * item.y - 26.dp
                                    )
                                    .size(54.dp)
                                    .shadow(5.dp, CircleShape)
                                    .background(Color.White.copy(alpha = 0.96f), CircleShape)
                                    .border(2.dp, Color(0xFFFFB45F), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(food.emoji, fontSize = 31.sp)
                            }
                        }
                        Text(
                            "🔪",
                            modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp),
                            fontSize = 34.sp
                        )
                    }
                    Text(
                        "انگشتت را روی صفحه بکش؛ فقط مواد لازم سفارش را ببر!",
                        color = muted,
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp
                    )
                    Button(
                        onClick = {
                            val missing = recipe.prepIngredients.filterNot { it in collected }
                            errors += missing.size
                            attempts += missing.size
                            stage = GameStage.SKEWER
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = green),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("رفتن به مرحله سیخ‌کردن", fontWeight = FontWeight.Bold)
                    }
                }

                GameStage.SKEWER -> {
                    GameTopBar(
                        title = "مرحله ۲ از ۳ | سیخ‌کردن",
                        subtitle = "مواد را دقیقاً به ترتیب سفارش روی سیخ بگذار",
                        onHelp = { helpOpen = true }
                    )
                    ProgressSteps(active = 2)
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.88f)),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("سیخ کباب تو", color = ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                recipe.skewerSequence.forEachIndexed { index, _ ->
                                    val selected = skewered.getOrNull(index)
                                    Box(
                                        modifier = Modifier
                                            .padding(horizontal = 2.dp)
                                            .size(38.dp)
                                            .background(
                                                if (selected == null) Color(0xFFFFE8C7) else Color(0xFFFFD08A),
                                                CircleShape
                                            )
                                            .border(1.dp, Color(0xFFD59A54), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            selected?.let { foodById[it]?.emoji } ?: "＋",
                                            fontSize = 21.sp
                                        )
                                    }
                                }
                            }
                            val nextIngredient = recipe.skewerSequence.getOrNull(skewered.size)
                            Text(
                                if (nextIngredient != null) {
                                    "الان انتخاب کن: ${foodById[nextIngredient]?.emoji} ${foodById[nextIngredient]?.title}"
                                } else "سیخ آماده است!",
                                color = green,
                                fontWeight = FontWeight.Bold
                            )
                            Text("مواد را از سینی زیر انتخاب کن:", color = muted, fontSize = 13.sp)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                recipe.skewerChoices.forEach { id ->
                                    val food = foodById[id] ?: foods.first()
                                    Card(
                                        onClick = {
                                            if (skewered.size < recipe.skewerSequence.size) {
                                                attempts += 1
                                                if (id == recipe.skewerSequence[skewered.size]) {
                                                    skewered.add(id)
                                                    if (skewered.size == recipe.skewerSequence.size) {
                                                        stage = GameStage.GRILL
                                                    }
                                                } else {
                                                    errors += 1
                                                }
                                            }
                                        },
                                        modifier = Modifier
                                            .padding(3.dp)
                                            .weight(1f)
                                            .animateContentSize(),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3DF)),
                                        border = BorderStroke(1.dp, Color(0xFFE7B77E))
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 2.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(food.emoji, fontSize = 25.sp)
                                            Text(
                                                food.title,
                                                fontSize = 10.sp,
                                                color = ink,
                                                textAlign = TextAlign.Center,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                            Text(
                                "خطاها: $errors",
                                color = if (errors > 0) darkOrange else green,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Text(
                        "ترتیب مهم است؛ انتخاب اشتباه امتیاز دقت را کم می‌کند.",
                        color = muted,
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp
                    )
                }

                GameStage.GRILL -> {
                    GameTopBar(
                        title = "مرحله ۳ از ۳ | پخت روی زغال",
                        subtitle = "به میکروفون فوت کن تا کباب زودتر بپزد",
                        onHelp = { helpOpen = true }
                    )
                    ProgressSteps(active = 3)
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF493020)),
                        shape = RoundedCornerShape(28.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("🔥  🍢  🔥", fontSize = 48.sp)
                            Text("کباب روی منقل است!", color = cream, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                            Text("هرچه محکم‌تر و پیوسته‌تر فوت کنی، زودتر آماده می‌شود.", color = Color(0xFFFFD8A8), textAlign = TextAlign.Center)
                            LinearProgressIndicator(
                                progress = cookProgress,
                                modifier = Modifier.fillMaxWidth().height(12.dp).clip(CircleShape),
                                color = orange,
                                trackColor = Color(0xFF76543C)
                            )
                            Text("${(cookProgress * 100).toInt()}٪ پخت", color = cream, fontWeight = FontWeight.Bold)
                            Text("قدرت فوت: ${(micLevel * 100).toInt()}٪", color = Color(0xFFFFD8A8))
                            Text("زمان پخت: ${elapsedCook} ثانیه", color = cream, fontSize = 13.sp)
                        }
                    }
                    if (!micGranted) {
                        Text(
                            "برای تشخیص فوت، اجازه دسترسی به میکروفون لازم است.",
                            color = ink,
                            textAlign = TextAlign.Center
                        )
                        Button(
                            onClick = { permissionLauncher.launch(Manifest.permission.RECORD_AUDIO) },
                            colors = ButtonDefaults.buttonColors(containerColor = green),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("فعال‌کردن میکروفون")
                        }
                    } else {
                        Text(
                            "گوشی را نزدیک دهان نگه دار و به سمت میکروفون فوت کن.",
                            color = ink,
                            textAlign = TextAlign.Center
                        )
                    }
                    Button(
                        onClick = {
                            cookProgress = (cookProgress + 0.035f).coerceAtMost(1f)
                            if (cookProgress >= 1f) finishGame()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = darkOrange),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("هوف! (روش جایگزین)", fontWeight = FontWeight.Bold)
                    }
                }

                GameStage.RESULT -> {
                    ResultScreen(
                        score = lastScore,
                        bestScore = bestScore,
                        accuracy = finalAccuracy,
                        elapsed = finalElapsed,
                        errors = errors,
                        onAgain = { beginGame() },
                        onHome = { stage = GameStage.HOME }
                    )
                }
            }
        }

        if (helpOpen) {
            RecipeHelpDialog(recipe = recipe, onClose = { helpOpen = false })
        }
    }
}

@Composable
private fun HomeScreen(
    lastScore: Int,
    bestScore: Int,
    selectedRecipe: Int,
    onRecipeChange: (Int) -> Unit,
    onStart: () -> Unit,
    onHelp: () -> Unit
) {
    val transition = rememberInfiniteTransition(label = "home-chef")
    val bob by transition.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "home-chef-bob"
    )
    Text("K E B A B   M A S T E R", color = darkOrange, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ScorePill(title = "آخرین امتیاز", score = lastScore)
        Spacer(Modifier.width(8.dp))
        ScorePill(title = "بهترین رکورد", score = bestScore)
    }
    Text("کباب‌سیخ‌کن", color = ink, fontSize = 34.sp, fontWeight = FontWeight.ExtraBold)
    Text("آماده‌ای استاد کباب‌پزی بشی؟", color = muted, fontSize = 16.sp)
    Text("👨‍🍳", modifier = Modifier.offset(y = bob.dp), fontSize = 104.sp)
    Text("✦  ببر • سیخ کن • فوت کن  ✦", color = darkOrange, fontWeight = FontWeight.Bold)
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
        shape = RoundedCornerShape(26.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("کباب امروزت را انتخاب کن", color = ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            val recipe = recipes[selectedRecipe]
            Text(recipe.emoji, fontSize = 50.sp)
            Text(recipe.name, color = ink, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
            Text(recipe.subtitle, color = muted, fontSize = 13.sp)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { onRecipeChange((selectedRecipe + recipes.size - 1) % recipes.size) }) {
                    Text("قبلی")
                }
                Text("${selectedRecipe + 1} / ${recipes.size}", color = muted, fontWeight = FontWeight.Bold)
                TextButton(onClick = { onRecipeChange((selectedRecipe + 1) % recipes.size) }) {
                    Text("بعدی")
                }
            }
            Button(
                onClick = onStart,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = darkOrange)
            ) {
                Text("شروع بازی", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
            }
            TextButton(onClick = onHelp) {
                Text("؟ راهنمای دستور پخت", color = green, fontWeight = FontWeight.Bold)
            }
        }
    }
    Text(
        "سه مرحله هیجان‌انگیز؛ سرعت بیشتر و اشتباه کمتر یعنی امتیاز بالاتر.",
        color = muted,
        textAlign = TextAlign.Center,
        fontSize = 13.sp
    )
}

@Composable
private fun ScorePill(title: String, score: Int) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(Color.White.copy(alpha = 0.82f))
            .border(1.dp, Color(0xFFE9C89E), RoundedCornerShape(14.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = muted, fontSize = 10.sp)
        Text(score.toString(), color = ink, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
    }
}

@Composable
private fun GameTopBar(title: String, subtitle: String, onHelp: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = ink, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            Text(subtitle, color = muted, fontSize = 12.sp)
        }
        Button(
            onClick = onHelp,
            modifier = Modifier.size(48.dp),
            shape = CircleShape,
            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
            colors = ButtonDefaults.buttonColors(containerColor = green)
        ) {
            Text("؟", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
        }
    }
}

@Composable
private fun ProgressSteps(active: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        listOf("برش", "سیخ", "پخت").forEachIndexed { index, label ->
            val selected = index + 1 <= active
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(34.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (selected) green else Color.White.copy(alpha = 0.7f)),
                contentAlignment = Alignment.Center
            ) {
                Text(label, color = if (selected) Color.White else muted, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun IngredientChecklist(required: List<String>, collected: Set<String>) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        required.forEach { id ->
            val food = foodById[id] ?: foods.first()
            Column(
                modifier = Modifier.padding(horizontal = 5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(
                            if (id in collected) Color(0xFFD9EAD2) else Color.White.copy(alpha = 0.82f),
                            CircleShape
                        )
                        .border(
                            1.dp,
                            if (id in collected) green else Color(0xFFE7C79F),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(if (id in collected) "✓" else food.emoji, fontSize = 20.sp)
                }
                Text(food.title, color = muted, fontSize = 9.sp)
            }
        }
    }
}

@Composable
private fun RecipeHelpDialog(recipe: Recipe, onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(recipe.emoji, fontSize = 38.sp)
                Text(recipe.name, color = ink, fontWeight = FontWeight.ExtraBold)
            }
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                Text("مواد اولیه:", color = green, fontWeight = FontWeight.Bold)
                Text(
                    recipe.prepIngredients.joinToString("  •  ") { foodById[it]?.title ?: it },
                    color = ink
                )
                Text("ترتیب سیخ:", color = green, fontWeight = FontWeight.Bold)
                Text(
                    recipe.skewerSequence.joinToString("  ←  ") { foodById[it]?.emoji ?: it },
                    color = ink
                )
                Text("دستور پخت:", color = green, fontWeight = FontWeight.Bold)
                recipe.instructions.forEachIndexed { index, step ->
                    Text("${index + 1}. $step", color = ink, fontSize = 13.sp)
                }
                Text("زمان پیشنهادی پخت: حدود ${recipe.cookSeconds} ثانیه فوت مؤثر", color = darkOrange, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        },
        confirmButton = {
            TextButton(onClick = onClose) {
                Text("فهمیدم")
            }
        },
        containerColor = cream
    )
}

@Composable
private fun ResultScreen(
    score: Int,
    bestScore: Int,
    accuracy: Int,
    elapsed: Int,
    errors: Int,
    onAgain: () -> Unit,
    onHome: () -> Unit
) {
    Text("🎉", fontSize = 76.sp)
    Text("آفرین استاد کباب!", color = ink, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.92f)),
        shape = RoundedCornerShape(26.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("امتیاز نهایی", color = muted, fontWeight = FontWeight.Bold)
            Text(score.toString(), color = darkOrange, fontSize = 54.sp, fontWeight = FontWeight.ExtraBold)
            Text("بهترین رکورد: $bestScore", color = green, fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                ResultStat("دقت", "$accuracy٪")
                ResultStat("زمان", "$elapsed ثانیه")
                ResultStat("خطا", errors.toString())
            }
            Text(
                "امتیاز از ترکیب سرعت و دقت محاسبه شده است.",
                color = muted,
                textAlign = TextAlign.Center,
                fontSize = 12.sp
            )
        }
    }
    Button(
        onClick = onAgain,
        modifier = Modifier.fillMaxWidth().height(52.dp),
        colors = ButtonDefaults.buttonColors(containerColor = darkOrange),
        shape = RoundedCornerShape(18.dp)
    ) {
        Text("دوباره بازی کن", fontWeight = FontWeight.Bold, fontSize = 17.sp)
    }
    TextButton(onClick = onHome) {
        Text("بازگشت به صفحه شروع", color = green, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ResultStat(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = ink, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
        Text(title, color = muted, fontSize = 11.sp)
    }
}
