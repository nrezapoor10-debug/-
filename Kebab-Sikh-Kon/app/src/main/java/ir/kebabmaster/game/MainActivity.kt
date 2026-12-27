package ir.kebabmaster.game

import android.app.AlertDialog
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.*
import android.os.Bundle
import android.view.*
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.lifecycle.lifecycleScope
import kotlin.math.*
import kotlin.random.Random

private data class Order(val name:String,val prep:List<Int>,val stick:List<Int>,val steps:String)
private fun dish(name:String,prep:String,stick:String,steps:String) =
    Order(name,prep.map{it.digitToInt(16)},stick.map{it.digitToInt(16)},steps)
private val labels = listOf("مرغ","گوشت","گوشت چرخ‌کرده","پیاز","فلفل دلمه‌ای","گوجه","لیمو","قارچ","سیر","زعفران","روغن زیتون","ماست","ماهی","میگو","انگور","موز")
private val menu = listOf(
    dish("جوجه زعفرانی","03964","034030","مرغ را مکعبی خرد کن. با زعفران دم‌کرده، پیاز و کمی آب‌لیمو در یخچال مزه‌دار کن. همراه فلفل و پیاز به سیخ بکش و مرتب بچرخان."),
    dish("کوبیده","23","22222","پیاز رنده‌شده را آب بگیر. با گوشت چرخ‌کرده و نمک ورز بده و در یخچال استراحت بده. با دست مرطوب روی سیخ پهن یکدست کن. ابتدا زودبه‌زود بچرخان."),
    dish("چنجه","136a","11311","گوشت را به اندازه‌های یکسان برش بزن. با پیاز، روغن زیتون و کمی آب‌لیمو در یخچال مزه‌دار کن. با فاصله کم به سیخ بکش و روی زغال یکنواخت بپز."),
    dish("بختیاری","01349","014101","تکه‌های نازک گوشت و مرغ را در ظرف‌های جدا با پیاز و زعفران مزه‌دار کن. به تناوب با فلفل به سیخ بکش. تا مغزپخت شدن کامل مرغ بپز."),
    dish("کباب قفقازی","0134b","031401","گوشت و مرغ را نازک و هم‌اندازه ببر و جداگانه در ماست و پیاز در یخچال بخوابان. همراه پیاز و فلفل سیخ کن و کاملاً بپز."),
    dish("جوجه ماستی","0b836","03030","مرغ را با ماست چکیده، سیر، پیاز و کمی آب‌لیمو مخلوط کن. در یخچال استراحت بده. ماست اضافه را بگیر و روی زغال ملایم بپز."),
    dish("کباب برگ","139","11111","راسته را ورقه‌ای برش بزن و با پشت چاقو کمی بکوب. با پیاز و زعفران مزه‌دار کن. ورقه‌ها را کنار هم روی سیخ پهن بکش و یکنواخت بپز."),
    dish("کباب نگینی","2039","20202","پیاز آب‌گرفته و گوشت چرخ‌کرده را ورز بده. روی سیخ پهن کن و نوارهای نازک مرغ زعفرانی را روی مایه فشار بده. مرتب بچرخان تا کاملاً مغزپخت شود."),
    dish("میگو کبابی","d864a","dd4dd","میگوی پاک‌شده را با سیر، روغن زیتون و کمی آب‌لیمو مزه‌دار کن. با فلفل دلمه‌ای به سیخ بکش و تا مات و سفت شدن گوشت بپز."),
    dish("ماهی زعفرانی","c963","cc3cc","فیله بدون تیغ را تکه کن. زعفران، پیاز و آب‌لیمو اضافه کن. با سیخ پهن روی زغال ملایم بپز تا گوشت مات شود و به راحتی ورقه شود."),
    dish("کباب سبزیجات","7435a","743574","قارچ، فلفل، پیاز و گوجه را هم‌اندازه کن. با روغن زیتون و ادویه مخلوط کن و روی حرارت ملایم بچرخان تا نرم و برشته شوند."),
    dish("قارچ سیر و لیمو","786a","77777","قارچ‌های هم‌اندازه را خشک کن. با سیر رنده‌شده، روغن زیتون و آب‌لیمو ترکیب کن. از وسط به سیخ بکش و با چرخاندن روی زغال بپز.")
)

