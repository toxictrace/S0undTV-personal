package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.TransitionInflater;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5846r;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class LoginTurboActivity extends Activity {

    /* JADX INFO: renamed from: n */
    private WebView f24956n;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.LoginTurboActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5706a implements ValueCallback {
        C5706a() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(Boolean bool) {
            LoginTurboActivity.this.m28506c();
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.LoginTurboActivity$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5707b extends WebViewClient {
        C5707b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            String cookie = CookieManager.getInstance().getCookie(str);
            Log.d("LoginActivity", "myCookie: " + cookie);
            if (cookie.contains("login=") || cookie.contains("twilight-user=")) {
                LoginTurboActivity.this.m28507d(cookie);
                LoginTurboActivity.this.finish();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m28506c() {
        this.f24956n.clearCache(true);
        this.f24956n.getSettings().setJavaScriptEnabled(true);
        this.f24956n.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f24956n.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:73.0) Gecko/20100101 Firefox/73.0");
        this.f24956n.setWebViewClient(new C5707b());
        this.f24956n.loadUrl("https://www.twitch.tv");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public String m28507d(String str) {
        Matcher matcher = Pattern.compile("(?<=auth-token=)\\w+(?=;)").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* JADX INFO: renamed from: e */
    private void m28508e() {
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
        try {
            super.onCreate(bundle);
            getWindow().requestFeature(13);
            getWindow().requestFeature(12);
            m28508e();
            setContentView(AbstractC5843o.f26005z);
            findViewById(AbstractC5842n.f25866d1).setBackgroundColor(new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.NORMAL));
            this.f24956n = (WebView) findViewById(AbstractC5842n.f25862c1);
            CookieManager.getInstance().removeAllCookies(new C5706a());
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
