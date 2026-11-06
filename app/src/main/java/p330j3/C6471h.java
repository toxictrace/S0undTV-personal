package p330j3;

import android.graphics.drawable.Drawable;
import p156R2.InterfaceC2253f;
import p174T2.AbstractC2441l;

/* JADX INFO: renamed from: j3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6471h extends AbstractC6464a {

    /* JADX INFO: renamed from: N */
    private static C6471h f28571N;

    /* JADX INFO: renamed from: O */
    private static C6471h f28572O;

    /* JADX INFO: renamed from: q0 */
    public static C6471h m31731q0() {
        if (f28572O == null) {
            f28572O = (C6471h) ((C6471h) new C6471h().mo7791d()).mo7787b();
        }
        return f28572O;
    }

    /* JADX INFO: renamed from: r0 */
    public static C6471h m31732r0(Class cls) {
        return (C6471h) new C6471h().mo7793g(cls);
    }

    /* JADX INFO: renamed from: s0 */
    public static C6471h m31733s0(AbstractC2441l abstractC2441l) {
        return (C6471h) new C6471h().mo7794h(abstractC2441l);
    }

    /* JADX INFO: renamed from: t0 */
    public static C6471h m31734t0() {
        if (f28571N == null) {
            f28571N = (C6471h) ((C6471h) new C6471h().mo7798j()).mo7787b();
        }
        return f28571N;
    }

    /* JADX INFO: renamed from: u0 */
    public static C6471h m31735u0(int i8, int i9) {
        return (C6471h) new C6471h().mo7784Z(i8, i9);
    }

    /* JADX INFO: renamed from: v0 */
    public static C6471h m31736v0(Drawable drawable) {
        return (C6471h) new C6471h().mo7788b0(drawable);
    }

    /* JADX INFO: renamed from: w0 */
    public static C6471h m31737w0(InterfaceC2253f interfaceC2253f) {
        return (C6471h) new C6471h().mo7797i0(interfaceC2253f);
    }

    @Override // p330j3.AbstractC6464a
    public boolean equals(Object obj) {
        return (obj instanceof C6471h) && super.equals(obj);
    }

    @Override // p330j3.AbstractC6464a
    public int hashCode() {
        return super.hashCode();
    }
}
