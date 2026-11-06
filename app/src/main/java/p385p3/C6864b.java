package p385p3;

import android.webkit.JavascriptInterface;
import p394q3.InterfaceC6947a;

/* JADX INFO: renamed from: p3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6864b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6947a f29828a;

    public C6864b(InterfaceC6947a interfaceC6947a) {
        this.f29828a = interfaceC6947a;
    }

    @JavascriptInterface
    public void returnResultToJava(String str) {
        this.f29828a.mo32737a(str);
    }
}
