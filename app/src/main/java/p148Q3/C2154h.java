package p148Q3;

import android.content.Context;
import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: Q3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2154h implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f9215a;

    public C2154h(InterfaceC1807a interfaceC1807a) {
        this.f9215a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static C2154h m10274a(InterfaceC1807a interfaceC1807a) {
        return new C2154h(interfaceC1807a);
    }

    /* JADX INFO: renamed from: c */
    public static String m10275c(Context context) {
        return (String) AbstractC1394d.m6343d(AbstractC2152f.m10267b(context));
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m10275c((Context) this.f9215a.get());
    }
}
