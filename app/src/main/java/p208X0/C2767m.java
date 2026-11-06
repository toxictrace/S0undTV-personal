package p208X0;

import android.view.Surface;
import p118N0.C1688A;
import p118N0.C1690C;

/* JADX INFO: renamed from: X0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2767m extends C1688A {

    /* JADX INFO: renamed from: q */
    public final int f11551q;

    /* JADX INFO: renamed from: r */
    public final boolean f11552r;

    public C2767m(Throwable th, C1690C c1690c, Surface surface) {
        super(th, c1690c);
        this.f11551q = System.identityHashCode(surface);
        this.f11552r = surface == null || surface.isValid();
    }
}
