package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.TransitionInflater;
import android.webkit.CookieManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewDatabase;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.AbstractC5846r;
import p043E6.C0416b;
import p043E6.C0429o;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;
import p115M6.EnumC1619I;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class LoginActivity extends Activity {

    /* JADX INFO: renamed from: n */
    private WebView f24953n;

    /* JADX INFO: renamed from: o */
    private Context f24954o;

    /* JADX INFO: renamed from: com.s0und.s0undtv.activities.LoginActivity$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5705a extends WebViewClient {
        C5705a() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str.contains("access_token")) {
                LoginActivity.this.f24953n.setVisibility(8);
                String strM28466l = AltLoginV2Activity.m28466l(str);
                try {
                    if (strM28466l.isEmpty()) {
                        new C0416b(LoginActivity.this.f24954o, LoginActivity.this.getString(AbstractC5844p.f26044M1), new C0429o(20.0f, 5, 4000L), 1);
                    } else {
                        SharedPreferences.Editor editorEdit = LoginActivity.this.getApplication().getSharedPreferences("User", 0).edit();
                        editorEdit.putString("TOKEN", strM28466l);
                        editorEdit.putBoolean("USER_LOGGED_OUT", false);
                        EnumC1619I.m7616o(editorEdit, EnumC1619I.WEBVIEW);
                        editorEdit.apply();
                        AbstractC1640c.f7079b = strM28466l;
                    }
                    CookieManager.getInstance().removeAllCookie();
                    webView.clearCache(true);
                    webView.clearHistory();
                    webView.clearFormData();
                    LoginActivity.this.finish();
                } catch (Exception e9) {
                    e9.printStackTrace();
                }
            } else if (str.contains("The+user+denied+you+access")) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m28502c() {
        CookieManager.getInstance().removeAllCookie();
        WebViewDatabase.getInstance(this).clearFormData();
        WebSettings settings = this.f24953n.getSettings();
        settings.setSaveFormData(false);
        settings.setSavePassword(false);
        this.f24953n.clearCache(true);
        settings.setSaveFormData(false);
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportZoom(true);
        settings.setUserAgentString(settings.getUserAgentString().replaceFirst("Mobile Safari", "Safari").replaceFirst("\\(.+?\\)", "(X11; Linux x86_64)"));
        this.f24953n.setWebViewClient(new C5705a());
        this.f24953n.loadUrl("https://id.twitch.tv/oauth2/authorize?client_id=l2wx7tow5m77hvmg883p3a985618os&redirect_uri=http://localhost&response_type=token&scope=chat:read+chat:edit+user:read:follows");
    }

    /* JADX INFO: renamed from: d */
    private void m28503d() {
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
            m28503d();
            setContentView(AbstractC5843o.f26005z);
            this.f24954o = this;
            findViewById(AbstractC5842n.f25866d1).setBackgroundColor(new C1635Z(getApplicationContext()).m7697j(AbstractC1641d.p.NORMAL));
            this.f24953n = (WebView) findViewById(AbstractC5842n.f25862c1);
            m28502c();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
