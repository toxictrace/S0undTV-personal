package p324i6;

import p141P5.C1986m;
import p204W5.C2697a;

/* JADX INFO: renamed from: i6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6367c extends AbstractC6372h {
    C6367c(C2697a c2697a) {
        super(c2697a);
    }

    @Override // p324i6.AbstractC6374j
    /* JADX INFO: renamed from: d */
    public String mo31401d() throws C1986m {
        if (m31409c().m12687o() < 48) {
            throw C1986m.m9436a();
        }
        StringBuilder sb = new StringBuilder();
        m31404f(sb, 8);
        int iM31452f = m31408b().m31452f(48, 2);
        sb.append("(392");
        sb.append(iM31452f);
        sb.append(')');
        sb.append(m31408b().m31451c(50, null).m31423b());
        return sb.toString();
    }
}
