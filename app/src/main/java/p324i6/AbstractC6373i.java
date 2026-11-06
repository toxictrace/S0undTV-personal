package p324i6;

import p204W5.C2697a;

/* JADX INFO: renamed from: i6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6373i extends AbstractC6372h {
    AbstractC6373i(C2697a c2697a) {
        super(c2697a);
    }

    /* JADX INFO: renamed from: h */
    protected abstract void mo31399h(StringBuilder sb, int i8);

    /* JADX INFO: renamed from: i */
    protected abstract int mo31400i(int i8);

    /* JADX INFO: renamed from: j */
    final void m31406j(StringBuilder sb, int i8, int i9) {
        int iM31452f = m31408b().m31452f(i8, i9);
        mo31399h(sb, iM31452f);
        int iMo31400i = mo31400i(iM31452f);
        int i10 = 100000;
        for (int i11 = 0; i11 < 5; i11++) {
            if (iMo31400i / i10 == 0) {
                sb.append('0');
            }
            i10 /= 10;
        }
        sb.append(iMo31400i);
    }
}
