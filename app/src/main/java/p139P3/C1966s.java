package p139P3;

import android.content.Context;
import java.util.concurrent.Executor;
import p085J3.InterfaceC1292e;
import p094K3.InterfaceC1392b;
import p133O6.InterfaceC1807a;
import p148Q3.InterfaceC2149c;
import p148Q3.InterfaceC2150d;
import p157R3.InterfaceC2262b;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: P3.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1966s implements InterfaceC1392b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1807a f8390a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1807a f8391b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1807a f8392c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1807a f8393d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1807a f8394e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1807a f8395f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1807a f8396g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC1807a f8397h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1807a f8398i;

    public C1966s(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5, InterfaceC1807a interfaceC1807a6, InterfaceC1807a interfaceC1807a7, InterfaceC1807a interfaceC1807a8, InterfaceC1807a interfaceC1807a9) {
        this.f8390a = interfaceC1807a;
        this.f8391b = interfaceC1807a2;
        this.f8392c = interfaceC1807a3;
        this.f8393d = interfaceC1807a4;
        this.f8394e = interfaceC1807a5;
        this.f8395f = interfaceC1807a6;
        this.f8396g = interfaceC1807a7;
        this.f8397h = interfaceC1807a8;
        this.f8398i = interfaceC1807a9;
    }

    /* JADX INFO: renamed from: a */
    public static C1966s m9393a(InterfaceC1807a interfaceC1807a, InterfaceC1807a interfaceC1807a2, InterfaceC1807a interfaceC1807a3, InterfaceC1807a interfaceC1807a4, InterfaceC1807a interfaceC1807a5, InterfaceC1807a interfaceC1807a6, InterfaceC1807a interfaceC1807a7, InterfaceC1807a interfaceC1807a8, InterfaceC1807a interfaceC1807a9) {
        return new C1966s(interfaceC1807a, interfaceC1807a2, interfaceC1807a3, interfaceC1807a4, interfaceC1807a5, interfaceC1807a6, interfaceC1807a7, interfaceC1807a8, interfaceC1807a9);
    }

    /* JADX INFO: renamed from: c */
    public static C1965r m9394c(Context context, InterfaceC1292e interfaceC1292e, InterfaceC2150d interfaceC2150d, InterfaceC1971x interfaceC1971x, Executor executor, InterfaceC2262b interfaceC2262b, InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, InterfaceC2149c interfaceC2149c) {
        return new C1965r(context, interfaceC1292e, interfaceC2150d, interfaceC1971x, executor, interfaceC2262b, interfaceC2331a, interfaceC2331a2, interfaceC2149c);
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1965r get() {
        return m9394c((Context) this.f8390a.get(), (InterfaceC1292e) this.f8391b.get(), (InterfaceC2150d) this.f8392c.get(), (InterfaceC1971x) this.f8393d.get(), (Executor) this.f8394e.get(), (InterfaceC2262b) this.f8395f.get(), (InterfaceC2331a) this.f8396g.get(), (InterfaceC2331a) this.f8397h.get(), (InterfaceC2149c) this.f8398i.get());
    }
}
