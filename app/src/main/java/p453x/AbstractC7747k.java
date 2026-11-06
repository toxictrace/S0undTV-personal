package p453x;

import p426u.C7409d;

/* JADX INFO: renamed from: x.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7747k {

    /* JADX INFO: renamed from: a */
    static boolean[] f33534a = new boolean[3];

    /* JADX INFO: renamed from: a */
    static void m35892a(C7742f c7742f, C7409d c7409d, C7741e c7741e) {
        c7741e.f33430t = -1;
        c7741e.f33432u = -1;
        C7741e.b bVar = c7742f.f33391Z[0];
        C7741e.b bVar2 = C7741e.b.WRAP_CONTENT;
        if (bVar != bVar2 && c7741e.f33391Z[0] == C7741e.b.MATCH_PARENT) {
            int i8 = c7741e.f33380O.f33342g;
            int iM35720W = c7742f.m35720W() - c7741e.f33382Q.f33342g;
            C7740d c7740d = c7741e.f33380O;
            c7740d.f33344i = c7409d.m34900q(c7740d);
            C7740d c7740d2 = c7741e.f33382Q;
            c7740d2.f33344i = c7409d.m34900q(c7740d2);
            c7409d.m34891f(c7741e.f33380O.f33344i, i8);
            c7409d.m34891f(c7741e.f33382Q.f33344i, iM35720W);
            c7741e.f33430t = 2;
            c7741e.m35708P0(i8, iM35720W);
        }
        if (c7742f.f33391Z[1] == bVar2 || c7741e.f33391Z[1] != C7741e.b.MATCH_PARENT) {
            return;
        }
        int i9 = c7741e.f33381P.f33342g;
        int iM35782x = c7742f.m35782x() - c7741e.f33383R.f33342g;
        C7740d c7740d3 = c7741e.f33381P;
        c7740d3.f33344i = c7409d.m34900q(c7740d3);
        C7740d c7740d4 = c7741e.f33383R;
        c7740d4.f33344i = c7409d.m34900q(c7740d4);
        c7409d.m34891f(c7741e.f33381P.f33344i, i9);
        c7409d.m34891f(c7741e.f33383R.f33344i, iM35782x);
        if (c7741e.f33415l0 > 0 || c7741e.m35718V() == 8) {
            C7740d c7740d5 = c7741e.f33384S;
            c7740d5.f33344i = c7409d.m34900q(c7740d5);
            c7409d.m34891f(c7741e.f33384S.f33344i, c7741e.f33415l0 + i9);
        }
        c7741e.f33432u = 2;
        c7741e.m35742g1(i9, iM35782x);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m35893b(int i8, int i9) {
        return (i8 & i9) == i9;
    }
}
