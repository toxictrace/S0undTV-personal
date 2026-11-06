package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.AbstractC5846r;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1641d;
import p115M6.C1635Z;
import p115M6.EnumC1619I;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class AltLoginActivity extends Activity {

    /* JADX INFO: renamed from: n */
    Button f24904n;

    /* JADX INFO: renamed from: o */
    EditText f24905o;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.AltLoginActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnClickListenerC5698a implements View.OnClickListener {
        ViewOnClickListenerC5698a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string = AltLoginActivity.this.f24905o.getText().toString();
            if (string.length() != 30) {
                Toast.makeText(AltLoginActivity.this.getApplicationContext(), AltLoginActivity.this.getString(AbstractC5844p.f26071V1), 1).show();
                return;
            }
            SharedPreferences.Editor editorEdit = AltLoginActivity.this.getApplication().getSharedPreferences("User", 0).edit();
            editorEdit.putString("TOKEN", string);
            EnumC1619I.m7616o(editorEdit, EnumC1619I.MANUAL_TOKEN);
            editorEdit.apply();
            AltLoginActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m28454a() {
        Fade fade = (Fade) TransitionInflater.from(this).inflateTransition(AbstractC5846r.f26250a);
        getWindow().setExitTransition(fade);
        getWindow().setEnterTransition(fade);
        getWindow().setReenterTransition(fade);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().requestFeature(13);
        getWindow().requestFeature(12);
        m28454a();
        setContentView(AbstractC5843o.f25980a);
        findViewById(AbstractC5842n.f25866d1).setBackgroundColor(new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.NORMAL));
        this.f24904n = (Button) findViewById(AbstractC5842n.f25870e1);
        this.f24905o = (EditText) findViewById(AbstractC5842n.f25798I);
        this.f24904n.setOnClickListener(new ViewOnClickListenerC5698a());
    }
}
