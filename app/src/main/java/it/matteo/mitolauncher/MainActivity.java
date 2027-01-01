package it.matteo.mitolauncher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
  private final int bg=Color.rgb(9,11,15), red=Color.rgb(190,20,35), panel=Color.rgb(24,27,34), white=Color.rgb(238,240,244), muted=Color.rgb(145,151,162);
  public void onCreate(Bundle b){super.onCreate(b); getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY); render();}
  private GradientDrawable shape(int c,int s){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(18);if(s>0)d.setStroke(2,s);return d;}
  private TextView label(String s,int z,int c){TextView t=new TextView(this);t.setText(s);t.setTextColor(c);t.setTextSize(z);t.setGravity(Gravity.CENTER);t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
  private LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(5,3,5,3);return l;}
  private void render(){LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(18,12,18,12);root.setBackgroundColor(bg);setContentView(root);
    TextView h=label("ALFA ROMEO   •   MiTo   |   BATLAUNCHER",18,white);h.setGravity(Gravity.CENTER_VERTICAL);root.addView(h,new LinearLayout.LayoutParams(-1,42));
    LinearLayout body=new LinearLayout(this);body.setOrientation(0);root.addView(body,new LinearLayout.LayoutParams(-1,0,1));
    LinearLayout left=col(),center=col(),right=col();body.addView(left,new LinearLayout.LayoutParams(0,-1,1));body.addView(center,new LinearLayout.LayoutParams(0,-1,1.5f));body.addView(right,new LinearLayout.LayoutParams(0,-1,1));
    tile(left,"MAPS","Navigazione");tile(left,"SPOTIFY","Musica");tile(left,"RADIO","Radio");
    TextView car=label("◢━━━━━━━━━━━━◣\nALFA ROMEO\nMiTo",25,red);car.setBackground(shape(panel,red));center.addView(car,new LinearLayout.LayoutParams(-1,0,1));
    TextView status=label("DASHBOARD  •  ANDROID 6+",11,muted);center.addView(status,new LinearLayout.LayoutParams(-1,38));
    tile(right,"PHONE","Telefono");tile(right,"BLUETOOTH","Connessioni");tile(right,"APPS","Applicazioni");
    LinearLayout dock=new LinearLayout(this);dock.setGravity(Gravity.CENTER);root.addView(dock,new LinearLayout.LayoutParams(-1,54));for(String s:new String[]{"EQ","FILE","HOME","WI-FI","SCREEN"}){TextView t=label(s,12,white);t.setBackground(shape(panel,0));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,-1,1);p.setMargins(4,4,4,4);dock.addView(t,p);t.setOnClickListener(v->launch(s));}}
  private void tile(LinearLayout l,String n,String sub){TextView t=label(n+"\n"+sub,15,white);t.setBackground(shape(panel,red));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,0,1);p.setMargins(4,5,4,5);l.addView(t,p);t.setOnClickListener(v->launch(n));}
  private void launch(String n){String pkg=null;if(n.equals("MAPS"))pkg="com.google.android.apps.maps";if(n.equals("SPOTIFY"))pkg="com.spotify.music";if(n.equals("PHONE"))pkg="com.google.android.dialer";if(n.equals("HOME")){render();return;}if(pkg!=null){Intent i=getPackageManager().getLaunchIntentForPackage(pkg);if(i!=null){startActivity(i);return;}}Toast.makeText(this,n+" • app non configurata",Toast.LENGTH_SHORT).show();}
}
