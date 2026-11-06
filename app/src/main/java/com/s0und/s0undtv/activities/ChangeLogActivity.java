package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.TransitionInflater;
import android.webkit.WebView;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5846r;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1612B;
import p115M6.C1635Z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ChangeLogActivity extends Activity {

    /* JADX INFO: renamed from: n */
    WebView f24917n;

    /* JADX INFO: renamed from: a */
    private void m28472a(String str) {
        try {
            String strM7599t = C1612B.m7560h(this, str).m7599t();
            if (strM7599t == null) {
                finish();
            }
            this.f24917n.loadDataWithBaseURL("", strM7599t, "text/html", "UTF-8", "");
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m28473b() {
        Fade fade = (Fade) TransitionInflater.from(this).inflateTransition(AbstractC5846r.f26250a);
        getWindow().setEnterTransition(fade);
        getWindow().setReenterTransition(fade);
        getWindow().setExitTransition(fade);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        try {
            getWindow().requestFeature(12);
            super.onCreate(bundle);
            m28473b();
            setTheme(C1635Z.m7695i());
            setContentView(AbstractC5843o.f26005z);
            findViewById(AbstractC5842n.f25866d1).setBackgroundColor(new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.NORMAL));
            WebView webView = (WebView) findViewById(AbstractC5842n.f25862c1);
            this.f24917n = webView;
            webView.setBackgroundColor(0);
            String stringExtra = getIntent().getStringExtra("html");
            if (stringExtra == null) {
                this.f24917n.loadUrl("file:///android_asset/S0undTV_changelog.html");
            } else {
                m28472a(stringExtra);
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