class MainActivity:ComponentActivity(){
    private lateinit var board:Kitchen
    override fun onCreate(state:Bundle?){
        super.onCreate(state)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        board=Kitchen(this)
        setContentView(board)
        onBackPressedDispatcher.addCallback(this,object:OnBackPressedCallback(true){
            override fun handleOnBackPressed(){if(!board.back()) finish()}
        })
    }
    override fun onResume(){ super.onResume(); board.active(true) }
    override fun onDestroy(){board.releaseAudio();super.onDestroy()}
    override fun onPause(){ board.active(false);super.onPause() }
    override fun onWindowFocusChanged(focus:Boolean){
        super.onWindowFocusChanged(focus)
        if(focus) window.decorView.systemUiVisibility=5894
    }
}

private class Kitchen(val host:MainActivity):View(host){
    private val prefs=host.getSharedPreferences("scores",Context.MODE_PRIVATE)
    private val thresholds=intArrayOf(0,800,2000,3800,6200)
    private var total=prefs.getInt("total",0)
    private val rank get()=thresholds.indexOfLast{total>=it}
    private var level=0
    private var lives=3
    private var combo=0
    private var lost=false
    private var recovery=0f
    private val lanes get()=3+level/2
    private val pitch get()=380f/lanes
    private val duration get()=3.25f-level*.38f
    private val nextGoal get()=thresholds.getOrNull(rank+1)?.let{"$total از $it"}?:"استاد • $total"
    private var musicOn=prefs.getBoolean("music",true)
    private var soundOn=prefs.getBoolean("sound",true)
    private val track=android.media.MediaPlayer.create(host,R.raw.bazaar)?.apply{
        isLooping=true
        setVolume(.44f,.44f)
    }
    private val pool=android.media.SoundPool.Builder().setMaxStreams(5).build()
    private val hit=pool.load(host,R.raw.chop,1)
    private fun sound(rate:Float=1f,vol:Float=1f){
        if(soundOn && visibleGame) pool.play(hit,vol,vol,1,0,rate)
    }
    fun releaseAudio(){track?.release();pool.release()}
    private var last=prefs.getInt("last",0)
    private var best=prefs.getInt("best",0)
    private val room=BitmapFactory.decodeResource(resources,R.drawable.kitchen)
    private val sheet=BitmapFactory.decodeResource(resources,R.drawable.ingredients)
    private val icons=List(16){i-> val s=sheet.width/4
        Bitmap.createBitmap(sheet,(i%4)*s,(i/4)*s,s,s)}
    private val pen=Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
    private val bold=Typeface.create("sans-serif",Typeface.BOLD)
    private val espresso=0xff381913.toInt()
    private val jade=0xff064d50.toInt()
    private val milk=0xfffff4d9.toInt()
    private val honey=0xffffc14b.toInt()
    private var index=0
    private val order get()=menu[index]
    private var stage=0
    private var clock=0f
    private var time=0f
    private var previous=0L
    private var visibleGame=false
    private var dialog=false
    private var mistakes=0
    private var hits=0
    private val done=mutableSetOf<Int>()
    private var num=0
    private var aiming=false
    private var aim=200f
    private var tray=listOf<Int>()
    private var travel=0f
    private var target=0
    private var lane=-1
    private var note=""
    private var flash=0f
    private var fx=0f
    private var fy=0f
    private var piece=-1
    private var down=false
    private var dx=0f
    private var dy=0f
    private var px=0f
    private var py=0f
    private var tail=mutableListOf<PointF>()
    private val mic=BlowMeter()
    private var listening=false
    override fun onWindowFocusChanged(hasWindowFocus:Boolean){
        super.onWindowFocusChanged(hasWindowFocus)
        if(hasWindowFocus)sync()
    }
    private var volume=0f
    private var heat=0f
    private var cook=0f
    private var turned=false
    private var placed=false
    private var flipping=0f
    private var boost=0f
    private var resultBest=false
    private fun fa(v:Any)=v.toString().map{if(it in '0'..'9') '۰'+(it-'0') else it}.joinToString("")
    private fun describe(){
        contentDescription=when(stage){
            0->"کباب سیخ کن، سطح "+(rank+1)
            1,2->"مرحله $stage، هدف "+labels[target]+"، ستون "+(lane+1)+" از چپ، جان $lives"
            3->"پخت روی زغال"
            else->if(lost)"پایان بازی" else "سفارش آماده شد"
        }
    }
    private fun sync(){
        describe()
        val run=stage==3 && visibleGame && !dialog && placed && host.checkSelfPermission(Manifest.permission.RECORD_AUDIO)==PackageManager.PERMISSION_GRANTED
        if(run!=listening){
            listening=run
            if(run) mic.start(host.lifecycleScope){volume=it} else {mic.stop();volume=0f}
        }
        track?.let{
            if(visibleGame && musicOn && !dialog && !listening){
                if(!it.isPlaying)it.start()
            }else if(it.isPlaying)it.pause()
        }
        previous=0
        invalidate()
    }
    fun active(v:Boolean){visibleGame=v;down=false;tail.clear();sync()}
    fun back():Boolean{
        if(stage==0) return false
        if(stage==4){stage=0;sync()} else help(true)
        return true
    }
    private fun help(pause:Boolean=false){
        dialog=true;down=false;tail.clear();sync()
        val message="سه جان داری. هر سه انتخاب درست پیاپی، یک جان ازدست‌رفته را برمی‌گرداند. قبل از پایان نوار، مادهٔ لازم را انتخاب کن. در مرحلهٔ سیخ، زیر هدف بزن یا انگشتت را بکش.\n\nمواد اصلی\n"+order.prep.joinToString("، "){labels[it]}+
            "\n\nروش تهیه\n"+order.steps+"\n\nترتیب در بازی\n"+order.stick.joinToString("، "){labels[it]}+
            "\n\nزمان پخت بازی نمایشی است."
        val a=AlertDialog.Builder(host).setTitle(if(pause)"توقف بازی" else order.name)
            .setMessage(if(pause)"به بازی ادامه می‌دهی؟" else message)
            .setPositiveButton("برگشت",null)
        if(stage in 1..3) a.setNegativeButton("منوی اصلی"){_,_->stage=0}
        a.setOnDismissListener{dialog=false;sync()}.show()
    }
    private fun start(){
        lost=false;lives=3;combo=0;level=rank;recovery=0f;aiming=false
        time=0f;mistakes=0;hits=0;done.clear();num=0;stage=1;flash=0f
        heat=0f;cook=0f;placed=false;turned=false;boost=0f;flipping=0f;aim=200f
        serve();travel=-.16f;sync()
    }
    private fun serve(){
        travel=0f
        target=if(stage==1) order.prep.filterNot{it in done}.random() else order.stick[num]
        val avoid=if(stage==1)order.prep else listOf(target)
        val poolIds=(listOf(0,1,2,3,4,5,6,7,14,15,8,9,10,11,12,13).take(10+level*2)+order.prep)
            .distinct().filterNot{it in avoid}
        val options=poolIds.shuffled().take(lanes-1).toMutableList()
        lane=(0 until lanes).filter{it!=lane}.random()
        options.add(lane,target)
        tray=options;describe()
        aiming=down && stage==2
    }
    private fun x(i:Int):Float{
        val spread=(travel/.38f).coerceIn(0f,1f)
        return 188f+(12f+(i-(lanes-1)*.5f)*pitch)*spread
    }
    private fun y():Float{
        val t=max(0f,travel)
        return 321f+(.63f*t+.37f*t*t)*(if(stage==1)298f else 265f)
    }
    private fun radius()=min(pitch*.43f,18f+travel.coerceIn(0f,1f)*37f)
    private fun finishRound(win:Boolean){
        lost=!win
        last=if(win)((600-4*time).coerceAtLeast(0f)+400f*hits/(hits+mistakes)).roundToInt() else 0
        total+=last
        resultBest=last>best;best=max(best,last)
        prefs.edit().putInt("last",last).putInt("best",best).putInt("total",total).apply()
        stage=4;down=false;tail.clear();sync()
        sound(if(win)1.8f else .5f)
    }
    private fun resolve(i:Int){
        if(travel<.29f||stage !in 1..2)return
        val good=i==lane
        fx=x(if(i<0)lane else i);fy=y();flash=.48f;piece=if(good && stage==1)target else -1
        performHapticFeedback(if(good)HapticFeedbackConstants.KEYBOARD_TAP else HapticFeedbackConstants.LONG_PRESS)
        sound(if(good) 1f+combo*.15f else .58f)
        if(!good){
            mistakes++;lives--;combo=0;note=if(i<0)"از دست رفت!" else "انتخاب اشتباه"
            if(lives==0){finishRound(false);return}
            serve();travel=-.16f;return
        }
        hits++;combo++;note="آفرین!"
        if(combo==3){
            combo=0
            if(lives<3){lives++;recovery=.8f;note="یک جان اضافه!"}else note="سه‌تایی!"
        }
        if(stage==1){
            done.add(target)
            if(done.size==order.prep.size){stage=2;aiming=false;note="سیخ را حرکت بده";down=false;tail.clear()}
        }else{
            num++
            if(num==order.stick.size){stage=3;down=false;flash=0f;sync();return}
        }
        serve();travel=if(stage==2 && num==0)-.34f else -.09f
    }
    private fun tick(dt:Float){
        clock+=dt;flash-=dt;flipping-=dt
        if(stage in 1..3)time+=dt
        recovery-=dt
        if(stage in 1..2){
            travel+=dt/duration
            if(travel>=1f){
                val i=tray.indices.minBy{abs(aim-x(it))}
                if(stage==2 && aiming && abs(aim-x(i))<=pitch*.48f)resolve(i) else resolve(-1)
            }
        }
        if(stage==3 && placed){
            val power=((volume-.065f)*1.65f).coerceIn(0f,1f)
            boost=max(0f,boost-dt*1.6f)
            heat+=(max(power,boost)-heat)*min(1f,dt*5f)
            cook=min(if(turned)1f else .5f,cook+dt*heat/(5.5f+level*1.55f))
            if(cook>=1f)finishRound(true)
        }
    }

