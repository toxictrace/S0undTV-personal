package p172T0;

import java.util.Objects;
import p055G0.C0620U;
import p086J4.AbstractC1315o;
import p463y0.C7860S;

/* JADX INFO: renamed from: T0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2409z {

    /* JADX INFO: renamed from: a */
    public final int f9992a;

    /* JADX INFO: renamed from: b */
    public final C0620U[] f9993b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2402s[] f9994c;

    /* JADX INFO: renamed from: d */
    public final C7860S f9995d;

    /* JADX INFO: renamed from: e */
    public final Object f9996e;

    public C2409z(C0620U[] c0620uArr, InterfaceC2402s[] interfaceC2402sArr, C7860S c7860s, Object obj) {
        AbstractC1315o.m5650d(c0620uArr.length == interfaceC2402sArr.length);
        this.f9993b = c0620uArr;
        this.f9994c = (InterfaceC2402s[]) interfaceC2402sArr.clone();
        this.f9995d = c7860s;
        this.f9996e = obj;
        this.f9992a = c0620uArr.length;
    }

    /* JADX INFO: renamed from: a */
    public boolean m11312a(C2409z c2409z) {
        if (c2409z == null || c2409z.f9994c.length != this.f9994c.length) {
            return false;
        }
        for (int i8 = 0; i8 < this.f9994c.length; i8++) {
            if (!m11313b(c2409z, i8)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m11313b(C2409z c2409z, int i8) {
        return c2409z != null && Objects.equals(this.f9993b[i8], c2409z.f9993b[i8]) && Objects.equals(this.f9994c[i8], c2409z.f9994c[i8]);
    }

    /* JADX INFO: renamed from: c */
    public boolean m11314c(int i8) {
        return this.f9993b[i8] != null;
    }
}
