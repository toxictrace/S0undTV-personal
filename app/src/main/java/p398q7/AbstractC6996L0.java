package p398q7;

import p443v7.AbstractC7642m;

/* JADX INFO: renamed from: q7.L0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6996L0 extends AbstractC6993K {
    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        AbstractC7642m.m35271a(i8);
        return AbstractC7642m.m35272b(this, str);
    }

    /* JADX INFO: renamed from: j1 */
    public abstract AbstractC6996L0 mo33189j1();

    /* JADX INFO: renamed from: k1 */
    protected final String m33190k1() {
        AbstractC6996L0 abstractC6996L0Mo33189j1;
        AbstractC6996L0 abstractC6996L0M33279c = C7040f0.m33279c();
        if (this == abstractC6996L0M33279c) {
            return "Dispatchers.Main";
        }
        try {
            abstractC6996L0Mo33189j1 = abstractC6996L0M33279c.mo33189j1();
        } catch (UnsupportedOperationException unused) {
            abstractC6996L0Mo33189j1 = null;
        }
        if (this == abstractC6996L0Mo33189j1) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
