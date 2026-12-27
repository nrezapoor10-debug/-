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
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.activity.compose.BackHandler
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
    var millis by remember { mutableLongStateOf(0L) }
    var away by remember { mutableStateOf(false) }
    var combo by remember { mutableIntStateOf(0) }
    var feedback by remember { mutableStateOf("") }
    var knife by remember { mutableStateOf<Offset?>(null) }
    var heat by remember { mutableFloatStateOf(0f) }
    var pulse by remember { mutableFloatStateOf(0f) }
    val view = androidx.compose.ui.platform.LocalView.current
    val lifecycle = (context as ComponentActivity).lifecycle
    DisposableEffect(lifecycle) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, _ ->
            away = !lifecycle.currentState.isAtLeast(androidx.lifecycle.Lifecycle.State.RESUMED)
        }
        lifecycle.addObserver(observer)
        onDispose { lifecycle.removeObserver(observer) }
    }
    val paused = helpOpen || away
    val playing = stage != GameStage.HOME && stage != GameStage.RESULT
    BackHandler(stage != GameStage.HOME) {
        if (helpOpen) helpOpen = false else stage = GameStage.HOME
    }
    LaunchedEffect(playing, paused) {
        if (playing && !paused) {
            var last = android.os.SystemClock.elapsedRealtime()
            while (true) {
                delay(100)
                val now = android.os.SystemClock.elapsedRealtime()
                millis += now-last
                last = now
            }
        }
    }
    fun judge(ok: Boolean) {
        attempts++
        if (ok) combo++ else { errors++; combo=0 }
        feedback = if (ok) "آفرین!  ×$combo" else "خطا! دوباره امتحان کن"
        view.performHapticFeedback(if (ok) android.view.HapticFeedbackConstants.KEYBOARD_TAP else android.view.HapticFeedbackConstants.LONG_PRESS)
        view.playSoundEffect(if (ok) android.view.SoundEffectConstants.CLICK else android.view.SoundEffectConstants.NAVIGATION_DOWN)
    }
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
        millis = 0L
        heat = 0f
        pulse = 0f
        combo = 0
        feedback = ""
        knife = null
        stage = GameStage.CUT
    }

    fun finishGame() {
        if (stage == GameStage.RESULT) return
        finalElapsed = (millis / 1000L)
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
            val correct = hit.ingredientId in recipe.prepIngredients && hit.ingredientId !in collected
            judge(correct)
            if (correct) collected = collected + hit.ingredientId
        }
    }
    val latestCutAt by rememberUpdatedState(cutAt)

    LaunchedEffect(stage, selectedRecipe, paused) {
        if (paused) return@LaunchedEffect
        if (stage == GameStage.CUT) {
            var ticks = 0
            while (stage == GameStage.CUT) {
                delay(20)
                ticks += 1

                val moved = flyingFoods.mapNotNull { item ->
                    val newX = item.x + item.speed * 0.02f
                    if (newX > 1.12f) {
                        if (item.ingredientId in recipe.prepIngredients && item.ingredientId !in collected) judge(false)
                        null
                    } else item.copy(x = newX, y = .51f + (.29f * kotlin.math.sin(5f*newX + item.token%2*3.14f)))
                }
                flyingFoods.clear()
                flyingFoods.addAll(moved)

                if (ticks % 36 == 1) {
                    val missing = recipe.prepIngredients.filterNot { id -> id in collected || flyingFoods.any { it.ingredientId == id } }
                    val wrongChoices = distractors.filterNot { it in recipe.prepIngredients }
                    val nextId = if (missing.isNotEmpty() && nextToken % 3 != 1) {
                        missing.random()
                    } else {
                        wrongChoices.random()
                    }
                    flyingFoods.add(
                        FlyingFood(
                            token = nextToken++,
                            ingredientId = nextId,
                            x = 0.02f,
                            y = .51f,
                            speed = .39f + .025f * collected.size
                        )
                    )
                }

                if (collected.containsAll(recipe.prepIngredients)) {
                    stage = GameStage.SKEWER
                    break
                }
            }

        }
    }

    DisposableEffect(stage, micGranted, paused) {
        if (!paused && stage == GameStage.GRILL && micGranted) {
            micMeter.start(coroutineScope) { micLevel = it }
        }
        onDispose { micMeter.stop(); micLevel = 0f }
    }

    LaunchedEffect(stage, paused) {
        if (!paused && stage == GameStage.GRILL) {
            var ticks = elapsedCook*10
            var previous = 0f
            while (cookProgress < 1f) {
                delay(100)
                elapsedCook = ++ticks / 10
                val power = ((micLevel-.075f)/.71f).coerceIn(0f,1f)
                val burst = (power-previous).coerceAtLeast(0f)
                previous = power
                heat = (heat*.78f + power*.22f + burst*.42f + pulse).coerceAtMost(1f)
                pulse = 0f
                cookProgress = (cookProgress + (.32f + heat*2.4f)*.1f/recipe.cookSeconds).coerceAtMost(1f)
            }
            finishGame()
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
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (playing) Text("⏱ ${millis/1000} ثانیه    •    خطا: $errors    $feedback",color=if(combo==0 && errors>0) darkOrange else green,fontSize=13.sp)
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
                                    onDragStart = { point -> knife=point },
                                    onDragEnd = { knife=null },
                                    onDragCancel = { knife=null },
                                    onDrag = { change, delta ->
                                        change.consume()
                                        knife=change.position
                                        val n = (delta.getDistance()/10f).toInt()+1
                                        for (j in 0..n) {
                                            val p=change.position-delta*(j.toFloat()/n)
                                            latestCutAt(1f-p.x/size.width,p.y/size.height)
                                        }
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
                            modifier = knife?.let { p -> Modifier.absoluteOffset { androidx.compose.ui.unit.IntOffset(p.x.toInt()-16.dp.roundToPx(),p.y.toInt()-22.dp.roundToPx()) } } ?: Modifier.align(Alignment.BottomEnd).padding(12.dp),
                            fontSize = 34.sp
                        )
                    }
                    Text(
                        "انگشتت را روی صفحه بکش؛ فقط مواد لازم سفارش را ببر!",
                        color = muted,
                        textAlign = TextAlign.Center,
                        fontSize = 13.sp
                    )
                }
                GameStage.SKEWER -> {
                    GameTopBar("مرحله ۲ از ۳ | سیخ‌کردن","سیخ را زیر مادهٔ بعدی بکش و تا رسیدنش نگه دار") { helpOpen=true }
                    ProgressSteps(2)
                    CatchBoard(recipe,skewered,paused) { id ->
                        val ok = id != null && recipe.skewerSequence.getOrNull(skewered.size)==id
                        judge(ok)
                        if (ok) skewered.add(requireNotNull(id))
                        if (skewered.size==recipe.skewerSequence.size) stage=GameStage.GRILL
                    }
                    Text(recipe.skewerSequence.joinToString("  ") { foodById.getValue(it).emoji },fontSize=22.sp)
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
                            Coals(recipe,heat,cookProgress)
                            Text("کباب روی منقل است!", color = cream, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                            Text("هرچه محکم‌تر و پیوسته‌تر فوت کنی، زودتر آماده می‌شود.", color = Color(0xFFFFD8A8), textAlign = TextAlign.Center)
                            LinearProgressIndicator(
                                progress = cookProgress,
                                modifier = Modifier.fillMaxWidth().height(12.dp).clip(CircleShape),
                                color = orange,
                                trackColor = Color(0xFF76543C)
                            )
                            Text("${(cookProgress * 100).toInt()}٪ پخت", color = cream, fontWeight = FontWeight.Bold)
                            Text("حرارت زغال: ${(heat * 100).toInt()}٪", color = Color(0xFFFFD8A8))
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
                            pulse = .68f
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

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ScorePill(title = "آخرین امتیاز", score = lastScore)
        TextButton(onClick=onHelp) { Text("؟",fontSize=26.sp,color=green) }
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

@Composable
private fun CatchBoard(recipe: Recipe, caught: List<String>, paused: Boolean, onCatch: (String?) -> Unit) {
    var aim by remember { mutableFloatStateOf(.5f) }
    var phase by remember { mutableFloatStateOf(0f) }
    var lane by remember { mutableIntStateOf(Random.nextInt(3)) }
    val next = recipe.skewerSequence.getOrNull(caught.size) ?: return
    val options = remember(lane, next, caught.size) {
        val other = recipe.skewerChoices.filter { it != next }.shuffled().iterator()
        List(3) { if (it == lane) next else other.next() }
    }
    val currentOptions by rememberUpdatedState(options)
    val latest by rememberUpdatedState(onCatch)
    LaunchedEffect(paused) {
        if (!paused) while (true) {
            delay(16)
            phase += .016f / (2.15f - .115f * caught.size)
            if (phase >= 1f) {
                val hit = (0..2).firstOrNull { abs(aim - (.18f + .32f * it)) < .135f }
                latest(hit?.let { currentOptions[it] })
                phase = 0f
                lane = (lane + Random.nextInt(1,3)) % 3
                delay(240)
            }
        }
    }
    Text("بعدی: " + foodById.getValue(next).title + "    •    ${caught.size} از ${recipe.skewerSequence.size}", color = green, fontWeight = FontWeight.Bold)
    BoxWithConstraints(Modifier.fillMaxWidth().height(355.dp).clip(RoundedCornerShape(28.dp))
        .background(Brush.verticalGradient(listOf(Color(0xff174345),Color(0xff25645a),Color(0xff102832))))
        .pointerInput(paused) {
            if (!paused) awaitPointerEventScope {
                while (true) {
                    val p = awaitPointerEvent().changes.first()
                    if (p.pressed) {
                        aim = (p.position.x / size.width).coerceIn(.1f,.9f)
                        p.consume()
                    }
                }
            }
        }) {
        val w = maxWidth
        val h = maxHeight
        Canvas(Modifier.fillMaxSize()) {
            val x = size.width * aim
            val y = size.height * .58f
            repeat(3) {
                val cx = size.width * (.18f + .32f * it)
                drawLine(Color.White.copy(.09f), Offset(cx,0f), Offset(cx,y), 2.dp.toPx())
                drawCircle(Color.White.copy(.18f), 21.dp.toPx(), Offset(cx,y))
            }
            drawLine(Color(0xffafc7cb),Offset(x,y),Offset(x,size.height),6.dp.toPx())
            drawLine(Color.White,Offset(x,y),Offset(x,size.height),2.dp.toPx())
            drawCircle(Color(0xffffcb52), 10.dp.toPx(),Offset(x,y),style=Stroke(2.dp.toPx()))
        }
        Text("👨‍🍳", Modifier.align(Alignment.TopCenter).offset(y = (4 * kotlin.math.sin(phase * 6f)).dp),fontSize=46.sp)
        options.forEachIndexed { i,id ->
            val x = .5f + (.18f + .32f*i - .5f) * (phase*2.3f).coerceAtMost(1f)
            val y = .16f + .42f * phase * phase
            Box(Modifier.absoluteOffset(x=w*x-23.dp,y=h*y-23.dp).size(46.dp)
                .background(cream,CircleShape),contentAlignment=Alignment.Center) {
                Text(foodById.getValue(id).emoji,fontSize=27.sp)
            }
        }
        caught.forEachIndexed { i,id ->
            Text(foodById.getValue(id).emoji,Modifier.absoluteOffset(x=w*aim-12.dp,y=h*.84f-14.dp*i),fontSize=21.sp)
        }
        Text("✊", Modifier.absoluteOffset(x=w*aim-20.dp,y=h-48.dp),fontSize=36.sp)
    }
}

@Composable
private fun Coals(recipe: Recipe, heat: Float, progress: Float) {
    val t by rememberInfiniteTransition(label="coals").animateFloat(0f,1f,
        infiniteRepeatable(tween(1400,easing=androidx.compose.animation.core.LinearEasing)),label="spark")
    Canvas(Modifier.fillMaxWidth().height(132.dp)) {
        val w=size.width
        val h=size.height
        repeat(18) { i ->
            val x=(i+.5f)*w/18
            val f=(t+i*.37f)%1f
            drawCircle(Color(0xff251918),w/23,Offset(x,h*.86f))
            drawCircle(Color(0xfffe6230).copy(.45f+heat*.55f),w/38,Offset(x,h*.83f))
            drawCircle(Color(0xffffd978).copy(1f-f), (1.5f+heat*2f).dp.toPx(),
                Offset(x+8f*kotlin.math.sin(f*6f),h*(.83f-f*(.38f+heat*.45f))))
        }
        drawLine(Color.LightGray,Offset(0f,h*.45f),Offset(w,h*.45f),5.dp.toPx())
        val items = recipe.skewerSequence
        val step=w/(items.size+1)
        items.forEachIndexed { i,id ->
            val x=(i+1)*step
            val raw=when(id) {
                "onion" -> Color(0xffdfb2ed)
                "pepper" -> Color(0xff75b850)
                "tomato" -> Color(0xffed4732)
                "minced" -> Color(0xffcf7061)
                else -> Color(0xffffd576)
            }
            val r=step*.46f
            drawRoundRect(androidx.compose.ui.graphics.lerp(raw, Color(0xffa3501d),progress*.8f),
                Offset(x-r,h*.29f),Size(r*2,h*.32f),CornerRadius(8.dp.toPx()))
            repeat(3) { j ->
                val a=x+r*(j-1)*.5f
                drawLine(ink.copy(.15f+.65f*progress),Offset(a-3f,h*.33f),Offset(a+3f,h*.55f),3.dp.toPx())
            }
        }
    }
}
