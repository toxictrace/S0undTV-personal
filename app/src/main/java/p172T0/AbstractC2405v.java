package p172T0;

import android.util.Pair;
import androidx.media3.exoplayer.InterfaceC3854J0;
import java.util.Arrays;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p055G0.AbstractC0619T;
import p055G0.C0620U;
import p145Q0.C2093r0;
import p145Q0.InterfaceC2039G;
import p463y0.AbstractC7856N;
import p463y0.C7857O;

/* JADX INFO: renamed from: T0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2405v extends AbstractC2408y {

    /* JADX INFO: renamed from: c */
    private a f9982c;

    /* JADX INFO: renamed from: T0.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final int f9983a;

        /* JADX INFO: renamed from: b */
        private final String[] f9984b;

        /* JADX INFO: renamed from: c */
        private final int[] f9985c;

        /* JADX INFO: renamed from: d */
        private final C2093r0[] f9986d;

        /* JADX INFO: renamed from: e */
        private final int[] f9987e;

        /* JADX INFO: renamed from: f */
        private final int[][][] f9988f;

        /* JADX INFO: renamed from: g */
        private final C2093r0 f9989g;

        a(String[] strArr, int[] iArr, C2093r0[] c2093r0Arr, int[] iArr2, int[][][] iArr3, C2093r0 c2093r0) {
            this.f9984b = strArr;
            this.f9985c = iArr;
            this.f9986d = c2093r0Arr;
            this.f9988f = iArr3;
            this.f9987e = iArr2;
            this.f9989g = c2093r0;
            this.f9983a = iArr.length;
        }

        /* JADX INFO: renamed from: a */
        public int m11296a(int i8, int i9, boolean z8) {
            int i10 = this.f9986d[i8].m10017b(i9).f34540a;
            int[] iArr = new int[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                int iM11302g = m11302g(i8, i9, i12);
                if (iM11302g == 4 || (z8 && iM11302g == 3)) {
                    iArr[i11] = i12;
                    i11++;
                }
            }
            return m11297b(i8, i9, Arrays.copyOf(iArr, i11));
        }

        /* JADX INFO: renamed from: b */
        public int m11297b(int i8, int i9, int[] iArr) {
            int i10 = 0;
            int iMin = 16;
            String str = null;
            boolean z8 = false;
            int i11 = 0;
            while (i10 < iArr.length) {
                String str2 = this.f9986d[i8].m10017b(i9).m36879a(iArr[i10]).f34893q;
                int i12 = i11 + 1;
                if (i11 == 0) {
                    str = str2;
                } else {
                    z8 |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, AbstractC0619T.m2826e(this.f9988f[i8][i9][i10]));
                i10++;
                i11 = i12;
            }
            return z8 ? Math.min(iMin, this.f9987e[i8]) : iMin;
        }

        /* JADX INFO: renamed from: c */
        public int m11298c(int i8, int i9, int i10) {
            return this.f9988f[i8][i9][i10];
        }

        /* JADX INFO: renamed from: d */
        public int m11299d() {
            return this.f9983a;
        }

        /* JADX INFO: renamed from: e */
        public int m11300e(int i8) {
            return this.f9985c[i8];
        }

        /* JADX INFO: renamed from: f */
        public C2093r0 m11301f(int i8) {
            return this.f9986d[i8];
        }

        /* JADX INFO: renamed from: g */
        public int m11302g(int i8, int i9, int i10) {
            return AbstractC0619T.m2829h(m11298c(i8, i9, i10));
        }

        /* JADX INFO: renamed from: h */
        public C2093r0 m11303h() {
            return this.f9989g;
        }
    }

    /* JADX INFO: renamed from: o */
    private static int m11291o(InterfaceC3854J0[] interfaceC3854J0Arr, C7857O c7857o, int[] iArr, boolean z8) {
        int length = interfaceC3854J0Arr.length;
        int i8 = 0;
        boolean z9 = true;
        for (int i9 = 0; i9 < interfaceC3854J0Arr.length; i9++) {
            InterfaceC3854J0 interfaceC3854J0 = interfaceC3854J0Arr[i9];
            int iMax = 0;
            for (int i10 = 0; i10 < c7857o.f34540a; i10++) {
                iMax = Math.max(iMax, AbstractC0619T.m2829h(interfaceC3854J0.mo7491a(c7857o.m36879a(i10))));
            }
            boolean z10 = iArr[i9] == 0;
            if (iMax > i8 || (iMax == i8 && z8 && !z9 && z10)) {
                length = i9;
                z9 = z10;
                i8 = iMax;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: p */
    private static int[] m11292p(InterfaceC3854J0 interfaceC3854J0, C7857O c7857o) {
        int[] iArr = new int[c7857o.f34540a];
        for (int i8 = 0; i8 < c7857o.f34540a; i8++) {
            iArr[i8] = interfaceC3854J0.mo7491a(c7857o.m36879a(i8));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: q */
    private static int[] m11293q(InterfaceC3854J0[] interfaceC3854J0Arr) {
        int length = interfaceC3854J0Arr.length;
        int[] iArr = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr[i8] = interfaceC3854J0Arr[i8].mo8084A();
        }
        return iArr;
    }

    @Override // p172T0.AbstractC2408y
    /* JADX INFO: renamed from: j */
    public final void mo11294j(Object obj) {
        this.f9982c = (a) obj;
    }

    @Override // p172T0.AbstractC2408y
    /* JADX INFO: renamed from: l */
    public final C2409z mo11295l(InterfaceC3854J0[] interfaceC3854J0Arr, C2093r0 c2093r0, InterfaceC2039G.b bVar, AbstractC7856N abstractC7856N) {
        int[] iArr = new int[interfaceC3854J0Arr.length + 1];
        int length = interfaceC3854J0Arr.length + 1;
        C7857O[][] c7857oArr = new C7857O[length][];
        int[][][] iArr2 = new int[interfaceC3854J0Arr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = c2093r0.f9000a;
            c7857oArr[i8] = new C7857O[i9];
            iArr2[i8] = new int[i9][];
        }
        int[] iArrM11293q = m11293q(interfaceC3854J0Arr);
        for (int i10 = 0; i10 < c2093r0.f9000a; i10++) {
            C7857O c7857oM10017b = c2093r0.m10017b(i10);
            int iM11291o = m11291o(interfaceC3854J0Arr, c7857oM10017b, iArr, c7857oM10017b.f34542c == 5);
            int[] iArrM11292p = iM11291o == interfaceC3854J0Arr.length ? new int[c7857oM10017b.f34540a] : m11292p(interfaceC3854J0Arr[iM11291o], c7857oM10017b);
            int i11 = iArr[iM11291o];
            c7857oArr[iM11291o][i11] = c7857oM10017b;
            iArr2[iM11291o][i11] = iArrM11292p;
            iArr[iM11291o] = i11 + 1;
        }
        C2093r0[] c2093r0Arr = new C2093r0[interfaceC3854J0Arr.length];
        String[] strArr = new String[interfaceC3854J0Arr.length];
        int[] iArr3 = new int[interfaceC3854J0Arr.length];
        for (int i12 = 0; i12 < interfaceC3854J0Arr.length; i12++) {
            int i13 = iArr[i12];
            c2093r0Arr[i12] = new C2093r0((C7857O[]) AbstractC0144e0.m383d1(c7857oArr[i12], i13));
            iArr2[i12] = (int[][]) AbstractC0144e0.m383d1(iArr2[i12], i13);
            strArr[i12] = interfaceC3854J0Arr[i12].getName();
            iArr3[i12] = interfaceC3854J0Arr[i12].mo19182k();
        }
        a aVar = new a(strArr, iArr3, c2093r0Arr, iArrM11293q, iArr2, new C2093r0((C7857O[]) AbstractC0144e0.m383d1(c7857oArr[interfaceC3854J0Arr.length], iArr[interfaceC3854J0Arr.length])));
        Pair pairMo11212r = mo11212r(aVar, iArr2, iArrM11293q, bVar, abstractC7856N);
        return new C2409z((C0620U[]) pairMo11212r.first, (InterfaceC2402s[]) pairMo11212r.second, AbstractC2407x.m11304a(aVar, (InterfaceC2406w[]) pairMo11212r.second), aVar);
    }

    /* JADX INFO: renamed from: r */
    protected abstract Pair mo11212r(a aVar, int[][][] iArr, int[] iArr2, InterfaceC2039G.b bVar, AbstractC7856N abstractC7856N);
}
