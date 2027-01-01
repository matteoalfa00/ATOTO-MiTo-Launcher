package it.matteo.mitolauncher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.*;
import android.view.*;
import android.widget.Toast;

public class MainActivity extends Activity {
  @Override public void onCreate(Bundle b) {
    super.onCreate(b);
    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    setContentView(new Dashboard());
  }

  class Dashboard extends View {
    final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    Canvas c; float sx,sy;
    final int red=Color.rgb(255,12,48), red2=Color.rgb(175,0,28), white=Color.WHITE, grey=Color.rgb(160,164,174);
    Dashboard(){super(MainActivity.this);setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
    void fill(int color){p.setStyle(Paint.Style.FILL);p.setColor(color);p.setShader(null);p.clearShadowLayer();}
    void text(String s,float x,float y,float size,int color,boolean bold){fill(color);p.setTextSize(size);p.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));c.drawText(s,x,y,p);}
    void stroke(int color,float width){p.setStyle(Paint.Style.STROKE);p.setColor(color);p.setStrokeWidth(width);p.setShader(null);}
    void line(float x,float y,float xx,float yy,int color,float w){stroke(color,w);p.setStrokeCap(Paint.Cap.ROUND);c.drawLine(x,y,xx,yy,p);p.setStyle(Paint.Style.FILL);}
    void panel(float l,float t,float r,float b){
      p.setStyle(Paint.Style.FILL);p.setShader(new LinearGradient(l,t,r,b,Color.rgb(23,23,26),Color.rgb(2,2,4),Shader.TileMode.CLAMP));c.drawRoundRect(l,t,r,b,28,28,p);p.setShader(null);
      p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);p.setColor(Color.rgb(65,65,70));c.drawRoundRect(l,t,r,b,28,28,p);
      Path accents=new Path();accents.moveTo(l+4,t+48);accents.lineTo(l+34,t+5);accents.lineTo(r-44,t+5);accents.moveTo(r-55,b-5);accents.lineTo(r-25,b-5);accents.lineTo(r-5,b-30);
      p.setColor(red);p.setStrokeWidth(5);p.setStrokeCap(Paint.Cap.SQUARE);c.drawPath(accents,p);p.setStyle(Paint.Style.FILL);
      p.setShadowLayer(14,0,0,red);p.setColor(red);p.setStrokeWidth(2);p.setStyle(Paint.Style.STROKE);c.drawRoundRect(l,t,r,b,28,28,p);p.clearShadowLayer();p.setStyle(Paint.Style.FILL);
    }
    void iconMap(float x,float y){Path a=new Path();a.moveTo(x,y-34);a.cubicTo(x-34,y-35,x-42,y+2,x,y+45);a.cubicTo(x+42,y+2,x+34,y-35,x,y-34);fill(Color.rgb(22,170,103));c.drawPath(a,p);fill(Color.rgb(30,110,220));c.drawCircle(x,y-15,16,p);fill(Color.rgb(255,205,20));Path b=new Path();b.moveTo(x-25,y-4);b.lineTo(x-4,y+29);b.lineTo(x+8,y-7);b.close();c.drawPath(b,p);fill(Color.BLACK);c.drawCircle(x,y-15,7,p);}
    void spotify(float x,float y){fill(Color.rgb(30,215,96));c.drawCircle(x,y,40,p);stroke(Color.BLACK,6);p.setStrokeCap(Paint.Cap.ROUND);for(int i=0;i<3;i++){RectF r=new RectF(x-24+i*2,y-17+i*11,x+24-i*2,y+2+i*11);c.drawArc(r,205,130,false,p);}p.setStyle(Paint.Style.FILL);}
    void bluetooth(float x,float y){stroke(white,6);p.setStrokeCap(Paint.Cap.ROUND);Path b=new Path();b.moveTo(x-5,y-35);b.lineTo(x+20,y-12);b.lineTo(x-19,y+18);b.moveTo(x-5,y-35);b.lineTo(x-5,y+35);b.lineTo(x+20,y+12);b.lineTo(x-19,y-18);c.drawPath(b,p);p.setStyle(Paint.Style.FILL);}
    void radio(float x,float y){stroke(white,6);c.drawRoundRect(x-36,y-25,x+36,y+27,8,8,p);line(x-25,y-31,x+18,y-47,white,5);c.drawCircle(x-15,y+1,9,p);c.drawLine(x+5,y-7,x+25,y-7,p);c.drawLine(x+5,y+7,x+25,y+7,p);p.setStyle(Paint.Style.FILL);}
    void phone(float x,float y){text("☎",x-31,y+20,58,red,true);}
    void card(float l,float t,float r,float b,String title,String sub,int kind){
      panel(l,t,r,b);float ix=l+105,iy=(t+b)/2;
      if(kind==0)iconMap(ix,iy);if(kind==1)spotify(ix,iy);if(kind==2)bluetooth(ix,iy);if(kind==3)radio(ix,iy);if(kind==4)phone(ix,iy);
      text(title,l+205,t+72,37,white,true);text(sub,l+205,t+111,25,grey,false);
    }
    void background(){
      fill(Color.rgb(2,3,5));c.drawRect(0,0,1536,864,p);
      // subtle technical glyph texture
      p.setTextSize(20);p.setTypeface(Typeface.create("monospace",Typeface.NORMAL));p.setColor(0x16ffffff);
      String row="A 7 M C P 0 1 4 9 2 6 8 + × ◇";for(int y=130;y<690;y+=82)for(int x=18;x<1510;x+=210)c.drawText(row,x+(y%3)*17,y,p);
      p.setShader(new LinearGradient(0,0,0,85,0xff16090d,Color.BLACK,Shader.TileMode.CLAMP));c.drawRect(0,0,1536,85,p);p.setShader(null);
      line(0,80,170,80,red,4);line(170,80,220,25,red,4);line(220,25,640,25,red,3);line(640,25,695,39,red,3);line(695,39,850,39,red,3);line(850,39,900,25,red,3);line(900,25,1536,25,red,2);
    }
    void logo(){
      fill(Color.rgb(8,28,48));c.drawCircle(768,158,88,p);stroke(Color.rgb(190,195,204),5);c.drawCircle(768,158,88,p);stroke(Color.rgb(80,100,120),2);c.drawCircle(768,158,81,p);
      // simplified biscione / cross crest
      fill(Color.WHITE);c.drawRect(761,112,775,200,p);c.drawRect(728,145,808,159,p);fill(Color.rgb(180,12,32));c.drawRect(731,147,759,157,p);fill(Color.rgb(15,120,75));c.drawCircle(783,150,15,p);fill(Color.WHITE);c.drawCircle(788,143,5,p);
      text("ALFA ROMEO",695,91,24,white,true);
      text("MiTo",621,340,104,red,true);
      line(522,151,633,151,red,4);line(902,151,1012,151,red,4);
    }
    void car(){
      // dramatic, front three-quarter MiTo silhouette with layered bodywork
      p.setShader(new RadialGradient(768,580,420,new int[]{0x554d1020,0x22200008,0x00000000},null,Shader.TileMode.CLAMP));c.drawOval(420,330,1120,675,p);p.setShader(null);
      fill(0x66000000);c.drawOval(470,610,1080,685,p);
      // body shell
      Path body=new Path();body.moveTo(480,600);body.lineTo(498,535);body.quadTo(514,486,555,450);body.lineTo(604,404);body.quadTo(636,383,692,380);body.lineTo(850,382);body.quadTo(900,388,940,422);body.lineTo(1014,466);body.quadTo(1050,490,1065,540);body.lineTo(1080,602);body.quadTo(1062,627,1020,632);body.lineTo(535,632);body.quadTo(490,628,480,600);body.close();
      p.setShader(new LinearGradient(480,390,970,645,new int[]{0xffa90020,0xffef1736,0xff650015,0xffd10b2b},null,Shader.TileMode.CLAMP));c.drawPath(body,p);p.setShader(null);
      stroke(0xffff5369,5);c.drawPath(body,p);p.setStyle(Paint.Style.FILL);
      // windshield and side glass
      Path glass=new Path();glass.moveTo(588,470);glass.lineTo(631,414);glass.quadTo(651,397,690,399);glass.lineTo(750,408);glass.lineTo(758,474);glass.close();glass.moveTo(775,409);glass.lineTo(850,412);glass.quadTo(890,419,927,459);glass.lineTo(954,482);glass.lineTo(775,476);glass.close();
      p.setShader(new LinearGradient(0,400,0,485,0xff02070d,0xff17212b,Shader.TileMode.CLAMP));c.drawPath(glass,p);p.setShader(null);stroke(0xff5b6874,3);c.drawPath(glass,p);p.setStyle(Paint.Style.FILL);
      // hood highlights and bumper
      line(780,490,1008,515,0x99ff8792,3);line(530,528,600,490,0x77ffffff,3);
      fill(0xff21030a);c.drawRoundRect(630,555,950,621,24,24,p);fill(0xff07090d);c.drawRoundRect(650,568,930,617,18,18,p);
      // triangular Alfa grille
      Path grille=new Path();grille.moveTo(820,525);grille.lineTo(900,530);grille.lineTo(866,614);grille.close();fill(0xff080b10);c.drawPath(grille,p);stroke(0xffaeb7c2,4);c.drawPath(grille,p);p.setStyle(Paint.Style.FILL);fill(0xffd4d7dc);c.drawCircle(866,565,11,p);fill(0xffa90b24);c.drawCircle(866,565,8,p);
      // headlights
      fill(0xffdce9f5);c.drawOval(665,496,731,530,p);fill(0xff7c9bad);c.drawOval(675,501,720,524,p);fill(0xffe6f4ff);c.drawOval(960,492,1025,527,p);fill(0xff7b9bad);c.drawOval(970,498,1015,520,p);
      // wheel arches + wheels
      for(int x:new int[]{585,975}){fill(0xff12060b);c.drawCircle(x,612,66,p);fill(0xff777f89);c.drawCircle(x,612,48,p);fill(0xff11151b);c.drawCircle(x,612,38,p);stroke(0xffc7cbd0,3);c.drawCircle(x,612,27,p);fill(0xff3e4650);c.drawCircle(x,612,9,p);}
      // mirrors, door seams and highlights
      fill(0xffd7dce2);c.drawRoundRect(576,448,625,462,8,8,p);line(758,482,748,571,0x88780010,2);line(760,482,760,566,0x99ff7784,2);
      fill(0xffffdfe5);c.drawRoundRect(1000,538,1050,558,12,12,p);fill(0xff600018);c.drawRoundRect(500,590,550,600,5,5,p);
      // ground reflection
      p.setShader(new LinearGradient(0,635,0,735,0x55ff163c,0x00000000,Shader.TileMode.CLAMP));c.drawRect(400,635,1130,735,p);p.setShader(null);
    }
    void dock(){
      Path d=new Path();d.moveTo(0,748);d.lineTo(65,748);d.lineTo(112,785);d.lineTo(620,785);d.lineTo(680,750);d.lineTo(856,750);d.lineTo(916,785);d.lineTo(1420,785);d.lineTo(1470,748);d.lineTo(1536,748);d.lineTo(1536,864);d.lineTo(0,864);d.close();
      p.setShader(new LinearGradient(0,748,0,864,0xff17171b,Color.BLACK,Shader.TileMode.CLAMP));c.drawPath(d,p);p.setShader(null);stroke(0xff4a4a50,2);c.drawPath(d,p);stroke(red,4);p.setShadowLayer(12,0,0,red);c.drawPath(d,p);p.clearShadowLayer();p.setStyle(Paint.Style.FILL);
      String[] names={"App","File","Home","EQ","Schermo"};String[] icons={"▦","▱","⌂","☷","▣"};
      for(int i=0;i<5;i++){float x=220+i*275;if(i==2){fill(0x55290012);Path h=new Path();h.moveTo(630,786);h.lineTo(680,751);h.lineTo(856,751);h.lineTo(906,786);h.lineTo(906,862);h.lineTo(630,862);h.close();c.drawPath(h,p);stroke(red,3);c.drawPath(h,p);p.setStyle(Paint.Style.FILL);}text(icons[i],x-24,824,49,white,true);text(names[i],x-22,853,21,white,true);if(i>0)line(82+i*275,795,82+i*275,850,0xff62636a,2);}
    }
    @Override protected void onDraw(Canvas canvas){c=canvas;sx=getWidth()/1536f;sy=getHeight()/864f;c.save();c.scale(sx,sy);background();
      text("ATOTO",38,54,34,white,true);text("ᛒ",1135,48,30,white,true);text("◉",1193,48,29,white,true);text("⌖",1250,48,34,white,true);text("11:42",1325,51,36,white,true);text("⚙",1465,52,43,white,true);
      logo();
      card(18,225,456,382,"Maps","Navigazione",0);card(18,425,430,600,"Spotify","Musica",1);card(18,630,360,742,"Telefono","Chiamate",4);
      card(1080,225,1518,382,"Bluetooth","Telefono",2);card(1108,425,1518,600,"Radio","FM / AM",3);
      car();
      for(int i=0;i<3;i++){fill(i==0?red:0xff777b83);c.drawCircle(735+i*34,711,9,p);}
      dock();c.restore();
    }
    @Override public boolean onTouchEvent(MotionEvent e){if(e.getAction()!=MotionEvent.ACTION_UP)return true;float x=e.getX()/sx,y=e.getY()/sy;String a=null;
      if(x<470&&y>210&&y<395)a="MAPS";else if(x<450&&y>410&&y<615)a="SPOTIFY";else if(x<380&&y>620&&y<750)a="PHONE";
      else if(x>1060&&y>210&&y<400)a="BLUETOOTH";else if(x>1080&&y>410&&y<615)a="RADIO";
      else if(y>745){if(x<360)a="APPS";else if(x<620)a="FILE";else if(x<920)a="HOME";else if(x<1200)a="EQ";else a="SCREEN";}
      if(a!=null)launch(a);return true;}
  }

  void launch(String n){String pkg=null;if(n.equals("MAPS"))pkg="com.google.android.apps.maps";if(n.equals("SPOTIFY"))pkg="com.spotify.music";
    if(n.equals("PHONE")){startActivity(new Intent(Intent.ACTION_DIAL));return;}
    if(n.equals("BLUETOOTH")){startActivity(new Intent(android.provider.Settings.ACTION_BLUETOOTH_SETTINGS));return;}
    if(n.equals("WIFI")){startActivity(new Intent(android.provider.Settings.ACTION_WIFI_SETTINGS));return;}
    if(n.equals("APPS")){Intent i=new Intent(Intent.ACTION_MAIN);i.addCategory(Intent.CATEGORY_LAUNCHER);startActivity(Intent.createChooser(i,"Applicazioni"));return;}
    if(n.equals("HOME")){setContentView(new Dashboard());return;}
    if(n.equals("FILE")){Intent i=new Intent(Intent.ACTION_GET_CONTENT);i.setType("*/*");startActivity(Intent.createChooser(i,"File"));return;}
    if(n.equals("SCREEN")){startActivity(new Intent(android.provider.Settings.ACTION_DISPLAY_SETTINGS));return;}
    if(n.equals("EQ")){Toast.makeText(this,"Equalizzatore ATOTO",Toast.LENGTH_SHORT).show();return;}
    if(pkg!=null){Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i!=null){startActivity(i);return;}}
    Toast.makeText(this,n+" non configurato su questo dispositivo",Toast.LENGTH_SHORT).show();
  }
}