package com.x.prank;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.*;
public class MainActivity extends Activity{
  EditText et;
  @Override protected void onCreate(Bundle b){
    super.onCreate(b);
    LinearLayout ll=new LinearLayout(this);
    ll.setOrientation(LinearLayout.VERTICAL);
    ll.setPadding(60,120,60,60);
    TextView tv=new TextView(this);
    tv.setText("Bot Token 和 Chat ID，用空格分开：");
    et=new EditText(this);
    et.setHint("123456:ABC-DEF 987654321");
    Button bt=new Button(this);
    bt.setText("保存并开启");
    ll.addView(tv);ll.addView(et);ll.addView(bt);
    setContentView(ll);
    et.setText(getSharedPreferences("cfg",0).getString("cfg",""));
    bt.setOnClickListener(v->{
      getSharedPreferences("cfg",0).edit().putString("cfg",et.getText().toString().trim()).apply();
      Toast.makeText(this,"已保存，请在列表里打开『系统更新』",Toast.LENGTH_LONG).show();
      startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
    });
  }
}
