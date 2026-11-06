package p419t1;

import p010B0.AbstractC0144e0;
import p226Z0.InterfaceC3006V;

/* JADX INFO: renamed from: t1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7302a implements InterfaceC3006V {

    /* JADX INFO: renamed from: a */
    public final int f31543a;

    /* JADX INFO: renamed from: b */
    public final long f31544b;

    /* JADX INFO: renamed from: c */
    public final int f31545c;

    public C7302a(int i8, long j8, int i9) {
        this.f31543a = i8;
        this.f31544b = j8;
        this.f31545c = i9;
    }

    public String toString() {
        return "AtomSizeTooSmall{type=" + AbstractC0144e0.m440w1(this.f31543a) + ", size=" + this.f31544b + ", minHeaderSize=" + this.f31545c + "}";
    }
}
