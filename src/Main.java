package dev.luma.tvcheck;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.media.*;
import android.os.*;
import android.view.*;
import java.util.Locale;

public class Main extends Activity {
    Panel panel;
    AudioTrack track;
    int tab, page, index;
    final int[] solids={Color.RED,Color.GREEN,Color.BLUE,Color.WHITE,Color.BLACK,
        0xff0d0d0d,0xff404040,0xff808080,0xffbfbfbf};
    final int[] bars={Color.WHITE,Color.YELLOW,Color.CYAN,Color.GREEN,
        Color.MAGENTA,Color.RED,Color.BLUE,Color.BLACK};
    final String[] titles={"Заливки","Шаблоны","Стерео","Система"};
    final String[] hints={"9 цветов и оттенков","Градиенты и сетка","Левый и правый","Данные Android"};

    void links(){
        android.widget.LinearLayout box=new android.widget.LinearLayout(this);
        box.setOrientation(1);
        box.setGravity(Gravity.CENTER_HORIZONTAL);
        box.setBackgroundColor(0xff211638);
        int pad=getResources().getDisplayMetrics().heightPixels/50;
        box.setPadding(pad,pad,pad,pad);
        android.widget.ImageView qr=new android.widget.ImageView(this);
        qr.setImageResource(getResources().getIdentifier("profile","drawable",getPackageName()));
        qr.setContentDescription("TikTok @luma.by.ingraveyard");
        int size=getResources().getDisplayMetrics().heightPixels/3;
        box.addView(qr,size,size);
        android.widget.TextView caption=new android.widget.TextView(this);
        caption.setText("TikTok · закрытый профиль");
        caption.setTextColor(Color.WHITE);
        caption.setGravity(Gravity.CENTER);
        caption.setTextSize(18);
        caption.setPadding(0,pad/2,0,pad/2);
        box.addView(caption,-1,-2);
        AlertDialog dialog=new AlertDialog.Builder(this).setView(box).create();
        for(final String url:new String[]{"https://github.com/ingraveyard","https://boosty.to/ingraveyard"}){
            android.widget.Button button=new android.widget.Button(this);
            button.setText(url.substring(8));
            button.setAllCaps(false);
            button.setTextSize(18);
            button.setTextColor(Color.WHITE);
            button.setBackgroundTintList(new android.content.res.ColorStateList(
                new int[][]{{android.R.attr.state_focused},{}},new int[]{0xff7840d4,0xff473567}));
            button.setOnClickListener(new View.OnClickListener(){ public void onClick(View v){
                try {startActivity(new Intent(Intent.ACTION_VIEW,android.net.Uri.parse(url)));}
                catch(RuntimeException ex){android.widget.Toast.makeText(Main.this,"Нет браузера · "+url,1).show();}
            }});
            box.addView(button,-1,-2);
        }
        dialog.show();
        box.getChildAt(2).requestFocus();
    }
    void immersive(){
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }
    public void onCreate(Bundle b){
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        panel=new Panel();
        setContentView(panel);
        immersive();
    }
    public void onWindowFocusChanged(boolean focus){
        super.onWindowFocusChanged(focus);
        if(focus) immersive(); else stopTone();
    }
    protected void onPause(){stopTone(); super.onPause();}
    void stopTone(){
        if(track!=null){
            track.release();
            track=null;
            panel.invalidate();
        }
    }
    String error="";
    void tone(){
        if(track!=null){stopTone();return;}
        error="";
        try {
            int n=24000;
            short[] pcm=new short[2*n];
            for(int i=0;i<n;i++){
                double fade=Math.min(1,Math.min(i,n-1-i)/960.0);
                pcm[2*i+index]=(short)(1300*fade*Math.sin(2*Math.PI*440*i/48000));
            }
            final AudioTrack t=new AudioTrack(AudioManager.STREAM_MUSIC,48000,
                AudioFormat.CHANNEL_OUT_STEREO,AudioFormat.ENCODING_PCM_16BIT,
                pcm.length*2,AudioTrack.MODE_STATIC);
            track=t;
            if(t.write(pcm,0,pcm.length)!=pcm.length)throw new IllegalStateException();
            t.play();
            panel.postDelayed(new Runnable(){public void run(){if(track==t)stopTone();}},600);
        } catch(RuntimeException e){stopTone();error="Не удалось воспроизвести сигнал";}
    }
    public void onBackPressed(){
        stopTone();
        if(page==0)finish();
        else {page=0;panel.invalidate();}
    }
    public boolean onKeyDown(int k,KeyEvent e){
        boolean ok=k==23||k==66||k==160||k==96;
        int d=k==19||k==21?-1:k==20||k==22?1:0;
        if(!ok&&d==0)return super.onKeyDown(k,e);
        if(e.getRepeatCount()!=0)return true;
        if(page==0){
            if(ok && tab==4){links();return true;}
            if(ok){page=tab+1;index=0;error="";}
            else tab=(tab+d+5)%5;
        }else if(page<=2){
            int count=page==1?solids.length:4;
            index=(index+count+(ok?1:d))%count;
        }else if(page==3){
            if(ok)tone();
            else {stopTone();index=1-index;error="";}
        }else if(ok)page=0;
        panel.invalidate();
        return true;
    }
    String size(long n){return String.format(Locale.US,"%.2f GiB",n/1073741824.0);}
    class Panel extends View {
        Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
        int white=Color.WHITE,muted=0xffc7c3df,lilac=0xffd0adff;
        final Bitmap mascot;
        Panel(){
            super(Main.this);
            int id=getResources().getIdentifier("luma","drawable",getPackageName());
            mascot=BitmapFactory.decodeResource(getResources(),id);
        }
        void label(Canvas c,String s,float x,float y,float sz,int color,boolean bold){
            p.setTypeface(bold?Typeface.DEFAULT_BOLD:Typeface.DEFAULT);
            p.setTextSize(sz);
            if(p.measureText(s)>1200-x)p.setTextSize(sz*(1200-x)/p.measureText(s));
            p.setColor(color);c.drawText(s,x,y,p);
        }
        void card(Canvas c,int x,int y,int w,int h,boolean active){
            p.setShader(new LinearGradient(x,y,x+w,y+h,active?0xff844ad8:0xff302943,
                active?0xff44227f:0xff19182b,Shader.TileMode.CLAMP));
            c.drawRoundRect(x,y,x+w,y+h,26,26,p);
            p.setShader(null);p.setColor(active?white:0x33ffffff);
            p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(active?4:1);
            c.drawRoundRect(x,y,x+w,y+h,26,26,p);p.setStyle(Paint.Style.FILL);
        }
        void pattern(Canvas c,int w,int h){
            p.setAntiAlias(false);
            if(index<2){
                int[] colors=index==0?new int[]{Color.BLACK,white}:
                    new int[]{Color.RED,Color.YELLOW,Color.GREEN,Color.CYAN,Color.BLUE,Color.MAGENTA};
                p.setShader(new LinearGradient(0,0,w,0,colors,null,Shader.TileMode.CLAMP));
                c.drawRect(0,0,w,h,p);p.setShader(null);
            }else{
                int nx=index==2?8:16,ny=index==2?1:9;
                for(int i=0;i<nx;i++)for(int j=0;j<ny;j++){
                    p.setColor(index==2?bars[i]:(i+j)%2==0?white:Color.BLACK);
                    c.drawRect(i*w/nx,j*h/ny,(i+1)*w/nx,(j+1)*h/ny,p);
                }
            }
            p.setAntiAlias(true);
        }
        protected void onDraw(Canvas c){
            int w=getWidth(),h=getHeight();
            if(page==1){c.drawColor(solids[index]);return;}
            if(page==2){pattern(c,w,h);return;}
            c.drawColor(0xff0c0b17);
            float scale=Math.min(w/1280f,h/720f);
            c.translate((w-1280*scale)/2,(h-720*scale)/2);c.scale(scale,scale);
            p.setShader(new RadialGradient(1030,0,840,0xff39205f,0xff0c0b17,Shader.TileMode.CLAMP));
            c.drawRect(0,0,1280,720,p);p.setShader(null);
            for(int i=0;i<3;i++){p.setColor(0xaaaf78ff);c.drawOval(80+i*11,55+i*5,99+i*11,94-i*5,p);}
            label(c,"Luma  /  TV Check",139,84,26,white,true);
            label(c,"v 1.1.1",page==0?948:1120,84,22,lilac,false);
            if(page==0 && mascot!=null){
                p.setFilterBitmap(true);
                c.drawBitmap(mascot,null,new Rect(1044,50,1196,202),p);
            }
            label(c,page==0?"Проверка телевизора":titles[page-1],80,185,52,white,true);
            String foot="←  →   Выбор        OK   Открыть        Назад   Выход";
            if(page==0){
                for(int i=0;i<4;i++){
                    int x=80+i*284;
                    card(c,x,250,264,260,tab==i);
                    for(int j=0;j<5;j++){
                        int dy=i==2?Math.abs(2-j)*10:i==3?24-j*6:0;
                        p.setColor(i==0?new int[]{0xffff748c,0xff6af3b4,0xff70adff,white,0xffa099b3}[j]:
                            i==1?Color.rgb(80+j*43,80+j*43,80+j*43):lilac);
                        c.drawRoundRect(x+23+j*16,293+dy,x+35+j*16,353-(i==3?0:dy),6,6,p);
                    }
                    label(c,titles[i],x+22,424,32,white,true);
                    label(c,hints[i],x+22,466,20,muted,false);
                }
                label(c,new String[]{"В тесте меняйте цвет стрелками или OK. Назад вернёт в меню.",
                    "Два градиента, цветные полосы и шахматка. Листайте стрелками или OK.",
                    "Сначала уменьшите громкость. Звук запускается отдельно.",
                    "Режим дисплея и область отрисовки могут отличаться.","GitHub, Boosty и профиль TikTok"}[tab],80,573,23,muted,false);
            }else if(page==3){
                label(c,"Уменьшите громкость перед запуском. Один сигнал длится 0,5 с.",80,242,25,muted,false);
                for(int i=0;i<2;i++){
                    int x=80+i*570;
                    card(c,x,285,548,210,index==i);
                    label(c,i==0?"L    Левый":"R    Правый",x+44,405,42,white,true);
                }
                label(c,error.length()>0?error:track==null?"Звук остановлен":"Идёт сигнал",80,570,26,lilac,true);
                foot="←  →   Канал        OK   Старт / стоп        Назад   Меню";
            }else{
                ActivityManager.MemoryInfo m=new ActivityManager.MemoryInfo();
                ((ActivityManager)getSystemService(ACTIVITY_SERVICE)).getMemoryInfo(m);
                StatFs fs=new StatFs(getFilesDir().getPath());
                Display.Mode mode=getDisplay()==null?null:getDisplay().getMode();
                String[] keys={"Устройство","Android","CPU ABI","Режим дисплея","Область приложения","ОЗУ · доступно / всего","Данные · доступно / всего"};
                String[] values={Build.MANUFACTURER+"  "+Build.MODEL,Build.VERSION.RELEASE+"  /  API "+Build.VERSION.SDK_INT,
                    android.text.TextUtils.join(", ",Build.SUPPORTED_ABIS),
                    mode==null?"Нет данных":mode.getPhysicalWidth()+" × "+mode.getPhysicalHeight()+"  /  "+String.format(Locale.US,"%.2f Гц",mode.getRefreshRate()),
                    w+" × "+h+" px",size(m.availMem)+" / "+size(m.totalMem),size(fs.getAvailableBytes())+" / "+size(fs.getTotalBytes())};
                for(int i=0;i<keys.length;i++){
                    label(c,keys[i],80,254+i*54,24,muted,false);
                    label(c,values[i],480,254+i*54,25,white,true);
                }
                foot="OK  /  Назад   Меню";
            }
            if(page==0){
                card(c,940,604,256,68,tab==4);
                label(c,"Ссылки Luma",982,646,24,white,true);
            }
            label(c,foot,80,655,24,lilac,true);
        }
    }
}