    private fun Canvas.box(x:Float,y:Float,w:Float,h:Float,color:Int,r:Float=15f){
        pen.color=color;drawRoundRect(x,y,x+w,y+h,r,r,pen)
    }
    private fun Canvas.word(s:String,x:Float,y:Float,size:Float,color:Int=milk,maxWidth:Float=370f){
        pen.color=color;pen.textAlign=Paint.Align.CENTER;pen.typeface=bold;pen.textSize=size
        val label=fa(s)
        pen.textSize*=min(1f,maxWidth/max(1f,pen.measureText(label)))
        drawText(label,x,y-(pen.ascent()+pen.descent())/2,pen)
    }
    private fun Canvas.btn(s:String,x:Float,y:Float,w:Float,primary:Boolean=false){
        box(x-w/2,y-19,w,46f,espresso,20f)
        box(x-w/2,y-23,w,46f,if(primary)honey else jade,20f)
        word(s,x,y,if(primary)20f else 16f,if(primary)espresso else milk,w-10)
    }
    private fun Canvas.item(id:Int,x:Float,y:Float,r:Float){
        pen.color=0x490e0600;drawOval(x-r*.86f,y+r*.56f,x+r*.86f,y+r*.94f,pen)
        pen.color=Color.WHITE
        drawBitmap(icons[id],null,RectF(x-r,y-r,x+r,y+r),pen)
    }
    private fun Canvas.stick(x:Float,y:Float,count:Int){
        save();translate(x,y)
        box(-5f,0f,10f,247f,0xff7a858d.toInt(),3f)
        box(-3f,0f,4f,241f,Color.WHITE,2f)
        box(-12f,210f,24f,68f,espresso,9f)
        repeat(count){i->
            save();translate(0f,182f-i*29)
            rotate(if(i%2==0) 9f else -7f)
            item(order.stick[i],0f,0f,24f)
            restore()
        }
        restore()
    }
    private fun Canvas.stats(){
        box(266f,39f,122f,58f,0xe32e1710.toInt())
        box(12f,39f,122f,58f,0xe32e1710.toInt())
        word(if(stage==0)"آخرین امتیاز" else order.name,327f,55f,14f,honey,112f)
        word(if(stage==0)"بهترین رکورد" else "زمان   •   خطا",73f,55f,14f,honey)
        word(if(stage==0)"$last" else when(stage){1->"انتخاب مواد اولیه";2->"سیخ کردن";else->"پخت روی زغال"},327f,79f,if(stage==0)21f else 15f,milk,114f)
        word(if(stage==0)"$best" else "${time.toInt()} ثانیه  •  $mistakes",73f,79f,if(stage==0)21f else 14f,milk,111f)
        btn("؟",36f,131f,46f)
        if(stage in 1..3){
            btn("Ⅱ",364f,131f,46f)
            box(12f,171f,72f,55f,0xdb271510.toInt())
            word("سطح ${level+1}",48f,185f,14f,honey)
            word("♥".repeat(lives),48f,208f,20f,if(recovery>0)honey else 0xffff6962.toInt())
            box(318f,173f,70f,51f,0xdb271510.toInt())
            word("پیاپی",353f,186f,13f,honey)
            word("$combo از ۳",353f,207f,14f)
        }else{
            btn(if(musicOn)"آهنگ ✓" else "آهنگ ×",344f,131f,90f)
            btn(if(soundOn)"ضربه ✓" else "ضربه ×",344f,190f,90f)
        }
    }
    private fun Canvas.home(){
        box(34f,357f,332f,333f,0xb632160c.toInt(),32f)
        word("کباب سیخ کن",200f,393f,34f,honey)
        word("سطح ${rank+1}    •    $nextGoal امتیاز",200f,434f,16f)
        word(order.name,200f,489f,27f,milk,218f)
        btn("‹",73f,489f,48f);btn("›",327f,489f,48f)
        order.prep.forEachIndexed{i,id->item(id,200f+(i-(order.prep.size-1)/2f)*54f,552f+sin(clock*3+i)*3,27f)}
        box(78f,588f,244f,6f,espresso)
        box(78f,588f,244f*(if(rank==4)1f else (total-thresholds[rank]).toFloat()/(thresholds[rank+1]-thresholds[rank])),6f,honey)
        word("سفارش ${index+1} از ${menu.size}",200f,672f,13f)
        btn("شروع بازی",200f,632f,244f,true)
        btn("دستور پخت",200f,731f,162f)
    }
    private fun Canvas.table(){
        val slicing=stage==1
        val left=1f-travel.coerceIn(0f,1f)
        box(25f,704f,350f,7f,espresso)
        box(25f,704f,350f*left,7f,if(left<.28f)0xffff4433.toInt() else honey)
        if(travel>=0f)for(i in tray.indices){
            val a=x(i);val b=y()
            save();translate(a,b);rotate((1-travel)*35*(i-(lanes-1)*.5f))
            item(tray[i],0f,0f,radius());restore()
            if(travel>.34f){
                box(a-pitch*.43f,b+radius(),pitch*.86f,24f,0xc42d130d.toInt())
                word(labels[tray[i]],a,b+radius()+13,14f,milk,pitch*.8f)
            }
        }
        if(!slicing){
            stick(aim,586f,num)
            pen.color=honey;pen.style=Paint.Style.STROKE;pen.strokeWidth=3f
            drawCircle(aim,586f,16f+2*sin(clock*6),pen);pen.style=Paint.Style.FILL
        }
        box(19f,237f,362f,64f,0xe6034144.toInt(),19f)
        if(slicing){
            val list=order.prep
            list.forEachIndexed{i,id->
                val a=200f+((list.size-1)/2f-i)*68
                if(id in done)word("✓",a,257f,28f,honey) else item(id,a,257f,20f)
                word(labels[id],a,284f,12f,if(id in done)honey else milk,65f)
            }
        }else{
            item(target,339f,268f,29f)
            word("بعدی: "+labels[target],194f,268f,21f,milk,196f)
            word("$num از ${order.stick.size}",61f,268f,16f,honey)
        }
        if(flash>0){
            val d=(.48f-flash)*110
            if(piece>=0)for(side in listOf(-1,1)){
                save();translate(fx+side*d,fy-d);rotate(side*d)
                clipRect(if(side<0)-49f else 0f,-49f,if(side<0)0f else 49f,49f)
                item(piece,0f,0f,47f);restore()
            }
            box(124f,349f-d,152f,36f,espresso)
            word(note,200f,367f-d,16f,honey)
        }
        if(slicing && down){
            pen.color=milk;pen.strokeCap=Paint.Cap.ROUND
            for(i in 1 until tail.size){
                pen.strokeWidth=i*.84f
                drawLine(tail[i-1].x,tail[i-1].y,tail[i].x,tail[i].y,pen)
            }
            save();translate(px,py);rotate(-38f)
            box(-9f,0f,18f,53f,0xffcdd6d9.toInt(),6f);box(-8f,2f,4f,47f,Color.WHITE)
            box(-7f,50f,14f,40f,espresso);restore()
        }
        box(13f,717f,374f,53f,0xee3c1c12.toInt(),23f)
        word(if(slicing)"قبل از پایان نوار، مادهٔ لازم را بزن یا ببر" else "نوک سیخ را زیر «"+labels[target]+"» نگه دار",200f,743f,17f,milk,352f)
    }
    private fun Canvas.grill(){
        box(14f,429f,372f,191f,0xff5c5451.toInt(),24f)
        box(22f,437f,356f,175f,0xff20191a.toInt())
        repeat(32){i->
            val a=46f+(i%8)*44; val b=460f+(i/8)*42
            val r=18f+sin(clock*5+i)*2
            pen.shader=RadialGradient(a,b,r,if(heat>.38f)honey else 0xffff6429.toInt(),0xff401812.toInt(),Shader.TileMode.CLAMP)
            drawCircle(a,b,r,pen);pen.shader=null
            val life=(clock*(.6f+i%3*.17f)+i*.381f)%1f
            pen.color=honey;pen.alpha=((1-life)*215).toInt()
            drawCircle(a+sin(clock*4+i)*7,b-life*(42f+130*heat),1.3f+heat*1.8f,pen)
        }
        val pos=if(placed)520f else if(down)py.coerceIn(440f,668f) else 666f
        save();translate(200f,pos);scale(1f,if(flipping>0)abs(cos(flipping*9f)) else 1f)
        box(-185f,-5f,370f,10f,Color.LTGRAY)
        box(147f,-12f,50f,24f,espresso)
        val n=order.stick.size
        repeat(n){i->
            val a=-145f+(i+.5f)*280/n
            val id=order.stick[i]
            if(id in 3..8) item(id,a,0f,28f) else {
                box(a-132f/n,-27f,264f/n,54f,if(id==0||id>=12)0xffffb739.toInt() else 0xffcb5841.toInt(),10f)
                box(a-132f/n,-27f,264f/n,54f,Color.argb((cook*142).toInt(),87,27,5),10f)
                repeat(3){j->box(a+(j-1)*11,-20f,4f,40f,0x99411a0e.toInt())}
            }
        }
        restore()
        box(33f,342f,334f,65f,jade)
        val flip= !turned && cook>=.5f
        word(when{!placed->"سیخ را روی منقل بکش";flip->"وقت چرخاندن سیخ است";else->"پخت ${(cook*100).toInt()}٪   •   حرارت ${(heat*100).toInt()}٪"},200f,365f,17f)
        box(55f,385f,290f,9f,espresso);box(55f,385f,290*cook,9f,honey)
        if(placed){
            word(if(listening)"فوت کن یا «هوف» را بزن" else "با لمس پیاپی هوف، زغال را داغ کن",200f,651f,17f,espresso)
            if(flip)btn("چرخاندن سیخ",200f,723f,227f,true) else{
                btn("هوف!",291f,723f,159f,true)
                btn(if(listening)"میکروفون روشن" else "فعال‌سازی فوت",110f,723f,159f)
            }
        }
    }
    override fun onDraw(c:Canvas){
        val now=System.nanoTime()
        if(!visibleGame||dialog)previous=0
        if(previous!=0L)tick(((now-previous)*1e-9f).coerceIn(0f,.05f))
        previous=now
        c.save();c.scale(width/400f,height/800f)
        pen.color=Color.WHITE
        c.drawBitmap(room,null,RectF(0f,0f,400f,800f),pen)
        if(stage!=4)c.stats()
        when(stage){
            0->c.home()
            1,2->c.table()
            3->c.grill()
            4->with(c){
                box(26f,351f,348f,377f,0xe836170c.toInt(),27f)
                word(when{lost->"جان‌ها تمام شد!";rank>level->"سطح ${rank+1} باز شد!";resultBest->"رکورد تازه!";else->"سفارش آماده شد"},200f,393f,27f,honey)
                word("سطح ${rank+1}   •   $nextGoal امتیاز",200f,443f,17f)
                word("$last از ۱۰۰۰",200f,504f,36f,honey)
                word("زمان ${time.toInt()} ثانیه   •   دقت ${100*hits/max(1,hits+mistakes)}٪",200f,559f,17f)
                btn("دوباره",200f,619f,246f,true);btn("منوی اصلی",200f,681f,246f)
            }
        }
        c.restore()
        if(visibleGame&&!dialog)postInvalidateOnAnimation()
    }

