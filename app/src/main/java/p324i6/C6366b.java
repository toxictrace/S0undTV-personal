package p324i6;

import p204W5.C2697a;

/* JADX INFO: renamed from: i6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6366b extends AbstractC6370f {
    C6366b(C2697a c2697a) {
        super(c2697a);
    }

    @Override // p324i6.AbstractC6373i
    /* JADX INFO: renamed from: h */
    protected void mo31399h(StringBuilder sb, int i8) {
        if (i8 < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    @Override // p324i6.AbstractC6373i
    /* JADX INFO: renamed from: i */
    protected int mo31400i(int i8) {
        return i8 < 10000 ? i8 : i8 - 10000;
    }
}
