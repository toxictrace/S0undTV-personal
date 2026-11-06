package p070H6;

import p115M6.AbstractC1642e;

/* JADX INFO: renamed from: H6.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0970l {

    /* JADX INFO: renamed from: a */
    private int f3857a;

    /* JADX INFO: renamed from: b */
    private int f3858b;

    /* JADX INFO: renamed from: c */
    private int f3859c;

    public C0970l(int i8, int i9) {
        try {
            int i10 = i8 / 2;
            this.f3857a = i10;
            int iRound = (int) Math.round(((double) i10) * 1.777777d);
            this.f3858b = iRound;
            this.f3859c = (i9 - iRound) / 2;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m4210a() {
        return this.f3859c;
    }

    /* JADX INFO: renamed from: b */
    public int m4211b() {
        return this.f3857a;
    }

    /* JADX INFO: renamed from: c */
    public int m4212c() {
        return this.f3858b;
    }
}
