package it.matteo.mitolauncher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.*;
import android.view.*;
import android.widget.Toast;

public class MainActivity extends Activity {
  public void onCreate(Bundle b) {
    super.onCreate(b);
    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    setContentView(new Dashboard());
  }
  class Dashboard extends View {
    Paint p=new Paint(3); Canvas c; float sx,sy; int red=Color.rgb(255,20,45), white=Color.WHITE, grey=Color.rgb(170,174,184);
    Dashboard(){super(MainActivity.this);}
    void txt(String s,float x,float y,float size,int color,boolean bold){p.setColor(color);p.setTextSize(size);p.setTypeface(bold?Typeface.create("sans-serif",Typeface.BOLD):Typeface.create("sans-serif",Typeface.NORMAL));p.setStyle(Paint.Style.FILL);p.setShadowLayer(0,0,0,Color.TRANSPARENT);c.drawText(s,x,y,p);}
    void line(float x1,float y1,float x2,float y2,float w,int color){p.setColor(color);p.setStrokeWidth(w);p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);c.drawLine(x1,y1,x2,y2,p);p.setStyle(Paint.Style.FILL);}
    void glowRect(float l,float t,float r,float b){p.setStyle(Paint.Style.FILL);p.setShader(new LinearGradient(l,t,r,b,Color.rgb(28,20,24),Color.BLACK,Shader.TileMode.CLAMP));c.drawRoundRect(l,t,r,b,34,34,p);p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);p.setColor(red);p.setShadowLayer(18,0,0,red);c.drawRoundRect(l,t,r,b,34,34,p);p.clearShadowLayer();p.setStyle(Paint.Style.FILL);}
    protected void onDraw(Canvas canvas){c=canvas; sx=getWidth()/1536f; sy=getHeight()/864f;c.save();c.scale(sx,sy);c.drawColor(Color.rgb(3,3,5));
      p.setShader(new LinearGradient(0,0,0,90,Color.rgb(35,12,17),Color.BLACK,Shader.TileMode.CLAMP));c.drawRect(0,0,1536,90,p);p.setShader(null);
      txt("ATOTO",42,48,34,white,true);line(160,0,125,72,8,red);line(190,0,155,72,8,red);line(0,74,650,74,5,red);line(650,74,700,40,4,red);line(700,40,840,40,4,red);
      txt("ᛒ",958,46,26,white,true);txt("◉",1010,46,30,white,true);txt("▮▮",1074,46,26,white,true);txt("☎",1140,46,30,white,true);txt("●",1205,46,25,white,true);txt("12:50",1280,48,38,white,true);txt("⚙",1455,48,42,white,true);
      // center Alfa emblem and title
      p.setColor(Color.rgb(18,24,32));c.drawCircle(768,150,62,p);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(5);p.setColor(grey);c.drawCircle(768,150,62,p);p.setStyle(Paint.Style.FILL);txt("ALFA ROMEO",711,132,17,white,true);txt("◉",742,177,44,red,true);txt("MiTo",690,275,88,red,true);
      line(480,132,660,132,4,red);line(875,132,1055,132,4,red);
      // side tiles
      tile(18,194,394,292,"Maps","Navigazione","●",0);tile(18,324,394,458,"Spotify","Musica","♫",1);tile(18,486,394,620,"Radio","FM / AM","◉",2);
      tile(1142,194,1518,292,"Telefono","Chiamate","☎",3);tile(1142,324,1518,458,"Bluetooth","Dispositivi","ᛒ",4);tile(1142,486,1518,620,"App","Applicazioni","▦",5);
      drawCar();
      // floor reflection and page dots
      p.setShader(new LinearGradient(0,630,0,730,0x55ff1835,Color.TRANSPARENT,Shader.TileMode.CLAMP));c.drawRect(380,630,1150,730,p);p.setShader(null);
      for(int i=0;i<3;i++){p.setColor(i==0?red:grey);c.drawCircle(735+i*34,694,9,p);}
      // dock base
      p.setColor(Color.BLACK);c.drawRoundRect(0,738,1536,860,48,48,p);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(4);p.setColor(red);p.setShadowLayer(12,0,0,red);c.drawRoundRect(0,738,1536,860,48,48,p);p.clearShadowLayer();p.setStyle(Paint.Style.FILL);
      String[] dock={"EQ","File","Home","Wi-Fi","Schermo"};String[] ico={"☷","▱","⌂","◉","▣"};for(int i=0;i<5;i++){float x=150+i*310;txt(ico[i],x,805,54,white,true);txt(dock[i],x+5,840,22,white,true);if(i>0)line(i*307,765,i*307,840,2,grey);}
      c.restore();
    }
    void tile(float l,float t,float r,float b,String title,String sub,String icon,int id){glowRect(l,t,r,b);txt(icon,l+48,(t+b)/2+15,56,white,true);txt(title,l+178,t+65,36,white,true);txt(sub,l+180,t+101,24,grey,false);}
    void drawCar(){ // stylized red MiTo profile
      p.setColor(Color.rgb(20,22,28));p.setShadowLayer(18,0,10,red);Path body=new Path();body.moveTo(445,590);body.quadTo(450,530,500,495);body.lineTo(570,420);body.quadTo(620,380,710,382);body.lineTo(895,390);body.quadTo(955,395,1000,460);body.lineTo(1060,520);body.quadTo(1090,545,1085,590);body.close();c.drawPath(body,p);p.clearShadowLayer();
      p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(7);p.setColor(red);c.drawPath(body,p);p.setStyle(Paint.Style.FILL);
      Path glass=new Path();glass.moveTo(570,485);glass.lineTo(625,410);glass.quadTo(660,395,700,400);glass.lineTo(720,485);glass.close();glass.moveTo(735,400);glass.lineTo(880,410);glass.quadTo(920,420,955,485);glass.close();p.setColor(Color.rgb(8,15,22));c.drawPath(glass,p);
      p.setColor(Color.rgb(155,15,32));c.drawRoundRect(450,535,1080,605,30,30,p);p.setColor(Color.rgb(220,25,42));c.drawRoundRect(470,545,1060,585,22,22,p);
      for(int x:new int[]{570,960}){p.setColor(Color.BLACK);c.drawCircle(x,590,48,p);p.setColor(grey);c.drawCircle(x,590,30,p);p.setColor(Color.BLACK);c.drawCircle(x,590,17,p);}
      p.setColor(white);c.drawOval(1000,520,1065,550,p);txt("MiTo",700,565,24,white,true);
    }
    public boolean onTouchEvent(android.view.MotionEvent e){if(e.getAction()!=MotionEvent.ACTION_UP)return true;float x=e.getX()/sx,y=e.getY()/sy;String a=null;
      if(x<420&&y>180&&y<630){a=y<310?"MAPS":y<470?"SPOTIFY":"RADIO";}
      else if(x>1110&&y>180&&y<630){a=y<310?"PHONE":y<470?"BLUETOOTH":"APPS";}
      else if(y>735){int i=Math.min(4,Math.max(0,(int)(x/307)));a=new String[]{"EQ","FILE","HOME","WIFI","SCREEN"}[i];}
      if(a!=null)launch(a);return true;}
  }
  void launch(String n){String pkg=null;if(n.equals("MAPS"))pkg="com.google.android.apps.maps";if(n.equals("SPOTIFY"))pkg="com.spotify.music";if(n.equals("PHONE")){Intent i=new Intent(Intent.ACTION_DIAL);startActivity(i);return;}if(n.equals("BLUETOOTH")){startActivity(new Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS));return;}if(n.equals("WIFI")){startActivity(new Intent(android.provider.Settings.ACTION_WIFI_SETTINGS));return;}if(n.equals("APPS")){Intent i=new Intent(Intent.ACTION_MAIN);i.addCategory(Intent.CATEGORY_LAUNCHER);startActivity(Intent.createChooser(i,"Applicazioni"));return;}if(n.equals("HOME")){setContentView(new Dashboard());return;}if(pkg!=null){Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i!=null){startActivity(i);return;}}Toast.makeText(this,n+" non configurato su questo dispositivo",Toast.LENGTH_SHORT).show();}
}