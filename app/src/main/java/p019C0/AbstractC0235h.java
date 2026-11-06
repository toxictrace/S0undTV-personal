package p019C0;

import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import p010B0.AbstractC0151i;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p113M4.AbstractC1605a;
import p463y0.C7879n;
import p463y0.C7889x;

/* JADX INFO: renamed from: C0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0235h {

    /* JADX INFO: renamed from: a */
    public static final byte[] f760a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f761b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    private static final Object f762c = new Object();

    /* JADX INFO: renamed from: d */
    private static int[] f763d = new int[10];

    /* JADX INFO: renamed from: C0.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f764a;

        /* JADX INFO: renamed from: b */
        public final int f765b;

        public a(int i8, int i9) {
            this.f764a = i8;
            this.f765b = i9;
        }
    }

    /* JADX INFO: renamed from: C0.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f766a;

        /* JADX INFO: renamed from: b */
        public final int f767b;

        /* JADX INFO: renamed from: c */
        public final int f768c;

        public b(int i8, int i9, int i10) {
            this.f766a = i8;
            this.f767b = i9;
            this.f768c = i10;
        }
    }

    /* JADX INFO: renamed from: C0.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f769a;

        /* JADX INFO: renamed from: b */
        public final boolean f770b;

        /* JADX INFO: renamed from: c */
        public final int f771c;

        /* JADX INFO: renamed from: d */
        public final int f772d;

        /* JADX INFO: renamed from: e */
        public final int[] f773e;

        /* JADX INFO: renamed from: f */
        public final int f774f;

        public c(int i8, boolean z8, int i9, int i10, int[] iArr, int i11) {
            this.f769a = i8;
            this.f770b = z8;
            this.f771c = i9;
            this.f772d = i10;
            this.f773e = iArr;
            this.f774f = i11;
        }
    }

    /* JADX INFO: renamed from: C0.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final AbstractC1451w f775a;

        /* JADX INFO: renamed from: b */
        public final int[] f776b;

        public d(List list, int[] iArr) {
            this.f775a = AbstractC1451w.m6729x(list);
            this.f776b = iArr;
        }
    }

    /* JADX INFO: renamed from: C0.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f777a;

        /* JADX INFO: renamed from: b */
        public final int f778b;

        /* JADX INFO: renamed from: c */
        public final int f779c;

        /* JADX INFO: renamed from: d */
        public final int f780d;

        /* JADX INFO: renamed from: e */
        public final int f781e;

        public e(int i8, int i9, int i10, int i11, int i12) {
            this.f777a = i8;
            this.f778b = i9;
            this.f779c = i10;
            this.f780d = i11;
            this.f781e = i12;
        }
    }

    /* JADX INFO: renamed from: C0.h$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final AbstractC1451w f782a;

        /* JADX INFO: renamed from: b */
        public final int[] f783b;

        public f(List list, int[] iArr) {
            this.f782a = AbstractC1451w.m6729x(list);
            this.f783b = iArr;
        }
    }

    /* JADX INFO: renamed from: C0.h$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public final int f784a;

        /* JADX INFO: renamed from: b */
        public final int f785b;

        /* JADX INFO: renamed from: c */
        public final int f786c;

        /* JADX INFO: renamed from: d */
        public final int f787d;

        /* JADX INFO: renamed from: e */
        public final int f788e;

        /* JADX INFO: renamed from: f */
        public final int f789f;

        /* JADX INFO: renamed from: g */
        public final int f790g;

        /* JADX INFO: renamed from: h */
        public final int f791h;

        /* JADX INFO: renamed from: i */
        public final int f792i;

        public g(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.f784a = i8;
            this.f785b = i9;
            this.f786c = i10;
            this.f787d = i11;
            this.f788e = i12;
            this.f789f = i13;
            this.f790g = i14;
            this.f791h = i15;
            this.f792i = i16;
        }
    }

    /* JADX INFO: renamed from: C0.h$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final b f793a;

        /* JADX INFO: renamed from: b */
        public final int f794b;

        /* JADX INFO: renamed from: c */
        public final c f795c;

        /* JADX INFO: renamed from: d */
        public final int f796d;

        /* JADX INFO: renamed from: e */
        public final int f797e;

        /* JADX INFO: renamed from: f */
        public final int f798f;

        /* JADX INFO: renamed from: g */
        public final int f799g;

        /* JADX INFO: renamed from: h */
        public final int f800h;

        /* JADX INFO: renamed from: i */
        public final int f801i;

        /* JADX INFO: renamed from: j */
        public final int f802j;

        /* JADX INFO: renamed from: k */
        public final int f803k;

        /* JADX INFO: renamed from: l */
        public final float f804l;

        /* JADX INFO: renamed from: m */
        public final int f805m;

        /* JADX INFO: renamed from: n */
        public final int f806n;

        /* JADX INFO: renamed from: o */
        public final int f807o;

        /* JADX INFO: renamed from: p */
        public final int f808p;

        public h(b bVar, int i8, c cVar, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f9, int i17, int i18, int i19, int i20) {
            this.f793a = bVar;
            this.f794b = i8;
            this.f795c = cVar;
            this.f796d = i9;
            this.f797e = i10;
            this.f798f = i11;
            this.f799g = i12;
            this.f800h = i13;
            this.f801i = i14;
            this.f804l = f9;
            this.f805m = i17;
            this.f806n = i18;
            this.f807o = i19;
            this.f808p = i20;
            this.f802j = i15;
            this.f803k = i16;
        }
    }

    /* JADX INFO: renamed from: C0.h$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class i {

        /* JADX INFO: renamed from: a */
        public final int f809a;

        /* JADX INFO: renamed from: b */
        public final int f810b;

        /* JADX INFO: renamed from: c */
        public final int f811c;

        public i(int i8, int i9, int i10) {
            this.f809a = i8;
            this.f810b = i9;
            this.f811c = i10;
        }
    }

    /* JADX INFO: renamed from: C0.h$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class j {

        /* JADX INFO: renamed from: a */
        public final AbstractC1451w f812a;

        /* JADX INFO: renamed from: b */
        public final int[] f813b;

        public j(List list, int[] iArr) {
            this.f812a = AbstractC1451w.m6729x(list);
            this.f813b = iArr;
        }
    }

    /* JADX INFO: renamed from: C0.h$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class k {

        /* JADX INFO: renamed from: a */
        public final b f814a;

        /* JADX INFO: renamed from: b */
        public final AbstractC1451w f815b;

        /* JADX INFO: renamed from: c */
        public final d f816c;

        /* JADX INFO: renamed from: d */
        public final f f817d;

        /* JADX INFO: renamed from: e */
        public final j f818e;

        public k(b bVar, List list, d dVar, f fVar, j jVar) {
            this.f814a = bVar;
            this.f815b = list != null ? AbstractC1451w.m6729x(list) : AbstractC1451w.m6715B();
            this.f816c = dVar;
            this.f817d = fVar;
            this.f818e = jVar;
        }
    }

    /* JADX INFO: renamed from: C0.h$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class l {

        /* JADX INFO: renamed from: a */
        public final int f819a;

        /* JADX INFO: renamed from: b */
        public final int f820b;

        /* JADX INFO: renamed from: c */
        public final boolean f821c;

        public l(int i8, int i9, boolean z8) {
            this.f819a = i8;
            this.f820b = i9;
            this.f821c = z8;
        }
    }

    /* JADX INFO: renamed from: C0.h$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class m {

        /* JADX INFO: renamed from: a */
        public final int f822a;

        /* JADX INFO: renamed from: b */
        public final int f823b;

        /* JADX INFO: renamed from: c */
        public final int f824c;

        /* JADX INFO: renamed from: d */
        public final int f825d;

        /* JADX INFO: renamed from: e */
        public final int f826e;

        /* JADX INFO: renamed from: f */
        public final int f827f;

        /* JADX INFO: renamed from: g */
        public final int f828g;

        /* JADX INFO: renamed from: h */
        public final float f829h;

        /* JADX INFO: renamed from: i */
        public final int f830i;

        /* JADX INFO: renamed from: j */
        public final int f831j;

        /* JADX INFO: renamed from: k */
        public final boolean f832k;

        /* JADX INFO: renamed from: l */
        public final boolean f833l;

        /* JADX INFO: renamed from: m */
        public final int f834m;

        /* JADX INFO: renamed from: n */
        public final int f835n;

        /* JADX INFO: renamed from: o */
        public final int f836o;

        /* JADX INFO: renamed from: p */
        public final boolean f837p;

        /* JADX INFO: renamed from: q */
        public final int f838q;

        /* JADX INFO: renamed from: r */
        public final int f839r;

        /* JADX INFO: renamed from: s */
        public final int f840s;

        /* JADX INFO: renamed from: t */
        public final int f841t;

        public m(int i8, int i9, int i10, int i11, int i12, int i13, int i14, float f9, int i15, int i16, boolean z8, boolean z9, int i17, int i18, int i19, boolean z10, int i20, int i21, int i22, int i23) {
            this.f822a = i8;
            this.f823b = i9;
            this.f824c = i10;
            this.f825d = i11;
            this.f826e = i12;
            this.f827f = i13;
            this.f828g = i14;
            this.f829h = f9;
            this.f830i = i15;
            this.f831j = i16;
            this.f832k = z8;
            this.f833l = z9;
            this.f834m = i17;
            this.f835n = i18;
            this.f836o = i19;
            this.f837p = z10;
            this.f838q = i20;
            this.f839r = i21;
            this.f840s = i22;
            this.f841t = i23;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    private static k m872A(C0238k c0238k, b bVar) {
        int[] iArr;
        int i8;
        int i9;
        j jVarM909y;
        int i10;
        int i11;
        int i12;
        int[] iArr2;
        AbstractC1451w abstractC1451w;
        int i13;
        boolean[][] zArr;
        int[] iArr3;
        int i14;
        c0238k.m946m(4);
        boolean zM940e = c0238k.m940e();
        boolean zM940e2 = c0238k.m940e();
        int iM941f = c0238k.m941f(6);
        int i15 = iM941f + 1;
        int iM941f2 = c0238k.m941f(3);
        c0238k.m946m(17);
        c cVarM902r = m902r(c0238k, true, iM941f2, null);
        boolean z8 = false;
        for (int i16 = c0238k.m940e() ? 0 : iM941f2; i16 <= iM941f2; i16++) {
            c0238k.m943i();
            c0238k.m943i();
            c0238k.m943i();
        }
        int iM941f3 = c0238k.m941f(6);
        int iM943i = c0238k.m943i() + 1;
        d dVar = new d(AbstractC1451w.m6716C(cVarM902r), new int[1]);
        Object[] objArr = i15 >= 2 && iM943i >= 2;
        Object[] objArr2 = zM940e && zM940e2;
        int i17 = iM941f3 + 1;
        Object[] objArr3 = i17 >= i15;
        if (objArr != true || objArr2 != true || objArr3 != true) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) cls, iM943i, i17);
        int i18 = 1;
        int[] iArr5 = new int[iM943i];
        int[] iArr6 = new int[iM943i];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        for (int i19 = 1; i19 < iM943i; i19++) {
            int i20 = 0;
            for (int i21 = 0; i21 <= iM941f3; i21++) {
                if (c0238k.m940e()) {
                    iArr4[i19][i20] = i21;
                    iArr6[i19] = i21;
                    i20++;
                }
                iArr5[i19] = i20;
            }
        }
        if (c0238k.m940e()) {
            c0238k.m946m(64);
            if (c0238k.m940e()) {
                c0238k.m943i();
            }
            int iM943i2 = c0238k.m943i();
            int i22 = 0;
            while (i22 < iM943i2) {
                c0238k.m943i();
                if (i22 == 0 || c0238k.m940e()) {
                    z8 = true;
                }
                m878G(c0238k, z8, iM941f2);
                i22++;
                z8 = false;
            }
        }
        if (!c0238k.m940e()) {
            return new k(bVar, null, dVar, null, null);
        }
        c0238k.m937b();
        c cVarM902r2 = m902r(c0238k, false, iM941f2, cVarM902r);
        boolean zM940e3 = c0238k.m940e();
        int i23 = 6;
        boolean[] zArr2 = new boolean[16];
        int i24 = 0;
        for (int i25 = 0; i25 < 16; i25++) {
            boolean zM940e4 = c0238k.m940e();
            zArr2[i25] = zM940e4;
            if (zM940e4) {
                i24++;
            }
        }
        if (i24 == 0 || !zArr2[1]) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr7 = new int[i24];
        for (int i26 = 0; i26 < i24 - (zM940e3 ? 1 : 0); i26++) {
            iArr7[i26] = c0238k.m941f(3);
        }
        int[] iArr8 = new int[i24 + 1];
        if (zM940e3) {
            int i27 = 1;
            while (i27 < i24) {
                int[] iArr9 = iArr8;
                for (int i28 = 0; i28 < i27; i28++) {
                    iArr9[i27] = iArr9[i27] + iArr7[i28] + 1;
                }
                i27++;
                iArr8 = iArr9;
            }
            iArr = iArr8;
            iArr[i24] = 6;
        } else {
            iArr = iArr8;
        }
        int[][] iArr10 = (int[][]) Array.newInstance((Class<?>) cls, i15, i24);
        int[] iArr11 = new int[i15];
        iArr11[0] = 0;
        boolean zM940e5 = c0238k.m940e();
        int i29 = 1;
        while (i29 < i15) {
            if (zM940e5) {
                i14 = i29;
                iArr11[i14] = c0238k.m941f(i23);
            } else {
                i14 = i29;
                iArr11[i14] = i14;
            }
            if (zM940e3) {
                int i30 = 0;
                while (i30 < i24) {
                    int i31 = i30 + 1;
                    iArr10[i14][i30] = (iArr11[i14] & ((1 << iArr[i31]) - 1)) >> iArr[i30];
                    i30 = i31;
                }
            } else {
                int i32 = 0;
                while (i32 < i24) {
                    int i33 = i32;
                    iArr10[i14][i33] = c0238k.m941f(iArr7[i32] + 1);
                    i32 = i33 + 1;
                }
            }
            i29 = i14 + 1;
            i23 = 6;
        }
        int[] iArr12 = new int[i17];
        int i34 = 1;
        int i35 = 0;
        while (i35 < i15) {
            iArr12[iArr11[i35]] = -1;
            int[] iArr13 = iArr12;
            int i36 = 0;
            int i37 = 0;
            while (i36 < 16) {
                if (zArr2[i36]) {
                    if (i36 == i18) {
                        iArr13[iArr11[i35]] = iArr10[i35][i37];
                    }
                    i37++;
                }
                i36++;
                i18 = 1;
            }
            if (i35 > 0) {
                int i38 = 0;
                while (true) {
                    if (i38 >= i35) {
                        i34++;
                        break;
                    }
                    int i39 = i38;
                    if (iArr13[iArr11[i35]] == iArr13[iArr11[i38]]) {
                        break;
                    }
                    i38 = i39 + 1;
                }
            }
            i35++;
            iArr12 = iArr13;
            i18 = 1;
        }
        int[] iArr14 = iArr12;
        int iM941f4 = c0238k.m941f(4);
        if (i34 < 2 || iM941f4 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr15 = new int[i34];
        for (int i40 = 0; i40 < i34; i40++) {
            iArr15[i40] = c0238k.m941f(iM941f4);
        }
        int[] iArr16 = new int[i17];
        int i41 = 0;
        while (i41 < i15) {
            int[] iArr17 = iArr16;
            iArr17[Math.min(iArr11[i41], iM941f3)] = i41;
            i41++;
            iArr16 = iArr17;
        }
        int[] iArr18 = iArr16;
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        int i42 = 0;
        while (i42 <= iM941f3) {
            int i43 = i34;
            int[] iArr19 = iArr6;
            int iMin = Math.min(iArr14[i42], i43 - 1);
            aVarM6726u.mo6354a(new a(iArr18[i42], iMin >= 0 ? iArr15[iMin] : -1));
            i42++;
            i34 = i43;
            iArr6 = iArr19;
            iArr15 = iArr15;
        }
        int[] iArr20 = iArr6;
        AbstractC1451w abstractC1451wM6738k = aVarM6726u.m6738k();
        if (((a) abstractC1451wM6738k.get(0)).f765b == -1) {
            return new k(bVar, null, dVar, null, null);
        }
        int i44 = 1;
        while (true) {
            if (i44 > iM941f3) {
                i8 = -1;
                i9 = -1;
                break;
            }
            i8 = -1;
            if (((a) abstractC1451wM6738k.get(i44)).f765b != -1) {
                i9 = i44;
                break;
            }
            i44++;
        }
        if (i9 == i8) {
            return new k(bVar, null, dVar, null, null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls2, i15, i15);
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i15, i15);
        int i45 = 1;
        while (i45 < i15) {
            boolean[][] zArr5 = zArr4;
            for (int i46 = 0; i46 < i45; i46++) {
                boolean[] zArr6 = zArr3[i45];
                boolean[] zArr7 = zArr5[i45];
                boolean zM940e6 = c0238k.m940e();
                zArr7[i46] = zM940e6;
                zArr6[i46] = zM940e6;
            }
            i45++;
            zArr4 = zArr5;
        }
        boolean[][] zArr8 = zArr4;
        for (int i47 = 1; i47 < i15; i47++) {
            int i48 = 0;
            while (i48 < iM941f) {
                int[] iArr21 = iArr11;
                for (int i49 = 0; i49 < i47; i49++) {
                    boolean[] zArr9 = zArr8[i47];
                    if (zArr9[i49] && zArr8[i49][i48]) {
                        zArr9[i48] = true;
                        break;
                    }
                }
                i48++;
                iArr11 = iArr21;
            }
        }
        int[] iArr22 = iArr11;
        int[] iArr23 = new int[i17];
        for (int i50 = 0; i50 < i15; i50++) {
            int i51 = 0;
            for (int i52 = 0; i52 < i50; i52++) {
                i51 += zArr3[i50][i52] ? 1 : 0;
            }
            iArr23[iArr22[i50]] = i51;
        }
        int i53 = 0;
        for (int i54 = 0; i54 < i15; i54++) {
            if (iArr23[iArr22[i54]] == 0) {
                i53++;
            }
        }
        if (i53 > 1) {
            return new k(bVar, null, dVar, null, null);
        }
        int[] iArr24 = new int[i15];
        int[] iArr25 = new int[iM943i];
        if (c0238k.m940e()) {
            int i55 = 0;
            while (i55 < i15) {
                int i56 = i55;
                iArr24[i56] = c0238k.m941f(3);
                i55 = i56 + 1;
            }
        } else {
            Arrays.fill(iArr24, 0, i15, iM941f2);
        }
        int i57 = 0;
        while (i57 < iM943i) {
            int i58 = i57;
            boolean[][] zArr10 = zArr3;
            int[] iArr26 = iArr24;
            int iMax = 0;
            for (int i59 = 0; i59 < iArr5[i58]; i59++) {
                iMax = Math.max(iMax, iArr26[((a) abstractC1451wM6738k.get(iArr4[i58][i59])).f764a]);
            }
            iArr25[i58] = iMax + 1;
            i57 = i58 + 1;
            iArr24 = iArr26;
            zArr3 = zArr10;
        }
        boolean[][] zArr11 = zArr3;
        if (c0238k.m940e()) {
            int i60 = 0;
            while (i60 < iM941f) {
                int i61 = i60 + 1;
                int i62 = i61;
                while (i62 < i15) {
                    if (zArr11[i62][i60]) {
                        c0238k.m946m(3);
                    }
                    i62++;
                    i60 = i60;
                }
                i60 = i61;
            }
        }
        c0238k.m945l();
        int iM943i3 = c0238k.m943i() + 1;
        AbstractC1451w.a aVarM6726u2 = AbstractC1451w.m6726u();
        aVarM6726u2.mo6354a(cVarM902r);
        if (iM943i3 > 1) {
            aVarM6726u2.mo6354a(cVarM902r2);
            for (int i63 = 2; i63 < iM943i3; i63++) {
                cVarM902r2 = m902r(c0238k, c0238k.m940e(), iM941f2, cVarM902r2);
                aVarM6726u2.mo6354a(cVarM902r2);
            }
        }
        AbstractC1451w abstractC1451wM6738k2 = aVarM6726u2.m6738k();
        int iM943i4 = c0238k.m943i() + iM943i;
        if (iM943i4 > iM943i) {
            return new k(bVar, null, dVar, null, null);
        }
        int iM941f5 = c0238k.m941f(2);
        boolean[][] zArr12 = (boolean[][]) Array.newInstance((Class<?>) cls2, iM943i4, i17);
        int[] iArr27 = new int[iM943i4];
        int i64 = 0;
        int[] iArr28 = new int[iM943i4];
        int i65 = 0;
        while (i65 < iM943i) {
            iArr27[i65] = i64;
            iArr28[i65] = iArr20[i65];
            if (iM941f5 == 0) {
                i13 = i65;
                zArr = zArr12;
                abstractC1451w = abstractC1451wM6738k2;
                iArr3 = iArr27;
                Arrays.fill(zArr12[i13], i64, iArr5[i13], true);
                iArr3[i13] = iArr5[i13];
            } else {
                abstractC1451w = abstractC1451wM6738k2;
                i13 = i65;
                zArr = zArr12;
                iArr3 = iArr27;
                if (iM941f5 == 1) {
                    int i66 = iArr20[i13];
                    for (int i67 = 0; i67 < iArr5[i13]; i67++) {
                        zArr[i13][i67] = iArr4[i13][i67] == i66;
                    }
                    iArr3[i13] = 1;
                } else {
                    i64 = 0;
                    zArr[0][0] = true;
                    iArr3[0] = 1;
                }
                i65 = i13 + 1;
                zArr12 = zArr;
                iArr27 = iArr3;
                abstractC1451wM6738k2 = abstractC1451w;
            }
            i64 = 0;
            i65 = i13 + 1;
            zArr12 = zArr;
            iArr27 = iArr3;
            abstractC1451wM6738k2 = abstractC1451w;
        }
        AbstractC1451w abstractC1451w2 = abstractC1451wM6738k2;
        boolean[][] zArr13 = zArr12;
        int[] iArr29 = iArr27;
        int[] iArr30 = new int[i17];
        int i68 = 2;
        int[] iArr31 = new int[2];
        iArr31[1] = i17;
        iArr31[i64] = iM943i4;
        boolean[][] zArr14 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr31);
        int i69 = 1;
        int i70 = 0;
        while (i69 < iM943i4) {
            if (iM941f5 == i68) {
                for (int i71 = 0; i71 < iArr5[i69]; i71++) {
                    zArr13[i69][i71] = c0238k.m940e();
                    int i72 = iArr29[i69];
                    boolean z9 = zArr13[i69][i71];
                    iArr29[i69] = i72 + (z9 ? 1 : 0);
                    if (z9) {
                        iArr28[i69] = iArr4[i69][i71];
                    }
                }
            }
            if (i70 == 0) {
                i10 = 0;
                if (iArr4[i69][0] == 0 && zArr13[i69][0]) {
                    for (int i73 = 1; i73 < iArr5[i69]; i73++) {
                        if (iArr4[i69][i73] == i9 && zArr13[i69][i9]) {
                            i70 = i69;
                        }
                    }
                }
            } else {
                i10 = 0;
            }
            int i74 = i10;
            while (i74 < iArr5[i69]) {
                if (iM943i3 > 1) {
                    zArr14[i69][i74] = zArr13[i69][i74];
                    i12 = i9;
                    iArr2 = iArr30;
                    i11 = iM943i3;
                    int iM7523d = AbstractC1605a.m7523d(iM943i3, RoundingMode.CEILING);
                    if (!zArr14[i69][i74]) {
                        int i75 = ((a) abstractC1451wM6738k.get(iArr4[i69][i74])).f764a;
                        int i76 = i10;
                        while (i76 < i74) {
                            int i77 = i75;
                            if (zArr8[i77][((a) abstractC1451wM6738k.get(iArr4[i69][i76])).f764a]) {
                                zArr14[i69][i74] = true;
                                break;
                            }
                            i76++;
                            i75 = i77;
                        }
                    }
                    if (zArr14[i69][i74]) {
                        if (i70 <= 0 || i69 != i70) {
                            c0238k.m946m(iM7523d);
                        } else {
                            iArr2[i74] = c0238k.m941f(iM7523d);
                        }
                    }
                } else {
                    i11 = iM943i3;
                    i12 = i9;
                    iArr2 = iArr30;
                }
                i74++;
                i9 = i12;
                iArr30 = iArr2;
                iM943i3 = i11;
            }
            int i78 = iM943i3;
            int i79 = i9;
            int[] iArr32 = iArr30;
            if (iArr29[i69] == 1 && iArr23[iArr28[i69]] > 0) {
                c0238k.m945l();
            }
            i69++;
            i9 = i79;
            iArr30 = iArr32;
            iM943i3 = i78;
            i68 = 2;
        }
        int[] iArr33 = iArr30;
        if (i70 == 0) {
            return new k(bVar, null, dVar, null, null);
        }
        f fVarM904t = m904t(c0238k, i15);
        c0238k.m946m(2);
        for (int i80 = 1; i80 < i15; i80++) {
            if (iArr23[iArr22[i80]] == 0) {
                c0238k.m945l();
            }
        }
        m877F(c0238k, iM943i4, iArr25, iArr5, zArr14);
        m883L(c0238k, i15, zArr11);
        if (c0238k.m940e()) {
            c0238k.m937b();
            jVarM909y = m909y(c0238k, i15, iM943i, iArr25);
        } else {
            jVarM909y = null;
        }
        return new k(bVar, abstractC1451wM6738k, new d(abstractC1451w2, iArr33), fVarM904t, jVarM909y);
    }

    /* JADX INFO: renamed from: B */
    public static l m873B(byte[] bArr, int i8, int i9) {
        return m874C(bArr, i8 + 1, i9);
    }

    /* JADX INFO: renamed from: C */
    public static l m874C(byte[] bArr, int i8, int i9) {
        C0238k c0238k = new C0238k(bArr, i8, i9);
        int iM943i = c0238k.m943i();
        int iM943i2 = c0238k.m943i();
        c0238k.m945l();
        return new l(iM943i, iM943i2, c0238k.m940e());
    }

    /* JADX INFO: renamed from: D */
    public static m m875D(byte[] bArr, int i8, int i9) {
        return m876E(bArr, i8 + 1, i9);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203  */
    /* JADX WARN: Code duplicated, block: B:122:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX INFO: renamed from: E */
    public static m m876E(byte[] bArr, int i8, int i9) {
        int iM943i;
        boolean zM940e;
        int iM943i2;
        int i10;
        int i11;
        boolean z8;
        int iM943i3;
        int i12;
        float f9;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean zM940e2;
        boolean zM940e3;
        int i19;
        int i20;
        C0238k c0238k = new C0238k(bArr, i8, i9);
        int iM941f = c0238k.m941f(8);
        int iM941f2 = c0238k.m941f(8);
        int iM941f3 = c0238k.m941f(8);
        int iM943i4 = c0238k.m943i();
        if (iM941f == 100 || iM941f == 110 || iM941f == 122 || iM941f == 244 || iM941f == 44 || iM941f == 83 || iM941f == 86 || iM941f == 118 || iM941f == 128 || iM941f == 138) {
            iM943i = c0238k.m943i();
            zM940e = iM943i == 3 ? c0238k.m940e() : false;
            iM943i2 = c0238k.m943i();
            int iM943i5 = c0238k.m943i();
            c0238k.m945l();
            if (c0238k.m940e()) {
                int i21 = iM943i != 3 ? 8 : 12;
                i10 = 16;
                int i22 = 0;
                while (i22 < i21) {
                    if (c0238k.m940e()) {
                        m882K(c0238k, i22 < 6 ? 16 : 64);
                    }
                    i22++;
                }
            } else {
                i10 = 16;
            }
            i11 = iM943i5;
        } else {
            iM943i = 1;
            i10 = 16;
            i11 = 0;
            zM940e = false;
            iM943i2 = 0;
        }
        int iM943i6 = c0238k.m943i() + 4;
        int iM943i7 = c0238k.m943i();
        if (iM943i7 == 0) {
            iM943i3 = c0238k.m943i() + 4;
            iM941f = iM941f;
            iM943i7 = iM943i7;
            z8 = false;
        } else {
            if (iM943i7 == 1) {
                boolean zM940e4 = c0238k.m940e();
                c0238k.m942h();
                c0238k.m942h();
                long jM943i = c0238k.m943i();
                for (int i23 = 0; i23 < jM943i; i23++) {
                    c0238k.m943i();
                }
                z8 = zM940e4;
            } else {
                z8 = false;
            }
            iM943i3 = 0;
        }
        int iM943i8 = c0238k.m943i();
        c0238k.m945l();
        int iM943i9 = c0238k.m943i() + 1;
        int iM943i10 = c0238k.m943i() + 1;
        boolean zM940e5 = c0238k.m940e();
        int i24 = (2 - (zM940e5 ? 1 : 0)) * iM943i10;
        if (!zM940e5) {
            c0238k.m945l();
        }
        c0238k.m945l();
        int i25 = iM943i9 * 16;
        int i26 = i24 * 16;
        if (c0238k.m940e()) {
            int iM943i11 = c0238k.m943i();
            int iM943i12 = c0238k.m943i();
            int iM943i13 = c0238k.m943i();
            int iM943i14 = c0238k.m943i();
            if (iM943i == 0) {
                i20 = 2 - (zM940e5 ? 1 : 0);
                i19 = 1;
            } else {
                i19 = iM943i == 3 ? 1 : 2;
                i20 = (iM943i == 1 ? 2 : 1) * (2 - (zM940e5 ? 1 : 0));
            }
            i25 -= (iM943i11 + iM943i12) * i19;
            i26 -= (iM943i13 + iM943i14) * i20;
        }
        int i27 = i25;
        int i28 = iM941f;
        int iM943i15 = ((i28 == 44 || i28 == 86 || i28 == 100 || i28 == 110 || i28 == 122 || i28 == 244) && (iM941f2 & 16) != 0) ? 0 : i10;
        float f10 = 1.0f;
        if (c0238k.m940e()) {
            if (c0238k.m940e()) {
                int iM941f4 = c0238k.m941f(8);
                if (iM941f4 == 255) {
                    int i29 = i10;
                    int iM941f5 = c0238k.m941f(i29);
                    int iM941f6 = c0238k.m941f(i29);
                    if (iM941f5 != 0 && iM941f6 != 0) {
                        f10 = iM941f5 / iM941f6;
                    }
                } else {
                    float[] fArr = f761b;
                    if (iM941f4 < fArr.length) {
                        f10 = fArr[iM941f4];
                    } else {
                        AbstractC0172u.m613h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM941f4);
                    }
                }
            }
            if (c0238k.m940e()) {
                c0238k.m945l();
            }
            if (c0238k.m940e()) {
                c0238k.m946m(3);
                i17 = c0238k.m940e() ? 1 : 2;
                if (c0238k.m940e()) {
                    int iM941f7 = c0238k.m941f(8);
                    int iM941f8 = c0238k.m941f(8);
                    c0238k.m946m(8);
                    int iM36987k = C7879n.m36987k(iM941f7);
                    int iM36988l = C7879n.m36988l(iM941f8);
                    i18 = iM36987k;
                    i16 = iM36988l;
                } else {
                    i16 = -1;
                }
                if (c0238k.m940e()) {
                    c0238k.m943i();
                    c0238k.m943i();
                }
                if (c0238k.m940e()) {
                    c0238k.m946m(65);
                }
                zM940e2 = c0238k.m940e();
                if (zM940e2) {
                    m881J(c0238k);
                }
                zM940e3 = c0238k.m940e();
                if (zM940e3) {
                    m881J(c0238k);
                }
                if (zM940e2 || zM940e3) {
                    c0238k.m945l();
                }
                c0238k.m945l();
                if (c0238k.m940e()) {
                    c0238k.m945l();
                    c0238k.m943i();
                    c0238k.m943i();
                    c0238k.m943i();
                    c0238k.m943i();
                    iM943i15 = c0238k.m943i();
                    c0238k.m943i();
                }
                i15 = i16;
                i14 = i17;
                i12 = iM943i15;
                f9 = f10;
                i13 = i18;
            } else {
                i16 = -1;
                i17 = -1;
            }
            i18 = -1;
            if (c0238k.m940e()) {
                c0238k.m943i();
                c0238k.m943i();
            }
            if (c0238k.m940e()) {
                c0238k.m946m(65);
            }
            zM940e2 = c0238k.m940e();
            if (zM940e2) {
                m881J(c0238k);
            }
            zM940e3 = c0238k.m940e();
            if (zM940e3) {
                m881J(c0238k);
            }
            if (zM940e2) {
                c0238k.m945l();
            } else {
                c0238k.m945l();
            }
            c0238k.m945l();
            if (c0238k.m940e()) {
                c0238k.m945l();
                c0238k.m943i();
                c0238k.m943i();
                c0238k.m943i();
                c0238k.m943i();
                iM943i15 = c0238k.m943i();
                c0238k.m943i();
            }
            i15 = i16;
            i14 = i17;
            i12 = iM943i15;
            f9 = f10;
            i13 = i18;
        } else {
            i12 = iM943i15;
            f9 = 1.0f;
            i13 = -1;
            i14 = -1;
            i15 = -1;
        }
        return new m(i28, iM941f2, iM941f3, iM943i4, iM943i8, i27, i26, f9, iM943i2, i11, zM940e, zM940e5, iM943i6, iM943i7, iM943i3, z8, i13, i14, i15, i12);
    }

    /* JADX INFO: renamed from: F */
    private static void m877F(C0238k c0238k, int i8, int[] iArr, int[] iArr2, boolean[][] zArr) {
        for (int i9 = 1; i9 < i8; i9++) {
            boolean zM940e = c0238k.m940e();
            int i10 = 0;
            while (i10 < iArr[i9]) {
                if ((i10 <= 0 || !zM940e) ? i10 == 0 : c0238k.m940e()) {
                    for (int i11 = 0; i11 < iArr2[i9]; i11++) {
                        if (zArr[i9][i11]) {
                            c0238k.m943i();
                        }
                    }
                    c0238k.m943i();
                    c0238k.m943i();
                }
                i10++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: G */
    private static void m878G(C0238k c0238k, boolean z8, int i8) {
        int r9;
        int r8;
        boolean zM940e;
        boolean zM940e2;
        if (z8) {
            boolean zM940e3 = c0238k.m940e();
            boolean zM940e4 = c0238k.m940e();
            if (zM940e3 || zM940e4) {
                zM940e = c0238k.m940e();
                if (zM940e) {
                    c0238k.m946m(19);
                }
                c0238k.m946m(8);
                if (zM940e) {
                    c0238k.m946m(4);
                }
                c0238k.m946m(15);
                r8 = zM940e4 ? 1 : 0;
                r9 = zM940e3 ? 1 : 0;
            } else {
                zM940e = false;
                r8 = zM940e4;
                r9 = zM940e3;
            }
        } else {
            r9 = 0;
            r8 = 0;
            zM940e = false;
        }
        for (int i9 = 0; i9 <= i8; i9++) {
            boolean zM940e5 = c0238k.m940e();
            if (!zM940e5) {
                zM940e5 = c0238k.m940e();
            }
            if (zM940e5) {
                c0238k.m943i();
                zM940e2 = false;
            } else {
                zM940e2 = c0238k.m940e();
            }
            int iM943i = !zM940e2 ? c0238k.m943i() : 0;
            int i10 = r9 + r8;
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 <= iM943i; i12++) {
                    c0238k.m943i();
                    c0238k.m943i();
                    if (zM940e) {
                        c0238k.m943i();
                        c0238k.m943i();
                    }
                    c0238k.m945l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private static void m879H(C0238k c0238k) {
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = 0;
            while (i9 < 6) {
                int i10 = 1;
                if (c0238k.m940e()) {
                    int iMin = Math.min(64, 1 << ((i8 << 1) + 4));
                    if (i8 > 1) {
                        c0238k.m942h();
                    }
                    for (int i11 = 0; i11 < iMin; i11++) {
                        c0238k.m942h();
                    }
                } else {
                    c0238k.m943i();
                }
                if (i8 == 3) {
                    i10 = 3;
                }
                i9 += i10;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private static void m880I(C0238k c0238k) {
        int iM943i = c0238k.m943i();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < iM943i; i10++) {
            if (i10 == 0 || !c0238k.m940e()) {
                int iM943i2 = c0238k.m943i();
                int iM943i3 = c0238k.m943i();
                int[] iArr2 = new int[iM943i2];
                int i11 = 0;
                while (i11 < iM943i2) {
                    iArr2[i11] = (i11 > 0 ? iArr2[i11 - 1] : 0) - (c0238k.m943i() + 1);
                    c0238k.m945l();
                    i11++;
                }
                int[] iArr3 = new int[iM943i3];
                int i12 = 0;
                while (i12 < iM943i3) {
                    iArr3[i12] = (i12 > 0 ? iArr3[i12 - 1] : 0) + c0238k.m943i() + 1;
                    c0238k.m945l();
                    i12++;
                }
                i8 = iM943i2;
                iArr = iArr2;
                i9 = iM943i3;
                iArrCopyOf = iArr3;
            } else {
                int i13 = i8 + i9;
                int iM943i4 = (1 - ((c0238k.m940e() ? 1 : 0) * 2)) * (c0238k.m943i() + 1);
                int i14 = i13 + 1;
                boolean[] zArr = new boolean[i14];
                for (int i15 = 0; i15 <= i13; i15++) {
                    if (c0238k.m940e()) {
                        zArr[i15] = true;
                    } else {
                        zArr[i15] = c0238k.m940e();
                    }
                }
                int[] iArr4 = new int[i14];
                int[] iArr5 = new int[i14];
                int i16 = 0;
                for (int i17 = i9 - 1; i17 >= 0; i17--) {
                    int i18 = iArrCopyOf[i17] + iM943i4;
                    if (i18 < 0 && zArr[i8 + i17]) {
                        iArr4[i16] = i18;
                        i16++;
                    }
                }
                if (iM943i4 < 0 && zArr[i13]) {
                    iArr4[i16] = iM943i4;
                    i16++;
                }
                for (int i19 = 0; i19 < i8; i19++) {
                    int i20 = iArr[i19] + iM943i4;
                    if (i20 < 0 && zArr[i19]) {
                        iArr4[i16] = i20;
                        i16++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i16);
                int i21 = 0;
                for (int i22 = i8 - 1; i22 >= 0; i22--) {
                    int i23 = iArr[i22] + iM943i4;
                    if (i23 > 0 && zArr[i22]) {
                        iArr5[i21] = i23;
                        i21++;
                    }
                }
                if (iM943i4 > 0 && zArr[i13]) {
                    iArr5[i21] = iM943i4;
                    i21++;
                }
                for (int i24 = 0; i24 < i9; i24++) {
                    int i25 = iArrCopyOf[i24] + iM943i4;
                    if (i25 > 0 && zArr[i8 + i24]) {
                        iArr5[i21] = i25;
                        i21++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i21);
                iArr = iArrCopyOf2;
                i8 = i16;
                i9 = i21;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private static void m881J(C0238k c0238k) {
        int iM943i = c0238k.m943i() + 1;
        c0238k.m946m(8);
        for (int i8 = 0; i8 < iM943i; i8++) {
            c0238k.m943i();
            c0238k.m943i();
            c0238k.m945l();
        }
        c0238k.m946m(20);
    }

    /* JADX INFO: renamed from: K */
    private static void m882K(C0238k c0238k, int i8) {
        int iM942h = 8;
        int i9 = 8;
        for (int i10 = 0; i10 < i8; i10++) {
            if (iM942h != 0) {
                iM942h = ((c0238k.m942h() + i9) + 256) % 256;
            }
            if (iM942h != 0) {
                i9 = iM942h;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private static void m883L(C0238k c0238k, int i8, boolean[][] zArr) {
        int iM943i = c0238k.m943i() + 2;
        if (c0238k.m940e()) {
            c0238k.m946m(iM943i);
        } else {
            for (int i9 = 1; i9 < i8; i9++) {
                for (int i10 = 0; i10 < i9; i10++) {
                    if (zArr[i9][i10]) {
                        c0238k.m946m(iM943i);
                    }
                }
            }
        }
        int iM943i2 = c0238k.m943i();
        for (int i11 = 1; i11 <= iM943i2; i11++) {
            c0238k.m946m(8);
        }
    }

    /* JADX INFO: renamed from: M */
    public static int m884M(byte[] bArr, int i8) {
        int i9;
        synchronized (f762c) {
            int iM891g = 0;
            int i10 = 0;
            while (iM891g < i8) {
                try {
                    iM891g = m891g(bArr, iM891g, i8);
                    if (iM891g < i8) {
                        int[] iArr = f763d;
                        if (iArr.length <= i10) {
                            f763d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f763d[i10] = iM891g;
                        iM891g += 3;
                        i10++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i9 = i8 - i10;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < i10; i13++) {
                int i14 = f763d[i13] - i12;
                System.arraycopy(bArr, i12, bArr, i11, i14);
                int i15 = i11 + i14;
                int i16 = i15 + 1;
                bArr[i15] = 0;
                i11 = i15 + 2;
                bArr[i16] = 0;
                i12 += i14 + 3;
            }
            System.arraycopy(bArr, i12, bArr, i11, i9 - i11);
        }
        return i9;
    }

    /* JADX INFO: renamed from: a */
    private static int m885a(int i8, int i9, int i10, int i11) {
        return i8 - ((i9 == 1 ? 2 : 1) * (i10 + i11));
    }

    /* JADX INFO: renamed from: b */
    private static int m886b(int i8, int i9, int i10, int i11) {
        int i12 = 2;
        if (i9 != 1 && i9 != 2) {
            i12 = 1;
        }
        return i8 - (i12 * (i10 + i11));
    }

    /* JADX INFO: renamed from: c */
    public static void m887c(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: d */
    private static String m888d(C0238k c0238k) {
        c0238k.m946m(4);
        int iM941f = c0238k.m941f(3);
        c0238k.m945l();
        c cVarM902r = m902r(c0238k, true, iM941f, null);
        return AbstractC0151i.m482j(cVarM902r.f769a, cVarM902r.f770b, cVarM902r.f771c, cVarM902r.f772d, cVarM902r.f773e, cVarM902r.f774f);
    }

    /* JADX INFO: renamed from: e */
    public static int m889e(byte[] bArr, int i8, int i9, boolean[] zArr) {
        int i10 = i9 - i8;
        AbstractC1315o.m5667u(i10 >= 0);
        if (i10 == 0) {
            return i9;
        }
        if (zArr[0]) {
            m887c(zArr);
            return i8 - 3;
        }
        if (i10 > 1 && zArr[1] && bArr[i8] == 1) {
            m887c(zArr);
            return i8 - 2;
        }
        if (i10 > 2 && zArr[2] && bArr[i8] == 0 && bArr[i8 + 1] == 1) {
            m887c(zArr);
            return i8 - 1;
        }
        int i11 = i9 - 1;
        int i12 = i8 + 2;
        while (i12 < i11) {
            byte b9 = bArr[i12];
            if ((b9 & 254) == 0) {
                int i13 = i12 - 2;
                if (bArr[i13] == 0 && bArr[i12 - 1] == 0 && b9 == 1) {
                    m887c(zArr);
                    return i13;
                }
                i12 -= 2;
            }
            i12 += 3;
        }
        zArr[0] = i10 <= 2 ? !(i10 != 2 ? !(zArr[1] && bArr[i11] == 1) : !(zArr[2] && bArr[i9 + (-2)] == 0 && bArr[i11] == 1)) : bArr[i9 + (-3)] == 0 && bArr[i9 + (-2)] == 0 && bArr[i11] == 1;
        zArr[1] = i10 <= 1 ? zArr[2] && bArr[i11] == 0 : bArr[i9 + (-2)] == 0 && bArr[i11] == 0;
        zArr[2] = bArr[i11] == 0;
        return i9;
    }

    /* JADX INFO: renamed from: f */
    private static AbstractC1451w m890f(byte[] bArr) {
        boolean[] zArr = new boolean[3];
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        int i8 = 0;
        while (i8 < bArr.length) {
            int iM889e = m889e(bArr, i8, bArr.length, zArr);
            if (iM889e != bArr.length) {
                aVarM6726u.mo6354a(Integer.valueOf(iM889e));
            }
            i8 = iM889e + 3;
        }
        return aVarM6726u.m6738k();
    }

    /* JADX INFO: renamed from: g */
    private static int m891g(byte[] bArr, int i8, int i9) {
        while (i8 < i9 - 2) {
            if (bArr[i8] == 0 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 3) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* JADX INFO: renamed from: h */
    public static String m892h(List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            byte[] bArr = (byte[]) list.get(i8);
            int length = bArr.length;
            if (length > 3) {
                AbstractC1451w abstractC1451wM890f = m890f(bArr);
                for (int i9 = 0; i9 < abstractC1451wM890f.size(); i9++) {
                    if (((Integer) abstractC1451wM890f.get(i9)).intValue() + 3 < length) {
                        C0238k c0238k = new C0238k(bArr, ((Integer) abstractC1451wM890f.get(i9)).intValue() + 3, length);
                        b bVarM901q = m901q(c0238k);
                        if (bVarM901q.f766a == 33 && bVarM901q.f767b == 0) {
                            return m888d(c0238k);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static int m893i(byte[] bArr, int i8) {
        return (bArr[i8 + 3] & 126) >> 1;
    }

    /* JADX INFO: renamed from: j */
    private static String m894j(C7889x c7889x) {
        String str;
        if (Objects.equals(c7889x.f34893q, "video/dolby-vision") && (str = c7889x.f34888l) != null) {
            if (str.startsWith("dva1") || c7889x.f34888l.startsWith("dvav")) {
                return "video/avc";
            }
            if (c7889x.f34888l.startsWith("dvh1") || c7889x.f34888l.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return c7889x.f34893q;
    }

    /* JADX INFO: renamed from: k */
    public static int m895k(byte[] bArr, int i8) {
        return bArr[i8 + 3] & 31;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m896l(byte[] bArr, int i8, int i9, C7889x c7889x) {
        if (Objects.equals(c7889x.f34893q, "video/avc")) {
            return m897m(bArr[i8]);
        }
        if (Objects.equals(c7889x.f34893q, "video/hevc")) {
            return m898n(bArr, i8, i9, c7889x);
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m897m(byte b9) {
        if (((b9 & 96) >> 5) != 0) {
            return true;
        }
        int i8 = b9 & 31;
        return (i8 == 1 || i8 == 9 || i8 == 14) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    private static boolean m898n(byte[] bArr, int i8, int i9, C7889x c7889x) {
        b bVarM901q = m901q(new C0238k(bArr, i8, i9 + i8));
        int i10 = bVarM901q.f766a;
        if (i10 == 35) {
            return false;
        }
        return (i10 <= 14 && i10 % 2 == 0 && bVarM901q.f768c == c7889x.f34864J - 1) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m899o(C7889x c7889x, byte[] bArr, int i8) {
        String strM894j = m894j(c7889x);
        if (strM894j == null) {
            return false;
        }
        switch (strM894j) {
            case "video/hevc":
                return ((bArr[i8] & 126) >> 1) == 39;
            case "video/avc":
                return (bArr[i8] & 31) == 6;
            case "video/vvc":
                return ((bArr[i8 + 1] & 248) >> 3) == 23;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m900p(C7889x c7889x) {
        String strM894j = m894j(c7889x);
        if (Objects.equals(strM894j, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strM894j, "video/hevc") || Objects.equals(strM894j, "video/vvc")) ? 2 : 0;
    }

    /* JADX INFO: renamed from: q */
    private static b m901q(C0238k c0238k) {
        c0238k.m945l();
        return new b(c0238k.m941f(6), c0238k.m941f(6), c0238k.m941f(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e A[SYNTHETIC] */
    /* JADX INFO: renamed from: r */
    private static c m902r(C0238k c0238k, boolean z8, int i8, c cVar) {
        int[] iArr;
        int i9;
        boolean z9;
        int i10;
        int i11;
        boolean zM940e;
        int iM941f;
        int i12;
        int i13;
        int[] iArr2 = new int[6];
        if (!z8) {
            if (cVar != null) {
                int i14 = cVar.f769a;
                zM940e = cVar.f770b;
                iM941f = cVar.f771c;
                i12 = cVar.f772d;
                iArr2 = cVar.f773e;
                i9 = i14;
            } else {
                iArr = iArr2;
                i9 = 0;
                z9 = false;
                i10 = 0;
                i11 = 0;
            }
            int iM941f2 = c0238k.m941f(8);
            i13 = 0;
            for (int i15 = 0; i15 < i8; i15++) {
                if (c0238k.m940e()) {
                    i13 += 88;
                }
                if (c0238k.m940e()) {
                    i13 += 8;
                }
            }
            c0238k.m946m(i13);
            if (i8 > 0) {
                c0238k.m946m((8 - i8) * 2);
            }
            return new c(i9, z9, i10, i11, iArr, iM941f2);
        }
        int iM941f3 = c0238k.m941f(2);
        zM940e = c0238k.m940e();
        iM941f = c0238k.m941f(5);
        i12 = 0;
        for (int i16 = 0; i16 < 32; i16++) {
            if (c0238k.m940e()) {
                i12 |= 1 << i16;
            }
        }
        for (int i17 = 0; i17 < 6; i17++) {
            iArr2[i17] = c0238k.m941f(8);
        }
        i9 = iM941f3;
        iArr = iArr2;
        z9 = zM940e;
        i10 = iM941f;
        i11 = i12;
        int iM941f4 = c0238k.m941f(8);
        i13 = 0;
        while (i15 < i8) {
            if (c0238k.m940e()) {
                i13 += 88;
            }
            if (c0238k.m940e()) {
                i13 += 8;
            }
        }
        c0238k.m946m(i13);
        if (i8 > 0) {
            c0238k.m946m((8 - i8) * 2);
        }
        return new c(i9, z9, i10, i11, iArr, iM941f4);
    }

    /* JADX INFO: renamed from: s */
    private static e m903s(C0238k c0238k) {
        int i8;
        int i9;
        int iM941f;
        int iM941f2 = c0238k.m941f(16);
        int iM941f3 = c0238k.m941f(16);
        if (c0238k.m940e()) {
            int iM941f4 = c0238k.m941f(2);
            if (iM941f4 == 3) {
                c0238k.m945l();
            }
            int iM941f5 = c0238k.m941f(4);
            iM941f = c0238k.m941f(4);
            i9 = iM941f5;
            i8 = iM941f4;
        } else {
            i8 = 0;
            i9 = 0;
            iM941f = 0;
        }
        if (c0238k.m940e()) {
            int iM943i = c0238k.m943i();
            int iM943i2 = c0238k.m943i();
            int iM943i3 = c0238k.m943i();
            int iM943i4 = c0238k.m943i();
            iM941f2 = m886b(iM941f2, i8, iM943i, iM943i2);
            iM941f3 = m885a(iM941f3, i8, iM943i3, iM943i4);
        }
        return new e(i8, i9, iM941f, iM941f2, iM941f3);
    }

    /* JADX INFO: renamed from: t */
    private static f m904t(C0238k c0238k, int i8) {
        int iM943i = c0238k.m943i();
        int i9 = iM943i + 1;
        AbstractC1451w.a aVarM6727v = AbstractC1451w.m6727v(i9);
        int[] iArr = new int[i8];
        for (int i10 = 0; i10 < i9; i10++) {
            aVarM6727v.mo6354a(m903s(c0238k));
        }
        int i11 = 1;
        if (i9 <= 1 || !c0238k.m940e()) {
            while (i11 < i8) {
                iArr[i11] = Math.min(i11, iM943i);
                i11++;
            }
        } else {
            int iM7523d = AbstractC1605a.m7523d(i9, RoundingMode.CEILING);
            while (i11 < i8) {
                iArr[i11] = c0238k.m941f(iM7523d);
                i11++;
            }
        }
        return new f(aVarM6727v.m6738k(), iArr);
    }

    /* JADX INFO: renamed from: u */
    public static g m905u(byte[] bArr, int i8, int i9) {
        byte b9;
        int i10 = i8 + 2;
        int i11 = i9 - 1;
        while (true) {
            b9 = bArr[i11];
            if (b9 != 0 || i11 <= i10) {
                break;
            }
            i11--;
        }
        if (b9 != 0 && i11 > i10) {
            C0238k c0238k = new C0238k(bArr, i10, i11 + 1);
            while (c0238k.m938c(16)) {
                int iM941f = c0238k.m941f(8);
                int i12 = 0;
                while (iM941f == 255) {
                    i12 += 255;
                    iM941f = c0238k.m941f(8);
                }
                int i13 = i12 + iM941f;
                int iM941f2 = c0238k.m941f(8);
                int i14 = 0;
                while (iM941f2 == 255) {
                    i14 += 255;
                    iM941f2 = c0238k.m941f(8);
                }
                int i15 = i14 + iM941f2;
                if (i15 == 0 || !c0238k.m938c(i15)) {
                    break;
                }
                if (i13 == 176) {
                    int iM943i = c0238k.m943i();
                    boolean zM940e = c0238k.m940e();
                    int iM943i2 = zM940e ? c0238k.m943i() : 0;
                    int iM943i3 = c0238k.m943i();
                    int iM943i4 = -1;
                    int iM943i5 = -1;
                    int iM941f3 = -1;
                    int iM941f4 = -1;
                    int i16 = -1;
                    int iM941f5 = -1;
                    for (int i17 = 0; i17 <= iM943i3; i17++) {
                        iM943i4 = c0238k.m943i();
                        iM943i5 = c0238k.m943i();
                        iM941f3 = c0238k.m941f(6);
                        if (iM941f3 == 63) {
                            return null;
                        }
                        iM941f4 = c0238k.m941f(iM941f3 == 0 ? Math.max(0, iM943i - 30) : Math.max(0, (iM941f3 + iM943i) - 31));
                        if (zM940e) {
                            int iM941f6 = c0238k.m941f(6);
                            if (iM941f6 == 63) {
                                return null;
                            }
                            i16 = iM941f6;
                            iM941f5 = c0238k.m941f(iM941f6 == 0 ? Math.max(0, iM943i2 - 30) : Math.max(0, (iM941f6 + iM943i2) - 31));
                        }
                        if (c0238k.m940e()) {
                            c0238k.m946m(10);
                        }
                    }
                    return new g(iM943i, iM943i2, iM943i3 + 1, iM943i4, iM943i5, iM941f3, iM941f4, i16, iM941f5);
                }
                c0238k.m946m(i15 * 8);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static h m906v(byte[] bArr, int i8, int i9, k kVar) {
        return m907w(bArr, i8 + 2, i9, m901q(new C0238k(bArr, i8, i9)), kVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d8  */
    /* JADX INFO: renamed from: w */
    public static h m907w(byte[] bArr, int i8, int i9, b bVar, k kVar) {
        int iM943i;
        int iM885a;
        int iM886b;
        int iM943i2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax;
        float f9;
        int i15;
        int i16;
        int i17;
        int i18;
        j jVar;
        int i19;
        int iM36987k;
        int iM36988l;
        f fVar;
        C0238k c0238k = new C0238k(bArr, i8, i9);
        c0238k.m946m(4);
        int iM941f = c0238k.m941f(3);
        boolean z8 = bVar.f767b != 0 && iM941f == 7;
        int i20 = (kVar == null || kVar.f815b.isEmpty()) ? 0 : ((a) kVar.f815b.get(Math.min(bVar.f767b, kVar.f815b.size() - 1))).f764a;
        c cVarM902r = null;
        if (!z8) {
            c0238k.m945l();
            cVarM902r = m902r(c0238k, true, iM941f, null);
        } else if (kVar != null) {
            d dVar = kVar.f816c;
            int i21 = dVar.f776b[i20];
            if (dVar.f775a.size() > i21) {
                cVarM902r = (c) kVar.f816c.f775a.get(i21);
            }
        }
        int iM943i3 = c0238k.m943i();
        if (z8) {
            int iM941f2 = c0238k.m940e() ? c0238k.m941f(8) : -1;
            if (kVar == null || (fVar = kVar.f817d) == null) {
                i11 = 0;
                i10 = 0;
                i13 = 0;
                i14 = 0;
                iM943i2 = 0;
                iM943i = 0;
                i12 = 0;
            } else {
                if (iM941f2 == -1) {
                    iM941f2 = fVar.f783b[i20];
                }
                if (iM941f2 == -1 || fVar.f782a.size() <= iM941f2) {
                    i11 = 0;
                    i10 = 0;
                    i13 = 0;
                    i14 = 0;
                    iM943i2 = 0;
                    iM943i = 0;
                    i12 = 0;
                } else {
                    e eVar = (e) kVar.f817d.f782a.get(iM941f2);
                    iM943i = eVar.f777a;
                    i12 = eVar.f780d;
                    i10 = eVar.f781e;
                    i13 = eVar.f778b;
                    iM943i2 = eVar.f779c;
                    i11 = i10;
                    i14 = i12;
                }
            }
        } else {
            iM943i = c0238k.m943i();
            if (iM943i == 3) {
                c0238k.m945l();
            }
            int iM943i4 = c0238k.m943i();
            int iM943i5 = c0238k.m943i();
            if (c0238k.m940e()) {
                int iM943i6 = c0238k.m943i();
                int iM943i7 = c0238k.m943i();
                int iM943i8 = c0238k.m943i();
                int iM943i9 = c0238k.m943i();
                iM886b = m886b(iM943i4, iM943i, iM943i6, iM943i7);
                iM885a = m885a(iM943i5, iM943i, iM943i8, iM943i9);
            } else {
                iM885a = iM943i5;
                iM886b = iM943i4;
            }
            int iM943i10 = c0238k.m943i();
            iM943i2 = c0238k.m943i();
            i10 = iM885a;
            i11 = iM943i5;
            i12 = iM886b;
            i13 = iM943i10;
            i14 = iM943i4;
        }
        int iM943i11 = c0238k.m943i();
        if (z8) {
            iMax = -1;
        } else {
            int i22 = c0238k.m940e() ? 0 : iM941f;
            iMax = -1;
            while (i22 <= iM941f) {
                c0238k.m943i();
                iMax = Math.max(c0238k.m943i(), iMax);
                c0238k.m943i();
                i22++;
                i11 = i11;
            }
        }
        int i23 = i11;
        c0238k.m943i();
        c0238k.m943i();
        c0238k.m943i();
        c0238k.m943i();
        c0238k.m943i();
        c0238k.m943i();
        if (c0238k.m940e()) {
            if (z8 ? c0238k.m940e() : false) {
                c0238k.m946m(6);
            } else if (c0238k.m940e()) {
                m879H(c0238k);
            }
        }
        int i24 = 2;
        c0238k.m946m(2);
        if (c0238k.m940e()) {
            c0238k.m946m(8);
            c0238k.m943i();
            c0238k.m943i();
            c0238k.m945l();
        }
        m880I(c0238k);
        if (c0238k.m940e()) {
            int iM943i12 = c0238k.m943i();
            int i25 = 0;
            while (i25 < iM943i12) {
                c0238k.m946m(iM943i11 + 5);
                i25++;
                i24 = 2;
            }
        }
        c0238k.m946m(i24);
        if (c0238k.m940e()) {
            if (c0238k.m940e()) {
                int iM941f3 = c0238k.m941f(8);
                if (iM941f3 == 255) {
                    int iM941f4 = c0238k.m941f(16);
                    int iM941f5 = c0238k.m941f(16);
                    if (iM941f4 == 0 || iM941f5 == 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = iM941f4 / iM941f5;
                    }
                } else {
                    float[] fArr = f761b;
                    if (iM941f3 < fArr.length) {
                        f9 = fArr[iM941f3];
                    } else {
                        AbstractC0172u.m613h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM941f3);
                        f9 = 1.0f;
                    }
                }
            } else {
                f9 = 1.0f;
            }
            if (c0238k.m940e()) {
                c0238k.m945l();
            }
            if (c0238k.m940e()) {
                c0238k.m946m(3);
                i18 = c0238k.m940e() ? 1 : 2;
                if (c0238k.m940e()) {
                    int iM941f6 = c0238k.m941f(8);
                    int iM941f7 = c0238k.m941f(8);
                    c0238k.m946m(8);
                    iM36987k = C7879n.m36987k(iM941f6);
                    iM36988l = C7879n.m36988l(iM941f7);
                } else {
                    iM36987k = -1;
                    iM36988l = -1;
                }
            } else if (kVar == null || (jVar = kVar.f818e) == null || jVar.f812a.size() <= (i19 = jVar.f813b[i20])) {
                i18 = -1;
                iM36987k = -1;
                iM36988l = -1;
            } else {
                i iVar = (i) kVar.f818e.f812a.get(i19);
                iM36987k = iVar.f809a;
                int i26 = iVar.f810b;
                iM36988l = iVar.f811c;
                i18 = i26;
            }
            if (c0238k.m940e()) {
                c0238k.m943i();
                c0238k.m943i();
            }
            c0238k.m945l();
            if (c0238k.m940e()) {
                i10 *= 2;
            }
            i17 = iM36988l;
            i16 = i18;
            i15 = iM36987k;
        } else {
            f9 = 1.0f;
            i15 = -1;
            i16 = -1;
            i17 = -1;
        }
        return new h(bVar, iM941f, cVarM902r, iM943i, i13, iM943i2, iM943i3, i12, i10, i14, i23, f9, iMax, i15, i16, i17);
    }

    /* JADX INFO: renamed from: x */
    private static i m908x(C0238k c0238k) {
        c0238k.m946m(3);
        int i8 = c0238k.m940e() ? 1 : 2;
        int iM36987k = C7879n.m36987k(c0238k.m941f(8));
        int iM36988l = C7879n.m36988l(c0238k.m941f(8));
        c0238k.m946m(8);
        return new i(iM36987k, i8, iM36988l);
    }

    /* JADX INFO: renamed from: y */
    private static j m909y(C0238k c0238k, int i8, int i9, int[] iArr) {
        if (!c0238k.m940e() ? c0238k.m940e() : true) {
            c0238k.m945l();
        }
        boolean zM940e = c0238k.m940e();
        boolean zM940e2 = c0238k.m940e();
        if (zM940e || zM940e2) {
            for (int i10 = 0; i10 < i9; i10++) {
                for (int i11 = 0; i11 < iArr[i10]; i11++) {
                    boolean zM940e3 = zM940e ? c0238k.m940e() : false;
                    boolean zM940e4 = zM940e2 ? c0238k.m940e() : false;
                    if (zM940e3) {
                        c0238k.m946m(32);
                    }
                    if (zM940e4) {
                        c0238k.m946m(18);
                    }
                }
            }
        }
        boolean zM940e5 = c0238k.m940e();
        int iM941f = zM940e5 ? c0238k.m941f(4) + 1 : i8;
        AbstractC1451w.a aVarM6727v = AbstractC1451w.m6727v(iM941f);
        int[] iArr2 = new int[i8];
        for (int i12 = 0; i12 < iM941f; i12++) {
            aVarM6727v.mo6354a(m908x(c0238k));
        }
        if (zM940e5 && iM941f > 1) {
            for (int i13 = 0; i13 < i8; i13++) {
                iArr2[i13] = c0238k.m941f(4);
            }
        }
        return new j(aVarM6727v.m6738k(), iArr2);
    }

    /* JADX INFO: renamed from: z */
    public static k m910z(byte[] bArr, int i8, int i9) {
        C0238k c0238k = new C0238k(bArr, i8, i9);
        return m872A(c0238k, m901q(c0238k));
    }
}
