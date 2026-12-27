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
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.runtime.withFrameNanos
import androidx.compose.runtime.key
import androidx.compose.foundation.layout.safeDrawingPadding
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
        gameStartedAt = android.os.SystemClock.elapsedRealtime()
        stage = GameStage.CUT
    }

    fun finishGame() {
        if (stage == GameStage.RESULT) return
        finalElapsed = ((android.os.SystemClock.elapsedRealtime() - gameStartedAt) / 1000L)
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

    val owner = context as ComponentActivity
    var active by remember { mutableStateOf(true) }
    DisposableEffect(owner) {
        val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
            if(event == androidx.lifecycle.Lifecycle.Event.ON_PAUSE) active=false
            if(event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) active=true
        }
        owner.lifecycle.addObserver(observer)
        onDispose { owner.lifecycle.removeObserver(observer) }
    }
    val paused = helpOpen || !active
    var pauseStart by remember { mutableLongStateOf(0L) }
    LaunchedEffect(paused) {
        if(paused) pauseStart = android.os.SystemClock.elapsedRealtime()
        else if(pauseStart>0L) {
            gameStartedAt += android.os.SystemClock.elapsedRealtime()-pauseStart
            pauseStart=0
        }
    }
    androidx.activity.compose.BackHandler(stage!=GameStage.HOME && !helpOpen) { stage=GameStage.HOME }
    var fan by remember { mutableFloatStateOf(0f) }
    DisposableEffect(stage, micGranted, paused) {
        if(stage==GameStage.GRILL && micGranted && !paused) micMeter.start(coroutineScope) { micLevel=it }
        onDispose { micMeter.stop(); micLevel=0f }
    }
    LaunchedEffect(stage, paused) {
        if(stage!=GameStage.GRILL) { fan=0f; return@LaunchedEffect }
        if(paused) return@LaunchedEffect
        var ticks=elapsedCook*10
        var burst=0f
        var previous=0f
        while(cookProgress<1f && stage==GameStage.GRILL) {
            delay(100)
            ticks++
            elapsedCook=ticks / 10
            val power=((micLevel-.07f)/.78f).coerceIn(0f,1f)
            if(power>.32f && previous<.18f) burst=minOf(.65f,burst+.32f)
            previous=power
            burst*=.93f
            fan*=.83f
            cookProgress=minOf(1f,cookProgress+(.32f+maxOf(fan,power)*2.15f+burst)*.1f/recipe.cookSeconds)
        }
        if(stage==GameStage.GRILL) finishGame()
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
                .safeDrawingPadding()
                .then(if(stage==GameStage.CUT || stage==GameStage.SKEWER) Modifier else Modifier.verticalScroll(rememberScrollState()))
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

                GameStage.CUT, GameStage.SKEWER -> key(stage) {
                    val cut = stage==GameStage.CUT
                    val done = if(cut) collected.toList() else skewered.toList()
                    val targets = if(cut) recipe.prepIngredients else recipe.skewerSequence
                    GameTopBar(recipe.name, if(cut) "روی مواد لازم انگشت بکش. در هر پرتاب یکی را ببر."
                        else "سیخ را با انگشت زیر مادهٔ بعدی ببر و تا رسیدنش صبر کن.") { helpOpen=true }
                    ProgressSteps(if(cut) 1 else 2)
                    val next = if(cut) (targets-collected).joinToString("  ") { foodById.getValue(it).emoji }
                        else targets.getOrNull(done.size)?.let { "بعدی   "+foodById.getValue(it).title+" "+foodById.getValue(it).emoji }.orEmpty()
                    Text(next, color=ink,fontSize=21.sp,fontWeight=FontWeight.Bold)
                    Arena(recipe,cut,paused,done,Modifier.weight(1f)) { id ->
                        attempts++
                        if(cut && id!=null && id in targets && id !in collected) {
                            collected=collected+id
                            if(collected.size==targets.size) stage=GameStage.SKEWER
                        } else if(!cut && id!=null && id==targets.getOrNull(skewered.size)) {
                            skewered.add(id)
                            if(skewered.size==targets.size) stage=GameStage.GRILL
                        } else errors++
                    }
                    Text("آماده  ${done.size} از ${targets.size}      •      خطا  $errors",color=ink,fontWeight=FontWeight.Bold)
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
                            Grill(recipe,cookProgress,maxOf(fan,micLevel))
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
                            fan=minOf(1f,fan+.52f)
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
        horizontalArrangement = Arrangement.SpaceBetween,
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
                Text("زمان داخل بازی: حدود ${recipe.cookSeconds} ثانیه فوت مؤثر", color = darkOrange, fontWeight = FontWeight.Bold, fontSize = 12.sp)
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
private fun Arena(recipe: Recipe, cut: Boolean, paused: Boolean, done: List<String>, modifier: Modifier,
                  onHit: (String?) -> Unit) {
    val hit by rememberUpdatedState(onHit)
    val current by rememberUpdatedState(done)
    val balls = remember { mutableStateListOf<FlyingFood>() }
    var clock by remember { mutableFloatStateOf(0f) }
    var launch by remember { mutableFloatStateOf(0f) }
    var tool by remember { mutableFloatStateOf(.5f) }
    var tip by remember { mutableStateOf(Offset.Unspecified) }
    var start by remember { mutableStateOf(Offset.Zero) }
    var flash by remember { mutableFloatStateOf(-1f) }
    var success by remember { mutableStateOf(false) }
    var armed by remember { mutableStateOf(false) }
    val paint = remember { android.graphics.Paint(3).apply { textAlign = android.graphics.Paint.Align.CENTER } }
    fun score(id: String?) {
        success = id != null && if (cut) id in recipe.prepIngredients && id !in current
            else id == recipe.skewerSequence.getOrNull(current.size)
        flash = clock
        hit(id)
    }
    fun pos(f: FlyingFood): Offset {
        val t = ((clock-f.y)/f.speed).coerceIn(0f,1.4f)
        return Offset(.5f+(f.x-.5f)*minOf(1f,t*1.65f), .18f+.09f*t+.37f*t*t)
    }
    LaunchedEffect(paused) {
        if (paused) return@LaunchedEffect
        var previous = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            clock += ((now-previous)/1e9f).coerceIn(0f,.06f)
            previous = now
            if (clock >= launch && balls.isEmpty()) {
                val needed = if (cut) (recipe.prepIngredients-current.toSet()).randomOrNull()
                    else recipe.skewerSequence.getOrNull(current.size)
                if (needed == null) break
                val choices = if (cut) distractors-recipe.prepIngredients.toSet() else recipe.skewerChoices-needed
                val wave = (choices.shuffled().take(2)+needed).shuffled()
                wave.forEachIndexed { i,id ->
                    balls.add(FlyingFood(i,id,.18f+.32f*i,clock,2.15f-current.size*.105f))
                }
                launch = clock + balls.first().speed + .28f
            }
            if (balls.isEmpty()) continue
            val y = pos(balls.first()).y
            if (!cut && armed && y >= .635f) {
                val ball = balls.firstOrNull { abs(it.x-tool)<.142f }
                score(ball?.ingredientId)
                balls.clear()
            } else if (y > (if(cut) .94f else .73f)) {
                score(null)
                balls.clear()
            }
        }
    }
    Canvas(modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp))
        .background(Brush.verticalGradient(listOf(Color(0xff19545A),Color(0xff0E3039))))
        .pointerInput(paused) {
            if (paused) return@pointerInput
            awaitEachGesture {
                val down = awaitFirstDown(requireUnconsumed = false)
                var old = down.position
                var point = old
                do {
                    if(!cut) {
                        armed = true
                        tool = (point.x/size.width).coerceIn(.1f,.9f)
                    } else {
                        start = old
                        tip = point
                        val v = point-old
                        val ball = balls.firstOrNull {
                            val p = pos(it)
                            val d = Offset(p.x*size.width,p.y*size.height)-old
                            val u = ((d.x*v.x+d.y*v.y)/maxOf(1f,v.getDistanceSquared())).coerceIn(0f,1f)
                            p.y>.285f && (d-v*u).getDistance()<size.width*.114f
                        }
                        if(ball!=null) {
                            balls.remove(ball)
                            score(ball.ingredientId)
                            if(success) { balls.clear(); launch = clock+.38f }
                        }
                    }
                    old = point
                    val change = awaitPointerEvent().changes.firstOrNull { it.id==down.id } ?: break
                    change.consume()
                    point = change.position
                } while(change.pressed)
                tip = Offset.Unspecified
            }
        }) {
        val w=size.width
        val h=size.height
        fun label(s:String,x:Float,y:Float,r:Float) {
            paint.textSize=r
            paint.color=android.graphics.Color.WHITE
            drawContext.canvas.nativeCanvas.drawText(s,x,y-(paint.ascent()+paint.descent())/2,paint)
        }
        for(i in 0..8) drawLine(Color.White.copy(.04f),Offset(i*w/8,0f),Offset(i*w/8,h),2f)
        val bob=kotlin.math.sin(clock*5)*h*.013f
        label("👨‍🍳",w*.5f,h*.115f+bob,minOf(h*.19f,w*.2f))
        label("🤚",w*.61f,h*.17f-bob*2,w*.082f)
        if(!cut) {
            val x=tool*w
            drawLine(Color.White.copy(.25f),Offset(0f,h*.64f),Offset(w,h*.64f),3f)
            drawLine(Color(0xffe5edf3),Offset(x,h*.64f),Offset(x,h*.97f),w*.017f)
            drawCircle(if(armed) Color(0xffffc552) else Color.Gray,w*.026f,Offset(x,h*.64f))
            done.forEachIndexed { i,id -> label(foodById.getValue(id).emoji,x,h*(.889f-i*.036f),minOf(.09f*w,h*.072f)) }
            label("✊",x,h*.946f,h*.099f)
        }
        for(f in balls) {
            val p=pos(f)
            val center=Offset(p.x*w,p.y*h)
            val radius=w*minOf(.096f,.03f+p.y*.15f)
            drawCircle(Color.Black.copy(.28f),radius,center+Offset(0f,6f))
            drawCircle(cream,radius,center)
            label(foodById.getValue(f.ingredientId).emoji,center.x,center.y,radius*1.3f)
            if(p.y>.28f) label(foodById.getValue(f.ingredientId).title,center.x,center.y+radius*1.39f,w*.034f)
        }
        if(cut && tip!=Offset.Unspecified) {
            drawLine(Color.White,start,tip,6f)
            label("🔪",tip.x,tip.y,w*.145f)
        }
        val age=clock-flash
        if(age<.4f) label(if(success) "⭐ عالی!" else "❌ خطا",w*.5f,h*(.45f-age*.25f),w*.08f)
    }
}

