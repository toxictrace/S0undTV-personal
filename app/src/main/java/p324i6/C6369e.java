package p324i6;

import p141P5.C1986m;
import p204W5.C2697a;

/* JADX INFO: renamed from: i6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6369e extends AbstractC6373i {

    /* JADX INFO: renamed from: c */
    private final String f28237c;

    /* JADX INFO: renamed from: d */
    private final String f28238d;

    C6369e(C2697a c2697a, String str, String str2) {
        super(c2697a);
        this.f28237c = str2;
        this.f28238d = str;
    }

    /* JADX INFO: renamed from: k */
    private void m31402k(StringBuilder sb, int i8) {
        int iM31452f = m31408b().m31452f(i8, 16);
        if (iM31452f == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.f28237c);
        sb.append(')');
        int i9 = iM31452f % 32;
        int i10 = iM31452f / 32;
        int i11 = (i10 % 12) + 1;
        int i12 = i10 / 12;
        if (i12 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i12);
        if (i11 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i11);
        if (i9 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i9);
    }

    @Override // p324i6.AbstractC6374j
    /* JADX INFO: renamed from: d */
    public String mo31401d() throws C1986m {
        if (m31409c().m12687o() != 84) {
            throw C1986m.m9436a();
        }
        StringBuilder sb = new StringBuilder();
        m31404f(sb, 8);
        m31406j(sb, 48, 20);
        m31402k(sb, 68);
        return sb.toString();
    }

    @Override // p324i6.AbstractC6373i
    /* JADX INFO: renamed from: h */
    protected void mo31399h(StringBuilder sb, int i8) {
        sb.append('(');
        sb.append(this.f28238d);
        sb.append(i8 / 100000);
        sb.append(')');
    }

    @Override // p324i6.AbstractC6373i
    /* JADX INFO: renamed from: i */
    protected int mo31400i(int i8) {
        return i8 % 100000;
    }
}
