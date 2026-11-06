package p174T2;

import java.io.File;
import p156R2.C2256i;
import p156R2.InterfaceC2251d;
import p192V2.InterfaceC2594a;

/* JADX INFO: renamed from: T2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2434e implements InterfaceC2594a.b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2251d f10182a;

    /* JADX INFO: renamed from: b */
    private final Object f10183b;

    /* JADX INFO: renamed from: c */
    private final C2256i f10184c;

    C2434e(InterfaceC2251d interfaceC2251d, Object obj, C2256i c2256i) {
        this.f10182a = interfaceC2251d;
        this.f10183b = obj;
        this.f10184c = c2256i;
    }

    @Override // p192V2.InterfaceC2594a.b
    /* JADX INFO: renamed from: a */
    public boolean mo11402a(File file) {
        return this.f10182a.mo10135a(this.f10183b, file, this.f10184c);
    }
}
