package p130O3;

import android.content.Context;
import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p139P3.AbstractC1953f;
import p139P3.InterfaceC1971x;
import p148Q3.InterfaceC2150d;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: O3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1790i implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f7910a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f7911b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f7912c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f7913d;

    public C1790i(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4) {
        this.f7910a = interfaceC1807a;
        this.f7911b = interfaceC1807a2;
        this.f7912c = interfaceC1807a3;
        this.f7913d = interfaceC1807a4;
    }

    /* JADX INFO: renamed from: a */
    public static C1790i m8524a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4) {
        return new C1790i(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC1971x m8525c(Context context, InterfaceC2150d interfaceC2150d, AbstractC1953f abstractC1953f, InterfaceC2331a interfaceC2331a) {
        return (InterfaceC1971x) AbstractC1394d.m6343d(AbstractC1789h.m8523a(context, interfaceC2150d, abstractC1953f, interfaceC2331a));
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1971x get() {
        return m8525c((Context) this.f7910a.get(), (InterfaceC2150d) this.f7911b.get(), (AbstractC1953f) this.f7912c.get(), (InterfaceC2331a) this.f7913d.get());
    }
}