    private fun slice(a:Float,b:Float){
        tail.add(PointF(a,b));if(tail.size>9)tail.removeAt(0)
        if(travel>=.29f && hypot(a-dx,b-dy)>9f){
            val vx=a-px;val vy=b-py
            for(i in tray.indices){
                val u=(((x(i)-px)*vx+(y()-py)*vy)/max(1f,vx*vx+vy*vy)).coerceIn(0f,1f)
                if(hypot(px+vx*u-x(i),py+vy*u-y())<radius()+7){
                    resolve(i);break
                }
            }
        }
        px=a;py=b
    }
    override fun onTouchEvent(e:MotionEvent):Boolean{
        val a=e.x*400/width;val b=e.y*800/height
        if(dialog)return true
        when(e.actionMasked){
            MotionEvent.ACTION_DOWN->{
                if(stage==0 && a>292 && b in 104f..218f){
                    if(b<161f)musicOn=!musicOn else soundOn=!soundOn
                    prefs.edit().putBoolean("music",musicOn).putBoolean("sound",soundOn).apply()
                    sound();sync();return true
                }
                if(stage==0||stage==4||stage==3)sound(1.38f,.55f)
                if(stage!=4 && b in 102f..163f && a<66){help();return true}
                if(stage in 1..3 && b in 102f..163f && a>334){help(true);return true}
                if(stage==1 && travel>=.29f){
                    val i=tray.indices.minBy{abs(x(it)-a)}
                    if(hypot(a-x(i),b-y())<=radius()+8){resolve(i);down=false;return true}
                }
                down=true;dx=a;dy=b;px=a;py=b;tail.clear();tail.add(PointF(a,b))
                if(stage==2 && b>304){aiming=true;aim=a.coerceIn(43f,357f)}
            }
            MotionEvent.ACTION_MOVE->if(down){
                if(stage==1){
                    for(i in 0 until e.historySize)slice(e.getHistoricalX(i)*400/width,e.getHistoricalY(i)*800/height)
                    slice(a,b)
                }else{
                    px=a;py=b
                    if(stage==2){aiming=true;aim=a.coerceIn(43f,357f)}
                }
            }
            MotionEvent.ACTION_UP->if(down){
                down=false;tail.clear()
                when(stage){
                    0->when{
                        abs(a-dx)>68f->index=(index+(if(a<dx)1 else menu.size-1))%menu.size
                        b in 454f..523f->index=(index+(if(a>200)1 else menu.size-1))%menu.size
                        abs(b-632)<32->start()
                        abs(b-731)<32->help()
                    }
                    1->slice(a,b)
                    3->when{
                        !placed->{if(dy>614 && b in 410f..620f){placed=true;sync()}}
                        !turned && cook>=.5f->{if(abs(b-723)<38 || b in 440f..610f){turned=true;flipping=.35f}}
                        abs(b-723)<38->if(a>200)boost=1f else if(!listening)
                            host.requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO),33)
                    }
                    4->if(abs(b-619)<31)start() else if(abs(b-681)<31){stage=0;sync()}
                }
            }
            MotionEvent.ACTION_CANCEL->{down=false;tail.clear()}
        }
        return true
    }
}
