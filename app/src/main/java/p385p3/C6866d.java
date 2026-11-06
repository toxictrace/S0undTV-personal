package p385p3;

import android.content.Context;
import android.util.Base64;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.io.UnsupportedEncodingException;
import p394q3.InterfaceC6947a;
import p394q3.InterfaceC6950d;

/* JADX INFO: renamed from: p3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6866d implements InterfaceC6950d {

    /* JADX INFO: renamed from: a */
    protected WebView f29836a;

    public C6866d(Context context, InterfaceC6947a interfaceC6947a) {
        WebView webView = new WebView(context);
        this.f29836a = webView;
        webView.setWillNotDraw(true);
        WebSettings settings = this.f29836a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("utf-8");
        this.f29836a.addJavascriptInterface(new C6864b(interfaceC6947a), "evgeniiJsEvaluator");
    }

    @Override // p394q3.InterfaceC6950d
    /* JADX INFO: renamed from: a */
    public void mo32740a(String str) {
        try {
            String strEncodeToString = Base64.encodeToString(("<script>" + str + "</script>").getBytes("UTF-8"), 0);
            this.f29836a.loadUrl("data:text/html;charset=utf-8;base64," + strEncodeToString);
        } catch (UnsupportedEncodingException e9) {
            e9.printStackTrace();
        }
    }
}
