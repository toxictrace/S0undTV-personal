package p388p6;

/* JADX INFO: renamed from: p6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6913b {

    /* JADX INFO: renamed from: a */
    private final int f29904a;

    /* JADX INFO: renamed from: b */
    private final byte[] f29905b;

    private C6913b(int i8, byte[] bArr) {
        this.f29904a = i8;
        this.f29905b = bArr;
    }

    /* JADX INFO: renamed from: b */
    static C6913b[] m32815b(byte[] bArr, C6921j c6921j, EnumC6917f enumC6917f) {
        if (bArr.length != c6921j.m32853h()) {
            throw new IllegalArgumentException();
        }
        C6921j.b bVarM32852f = c6921j.m32852f(enumC6917f);
        C6921j.a[] aVarArrM32857a = bVarM32852f.m32857a();
        int iM32855a = 0;
        for (C6921j.a aVar : aVarArrM32857a) {
            iM32855a += aVar.m32855a();
        }
        C6913b[] c6913bArr = new C6913b[iM32855a];
        int i8 = 0;
        for (C6921j.a aVar2 : aVarArrM32857a) {
            int i9 = 0;
            while (i9 < aVar2.m32855a()) {
                int iM32856b = aVar2.m32856b();
                c6913bArr[i8] = new C6913b(iM32856b, new byte[bVarM32852f.m32858b() + iM32856b]);
                i9++;
                i8++;
            }
        }
        int length = c6913bArr[0].f29905b.length;
        int i10 = iM32855a - 1;
        while (i10 >= 0 && c6913bArr[i10].f29905b.length != length) {
            i10--;
        }
        int i11 = i10 + 1;
        int iM32858b = length - bVarM32852f.m32858b();
        int i12 = 0;
        for (int i13 = 0; i13 < iM32858b; i13++) {
            int i14 = 0;
            while (i14 < i8) {
                c6913bArr[i14].f29905b[i13] = bArr[i12];
                i14++;
                i12++;
            }
        }
        int i15 = i11;
        while (i15 < i8) {
            c6913bArr[i15].f29905b[iM32858b] = bArr[i12];
            i15++;
            i12++;
        }
        int length2 = c6913bArr[0].f29905b.length;
        while (iM32858b < length2) {
            int i16 = 0;
            while (i16 < i8) {
                c6913bArr[i16].f29905b[i16 < i11 ? iM32858b : iM32858b + 1] = bArr[i12];
                i16++;
                i12++;
            }
            iM32858b++;
        }
        return c6913bArr;
    }

    /* JADX INFO: renamed from: a */
    byte[] m32816a() {
        return this.f29905b;
    }

    /* JADX INFO: renamed from: c */
    int m32817c() {
        return this.f29904a;
    }
}
