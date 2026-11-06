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
import p115M6.C1635Z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class PrivacyPolicyActivity extends Activity {

    /* JADX INFO: renamed from: n */
    WebView f25309n;

    /* JADX INFO: renamed from: a */
    private void m28829a() {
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
            super.onCreate(bundle);
            getWindow().requestFeature(12);
            m28829a();
            setContentView(AbstractC5843o.f26005z);
            findViewById(AbstractC5842n.f25866d1).setBackgroundColor(new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.NORMAL));
            WebView webView = (WebView) findViewById(AbstractC5842n.f25862c1);
            this.f25309n = webView;
            webView.setBackgroundColor(0);
            this.f25309n.loadUrl("https://sites.google.com/view/privacy-policy-for-s0undtv/home");
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
