package okhttp3.internal.platform;

import android.content.Context;
import android.os.Build;
import p206W7.InterfaceC2728f;
import p215X7.C2880h;

/* JADX INFO: renamed from: okhttp3.internal.platform.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6833d {

    /* JADX INFO: renamed from: a */
    public static final C6833d f29725a = new C6833d();

    private C6833d() {
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6832c m32671a() {
        C2880h.f11940a.m13440b();
        AbstractC6832c abstractC6832cM32650a = C6830a.f29711f.m32650a();
        if (abstractC6832cM32650a == null) {
            abstractC6832cM32650a = C6831b.f29715f.m32655a();
        }
        if (abstractC6832cM32650a != null) {
            return abstractC6832cM32650a;
        }
        throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: b */
    public final Context m32672b() {
        Object objM32669e = AbstractC6832c.f29722a.m32669e();
        InterfaceC2728f interfaceC2728f = objM32669e instanceof InterfaceC2728f ? (InterfaceC2728f) objM32669e : null;
        if (interfaceC2728f != null) {
            return interfaceC2728f.mo12813b();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m32673c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m32674d(Context context) {
        Object objM32669e = AbstractC6832c.f29722a.m32669e();
        InterfaceC2728f interfaceC2728f = objM32669e instanceof InterfaceC2728f ? (InterfaceC2728f) objM32669e : null;
        if (interfaceC2728f != null) {
            interfaceC2728f.mo12812a(context);
        }
    }
}
