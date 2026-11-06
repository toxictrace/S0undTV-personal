package p294f6;

import p141P5.AbstractC1989p;
import p141P5.C1990q;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6109x {

    /* JADX INFO: renamed from: c */
    private static final int[] f27279c = {1, 1, 2};

    /* JADX INFO: renamed from: a */
    private final C6107v f27280a = new C6107v();

    /* JADX INFO: renamed from: b */
    private final C6108w f27281b = new C6108w();

    C6109x() {
    }

    /* JADX INFO: renamed from: a */
    C1990q m30707a(int i8, C2697a c2697a, int i9) {
        int[] iArrM30710n = AbstractC6110y.m30710n(c2697a, i9, false, f27279c);
        try {
            return this.f27281b.m30706b(i8, c2697a, iArrM30710n);
        } catch (AbstractC1989p unused) {
            return this.f27280a.m30700b(i8, c2697a, iArrM30710n);
        }
    }
}
