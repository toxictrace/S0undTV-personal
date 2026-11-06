package p241a6;

/* JADX INFO: renamed from: a6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3282b {

    /* JADX INFO: renamed from: a */
    private final int f13251a;

    /* JADX INFO: renamed from: b */
    private final byte[] f13252b;

    private C3282b(int i8, byte[] bArr) {
        this.f13251a = i8;
        this.f13252b = bArr;
    }

    /* JADX INFO: renamed from: b */
    static C3282b[] m14690b(byte[] bArr, C3285e c3285e) {
        C3285e.c cVarM14710d = c3285e.m14710d();
        C3285e.b[] bVarArrM14717a = cVarM14710d.m14717a();
        int iM14715a = 0;
        for (C3285e.b bVar : bVarArrM14717a) {
            iM14715a += bVar.m14715a();
        }
        C3282b[] c3282bArr = new C3282b[iM14715a];
        int i8 = 0;
        for (C3285e.b bVar2 : bVarArrM14717a) {
            int i9 = 0;
            while (i9 < bVar2.m14715a()) {
                int iM14716b = bVar2.m14716b();
                c3282bArr[i8] = new C3282b(iM14716b, new byte[cVarM14710d.m14718b() + iM14716b]);
                i9++;
                i8++;
            }
        }
        int length = c3282bArr[0].f13252b.length - cVarM14710d.m14718b();
        int i10 = length - 1;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (i13 < i8) {
                c3282bArr[i13].f13252b[i12] = bArr[i11];
                i13++;
                i11++;
            }
        }
        boolean z8 = c3285e.m14714i() == 24;
        int i14 = z8 ? 8 : i8;
        int i15 = 0;
        while (i15 < i14) {
            c3282bArr[i15].f13252b[i10] = bArr[i11];
            i15++;
            i11++;
        }
        int length2 = c3282bArr[0].f13252b.length;
        while (length < length2) {
            int i16 = 0;
            while (i16 < i8) {
                int i17 = z8 ? (i16 + 8) % i8 : i16;
                c3282bArr[i17].f13252b[(!z8 || i17 <= 7) ? length : length - 1] = bArr[i11];
                i16++;
                i11++;
            }
            length++;
        }
        if (i11 == bArr.length) {
            return c3282bArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: a */
    byte[] m14691a() {
        return this.f13252b;
    }

    /* JADX INFO: renamed from: c */
    int m14692c() {
        return this.f13251a;
    }
}