@Composable
private fun Grill(recipe: Recipe, progress: Float, heat: Float) {
    val loop=rememberInfiniteTransition(label="fire")
    val tick by loop.animateFloat(0f,1f,infiniteRepeatable(tween(1400,easing=androidx.compose.animation.core.LinearEasing)),label="embers")
    val paint=remember { android.graphics.Paint(3).apply { textAlign=android.graphics.Paint.Align.CENTER } }
    Canvas(Modifier.fillMaxWidth().height(125.dp)) {
        val w=size.width
        val h=size.height
        val t=tick
        for(i in 0..11) {
            val x=(i+.5f)*w/12
            val phase=(t+.347f*i)%1f
            val r=w*.046f
            drawCircle(Color(0xffff4513),r*(1.1f+heat*.3f),Offset(x,h*.83f))
            drawCircle(Color(0xff27212b),r*.89f,Offset(x,h*.85f))
            drawCircle(Color(0xffffb12c).copy(1f-phase),r*(.24f+heat*.19f),Offset(x+r*kotlin.math.sin(phase*6.28f),h*(.8f-phase*(.4f+.4f*heat))))
        }
        val y=h*(.4f+.04f*kotlin.math.sin(t*6.28f))
        drawLine(Color.LightGray,Offset(0f,y),Offset(w,y),w*.022f)
        val ids=recipe.skewerSequence
        paint.textSize=minOf(w*.145f,h*.44f)
        ids.forEachIndexed { i,id ->
            val x=w*(.1f+.8f*i/(ids.size-1))
            drawContext.canvas.nativeCanvas.drawText(foodById.getValue(id).emoji,x,y-(paint.ascent()+paint.descent())/2,paint)
            drawCircle(Color(0xff8a350b).copy(progress*.5f),paint.textSize*.42f,Offset(x,y))
        }
    }
}
