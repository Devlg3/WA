package com.companion.connect;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private SharedPreferences prefs;
    private LinearLayout root;
    private final int green = Color.rgb(7,94,69);
    private final int ink = Color.rgb(32,43,39);

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        prefs = getSharedPreferences("companion_lock", MODE_PRIVATE);
        if (prefs.getString("pin", null) == null) showPinSetup(); else showUnlock();
    }

    private TextView label(String s, int size) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(ink); t.setPadding(0,8,0,8); return t;
    }
    private Button button(String s) {
        Button b = new Button(this); b.setText(s); b.setAllCaps(false); return b;
    }
    private void base(String title) {
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(24,28,24,20); root.setBackgroundColor(Color.rgb(248,250,249));
        TextView h = label(title,25); h.setTextColor(green); h.setGravity(Gravity.CENTER_VERTICAL); root.addView(h);
        setContentView(root);
    }
    private EditText pinField(String hint) {
        EditText e = new EditText(this); e.setHint(hint); e.setSingleLine(true); e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD); return e;
    }
    private void showPinSetup() {
        base("Secure your Companion"); root.addView(label("Create a PIN or text password. This lock protects this prototype app only; it does not lock WhatsApp itself.",16));
        EditText p = pinField("Create PIN / password"); root.addView(p);
        EditText c = pinField("Confirm PIN / password"); root.addView(c);
        Button save = button("Save and continue"); root.addView(save);
        save.setOnClickListener(v -> { String a=p.getText().toString(), z=c.getText().toString(); if(a.length()<4){toast("Use at least 4 characters");return;} if(!a.equals(z)){toast("Passwords do not match");return;} prefs.edit().putString("pin",a).apply(); showHome(); });
    }
    private void showUnlock() {
        base("Companion is locked"); root.addView(label("Enter your app password to continue.",16)); EditText p=pinField("PIN / password"); root.addView(p); Button go=button("Unlock"); root.addView(go);
        go.setOnClickListener(v -> { if(p.getText().toString().equals(prefs.getString("pin",""))) showHome(); else toast("Incorrect password"); });
    }
    private void showHome() {
        base("Companion Connect"); root.addView(label("A lightweight Android 5.1+ companion prototype",14));
        TextView status=label("WhatsApp connection: Not connected\nOfficial account linking is not implemented in this prototype.",16); root.addView(status);
        Button link=button("WhatsApp linking information"); root.addView(link);
        link.setOnClickListener(v -> new AlertDialog.Builder(this).setTitle("Official linking limitation").setMessage("An independent APK cannot register itself as a WhatsApp linked device. WhatsApp Web or an official supported client must perform the authorised linking. Android 5.1.1 is below WhatsApp's current Android app minimum, and this prototype cannot bypass that restriction.").setPositiveButton("Understood",null).show());
        Button lock=button("Lock app now"); root.addView(lock); lock.setOnClickListener(v -> showUnlock());
        root.addView(label("Not yet available: WhatsApp chats, group sync, WhatsApp voice/video calls, media transfer and cloud account integration. These require an authorised Meta integration and backend; this APK does not intercept WhatsApp traffic.",14));
        root.addView(label("Prototype only — do not enter WhatsApp credentials or scan QR codes from unofficial services.",13));
    }
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
}
