package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3307b;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3501M implements InterfaceC3512Y {

    /* JADX INFO: renamed from: r */
    private static final int[] f15132r = new int[0];

    /* JADX INFO: renamed from: s */
    private static final Unsafe f15133s = AbstractC3531i0.m16556A();

    /* JADX INFO: renamed from: a */
    private final int[] f15134a;

    /* JADX INFO: renamed from: b */
    private final Object[] f15135b;

    /* JADX INFO: renamed from: c */
    private final int f15136c;

    /* JADX INFO: renamed from: d */
    private final int f15137d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC3498J f15138e;

    /* JADX INFO: renamed from: f */
    private final boolean f15139f;

    /* JADX INFO: renamed from: g */
    private final boolean f15140g;

    /* JADX INFO: renamed from: h */
    private final EnumC3507T f15141h;

    /* JADX INFO: renamed from: i */
    private final boolean f15142i;

    /* JADX INFO: renamed from: j */
    private final int[] f15143j;

    /* JADX INFO: renamed from: k */
    private final int f15144k;

    /* JADX INFO: renamed from: l */
    private final int f15145l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC3503O f15146m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC3550y f15147n;

    /* JADX INFO: renamed from: o */
    private final AbstractC3525f0 f15148o;

    /* JADX INFO: renamed from: p */
    private final AbstractC3539n f15149p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC3493E f15150q;

    private C3501M(int[] iArr, Object[] objArr, int i8, int i9, InterfaceC3498J interfaceC3498J, EnumC3507T enumC3507T, boolean z8, int[] iArr2, int i10, int i11, InterfaceC3503O interfaceC3503O, InterfaceC3550y interfaceC3550y, AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, InterfaceC3493E interfaceC3493E) {
        this.f15134a = iArr;
        this.f15135b = objArr;
        this.f15136c = i8;
        this.f15137d = i9;
        this.f15140g = interfaceC3498J instanceof AbstractC3545t;
        this.f15141h = enumC3507T;
        this.f15139f = abstractC3539n != null && abstractC3539n.mo16718e(interfaceC3498J);
        this.f15142i = z8;
        this.f15143j = iArr2;
        this.f15144k = i10;
        this.f15145l = i11;
        this.f15146m = interfaceC3503O;
        this.f15147n = interfaceC3550y;
        this.f15148o = abstractC3525f0;
        this.f15149p = abstractC3539n;
        this.f15138e = interfaceC3498J;
        this.f15150q = interfaceC3493E;
    }

    /* JADX INFO: renamed from: A */
    private boolean m16063A(Object obj, int i8, int i9) {
        Map mapMo16043h = this.f15150q.mo16043h(AbstractC3531i0.m16598z(obj, m16080R(i8)));
        if (mapMo16043h.isEmpty()) {
            return true;
        }
        if (this.f15150q.mo16038c(m16113r(i9)).f15125c.m16707b() != AbstractC3535k0.c.MESSAGE) {
            return true;
        }
        InterfaceC3512Y interfaceC3512YM16142c = null;
        for (Object obj2 : mapMo16043h.values()) {
            if (interfaceC3512YM16142c == null) {
                interfaceC3512YM16142c = C3508U.m16140a().m16142c(obj2.getClass());
            }
            if (!interfaceC3512YM16142c.mo16125d(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    private static boolean m16064B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC3545t) {
            return ((AbstractC3545t) obj).m16767C();
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    private boolean m16065C(Object obj, Object obj2, int i8) {
        long jM16087Y = m16087Y(i8) & 1048575;
        return AbstractC3531i0.m16595w(obj, jM16087Y) == AbstractC3531i0.m16595w(obj2, jM16087Y);
    }

    /* JADX INFO: renamed from: D */
    private boolean m16066D(Object obj, int i8, int i9) {
        return AbstractC3531i0.m16595w(obj, (long) (m16087Y(i9) & 1048575)) == i8;
    }

    /* JADX INFO: renamed from: E */
    private static boolean m16067E(int i8) {
        return (i8 & 268435456) != 0;
    }

    /* JADX INFO: renamed from: F */
    private static long m16068F(Object obj, long j8) {
        return AbstractC3531i0.m16596x(obj, j8);
    }

    /* JADX WARN: Code duplicated, block: B:229:0x06d2 A[Catch: all -> 0x06f3, TRY_LEAVE, TryCatch #10 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:272:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:234:0x06df A[LOOP:2: B:232:0x06db->B:234:0x06df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x06f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x06f7 A[Catch: all -> 0x06f3, TRY_ENTER, TryCatch #10 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:272:0x06cc }] */
    /* JADX WARN: Code duplicated, block: B:246:0x070a A[LOOP:3: B:244:0x0706->B:246:0x070a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x072d A[LOOP:4: B:254:0x0729->B:256:0x072d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x0740  */
    /* JADX WARN: Code duplicated, block: B:316:0x06d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0703 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: G */
    private void m16069G(AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, Object obj, InterfaceC3511X interfaceC3511X, C3538m c3538m) throws Throwable {
        Object obj2;
        int i8;
        Object objM16108o;
        AbstractC3525f0 abstractC3525f1;
        C3501M c3501m;
        Object obj3;
        Object objMo16324f;
        AbstractC3525f0 abstractC3525f2;
        AbstractC3539n abstractC3539n2;
        Object objMo16715b;
        AbstractC3525f0 abstractC3525f3;
        int i9;
        Object objM16108o2;
        int i10;
        InterfaceC3511X interfaceC3511X2;
        C3501M c3501m2;
        Object obj4;
        Object obj5;
        C3501M c3501m3 = this;
        C3538m c3538m2 = c3538m;
        C3542q c3542qMo16717d = null;
        Object objMo16720g = null;
        while (true) {
            try {
                int iMo16191z = interfaceC3511X.mo16191z();
                int iM16086X = c3501m3.m16086X(iMo16191z);
                if (iM16086X >= 0) {
                    obj3 = obj;
                    c3538m = c3538m2;
                    objMo16324f = objMo16720g;
                    abstractC3525f2 = abstractC3525f0;
                    InterfaceC3511X interfaceC3511X3 = interfaceC3511X;
                    try {
                        int iM16101k0 = c3501m3.m16101k0(iM16086X);
                        try {
                            switch (m16099j0(iM16101k0)) {
                                case 0:
                                    AbstractC3531i0.m16566K(obj3, m16080R(iM16101k0), interfaceC3511X3.readDouble());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 1:
                                    AbstractC3531i0.m16567L(obj3, m16080R(iM16101k0), interfaceC3511X3.readFloat());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 2:
                                    AbstractC3531i0.m16569N(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16163L());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 3:
                                    AbstractC3531i0.m16569N(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16168c());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 4:
                                    AbstractC3531i0.m16568M(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16156E());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 5:
                                    AbstractC3531i0.m16569N(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16169d());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 6:
                                    AbstractC3531i0.m16568M(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16173h());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 7:
                                    AbstractC3531i0.m16560E(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16174i());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 8:
                                    c3501m3.m16090b0(obj3, iM16101k0, interfaceC3511X3);
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case DateTimeConstants.SEPTEMBER /* 9 */:
                                    InterfaceC3498J interfaceC3498J = (InterfaceC3498J) c3501m3.m16074L(obj3, iM16086X);
                                    interfaceC3511X3.mo16180o(interfaceC3498J, c3501m3.m16114s(iM16086X), c3538m);
                                    c3501m3.m16096h0(obj3, iM16086X, interfaceC3498J);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case DateTimeConstants.OCTOBER /* 10 */:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16154C());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case DateTimeConstants.NOVEMBER /* 11 */:
                                    AbstractC3531i0.m16568M(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16177l());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case DateTimeConstants.DECEMBER /* 12 */:
                                    int iMo16184s = interfaceC3511X3.mo16184s();
                                    c3501m3.m16112q(iM16086X);
                                    AbstractC3531i0.m16568M(obj3, m16080R(iM16101k0), iMo16184s);
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 13:
                                    AbstractC3531i0.m16568M(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16159H());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 14:
                                    AbstractC3531i0.m16569N(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16175j());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 15:
                                    AbstractC3531i0.m16568M(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16187v());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 16:
                                    AbstractC3531i0.m16569N(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16188w());
                                    c3501m3.m16093e0(obj3, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 17:
                                    InterfaceC3498J interfaceC3498J2 = (InterfaceC3498J) c3501m3.m16074L(obj3, iM16086X);
                                    interfaceC3511X3.mo16185t(interfaceC3498J2, c3501m3.m16114s(iM16086X), c3538m);
                                    c3501m3.m16096h0(obj3, iM16086X, interfaceC3498J2);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 18:
                                    interfaceC3511X3.mo16161J(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 19:
                                    interfaceC3511X3.mo16155D(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 20:
                                    interfaceC3511X3.mo16178m(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 21:
                                    interfaceC3511X3.mo16176k(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 22:
                                    interfaceC3511X3.mo16181p(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 23:
                                    interfaceC3511X3.mo16165N(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                                    interfaceC3511X3.mo16186u(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 25:
                                    interfaceC3511X3.mo16189x(c3501m3.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 26:
                                    c3501m3.m16091c0(obj3, iM16101k0, interfaceC3511X3);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 27:
                                    abstractC3525f0 = abstractC3525f2;
                                    obj2 = obj3;
                                    C3501M c3501m4 = c3501m3;
                                    try {
                                        c3538m = c3538m;
                                        try {
                                            c3501m3.m16089a0(obj2, iM16101k0, interfaceC3511X3, c3501m4.m16114s(iM16086X), c3538m);
                                            objMo16720g = objMo16324f;
                                        } catch (C3547v.a unused) {
                                            objMo16720g = objMo16324f;
                                            try {
                                                if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                                    if (objMo16720g == null) {
                                                        objMo16720g = abstractC3525f0.mo16324f(obj2);
                                                    }
                                                    if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                        objM16108o2 = objMo16720g;
                                                        for (i9 = c3501m3.f15144k; i9 < c3501m3.f15145l; i9++) {
                                                            objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                        }
                                                        if (objM16108o2 == null) {
                                                            return;
                                                        }
                                                        abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                        return;
                                                    }
                                                } else if (!interfaceC3511X3.mo16158G()) {
                                                    objM16108o2 = objMo16720g;
                                                    for (i10 = c3501m3.f15144k; i10 < c3501m3.f15145l; i10++) {
                                                        objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                                    }
                                                    if (objM16108o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (C3547v.a unused2) {
                                        c3538m = c3538m;
                                        c3501m3 = c3501m4;
                                        interfaceC3511X3 = interfaceC3511X3;
                                    }
                                    c3538m2 = c3538m;
                                    break;
                                case 28:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16160I(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 29:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    abstractC3525f0 = abstractC3525f2;
                                    obj2 = obj3;
                                    c3501m2 = c3501m3;
                                    try {
                                        try {
                                            interfaceC3511X2.mo16172g(c3501m2.f15147n.mo16819c(obj2, m16080R(iM16101k0)));
                                            c3501m3 = c3501m2;
                                            objMo16720g = objMo16324f;
                                        } catch (C3547v.a unused3) {
                                            c3501m3 = c3501m2;
                                            objMo16720g = objMo16324f;
                                            interfaceC3511X3 = interfaceC3511X2;
                                            if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                                if (objMo16720g == null) {
                                                    objMo16720g = abstractC3525f0.mo16324f(obj2);
                                                }
                                                if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                    objM16108o2 = objMo16720g;
                                                    while (i9 < c3501m3.f15145l) {
                                                        objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                    }
                                                    if (objM16108o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3511X3.mo16158G()) {
                                                objM16108o2 = objMo16720g;
                                                while (i10 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        }
                                        c3538m2 = c3538m;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        c3501m3 = c3501m2;
                                        objMo16720g = objMo16324f;
                                        i8 = c3501m3.f15144k;
                                        objM16108o = objMo16720g;
                                        while (i8 < c3501m3.f15145l) {
                                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                            i8++;
                                            c3501m3 = this;
                                        }
                                        abstractC3525f1 = abstractC3525f0;
                                        if (objM16108o != null) {
                                            abstractC3525f1.mo16332o(obj2, objM16108o);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 30:
                                    c3501m2 = c3501m3;
                                    obj2 = obj3;
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    try {
                                        List listMo16819c = c3501m2.f15147n.mo16819c(obj2, m16080R(iM16101k0));
                                        interfaceC3511X2.mo16182q(listMo16819c);
                                        c3501m2.m16112q(iM16086X);
                                        obj4 = obj2;
                                        try {
                                            objMo16720g = AbstractC3515a0.m16253z(obj4, iMo16191z, listMo16819c, null, objMo16720g, abstractC3525f0);
                                            c3538m = c3538m;
                                            c3501m3 = c3501m2;
                                        } catch (C3547v.a unused4) {
                                            abstractC3525f0 = abstractC3525f0;
                                            obj2 = obj4;
                                            c3501m3 = c3501m2;
                                            interfaceC3511X3 = interfaceC3511X2;
                                            if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                                if (objMo16720g == null) {
                                                    objMo16720g = abstractC3525f0.mo16324f(obj2);
                                                }
                                                if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                    objM16108o2 = objMo16720g;
                                                    while (i9 < c3501m3.f15145l) {
                                                        objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                    }
                                                    if (objM16108o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3511X3.mo16158G()) {
                                                objM16108o2 = objMo16720g;
                                                while (i10 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            obj2 = obj4;
                                            abstractC3525f0 = abstractC3525f0;
                                            c3501m3 = c3501m2;
                                            i8 = c3501m3.f15144k;
                                            objM16108o = objMo16720g;
                                            while (i8 < c3501m3.f15145l) {
                                                objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                                i8++;
                                                c3501m3 = this;
                                            }
                                            abstractC3525f1 = abstractC3525f0;
                                            if (objM16108o != null) {
                                                abstractC3525f1.mo16332o(obj2, objM16108o);
                                            }
                                            throw th;
                                        }
                                        break;
                                    } catch (C3547v.a unused5) {
                                        c3501m3 = c3501m2;
                                        interfaceC3511X3 = interfaceC3511X2;
                                        if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                            if (objMo16720g == null) {
                                                objMo16720g = abstractC3525f0.mo16324f(obj2);
                                            }
                                            if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                objM16108o2 = objMo16720g;
                                                while (i9 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } else if (!interfaceC3511X3.mo16158G()) {
                                            objM16108o2 = objMo16720g;
                                            while (i10 < c3501m3.f15145l) {
                                                objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                            }
                                            if (objM16108o2 == null) {
                                                return;
                                            }
                                            abstractC3525f0.mo16332o(obj2, objM16108o2);
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        abstractC3525f0 = abstractC3525f0;
                                    }
                                    c3538m2 = c3538m;
                                    break;
                                case 31:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16170e(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 32:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16179n(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 33:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16167b(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 34:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16171f(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 35:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16161J(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 36:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16155D(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 37:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16178m(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 38:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16176k(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 39:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16181p(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 40:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16165N(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 41:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16186u(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 42:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    interfaceC3511X2.mo16189x(c3501m2.f15147n.mo16819c(obj3, m16080R(iM16101k0)));
                                    objMo16324f = objMo16720g;
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 43:
                                    interfaceC3511X2 = interfaceC3511X3;
                                    obj2 = obj3;
                                    objMo16720g = objMo16324f;
                                    c3501m2 = c3501m3;
                                    try {
                                        interfaceC3511X2.mo16172g(c3501m2.f15147n.mo16819c(obj2, m16080R(iM16101k0)));
                                        objMo16324f = objMo16720g;
                                        c3501m3 = c3501m2;
                                        objMo16720g = objMo16324f;
                                    } catch (C3547v.a unused6) {
                                        c3501m3 = c3501m2;
                                        interfaceC3511X3 = interfaceC3511X2;
                                        if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                            if (objMo16720g == null) {
                                                objMo16720g = abstractC3525f0.mo16324f(obj2);
                                            }
                                            if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                objM16108o2 = objMo16720g;
                                                while (i9 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } else if (!interfaceC3511X3.mo16158G()) {
                                            objM16108o2 = objMo16720g;
                                            while (i10 < c3501m3.f15145l) {
                                                objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                            }
                                            if (objM16108o2 == null) {
                                                return;
                                            }
                                            abstractC3525f0.mo16332o(obj2, objM16108o2);
                                            return;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        abstractC3525f0 = abstractC3525f0;
                                        c3501m3 = c3501m2;
                                        i8 = c3501m3.f15144k;
                                        objM16108o = objMo16720g;
                                        while (i8 < c3501m3.f15145l) {
                                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                            i8++;
                                            c3501m3 = this;
                                        }
                                        abstractC3525f1 = abstractC3525f0;
                                        if (objM16108o != null) {
                                            abstractC3525f1.mo16332o(obj2, objM16108o);
                                        }
                                        throw th;
                                    }
                                    c3538m2 = c3538m;
                                    break;
                                case 44:
                                    c3501m2 = c3501m3;
                                    obj4 = obj3;
                                    interfaceC3511X2 = interfaceC3511X3;
                                    try {
                                        List listMo16819c2 = c3501m2.f15147n.mo16819c(obj4, m16080R(iM16101k0));
                                        interfaceC3511X2.mo16182q(listMo16819c2);
                                        c3501m2.m16112q(iM16086X);
                                        objMo16720g = objMo16324f;
                                        try {
                                            objMo16720g = AbstractC3515a0.m16253z(obj4, iMo16191z, listMo16819c2, null, objMo16720g, abstractC3525f2);
                                            c3538m = c3538m;
                                            c3501m3 = c3501m2;
                                        } catch (C3547v.a unused7) {
                                            abstractC3525f0 = abstractC3525f0;
                                            obj2 = obj4;
                                            c3501m3 = c3501m2;
                                            interfaceC3511X3 = interfaceC3511X2;
                                            if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                                if (objMo16720g == null) {
                                                    objMo16720g = abstractC3525f0.mo16324f(obj2);
                                                }
                                                if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                    objM16108o2 = objMo16720g;
                                                    while (i9 < c3501m3.f15145l) {
                                                        objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                    }
                                                    if (objM16108o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3511X3.mo16158G()) {
                                                objM16108o2 = objMo16720g;
                                                while (i10 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj4;
                                            abstractC3525f0 = abstractC3525f0;
                                            c3501m3 = c3501m2;
                                            i8 = c3501m3.f15144k;
                                            objM16108o = objMo16720g;
                                            while (i8 < c3501m3.f15145l) {
                                                objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                                i8++;
                                                c3501m3 = this;
                                            }
                                            abstractC3525f1 = abstractC3525f0;
                                            if (objM16108o != null) {
                                                abstractC3525f1.mo16332o(obj2, objM16108o);
                                            }
                                            throw th;
                                        }
                                    } catch (C3547v.a unused8) {
                                        objMo16720g = objMo16324f;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        obj2 = obj4;
                                        objMo16720g = objMo16324f;
                                    }
                                    c3538m2 = c3538m;
                                    break;
                                case 45:
                                    c3501m2 = c3501m3;
                                    obj5 = obj3;
                                    interfaceC3511X2 = interfaceC3511X3;
                                    interfaceC3511X2.mo16170e(c3501m2.f15147n.mo16819c(obj5, m16080R(iM16101k0)));
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 46:
                                    c3501m2 = c3501m3;
                                    obj5 = obj3;
                                    interfaceC3511X2 = interfaceC3511X3;
                                    interfaceC3511X2.mo16179n(c3501m2.f15147n.mo16819c(obj5, m16080R(iM16101k0)));
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 47:
                                    c3501m2 = c3501m3;
                                    obj5 = obj3;
                                    interfaceC3511X2 = interfaceC3511X3;
                                    interfaceC3511X2.mo16167b(c3501m2.f15147n.mo16819c(obj5, m16080R(iM16101k0)));
                                    c3501m3 = c3501m2;
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 48:
                                    c3501m2 = c3501m3;
                                    obj5 = obj3;
                                    interfaceC3511X2 = interfaceC3511X3;
                                    abstractC3525f0 = abstractC3525f2;
                                    try {
                                        interfaceC3511X2.mo16171f(c3501m2.f15147n.mo16819c(obj5, m16080R(iM16101k0)));
                                        c3501m3 = c3501m2;
                                        objMo16720g = objMo16324f;
                                    } catch (C3547v.a unused9) {
                                        obj2 = obj5;
                                        c3501m3 = c3501m2;
                                        objMo16720g = objMo16324f;
                                        interfaceC3511X3 = interfaceC3511X2;
                                        if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                            if (objMo16720g == null) {
                                                objMo16720g = abstractC3525f0.mo16324f(obj2);
                                            }
                                            if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                objM16108o2 = objMo16720g;
                                                while (i9 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } else if (!interfaceC3511X3.mo16158G()) {
                                            objM16108o2 = objMo16720g;
                                            while (i10 < c3501m3.f15145l) {
                                                objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                            }
                                            if (objM16108o2 == null) {
                                                return;
                                            }
                                            abstractC3525f0.mo16332o(obj2, objM16108o2);
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj5;
                                        c3501m3 = c3501m2;
                                        objMo16720g = objMo16324f;
                                        i8 = c3501m3.f15144k;
                                        objM16108o = objMo16720g;
                                        while (i8 < c3501m3.f15145l) {
                                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                            i8++;
                                            c3501m3 = this;
                                        }
                                        abstractC3525f1 = abstractC3525f0;
                                        if (objM16108o != null) {
                                            abstractC3525f1.mo16332o(obj2, objM16108o);
                                        }
                                        throw th;
                                    }
                                    c3538m2 = c3538m;
                                    break;
                                case 49:
                                    abstractC3525f0 = abstractC3525f2;
                                    try {
                                        obj2 = obj;
                                        try {
                                            c3501m3.m16088Z(obj2, m16080R(iM16101k0), interfaceC3511X, c3501m3.m16114s(iM16086X), c3538m);
                                            c3501m2 = c3501m3;
                                            obj5 = obj2;
                                            interfaceC3511X2 = interfaceC3511X;
                                            c3501m3 = c3501m2;
                                            objMo16720g = objMo16324f;
                                        } catch (C3547v.a unused10) {
                                            c3538m = c3538m;
                                            interfaceC3511X3 = interfaceC3511X;
                                            objMo16720g = objMo16324f;
                                            if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                                if (objMo16720g == null) {
                                                    objMo16720g = abstractC3525f0.mo16324f(obj2);
                                                }
                                                if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                    objM16108o2 = objMo16720g;
                                                    while (i9 < c3501m3.f15145l) {
                                                        objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                    }
                                                    if (objM16108o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3511X3.mo16158G()) {
                                                objM16108o2 = objMo16720g;
                                                while (i10 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            c3501m2 = c3501m3;
                                            c3501m3 = c3501m2;
                                            objMo16720g = objMo16324f;
                                            i8 = c3501m3.f15144k;
                                            objM16108o = objMo16720g;
                                            while (i8 < c3501m3.f15145l) {
                                                objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                                i8++;
                                                c3501m3 = this;
                                            }
                                            abstractC3525f1 = abstractC3525f0;
                                            if (objM16108o != null) {
                                                abstractC3525f1.mo16332o(obj2, objM16108o);
                                            }
                                            throw th;
                                        }
                                        c3538m2 = c3538m;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        c3501m2 = c3501m3;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        c3501m3 = c3501m2;
                                        objMo16720g = objMo16324f;
                                        i8 = c3501m3.f15144k;
                                        objM16108o = objMo16720g;
                                        while (i8 < c3501m3.f15145l) {
                                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                            i8++;
                                            c3501m3 = this;
                                        }
                                        abstractC3525f1 = abstractC3525f0;
                                        if (objM16108o != null) {
                                            abstractC3525f1.mo16332o(obj2, objM16108o);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    abstractC3525f0 = abstractC3525f2;
                                    try {
                                        try {
                                            c3501m3.m16070H(obj3, iM16086X, c3501m3.m16113r(iM16086X), c3538m, interfaceC3511X);
                                            c3538m = c3538m;
                                            objMo16720g = objMo16324f;
                                        } catch (C3547v.a unused11) {
                                            obj2 = obj;
                                            interfaceC3511X3 = interfaceC3511X;
                                            c3538m = c3538m;
                                            objMo16720g = objMo16324f;
                                            if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                                if (objMo16720g == null) {
                                                    objMo16720g = abstractC3525f0.mo16324f(obj2);
                                                }
                                                if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                    objM16108o2 = objMo16720g;
                                                    while (i9 < c3501m3.f15145l) {
                                                        objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                    }
                                                    if (objM16108o2 == null) {
                                                        return;
                                                    }
                                                    abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                    return;
                                                }
                                            } else if (!interfaceC3511X3.mo16158G()) {
                                                objM16108o2 = objMo16720g;
                                                while (i10 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        }
                                        c3538m2 = c3538m;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        obj2 = obj;
                                    }
                                    break;
                                case 51:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Double.valueOf(interfaceC3511X3.readDouble()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 52:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Float.valueOf(interfaceC3511X3.readFloat()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 53:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Long.valueOf(interfaceC3511X3.mo16163L()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 54:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Long.valueOf(interfaceC3511X3.mo16168c()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 55:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Integer.valueOf(interfaceC3511X3.mo16156E()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 56:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Long.valueOf(interfaceC3511X3.mo16169d()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 57:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Integer.valueOf(interfaceC3511X3.mo16173h()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 58:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Boolean.valueOf(interfaceC3511X3.mo16174i()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 59:
                                    c3501m3.m16090b0(obj3, iM16101k0, interfaceC3511X3);
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 60:
                                    InterfaceC3498J interfaceC3498J3 = (InterfaceC3498J) c3501m3.m16075M(obj3, iMo16191z, iM16086X);
                                    interfaceC3511X3.mo16180o(interfaceC3498J3, c3501m3.m16114s(iM16086X), c3538m);
                                    c3501m3.m16097i0(obj3, iMo16191z, iM16086X, interfaceC3498J3);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 61:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), interfaceC3511X3.mo16154C());
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 62:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Integer.valueOf(interfaceC3511X3.mo16177l()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 63:
                                    int iMo16184s2 = interfaceC3511X3.mo16184s();
                                    c3501m3.m16112q(iM16086X);
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Integer.valueOf(iMo16184s2));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 64:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Integer.valueOf(interfaceC3511X3.mo16159H()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 65:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Long.valueOf(interfaceC3511X3.mo16175j()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 66:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Integer.valueOf(interfaceC3511X3.mo16187v()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 67:
                                    AbstractC3531i0.m16570O(obj3, m16080R(iM16101k0), Long.valueOf(interfaceC3511X3.mo16188w()));
                                    c3501m3.m16094f0(obj3, iMo16191z, iM16086X);
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                case 68:
                                    abstractC3525f0 = abstractC3525f2;
                                    try {
                                        InterfaceC3498J interfaceC3498J4 = (InterfaceC3498J) c3501m3.m16075M(obj3, iMo16191z, iM16086X);
                                        interfaceC3511X3.mo16185t(interfaceC3498J4, c3501m3.m16114s(iM16086X), c3538m);
                                        c3501m3.m16097i0(obj3, iMo16191z, iM16086X, interfaceC3498J4);
                                        objMo16720g = objMo16324f;
                                    } catch (C3547v.a unused12) {
                                        obj2 = obj3;
                                        objMo16720g = objMo16324f;
                                        if (abstractC3525f0.mo16334q(interfaceC3511X3)) {
                                            if (objMo16720g == null) {
                                                objMo16720g = abstractC3525f0.mo16324f(obj2);
                                            }
                                            if (!abstractC3525f0.m16330m(objMo16720g, interfaceC3511X3, 0)) {
                                                objM16108o2 = objMo16720g;
                                                while (i9 < c3501m3.f15145l) {
                                                    objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i9], objM16108o2, abstractC3525f0, obj);
                                                }
                                                if (objM16108o2 == null) {
                                                    return;
                                                }
                                                abstractC3525f0.mo16332o(obj2, objM16108o2);
                                                return;
                                            }
                                        } else if (!interfaceC3511X3.mo16158G()) {
                                            objM16108o2 = objMo16720g;
                                            while (i10 < c3501m3.f15145l) {
                                                objM16108o2 = c3501m3.m16108o(obj2, c3501m3.f15143j[i10], objM16108o2, abstractC3525f0, obj);
                                            }
                                            if (objM16108o2 == null) {
                                                return;
                                            }
                                            abstractC3525f0.mo16332o(obj2, objM16108o2);
                                            return;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj3;
                                        objMo16720g = objMo16324f;
                                        i8 = c3501m3.f15144k;
                                        objM16108o = objMo16720g;
                                        while (i8 < c3501m3.f15145l) {
                                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                            i8++;
                                            c3501m3 = this;
                                        }
                                        abstractC3525f1 = abstractC3525f0;
                                        if (objM16108o != null) {
                                            abstractC3525f1.mo16332o(obj2, objM16108o);
                                        }
                                        throw th;
                                    }
                                    c3538m2 = c3538m;
                                    break;
                                default:
                                    if (objMo16324f == null) {
                                        objMo16324f = abstractC3525f2.mo16324f(obj3);
                                    }
                                    if (!abstractC3525f2.m16330m(objMo16324f, interfaceC3511X3, 0)) {
                                        Object objM16108o3 = objMo16324f;
                                        for (int i11 = c3501m3.f15144k; i11 < c3501m3.f15145l; i11++) {
                                            objM16108o3 = c3501m3.m16108o(obj3, c3501m3.f15143j[i11], objM16108o3, abstractC3525f2, obj);
                                        }
                                        if (objM16108o3 != null) {
                                            abstractC3525f2.mo16332o(obj3, objM16108o3);
                                            return;
                                        }
                                        return;
                                    }
                                    objMo16720g = objMo16324f;
                                    c3538m2 = c3538m;
                                    break;
                                    break;
                            }
                        } catch (C3547v.a unused13) {
                            abstractC3525f0 = abstractC3525f2;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        abstractC3525f0 = abstractC3525f2;
                        obj2 = obj3;
                        objMo16720g = objMo16324f;
                        i8 = c3501m3.f15144k;
                        objM16108o = objMo16720g;
                        while (i8 < c3501m3.f15145l) {
                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                            i8++;
                            c3501m3 = this;
                        }
                        abstractC3525f1 = abstractC3525f0;
                        if (objM16108o != null) {
                            abstractC3525f1.mo16332o(obj2, objM16108o);
                        }
                        throw th;
                    }
                } else {
                    if (iMo16191z == Integer.MAX_VALUE) {
                        int i12 = c3501m3.f15144k;
                        Object objM16108o4 = objMo16720g;
                        while (i12 < c3501m3.f15145l) {
                            objM16108o4 = c3501m3.m16108o(obj, c3501m3.f15143j[i12], objM16108o4, abstractC3525f0, obj);
                            i12++;
                            c3501m3 = c3501m3;
                        }
                        if (objM16108o4 != null) {
                            abstractC3525f0.mo16332o(obj, objM16108o4);
                        }
                        return;
                    }
                    c3501m = c3501m3;
                    try {
                        if (c3501m.f15139f) {
                            abstractC3539n2 = abstractC3539n;
                            objMo16715b = abstractC3539n2.mo16715b(c3538m2, c3501m.f15138e, iMo16191z);
                        } else {
                            abstractC3539n2 = abstractC3539n;
                            objMo16715b = null;
                        }
                        if (objMo16715b != null) {
                            if (c3542qMo16717d == null) {
                                try {
                                    c3542qMo16717d = abstractC3539n.mo16717d(obj);
                                } catch (Throwable th15) {
                                    th = th15;
                                    obj2 = obj;
                                    abstractC3525f0 = abstractC3525f0;
                                    c3501m3 = c3501m;
                                }
                            }
                            Object obj6 = objMo16720g;
                            C3542q c3542q = c3542qMo16717d;
                            try {
                                c3542qMo16717d = c3542q;
                                objMo16720g = abstractC3539n2.mo16720g(obj, interfaceC3511X, objMo16715b, c3538m2, c3542q, obj6, abstractC3525f0);
                                c3538m2 = c3538m2;
                                c3501m3 = c3501m;
                            } catch (Throwable th16) {
                                th = th16;
                                obj2 = obj;
                                objMo16324f = obj6;
                                abstractC3525f3 = abstractC3525f0;
                                abstractC3525f0 = abstractC3525f3;
                                c3501m3 = c3501m;
                                objMo16720g = objMo16324f;
                                i8 = c3501m3.f15144k;
                                objM16108o = objMo16720g;
                                while (i8 < c3501m3.f15145l) {
                                    objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                    i8++;
                                    c3501m3 = this;
                                }
                                abstractC3525f1 = abstractC3525f0;
                                if (objM16108o != null) {
                                    abstractC3525f1.mo16332o(obj2, objM16108o);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objMo16324f = objMo16720g;
                            abstractC3525f3 = abstractC3525f0;
                            C3538m c3538m3 = c3538m2;
                            try {
                                if (abstractC3525f3.mo16334q(interfaceC3511X)) {
                                    try {
                                        if (!interfaceC3511X.mo16158G()) {
                                        }
                                        c3538m2 = c3538m3;
                                        c3501m3 = c3501m;
                                        objMo16720g = objMo16324f;
                                    } catch (Throwable th17) {
                                        th = th17;
                                        abstractC3525f0 = abstractC3525f3;
                                        c3501m3 = c3501m;
                                        objMo16720g = objMo16324f;
                                        i8 = c3501m3.f15144k;
                                        objM16108o = objMo16720g;
                                        while (i8 < c3501m3.f15145l) {
                                            objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                                            i8++;
                                            c3501m3 = this;
                                        }
                                        abstractC3525f1 = abstractC3525f0;
                                        if (objM16108o != null) {
                                            abstractC3525f1.mo16332o(obj2, objM16108o);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objMo16324f == null) {
                                        objMo16324f = abstractC3525f3.mo16324f(obj2);
                                    }
                                    if (!abstractC3525f3.m16330m(objMo16324f, interfaceC3511X, 0)) {
                                    }
                                    c3538m2 = c3538m3;
                                    c3501m3 = c3501m;
                                    objMo16720g = objMo16324f;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                c3501m3 = c3501m;
                                abstractC3525f0 = abstractC3525f3;
                            }
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        obj3 = obj;
                        objMo16324f = objMo16720g;
                        abstractC3525f2 = abstractC3525f0;
                        c3501m3 = c3501m;
                        abstractC3525f0 = abstractC3525f2;
                        obj2 = obj3;
                    }
                }
                objMo16720g = objMo16324f;
            } catch (Throwable th20) {
                th = th20;
                abstractC3525f0 = abstractC3525f0;
                obj2 = obj;
            }
            i8 = c3501m3.f15144k;
            objM16108o = objMo16720g;
            while (i8 < c3501m3.f15145l) {
                objM16108o = c3501m3.m16108o(obj2, c3501m3.f15143j[i8], objM16108o, abstractC3525f0, obj);
                i8++;
                c3501m3 = this;
            }
            abstractC3525f1 = abstractC3525f0;
            if (objM16108o != null) {
                abstractC3525f1.mo16332o(obj2, objM16108o);
            }
            throw th;
        }
        Object objM16108o5 = objMo16324f;
        for (int i13 = c3501m.f15144k; i13 < c3501m.f15145l; i13++) {
            objM16108o5 = c3501m.m16108o(obj2, c3501m.f15143j[i13], objM16108o5, abstractC3525f3, obj);
        }
        if (objM16108o5 != null) {
            abstractC3525f3.mo16332o(obj2, objM16108o5);
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m16070H(Object obj, int i8, Object obj2, C3538m c3538m, InterfaceC3511X interfaceC3511X) {
        long jM16080R = m16080R(m16101k0(i8));
        Object objM16598z = AbstractC3531i0.m16598z(obj, jM16080R);
        if (objM16598z == null) {
            objM16598z = this.f15150q.mo16040e(obj2);
            AbstractC3531i0.m16570O(obj, jM16080R, objM16598z);
        } else if (this.f15150q.mo16042g(objM16598z)) {
            Object objMo16040e = this.f15150q.mo16040e(obj2);
            this.f15150q.mo16036a(objMo16040e, objM16598z);
            AbstractC3531i0.m16570O(obj, jM16080R, objMo16040e);
            objM16598z = objMo16040e;
        }
        interfaceC3511X.mo16183r(this.f15150q.mo16039d(objM16598z), this.f15150q.mo16038c(obj2), c3538m);
    }

    /* JADX INFO: renamed from: I */
    private void m16071I(Object obj, Object obj2, int i8) {
        if (m16118w(obj2, i8)) {
            long jM16080R = m16080R(m16101k0(i8));
            Unsafe unsafe = f15133s;
            Object object = unsafe.getObject(obj2, jM16080R);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m16079Q(i8) + " is present but null: " + obj2);
            }
            InterfaceC3512Y interfaceC3512YM16114s = m16114s(i8);
            if (!m16118w(obj, i8)) {
                if (m16064B(object)) {
                    Object objMo16129h = interfaceC3512YM16114s.mo16129h();
                    interfaceC3512YM16114s.mo16122a(objMo16129h, object);
                    unsafe.putObject(obj, jM16080R, objMo16129h);
                } else {
                    unsafe.putObject(obj, jM16080R, object);
                }
                m16093e0(obj, i8);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM16080R);
            if (!m16064B(object2)) {
                Object objMo16129h2 = interfaceC3512YM16114s.mo16129h();
                interfaceC3512YM16114s.mo16122a(objMo16129h2, object2);
                unsafe.putObject(obj, jM16080R, objMo16129h2);
                object2 = objMo16129h2;
            }
            interfaceC3512YM16114s.mo16122a(object2, object);
        }
    }

    /* JADX INFO: renamed from: J */
    private void m16072J(Object obj, Object obj2, int i8) {
        int iM16079Q = m16079Q(i8);
        if (m16066D(obj2, iM16079Q, i8)) {
            long jM16080R = m16080R(m16101k0(i8));
            Unsafe unsafe = f15133s;
            Object object = unsafe.getObject(obj2, jM16080R);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + m16079Q(i8) + " is present but null: " + obj2);
            }
            InterfaceC3512Y interfaceC3512YM16114s = m16114s(i8);
            if (!m16066D(obj, iM16079Q, i8)) {
                if (m16064B(object)) {
                    Object objMo16129h = interfaceC3512YM16114s.mo16129h();
                    interfaceC3512YM16114s.mo16122a(objMo16129h, object);
                    unsafe.putObject(obj, jM16080R, objMo16129h);
                } else {
                    unsafe.putObject(obj, jM16080R, object);
                }
                m16094f0(obj, iM16079Q, i8);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM16080R);
            if (!m16064B(object2)) {
                Object objMo16129h2 = interfaceC3512YM16114s.mo16129h();
                interfaceC3512YM16114s.mo16122a(objMo16129h2, object2);
                unsafe.putObject(obj, jM16080R, objMo16129h2);
                object2 = objMo16129h2;
            }
            interfaceC3512YM16114s.mo16122a(object2, object);
        }
    }

    /* JADX INFO: renamed from: K */
    private void m16073K(Object obj, Object obj2, int i8) {
        int iM16101k0 = m16101k0(i8);
        long jM16080R = m16080R(iM16101k0);
        int iM16079Q = m16079Q(i8);
        switch (m16099j0(iM16101k0)) {
            case 0:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16566K(obj, jM16080R, AbstractC3531i0.m16593u(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 1:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16567L(obj, jM16080R, AbstractC3531i0.m16594v(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 2:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16569N(obj, jM16080R, AbstractC3531i0.m16596x(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 3:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16569N(obj, jM16080R, AbstractC3531i0.m16596x(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 4:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16568M(obj, jM16080R, AbstractC3531i0.m16595w(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 5:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16569N(obj, jM16080R, AbstractC3531i0.m16596x(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 6:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16568M(obj, jM16080R, AbstractC3531i0.m16595w(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 7:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16560E(obj, jM16080R, AbstractC3531i0.m16588p(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 8:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16570O(obj, jM16080R, AbstractC3531i0.m16598z(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                m16071I(obj, obj2, i8);
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16570O(obj, jM16080R, AbstractC3531i0.m16598z(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16568M(obj, jM16080R, AbstractC3531i0.m16595w(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16568M(obj, jM16080R, AbstractC3531i0.m16595w(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 13:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16568M(obj, jM16080R, AbstractC3531i0.m16595w(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 14:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16569N(obj, jM16080R, AbstractC3531i0.m16596x(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 15:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16568M(obj, jM16080R, AbstractC3531i0.m16595w(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 16:
                if (m16118w(obj2, i8)) {
                    AbstractC3531i0.m16569N(obj, jM16080R, AbstractC3531i0.m16596x(obj2, jM16080R));
                    m16093e0(obj, i8);
                }
                break;
            case 17:
                m16071I(obj, obj2, i8);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f15147n.mo16817a(obj, obj2, jM16080R);
                break;
            case 50:
                AbstractC3515a0.m16203E(this.f15150q, obj, obj2, jM16080R);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (m16066D(obj2, iM16079Q, i8)) {
                    AbstractC3531i0.m16570O(obj, jM16080R, AbstractC3531i0.m16598z(obj2, jM16080R));
                    m16094f0(obj, iM16079Q, i8);
                }
                break;
            case 60:
                m16072J(obj, obj2, i8);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (m16066D(obj2, iM16079Q, i8)) {
                    AbstractC3531i0.m16570O(obj, jM16080R, AbstractC3531i0.m16598z(obj2, jM16080R));
                    m16094f0(obj, iM16079Q, i8);
                }
                break;
            case 68:
                m16072J(obj, obj2, i8);
                break;
        }
    }

    /* JADX INFO: renamed from: L */
    private Object m16074L(Object obj, int i8) {
        InterfaceC3512Y interfaceC3512YM16114s = m16114s(i8);
        long jM16080R = m16080R(m16101k0(i8));
        if (!m16118w(obj, i8)) {
            return interfaceC3512YM16114s.mo16129h();
        }
        Object object = f15133s.getObject(obj, jM16080R);
        if (m16064B(object)) {
            return object;
        }
        Object objMo16129h = interfaceC3512YM16114s.mo16129h();
        if (object != null) {
            interfaceC3512YM16114s.mo16122a(objMo16129h, object);
        }
        return objMo16129h;
    }

    /* JADX INFO: renamed from: M */
    private Object m16075M(Object obj, int i8, int i9) {
        InterfaceC3512Y interfaceC3512YM16114s = m16114s(i9);
        if (!m16066D(obj, i8, i9)) {
            return interfaceC3512YM16114s.mo16129h();
        }
        Object object = f15133s.getObject(obj, m16080R(m16101k0(i9)));
        if (m16064B(object)) {
            return object;
        }
        Object objMo16129h = interfaceC3512YM16114s.mo16129h();
        if (object != null) {
            interfaceC3512YM16114s.mo16122a(objMo16129h, object);
        }
        return objMo16129h;
    }

    /* JADX INFO: renamed from: N */
    static C3501M m16076N(Class cls, InterfaceC3496H interfaceC3496H, InterfaceC3503O interfaceC3503O, InterfaceC3550y interfaceC3550y, AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, InterfaceC3493E interfaceC3493E) {
        if (interfaceC3496H instanceof C3510W) {
            return m16078P((C3510W) interfaceC3496H, interfaceC3503O, interfaceC3550y, abstractC3525f0, abstractC3539n, interfaceC3493E);
        }
        AbstractC3307b.m14783a(interfaceC3496H);
        return m16077O(null, interfaceC3503O, interfaceC3550y, abstractC3525f0, abstractC3539n, interfaceC3493E);
    }

    /* JADX INFO: renamed from: O */
    static C3501M m16077O(AbstractC3519c0 abstractC3519c0, InterfaceC3503O interfaceC3503O, InterfaceC3550y interfaceC3550y, AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, InterfaceC3493E interfaceC3493E) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:122:0x0254  */
    /* JADX WARN: Code duplicated, block: B:125:0x026b  */
    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0326  */
    /* JADX WARN: Code duplicated, block: B:180:0x0375  */
    /* JADX WARN: Code duplicated, block: B:183:0x0383  */
    /* JADX INFO: renamed from: P */
    static C3501M m16078P(C3510W c3510w, InterfaceC3503O interfaceC3503O, InterfaceC3550y interfaceC3550y, AbstractC3525f0 abstractC3525f0, AbstractC3539n abstractC3539n, InterfaceC3493E interfaceC3493E) {
        int i8;
        int iCharAt;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        int i15;
        char cCharAt;
        int i16;
        char cCharAt2;
        int i17;
        char cCharAt3;
        int i18;
        char cCharAt4;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        char cCharAt7;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int i26;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i27;
        int i28;
        int iObjectFieldOffset3;
        int i29;
        Field fieldM16092d0;
        char cCharAt9;
        int i30;
        int i31;
        int i32;
        Object obj;
        Field fieldM16092d1;
        int i33;
        Object obj2;
        Field fieldM16092d2;
        int i34;
        char cCharAt10;
        int i35;
        char cCharAt11;
        int i36;
        char cCharAt12;
        int i37;
        char cCharAt13;
        String strM16151e = c3510w.m16151e();
        int length = strM16151e.length();
        char c9 = 55296;
        if (strM16151e.charAt(0) >= 55296) {
            int i38 = 1;
            while (true) {
                i8 = i38 + 1;
                if (strM16151e.charAt(i38) < 55296) {
                    break;
                }
                i38 = i8;
            }
        } else {
            i8 = 1;
        }
        int i39 = i8 + 1;
        int iCharAt2 = strM16151e.charAt(i8);
        if (iCharAt2 >= 55296) {
            int i40 = iCharAt2 & 8191;
            int i41 = 13;
            while (true) {
                i37 = i39 + 1;
                cCharAt13 = strM16151e.charAt(i39);
                if (cCharAt13 < 55296) {
                    break;
                }
                i40 |= (cCharAt13 & 8191) << i41;
                i41 += 13;
                i39 = i37;
            }
            iCharAt2 = i40 | (cCharAt13 << i41);
            i39 = i37;
        }
        if (iCharAt2 == 0) {
            i11 = 0;
            iCharAt = 0;
            i10 = 0;
            i14 = 0;
            i9 = 0;
            i13 = 0;
            iArr = f15132r;
            i12 = 0;
        } else {
            int i42 = i39 + 1;
            int iCharAt3 = strM16151e.charAt(i39);
            if (iCharAt3 >= 55296) {
                int i43 = iCharAt3 & 8191;
                int i44 = 13;
                while (true) {
                    i22 = i42 + 1;
                    cCharAt8 = strM16151e.charAt(i42);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt8 & 8191) << i44;
                    i44 += 13;
                    i42 = i22;
                }
                iCharAt3 = i43 | (cCharAt8 << i44);
                i42 = i22;
            }
            int i45 = i42 + 1;
            int iCharAt4 = strM16151e.charAt(i42);
            if (iCharAt4 >= 55296) {
                int i46 = iCharAt4 & 8191;
                int i47 = 13;
                while (true) {
                    i21 = i45 + 1;
                    cCharAt7 = strM16151e.charAt(i45);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i21;
                }
                iCharAt4 = i46 | (cCharAt7 << i47);
                i45 = i21;
            }
            int i48 = i45 + 1;
            int iCharAt5 = strM16151e.charAt(i45);
            if (iCharAt5 >= 55296) {
                int i49 = iCharAt5 & 8191;
                int i50 = 13;
                while (true) {
                    i20 = i48 + 1;
                    cCharAt6 = strM16151e.charAt(i48);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i20;
                }
                iCharAt5 = i49 | (cCharAt6 << i50);
                i48 = i20;
            }
            int i51 = i48 + 1;
            int iCharAt6 = strM16151e.charAt(i48);
            if (iCharAt6 >= 55296) {
                int i52 = iCharAt6 & 8191;
                int i53 = 13;
                while (true) {
                    i19 = i51 + 1;
                    cCharAt5 = strM16151e.charAt(i51);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i19;
                }
                iCharAt6 = i52 | (cCharAt5 << i53);
                i51 = i19;
            }
            int i54 = i51 + 1;
            iCharAt = strM16151e.charAt(i51);
            if (iCharAt >= 55296) {
                int i55 = iCharAt & 8191;
                int i56 = 13;
                while (true) {
                    i18 = i54 + 1;
                    cCharAt4 = strM16151e.charAt(i54);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i18;
                }
                iCharAt = i55 | (cCharAt4 << i56);
                i54 = i18;
            }
            int i57 = i54 + 1;
            int iCharAt7 = strM16151e.charAt(i54);
            if (iCharAt7 >= 55296) {
                int i58 = iCharAt7 & 8191;
                int i59 = 13;
                while (true) {
                    i17 = i57 + 1;
                    cCharAt3 = strM16151e.charAt(i57);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i17;
                }
                iCharAt7 = i58 | (cCharAt3 << i59);
                i57 = i17;
            }
            int i60 = i57 + 1;
            int iCharAt8 = strM16151e.charAt(i57);
            if (iCharAt8 >= 55296) {
                int i61 = iCharAt8 & 8191;
                int i62 = 13;
                while (true) {
                    i16 = i60 + 1;
                    cCharAt2 = strM16151e.charAt(i60);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i16;
                }
                iCharAt8 = i61 | (cCharAt2 << i62);
                i60 = i16;
            }
            int i63 = i60 + 1;
            int iCharAt9 = strM16151e.charAt(i60);
            if (iCharAt9 >= 55296) {
                int i64 = iCharAt9 & 8191;
                int i65 = 13;
                while (true) {
                    i15 = i63 + 1;
                    cCharAt = strM16151e.charAt(i63);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i64 |= (cCharAt & 8191) << i65;
                    i65 += 13;
                    i63 = i15;
                }
                iCharAt9 = i64 | (cCharAt << i65);
                i63 = i15;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i9 = (iCharAt3 * 2) + iCharAt4;
            int i66 = iCharAt7;
            i10 = iCharAt5;
            i11 = i66;
            i12 = iCharAt3;
            iArr = iArr2;
            i13 = iCharAt9;
            i39 = i63;
            i14 = iCharAt6;
        }
        Unsafe unsafe = f15133s;
        Object[] objArrM16150d = c3510w.m16150d();
        Class<?> cls = c3510w.mo16050b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i67 = i13 + i11;
        int i68 = i67;
        int i69 = i13;
        int i70 = 0;
        int i71 = 0;
        while (i39 < length) {
            int i72 = i39 + 1;
            int iCharAt10 = strM16151e.charAt(i39);
            if (iCharAt10 >= c9) {
                int i73 = iCharAt10 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i36 = i74 + 1;
                    cCharAt12 = strM16151e.charAt(i74);
                    if (cCharAt12 < c9) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i36;
                }
                iCharAt10 = i73 | (cCharAt12 << i75);
                i23 = i36;
            } else {
                i23 = i72;
            }
            int i76 = i23 + 1;
            int iCharAt11 = strM16151e.charAt(i23);
            if (iCharAt11 >= c9) {
                int i77 = iCharAt11 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i35 = i78 + 1;
                    cCharAt11 = strM16151e.charAt(i78);
                    if (cCharAt11 < c9) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i35;
                }
                iCharAt11 = i77 | (cCharAt11 << i79);
                i24 = i35;
            } else {
                i24 = i76;
            }
            int i80 = iCharAt11 & 255;
            int i81 = length;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i70] = i71;
                i70++;
            }
            int[] iArr4 = iArr3;
            if (i80 >= 51) {
                int i82 = i24 + 1;
                int iCharAt12 = strM16151e.charAt(i24);
                char c10 = 55296;
                if (iCharAt12 >= 55296) {
                    int i83 = iCharAt12 & 8191;
                    int i84 = 13;
                    while (true) {
                        i34 = i82 + 1;
                        cCharAt10 = strM16151e.charAt(i82);
                        if (cCharAt10 < c10) {
                            break;
                        }
                        i83 |= (cCharAt10 & 8191) << i84;
                        i84 += 13;
                        i82 = i34;
                        c10 = 55296;
                    }
                    iCharAt12 = i83 | (cCharAt10 << i84);
                    i82 = i34;
                }
                int i85 = i80 - 51;
                int i86 = i82;
                if (i85 == 9 || i85 == 17) {
                    i31 = i9 + 1;
                    objArr[((i71 / 3) * 2) + 1] = objArrM16150d[i9];
                } else {
                    if (i85 == 12 && (c3510w.mo16051c().equals(EnumC3507T.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i31 = i9 + 1;
                        objArr[((i71 / 3) * 2) + 1] = objArrM16150d[i9];
                    }
                    i32 = iCharAt12 * 2;
                    obj = objArrM16150d[i32];
                    if (obj instanceof Field) {
                        fieldM16092d1 = (Field) obj;
                    } else {
                        fieldM16092d1 = m16092d0(cls, (String) obj);
                        objArrM16150d[i32] = fieldM16092d1;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM16092d1);
                    i33 = i32 + 1;
                    obj2 = objArrM16150d[i33];
                    if (obj2 instanceof Field) {
                        fieldM16092d2 = (Field) obj2;
                    } else {
                        fieldM16092d2 = m16092d0(cls, (String) obj2);
                        objArrM16150d[i33] = fieldM16092d2;
                    }
                    strM16151e = strM16151e;
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM16092d2);
                    i29 = iObjectFieldOffset4;
                    i28 = 0;
                    i25 = iCharAt10;
                    i39 = i86;
                }
                i9 = i31;
                i32 = iCharAt12 * 2;
                obj = objArrM16150d[i32];
                if (obj instanceof Field) {
                    fieldM16092d1 = (Field) obj;
                } else {
                    fieldM16092d1 = m16092d0(cls, (String) obj);
                    objArrM16150d[i32] = fieldM16092d1;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldM16092d1);
                i33 = i32 + 1;
                obj2 = objArrM16150d[i33];
                if (obj2 instanceof Field) {
                    fieldM16092d2 = (Field) obj2;
                } else {
                    fieldM16092d2 = m16092d0(cls, (String) obj2);
                    objArrM16150d[i33] = fieldM16092d2;
                }
                strM16151e = strM16151e;
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM16092d2);
                i29 = iObjectFieldOffset5;
                i28 = 0;
                i25 = iCharAt10;
                i39 = i86;
            } else {
                int i87 = i9 + 1;
                Field fieldM16092d3 = m16092d0(cls, (String) objArrM16150d[i9]);
                if (i80 == 9 || i80 == 17) {
                    i25 = iCharAt10;
                    objArr[((i71 / 3) * 2) + 1] = fieldM16092d3.getType();
                } else {
                    if (i80 == 27 || i80 == 49) {
                        i25 = iCharAt10;
                        i30 = i9 + 2;
                        objArr[((i71 / 3) * 2) + 1] = objArrM16150d[i87];
                    } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                        i25 = iCharAt10;
                        if (c3510w.mo16051c() == EnumC3507T.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i30 = i9 + 2;
                            objArr[((i71 / 3) * 2) + 1] = objArrM16150d[i87];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM16092d3);
                        if ((iCharAt11 & 4096) != 0 || i80 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i27 = i24;
                            i28 = 0;
                        } else {
                            int i88 = i24 + 1;
                            int iCharAt13 = strM16151e.charAt(i24);
                            if (iCharAt13 >= 55296) {
                                int i89 = iCharAt13 & 8191;
                                int i90 = 13;
                                while (true) {
                                    i27 = i88 + 1;
                                    cCharAt9 = strM16151e.charAt(i88);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i89 |= (cCharAt9 & 8191) << i90;
                                    i90 += 13;
                                    i88 = i27;
                                }
                                iCharAt13 = i89 | (cCharAt9 << i90);
                            } else {
                                i27 = i88;
                            }
                            int i91 = (i12 * 2) + (iCharAt13 / 32);
                            Object obj3 = objArrM16150d[i91];
                            if (obj3 instanceof Field) {
                                fieldM16092d0 = (Field) obj3;
                            } else {
                                fieldM16092d0 = m16092d0(cls, (String) obj3);
                                objArrM16150d[i91] = fieldM16092d0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM16092d0);
                            i28 = iCharAt13 % 32;
                        }
                        int i92 = iObjectFieldOffset2;
                        if (i80 >= 18 && i80 <= 49) {
                            iArr[i68] = iObjectFieldOffset;
                            i68++;
                        }
                        iObjectFieldOffset3 = i92;
                        i29 = iObjectFieldOffset;
                        i9 = i26;
                        i39 = i27;
                    } else {
                        if (i80 == 50) {
                            int i93 = i69 + 1;
                            iArr[i69] = i71;
                            int i94 = (i71 / 3) * 2;
                            int i95 = i9 + 2;
                            objArr[i94] = objArrM16150d[i87];
                            if ((iCharAt11 & 2048) != 0) {
                                i26 = i9 + 3;
                                objArr[i94 + 1] = objArrM16150d[i95];
                                i25 = iCharAt10;
                                i69 = i93;
                            } else {
                                i26 = i95;
                                i69 = i93;
                                i25 = iCharAt10;
                            }
                        } else {
                            i25 = iCharAt10;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM16092d3);
                        if ((iCharAt11 & 4096) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i27 = i24;
                            i28 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i27 = i24;
                            i28 = 0;
                        }
                        int i96 = iObjectFieldOffset2;
                        if (i80 >= 18) {
                            iArr[i68] = iObjectFieldOffset;
                            i68++;
                        }
                        iObjectFieldOffset3 = i96;
                        i29 = iObjectFieldOffset;
                        i9 = i26;
                        i39 = i27;
                    }
                    i26 = i30;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM16092d3);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i27 = i24;
                        i28 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i27 = i24;
                        i28 = 0;
                    }
                    int i97 = iObjectFieldOffset2;
                    if (i80 >= 18) {
                        iArr[i68] = iObjectFieldOffset;
                        i68++;
                    }
                    iObjectFieldOffset3 = i97;
                    i29 = iObjectFieldOffset;
                    i9 = i26;
                    i39 = i27;
                }
                i26 = i87;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM16092d3);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i27 = i24;
                    i28 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i27 = i24;
                    i28 = 0;
                }
                int i98 = iObjectFieldOffset2;
                if (i80 >= 18) {
                    iArr[i68] = iObjectFieldOffset;
                    i68++;
                }
                iObjectFieldOffset3 = i98;
                i29 = iObjectFieldOffset;
                i9 = i26;
                i39 = i27;
            }
            int i99 = i71 + 1;
            iArr4[i71] = i25;
            int i100 = i71 + 2;
            int i101 = iObjectFieldOffset3;
            iArr4[i99] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i80 << 20) | i29;
            i71 += 3;
            iArr4[i100] = (i28 << 20) | i101;
            length = i81;
            iArr3 = iArr4;
            strM16151e = strM16151e;
            c9 = 55296;
        }
        return new C3501M(iArr3, objArr, i10, i14, c3510w.mo16050b(), c3510w.mo16051c(), false, iArr, i13, i67, interfaceC3503O, interfaceC3550y, abstractC3525f0, abstractC3539n, interfaceC3493E);
    }

    /* JADX INFO: renamed from: Q */
    private int m16079Q(int i8) {
        return this.f15134a[i8];
    }

    /* JADX INFO: renamed from: R */
    private static long m16080R(int i8) {
        return i8 & 1048575;
    }

    /* JADX INFO: renamed from: S */
    private static boolean m16081S(Object obj, long j8) {
        return ((Boolean) AbstractC3531i0.m16598z(obj, j8)).booleanValue();
    }

    /* JADX INFO: renamed from: T */
    private static double m16082T(Object obj, long j8) {
        return ((Double) AbstractC3531i0.m16598z(obj, j8)).doubleValue();
    }

    /* JADX INFO: renamed from: U */
    private static float m16083U(Object obj, long j8) {
        return ((Float) AbstractC3531i0.m16598z(obj, j8)).floatValue();
    }

    /* JADX INFO: renamed from: V */
    private static int m16084V(Object obj, long j8) {
        return ((Integer) AbstractC3531i0.m16598z(obj, j8)).intValue();
    }

    /* JADX INFO: renamed from: W */
    private static long m16085W(Object obj, long j8) {
        return ((Long) AbstractC3531i0.m16598z(obj, j8)).longValue();
    }

    /* JADX INFO: renamed from: X */
    private int m16086X(int i8) {
        if (i8 < this.f15136c || i8 > this.f15137d) {
            return -1;
        }
        return m16095g0(i8, 0);
    }

    /* JADX INFO: renamed from: Y */
    private int m16087Y(int i8) {
        return this.f15134a[i8 + 2];
    }

    /* JADX INFO: renamed from: Z */
    private void m16088Z(Object obj, long j8, InterfaceC3511X interfaceC3511X, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) {
        interfaceC3511X.mo16157F(this.f15147n.mo16819c(obj, j8), interfaceC3512Y, c3538m);
    }

    /* JADX INFO: renamed from: a0 */
    private void m16089a0(Object obj, int i8, InterfaceC3511X interfaceC3511X, InterfaceC3512Y interfaceC3512Y, C3538m c3538m) {
        interfaceC3511X.mo16162K(this.f15147n.mo16819c(obj, m16080R(i8)), interfaceC3512Y, c3538m);
    }

    /* JADX INFO: renamed from: b0 */
    private void m16090b0(Object obj, int i8, InterfaceC3511X interfaceC3511X) {
        if (m16117v(i8)) {
            AbstractC3531i0.m16570O(obj, m16080R(i8), interfaceC3511X.mo16164M());
        } else if (this.f15140g) {
            AbstractC3531i0.m16570O(obj, m16080R(i8), interfaceC3511X.mo16190y());
        } else {
            AbstractC3531i0.m16570O(obj, m16080R(i8), interfaceC3511X.mo16154C());
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m16091c0(Object obj, int i8, InterfaceC3511X interfaceC3511X) {
        if (m16117v(i8)) {
            interfaceC3511X.mo16153B(this.f15147n.mo16819c(obj, m16080R(i8)));
        } else {
            interfaceC3511X.mo16152A(this.f15147n.mo16819c(obj, m16080R(i8)));
        }
    }

    /* JADX INFO: renamed from: d0 */
    private static Field m16092d0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m16093e0(Object obj, int i8) {
        int iM16087Y = m16087Y(i8);
        long j8 = 1048575 & iM16087Y;
        if (j8 == 1048575) {
            return;
        }
        AbstractC3531i0.m16568M(obj, j8, (1 << (iM16087Y >>> 20)) | AbstractC3531i0.m16595w(obj, j8));
    }

    /* JADX INFO: renamed from: f0 */
    private void m16094f0(Object obj, int i8, int i9) {
        AbstractC3531i0.m16568M(obj, m16087Y(i9) & 1048575, i8);
    }

    /* JADX INFO: renamed from: g0 */
    private int m16095g0(int i8, int i9) {
        int length = (this.f15134a.length / 3) - 1;
        while (i9 <= length) {
            int i10 = (length + i9) >>> 1;
            int i11 = i10 * 3;
            int iM16079Q = m16079Q(i11);
            if (i8 == iM16079Q) {
                return i11;
            }
            if (i8 < iM16079Q) {
                length = i10 - 1;
            } else {
                i9 = i10 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h0 */
    private void m16096h0(Object obj, int i8, Object obj2) {
        f15133s.putObject(obj, m16080R(m16101k0(i8)), obj2);
        m16093e0(obj, i8);
    }

    /* JADX INFO: renamed from: i0 */
    private void m16097i0(Object obj, int i8, int i9, Object obj2) {
        f15133s.putObject(obj, m16080R(m16101k0(i9)), obj2);
        m16094f0(obj, i8, i9);
    }

    /* JADX INFO: renamed from: j */
    private boolean m16098j(Object obj, Object obj2, int i8) {
        return m16118w(obj, i8) == m16118w(obj2, i8);
    }

    /* JADX INFO: renamed from: j0 */
    private static int m16099j0(int i8) {
        return (i8 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m16100k(Object obj, long j8) {
        return AbstractC3531i0.m16588p(obj, j8);
    }

    /* JADX INFO: renamed from: k0 */
    private int m16101k0(int i8) {
        return this.f15134a[i8 + 1];
    }

    /* JADX INFO: renamed from: l */
    private static void m16102l(Object obj) {
        if (m16064B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: l0 */
    private void m16103l0(Object obj, InterfaceC3537l0 interfaceC3537l0) {
        Map.Entry entry;
        Iterator it;
        boolean z8;
        int i8;
        int i9;
        int i10;
        boolean z9;
        C3501M c3501m = this;
        if (c3501m.f15139f) {
            C3542q c3542qMo16716c = c3501m.f15149p.mo16716c(obj);
            if (c3542qMo16716c.m16743j()) {
                entry = null;
                it = null;
            } else {
                Iterator itM16745n = c3542qMo16716c.m16745n();
                entry = (Map.Entry) itM16745n.next();
                it = itM16745n;
            }
        } else {
            entry = null;
            it = null;
        }
        int length = c3501m.f15134a.length;
        Unsafe unsafe = f15133s;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iM16101k0 = c3501m.m16101k0(i12);
            int iM16079Q = c3501m.m16079Q(i12);
            int iM16099j0 = m16099j0(iM16101k0);
            if (iM16099j0 <= 17) {
                int i14 = c3501m.f15134a[i12 + 2];
                z8 = true;
                int i15 = i14 & 1048575;
                if (i15 != i11) {
                    i13 = i15 == 1048575 ? 0 : unsafe.getInt(obj, i15);
                    i11 = i15;
                }
                i8 = i11;
                i9 = i13;
                i10 = 1 << (i14 >>> 20);
            } else {
                z8 = true;
                i8 = i11;
                i9 = i13;
                i10 = 0;
            }
            while (entry != null && c3501m.f15149p.mo16714a(entry) <= iM16079Q) {
                c3501m.f15149p.mo16723j(interfaceC3537l0, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jM16080R = m16080R(iM16101k0);
            switch (iM16099j0) {
                case 0:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16655e(iM16079Q, m16104m(obj, jM16080R));
                    }
                    break;
                case 1:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16640E(iM16079Q, m16110p(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 2:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16668p(iM16079Q, unsafe.getLong(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 3:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16666n(iM16079Q, unsafe.getLong(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 4:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16672t(iM16079Q, unsafe.getInt(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 5:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16659h(iM16079Q, unsafe.getLong(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 6:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16654d(iM16079Q, unsafe.getInt(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 7:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16669q(iM16079Q, m16100k(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 8:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        c3501m.m16109o0(iM16079Q, unsafe.getObject(obj, jM16080R), interfaceC3537l0);
                    }
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16678z(iM16079Q, unsafe.getObject(obj, jM16080R), c3501m.m16114s(i12));
                    }
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16675w(iM16079Q, (AbstractC3524f) unsafe.getObject(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16652b(iM16079Q, unsafe.getInt(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16643H(iM16079Q, unsafe.getInt(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 13:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16670r(iM16079Q, unsafe.getInt(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 14:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16676x(iM16079Q, unsafe.getLong(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 15:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16648M(iM16079Q, unsafe.getInt(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 16:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16639D(iM16079Q, unsafe.getLong(obj, jM16080R));
                    }
                    c3501m = this;
                    break;
                case 17:
                    if (c3501m.m16119x(obj, i12, i8, i9, i10)) {
                        interfaceC3537l0.mo16650O(iM16079Q, unsafe.getObject(obj, jM16080R), c3501m.m16114s(i12));
                    }
                    break;
                case 18:
                    AbstractC3515a0.m16212N(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 19:
                    AbstractC3515a0.m16216R(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 20:
                    AbstractC3515a0.m16219U(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 21:
                    AbstractC3515a0.m16230c0(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 22:
                    AbstractC3515a0.m16218T(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 23:
                    AbstractC3515a0.m16215Q(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    AbstractC3515a0.m16214P(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 25:
                    AbstractC3515a0.m16210L(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 26:
                    AbstractC3515a0.m16226a0(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0);
                    break;
                case 27:
                    AbstractC3515a0.m16220V(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, c3501m.m16114s(i12));
                    break;
                case 28:
                    AbstractC3515a0.m16211M(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0);
                    break;
                case 29:
                    z9 = false;
                    AbstractC3515a0.m16228b0(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 30:
                    z9 = false;
                    AbstractC3515a0.m16213O(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 31:
                    z9 = false;
                    AbstractC3515a0.m16221W(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 32:
                    z9 = false;
                    AbstractC3515a0.m16222X(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 33:
                    z9 = false;
                    AbstractC3515a0.m16223Y(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 34:
                    z9 = false;
                    AbstractC3515a0.m16224Z(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, false);
                    break;
                case 35:
                    AbstractC3515a0.m16212N(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 36:
                    AbstractC3515a0.m16216R(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 37:
                    AbstractC3515a0.m16219U(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 38:
                    AbstractC3515a0.m16230c0(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 39:
                    AbstractC3515a0.m16218T(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 40:
                    AbstractC3515a0.m16215Q(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 41:
                    AbstractC3515a0.m16214P(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 42:
                    AbstractC3515a0.m16210L(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 43:
                    AbstractC3515a0.m16228b0(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 44:
                    AbstractC3515a0.m16213O(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 45:
                    AbstractC3515a0.m16221W(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 46:
                    AbstractC3515a0.m16222X(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 47:
                    AbstractC3515a0.m16223Y(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 48:
                    AbstractC3515a0.m16224Z(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, z8);
                    break;
                case 49:
                    AbstractC3515a0.m16217S(c3501m.m16079Q(i12), (List) unsafe.getObject(obj, jM16080R), interfaceC3537l0, c3501m.m16114s(i12));
                    break;
                case 50:
                    c3501m.m16107n0(interfaceC3537l0, iM16079Q, unsafe.getObject(obj, jM16080R), i12);
                    break;
                case 51:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16655e(iM16079Q, m16082T(obj, jM16080R));
                    }
                    break;
                case 52:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16640E(iM16079Q, m16083U(obj, jM16080R));
                    }
                    break;
                case 53:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16668p(iM16079Q, m16085W(obj, jM16080R));
                    }
                    break;
                case 54:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16666n(iM16079Q, m16085W(obj, jM16080R));
                    }
                    break;
                case 55:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16672t(iM16079Q, m16084V(obj, jM16080R));
                    }
                    break;
                case 56:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16659h(iM16079Q, m16085W(obj, jM16080R));
                    }
                    break;
                case 57:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16654d(iM16079Q, m16084V(obj, jM16080R));
                    }
                    break;
                case 58:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16669q(iM16079Q, m16081S(obj, jM16080R));
                    }
                    break;
                case 59:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        c3501m.m16109o0(iM16079Q, unsafe.getObject(obj, jM16080R), interfaceC3537l0);
                    }
                    break;
                case 60:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16678z(iM16079Q, unsafe.getObject(obj, jM16080R), c3501m.m16114s(i12));
                    }
                    break;
                case 61:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16675w(iM16079Q, (AbstractC3524f) unsafe.getObject(obj, jM16080R));
                    }
                    break;
                case 62:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16652b(iM16079Q, m16084V(obj, jM16080R));
                    }
                    break;
                case 63:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16643H(iM16079Q, m16084V(obj, jM16080R));
                    }
                    break;
                case 64:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16670r(iM16079Q, m16084V(obj, jM16080R));
                    }
                    break;
                case 65:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16676x(iM16079Q, m16085W(obj, jM16080R));
                    }
                    break;
                case 66:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16648M(iM16079Q, m16084V(obj, jM16080R));
                    }
                    break;
                case 67:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16639D(iM16079Q, m16085W(obj, jM16080R));
                    }
                    break;
                case 68:
                    if (c3501m.m16066D(obj, iM16079Q, i12)) {
                        interfaceC3537l0.mo16650O(iM16079Q, unsafe.getObject(obj, jM16080R), c3501m.m16114s(i12));
                    }
                    break;
                default:
                    break;
            }
            i12 += 3;
            i13 = i9;
            i11 = i8;
            entry = entry;
        }
        while (entry != null) {
            c3501m.f15149p.mo16723j(interfaceC3537l0, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        c3501m.m16111p0(c3501m.f15148o, obj, interfaceC3537l0);
    }

    /* JADX INFO: renamed from: m */
    private static double m16104m(Object obj, long j8) {
        return AbstractC3531i0.m16593u(obj, j8);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    /* JADX INFO: renamed from: m0 */
    private void m16105m0(Object obj, InterfaceC3537l0 interfaceC3537l0) {
        Iterator itM16740e;
        Map.Entry entry;
        m16111p0(this.f15148o, obj, interfaceC3537l0);
        if (this.f15139f) {
            C3542q c3542qMo16716c = this.f15149p.mo16716c(obj);
            if (c3542qMo16716c.m16743j()) {
                itM16740e = null;
                entry = null;
            } else {
                itM16740e = c3542qMo16716c.m16740e();
                entry = (Map.Entry) itM16740e.next();
            }
        } else {
            itM16740e = null;
            entry = null;
        }
        for (int length = this.f15134a.length - 3; length >= 0; length -= 3) {
            int iM16101k0 = m16101k0(length);
            int iM16079Q = m16079Q(length);
            while (entry != null && this.f15149p.mo16714a(entry) > iM16079Q) {
                this.f15149p.mo16723j(interfaceC3537l0, entry);
                entry = itM16740e.hasNext() ? (Map.Entry) itM16740e.next() : null;
            }
            switch (m16099j0(iM16101k0)) {
                case 0:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16655e(iM16079Q, m16104m(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 1:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16640E(iM16079Q, m16110p(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 2:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16668p(iM16079Q, m16068F(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 3:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16666n(iM16079Q, m16068F(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 4:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16672t(iM16079Q, m16116u(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 5:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16659h(iM16079Q, m16068F(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 6:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16654d(iM16079Q, m16116u(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 7:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16669q(iM16079Q, m16100k(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 8:
                    if (m16118w(obj, length)) {
                        m16109o0(iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0);
                    }
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16678z(iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), m16114s(length));
                    }
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16675w(iM16079Q, (AbstractC3524f) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)));
                    }
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16652b(iM16079Q, m16116u(obj, m16080R(iM16101k0)));
                    }
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16643H(iM16079Q, m16116u(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 13:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16670r(iM16079Q, m16116u(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 14:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16676x(iM16079Q, m16068F(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 15:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16648M(iM16079Q, m16116u(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 16:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16639D(iM16079Q, m16068F(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 17:
                    if (m16118w(obj, length)) {
                        interfaceC3537l0.mo16650O(iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), m16114s(length));
                    }
                    break;
                case 18:
                    AbstractC3515a0.m16212N(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 19:
                    AbstractC3515a0.m16216R(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 20:
                    AbstractC3515a0.m16219U(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 21:
                    AbstractC3515a0.m16230c0(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 22:
                    AbstractC3515a0.m16218T(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 23:
                    AbstractC3515a0.m16215Q(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    AbstractC3515a0.m16214P(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 25:
                    AbstractC3515a0.m16210L(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 26:
                    AbstractC3515a0.m16226a0(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0);
                    break;
                case 27:
                    AbstractC3515a0.m16220V(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, m16114s(length));
                    break;
                case 28:
                    AbstractC3515a0.m16211M(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0);
                    break;
                case 29:
                    AbstractC3515a0.m16228b0(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 30:
                    AbstractC3515a0.m16213O(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 31:
                    AbstractC3515a0.m16221W(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 32:
                    AbstractC3515a0.m16222X(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 33:
                    AbstractC3515a0.m16223Y(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 34:
                    AbstractC3515a0.m16224Z(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, false);
                    break;
                case 35:
                    AbstractC3515a0.m16212N(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 36:
                    AbstractC3515a0.m16216R(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 37:
                    AbstractC3515a0.m16219U(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 38:
                    AbstractC3515a0.m16230c0(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 39:
                    AbstractC3515a0.m16218T(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 40:
                    AbstractC3515a0.m16215Q(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 41:
                    AbstractC3515a0.m16214P(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 42:
                    AbstractC3515a0.m16210L(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 43:
                    AbstractC3515a0.m16228b0(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 44:
                    AbstractC3515a0.m16213O(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 45:
                    AbstractC3515a0.m16221W(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 46:
                    AbstractC3515a0.m16222X(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 47:
                    AbstractC3515a0.m16223Y(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 48:
                    AbstractC3515a0.m16224Z(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, true);
                    break;
                case 49:
                    AbstractC3515a0.m16217S(m16079Q(length), (List) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0, m16114s(length));
                    break;
                case 50:
                    m16107n0(interfaceC3537l0, iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), length);
                    break;
                case 51:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16655e(iM16079Q, m16082T(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 52:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16640E(iM16079Q, m16083U(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 53:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16668p(iM16079Q, m16085W(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 54:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16666n(iM16079Q, m16085W(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 55:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16672t(iM16079Q, m16084V(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 56:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16659h(iM16079Q, m16085W(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 57:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16654d(iM16079Q, m16084V(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 58:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16669q(iM16079Q, m16081S(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 59:
                    if (m16066D(obj, iM16079Q, length)) {
                        m16109o0(iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), interfaceC3537l0);
                    }
                    break;
                case 60:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16678z(iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), m16114s(length));
                    }
                    break;
                case 61:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16675w(iM16079Q, (AbstractC3524f) AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 62:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16652b(iM16079Q, m16084V(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 63:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16643H(iM16079Q, m16084V(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 64:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16670r(iM16079Q, m16084V(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 65:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16676x(iM16079Q, m16085W(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 66:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16648M(iM16079Q, m16084V(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 67:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16639D(iM16079Q, m16085W(obj, m16080R(iM16101k0)));
                    }
                    break;
                case 68:
                    if (m16066D(obj, iM16079Q, length)) {
                        interfaceC3537l0.mo16650O(iM16079Q, AbstractC3531i0.m16598z(obj, m16080R(iM16101k0)), m16114s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f15149p.mo16723j(interfaceC3537l0, entry);
            entry = itM16740e.hasNext() ? (Map.Entry) itM16740e.next() : null;
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m16106n(Object obj, Object obj2, int i8) {
        int iM16101k0 = m16101k0(i8);
        long jM16080R = m16080R(iM16101k0);
        switch (m16099j0(iM16101k0)) {
            case 0:
                return m16098j(obj, obj2, i8) && Double.doubleToLongBits(AbstractC3531i0.m16593u(obj, jM16080R)) == Double.doubleToLongBits(AbstractC3531i0.m16593u(obj2, jM16080R));
            case 1:
                return m16098j(obj, obj2, i8) && Float.floatToIntBits(AbstractC3531i0.m16594v(obj, jM16080R)) == Float.floatToIntBits(AbstractC3531i0.m16594v(obj2, jM16080R));
            case 2:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16596x(obj, jM16080R) == AbstractC3531i0.m16596x(obj2, jM16080R);
            case 3:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16596x(obj, jM16080R) == AbstractC3531i0.m16596x(obj2, jM16080R);
            case 4:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16595w(obj, jM16080R) == AbstractC3531i0.m16595w(obj2, jM16080R);
            case 5:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16596x(obj, jM16080R) == AbstractC3531i0.m16596x(obj2, jM16080R);
            case 6:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16595w(obj, jM16080R) == AbstractC3531i0.m16595w(obj2, jM16080R);
            case 7:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16588p(obj, jM16080R) == AbstractC3531i0.m16588p(obj2, jM16080R);
            case 8:
                return m16098j(obj, obj2, i8) && AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return m16098j(obj, obj2, i8) && AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            case DateTimeConstants.OCTOBER /* 10 */:
                return m16098j(obj, obj2, i8) && AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            case DateTimeConstants.NOVEMBER /* 11 */:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16595w(obj, jM16080R) == AbstractC3531i0.m16595w(obj2, jM16080R);
            case DateTimeConstants.DECEMBER /* 12 */:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16595w(obj, jM16080R) == AbstractC3531i0.m16595w(obj2, jM16080R);
            case 13:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16595w(obj, jM16080R) == AbstractC3531i0.m16595w(obj2, jM16080R);
            case 14:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16596x(obj, jM16080R) == AbstractC3531i0.m16596x(obj2, jM16080R);
            case 15:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16595w(obj, jM16080R) == AbstractC3531i0.m16595w(obj2, jM16080R);
            case 16:
                return m16098j(obj, obj2, i8) && AbstractC3531i0.m16596x(obj, jM16080R) == AbstractC3531i0.m16596x(obj2, jM16080R);
            case 17:
                return m16098j(obj, obj2, i8) && AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            case 50:
                return AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return m16065C(obj, obj2, i8) && AbstractC3515a0.m16206H(AbstractC3531i0.m16598z(obj, jM16080R), AbstractC3531i0.m16598z(obj2, jM16080R));
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m16107n0(InterfaceC3537l0 interfaceC3537l0, int i8, Object obj, int i9) {
        if (obj != null) {
            interfaceC3537l0.mo16647L(i8, this.f15150q.mo16038c(m16113r(i9)), this.f15150q.mo16043h(obj));
        }
    }

    /* JADX INFO: renamed from: o */
    private Object m16108o(Object obj, int i8, Object obj2, AbstractC3525f0 abstractC3525f0, Object obj3) {
        m16079Q(i8);
        if (AbstractC3531i0.m16598z(obj, m16080R(m16101k0(i8))) == null) {
            return obj2;
        }
        m16112q(i8);
        return obj2;
    }

    /* JADX INFO: renamed from: o0 */
    private void m16109o0(int i8, Object obj, InterfaceC3537l0 interfaceC3537l0) {
        if (obj instanceof String) {
            interfaceC3537l0.mo16665m(i8, (String) obj);
        } else {
            interfaceC3537l0.mo16675w(i8, (AbstractC3524f) obj);
        }
    }

    /* JADX INFO: renamed from: p */
    private static float m16110p(Object obj, long j8) {
        return AbstractC3531i0.m16594v(obj, j8);
    }

    /* JADX INFO: renamed from: p0 */
    private void m16111p0(AbstractC3525f0 abstractC3525f0, Object obj, InterfaceC3537l0 interfaceC3537l0) {
        abstractC3525f0.mo16337t(abstractC3525f0.mo16325g(obj), interfaceC3537l0);
    }

    /* JADX INFO: renamed from: q */
    private AbstractC3546u.a m16112q(int i8) {
        AbstractC3307b.m14783a(this.f15135b[((i8 / 3) * 2) + 1]);
        return null;
    }

    /* JADX INFO: renamed from: r */
    private Object m16113r(int i8) {
        return this.f15135b[(i8 / 3) * 2];
    }

    /* JADX INFO: renamed from: s */
    private InterfaceC3512Y m16114s(int i8) {
        int i9 = (i8 / 3) * 2;
        InterfaceC3512Y interfaceC3512Y = (InterfaceC3512Y) this.f15135b[i9];
        if (interfaceC3512Y != null) {
            return interfaceC3512Y;
        }
        InterfaceC3512Y interfaceC3512YM16142c = C3508U.m16140a().m16142c((Class) this.f15135b[i9 + 1]);
        this.f15135b[i9] = interfaceC3512YM16142c;
        return interfaceC3512YM16142c;
    }

    /* JADX INFO: renamed from: t */
    private int m16115t(AbstractC3525f0 abstractC3525f0, Object obj) {
        return abstractC3525f0.mo16326h(abstractC3525f0.mo16325g(obj));
    }

    /* JADX INFO: renamed from: u */
    private static int m16116u(Object obj, long j8) {
        return AbstractC3531i0.m16595w(obj, j8);
    }

    /* JADX INFO: renamed from: v */
    private static boolean m16117v(int i8) {
        return (i8 & 536870912) != 0;
    }

    /* JADX INFO: renamed from: w */
    private boolean m16118w(Object obj, int i8) {
        boolean zEquals;
        int iM16087Y = m16087Y(i8);
        long j8 = 1048575 & iM16087Y;
        if (j8 != 1048575) {
            return (AbstractC3531i0.m16595w(obj, j8) & (1 << (iM16087Y >>> 20))) != 0;
        }
        int iM16101k0 = m16101k0(i8);
        long jM16080R = m16080R(iM16101k0);
        switch (m16099j0(iM16101k0)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC3531i0.m16593u(obj, jM16080R)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC3531i0.m16594v(obj, jM16080R)) != 0;
            case 2:
                return AbstractC3531i0.m16596x(obj, jM16080R) != 0;
            case 3:
                return AbstractC3531i0.m16596x(obj, jM16080R) != 0;
            case 4:
                return AbstractC3531i0.m16595w(obj, jM16080R) != 0;
            case 5:
                return AbstractC3531i0.m16596x(obj, jM16080R) != 0;
            case 6:
                return AbstractC3531i0.m16595w(obj, jM16080R) != 0;
            case 7:
                return AbstractC3531i0.m16588p(obj, jM16080R);
            case 8:
                Object objM16598z = AbstractC3531i0.m16598z(obj, jM16080R);
                if (objM16598z instanceof String) {
                    zEquals = ((String) objM16598z).isEmpty();
                } else {
                    if (!(objM16598z instanceof AbstractC3524f)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC3524f.f15200o.equals(objM16598z);
                }
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return AbstractC3531i0.m16598z(obj, jM16080R) != null;
            case DateTimeConstants.OCTOBER /* 10 */:
                zEquals = AbstractC3524f.f15200o.equals(AbstractC3531i0.m16598z(obj, jM16080R));
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return AbstractC3531i0.m16595w(obj, jM16080R) != 0;
            case DateTimeConstants.DECEMBER /* 12 */:
                return AbstractC3531i0.m16595w(obj, jM16080R) != 0;
            case 13:
                return AbstractC3531i0.m16595w(obj, jM16080R) != 0;
            case 14:
                return AbstractC3531i0.m16596x(obj, jM16080R) != 0;
            case 15:
                return AbstractC3531i0.m16595w(obj, jM16080R) != 0;
            case 16:
                return AbstractC3531i0.m16596x(obj, jM16080R) != 0;
            case 17:
                return AbstractC3531i0.m16598z(obj, jM16080R) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    /* JADX INFO: renamed from: x */
    private boolean m16119x(Object obj, int i8, int i9, int i10, int i11) {
        if (i9 == 1048575) {
            return m16118w(obj, i8);
        }
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m16120y(Object obj, int i8, InterfaceC3512Y interfaceC3512Y) {
        return interfaceC3512Y.mo16125d(AbstractC3531i0.m16598z(obj, m16080R(i8)));
    }

    /* JADX INFO: renamed from: z */
    private boolean m16121z(Object obj, int i8, int i9) {
        List list = (List) AbstractC3531i0.m16598z(obj, m16080R(i8));
        if (list.isEmpty()) {
            return true;
        }
        InterfaceC3512Y interfaceC3512YM16114s = m16114s(i9);
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!interfaceC3512YM16114s.mo16125d(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: a */
    public void mo16122a(Object obj, Object obj2) {
        m16102l(obj);
        obj2.getClass();
        for (int i8 = 0; i8 < this.f15134a.length; i8 += 3) {
            m16073K(obj, obj2, i8);
        }
        AbstractC3515a0.m16204F(this.f15148o, obj, obj2);
        if (this.f15139f) {
            AbstractC3515a0.m16202D(this.f15149p, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: b */
    public void mo16123b(Object obj, InterfaceC3511X interfaceC3511X, C3538m c3538m) throws Throwable {
        c3538m.getClass();
        m16102l(obj);
        m16069G(this.f15148o, this.f15149p, obj, interfaceC3511X, c3538m);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: c */
    public void mo16124c(Object obj) {
        if (m16064B(obj)) {
            if (obj instanceof AbstractC3545t) {
                AbstractC3545t abstractC3545t = (AbstractC3545t) obj;
                abstractC3545t.m16776l();
                abstractC3545t.m16775k();
                abstractC3545t.m16769E();
            }
            int length = this.f15134a.length;
            for (int i8 = 0; i8 < length; i8 += 3) {
                int iM16101k0 = m16101k0(i8);
                long jM16080R = m16080R(iM16101k0);
                int iM16099j0 = m16099j0(iM16101k0);
                if (iM16099j0 != 9) {
                    if (iM16099j0 != 60 && iM16099j0 != 68) {
                        switch (iM16099j0) {
                            case 17:
                                if (m16118w(obj, i8)) {
                                    m16114s(i8).mo16124c(f15133s.getObject(obj, jM16080R));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f15147n.mo16818b(obj, jM16080R);
                                break;
                            case 50:
                                Unsafe unsafe = f15133s;
                                Object object = unsafe.getObject(obj, jM16080R);
                                if (object != null) {
                                    unsafe.putObject(obj, jM16080R, this.f15150q.mo16037b(object));
                                }
                                break;
                        }
                    } else if (m16066D(obj, m16079Q(i8), i8)) {
                        m16114s(i8).mo16124c(f15133s.getObject(obj, jM16080R));
                    }
                } else if (m16118w(obj, i8)) {
                    m16114s(i8).mo16124c(f15133s.getObject(obj, jM16080R));
                }
            }
            this.f15148o.mo16328j(obj);
            if (this.f15139f) {
                this.f15149p.mo16719f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: d */
    public final boolean mo16125d(Object obj) {
        int i8;
        int i9;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i11 < this.f15144k) {
            int i13 = this.f15143j[i11];
            int iM16079Q = m16079Q(i13);
            int iM16101k0 = m16101k0(i13);
            int i14 = this.f15134a[i13 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i10) {
                if (i15 != 1048575) {
                    i12 = f15133s.getInt(obj, i15);
                }
                i9 = i12;
                i8 = i15;
            } else {
                i8 = i10;
                i9 = i12;
            }
            Object obj2 = obj;
            if (m16067E(iM16101k0) && !m16119x(obj2, i13, i8, i9, i16)) {
                return false;
            }
            int iM16099j0 = m16099j0(iM16101k0);
            if (iM16099j0 == 9 || iM16099j0 == 17) {
                if (m16119x(obj2, i13, i8, i9, i16) && !m16120y(obj2, iM16101k0, m16114s(i13))) {
                    return false;
                }
            } else if (iM16099j0 == 27) {
                if (!m16121z(obj2, iM16101k0, i13)) {
                    return false;
                }
            } else if (iM16099j0 == 60 || iM16099j0 == 68) {
                if (m16066D(obj2, iM16079Q, i13) && !m16120y(obj2, iM16101k0, m16114s(i13))) {
                    return false;
                }
            } else if (iM16099j0 != 49) {
                if (iM16099j0 == 50 && !m16063A(obj2, iM16101k0, i13)) {
                    return false;
                }
            } else if (!m16121z(obj2, iM16101k0, i13)) {
                return false;
            }
            i11++;
            obj = obj2;
            i10 = i8;
            i12 = i9;
        }
        return !this.f15139f || this.f15149p.mo16716c(obj).m16744k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: e */
    public void mo16126e(Object obj, InterfaceC3537l0 interfaceC3537l0) {
        if (interfaceC3537l0.mo16661i() == InterfaceC3537l0.a.DESCENDING) {
            m16105m0(obj, interfaceC3537l0);
        } else {
            m16103l0(obj, interfaceC3537l0);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: f */
    public boolean mo16127f(Object obj, Object obj2) {
        int length = this.f15134a.length;
        for (int i8 = 0; i8 < length; i8 += 3) {
            if (!m16106n(obj, obj2, i8)) {
                return false;
            }
        }
        if (!this.f15148o.mo16325g(obj).equals(this.f15148o.mo16325g(obj2))) {
            return false;
        }
        if (this.f15139f) {
            return this.f15149p.mo16716c(obj).equals(this.f15149p.mo16716c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:247:0x0552 A[PHI: r0 r1
      0x0552: PHI (r0v2 androidx.datastore.preferences.protobuf.M) = 
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v24 androidx.datastore.preferences.protobuf.M)
      (r0v30 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
      (r0v1 androidx.datastore.preferences.protobuf.M)
     binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]
      0x0552: PHI (r1v4 java.lang.Object) = 
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v5 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
      (r1v1 java.lang.Object)
     binds: [B:22:0x005b, B:245:0x0548, B:215:0x04ab, B:201:0x0462, B:193:0x043b, B:187:0x0414, B:164:0x032b, B:158:0x030d, B:152:0x02ef, B:146:0x02d1, B:140:0x02b3, B:134:0x0295, B:128:0x0277, B:122:0x0259, B:116:0x023b, B:110:0x021e, B:104:0x0201, B:98:0x01e4, B:92:0x01c7, B:85:0x01a5, B:80:0x0171, B:77:0x0165, B:74:0x0155, B:71:0x0145, B:68:0x0135, B:65:0x0129, B:62:0x011d, B:59:0x0110, B:53:0x00f2, B:50:0x00df, B:47:0x00ce, B:44:0x00bf, B:41:0x00b0, B:38:0x00a5, B:35:0x009a, B:32:0x008b, B:29:0x007c, B:25:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: g */
    public int mo16128g(Object obj) {
        int i8;
        int iM16478h;
        int iM16486p;
        int iM16493w;
        int iM16236i;
        int iM16464O;
        int iM16466Q;
        C3501M c3501m = this;
        Object obj2 = obj;
        Unsafe unsafe = f15133s;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i10 < c3501m.f15134a.length) {
            int iM16101k0 = c3501m.m16101k0(i10);
            int iM16099j0 = m16099j0(iM16101k0);
            int iM16079Q = c3501m.m16079Q(i10);
            int i14 = c3501m.f15134a[i10 + 2];
            int i15 = i14 & i9;
            if (iM16099j0 <= 17) {
                if (i15 != i13) {
                    i11 = i15 == i9 ? 0 : unsafe.getInt(obj2, i15);
                    i13 = i15;
                }
                i8 = 1 << (i14 >>> 20);
            } else {
                i8 = 0;
            }
            int i16 = i12;
            long jM16080R = m16080R(iM16101k0);
            if (iM16099j0 < EnumC3543r.f15361b0.m16753b() || iM16099j0 > EnumC3543r.f15374o0.m16753b()) {
                i15 = 0;
            }
            switch (iM16099j0) {
                case 0:
                    if (!c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16478h(iM16079Q, 0.0d);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 1:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16486p = AbstractC3530i.m16486p(iM16079Q, 0.0f);
                        i12 = i16 + iM16486p;
                        c3501m = this;
                        obj2 = obj;
                    }
                    c3501m = this;
                    obj2 = obj;
                    i12 = i16;
                    break;
                case 2:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16493w(iM16079Q, unsafe.getLong(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case 3:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16467R(iM16079Q, unsafe.getLong(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case 4:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16491u(iM16079Q, unsafe.getInt(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case 5:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16486p = AbstractC3530i.m16484n(iM16079Q, 0L);
                        i12 = i16 + iM16486p;
                        c3501m = this;
                        obj2 = obj;
                    }
                    c3501m = this;
                    obj2 = obj;
                    i12 = i16;
                    break;
                case 6:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16486p = AbstractC3530i.m16482l(iM16079Q, 0);
                        i12 = i16 + iM16486p;
                        c3501m = this;
                        obj2 = obj;
                    }
                    c3501m = this;
                    obj2 = obj;
                    i12 = i16;
                    break;
                case 7:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16486p = AbstractC3530i.m16473c(iM16079Q, true);
                        i12 = i16 + iM16486p;
                        c3501m = this;
                        obj2 = obj;
                    }
                    c3501m = this;
                    obj2 = obj;
                    i12 = i16;
                    break;
                case 8:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        Object object = unsafe.getObject(obj2, jM16080R);
                        iM16493w = object instanceof AbstractC3524f ? AbstractC3530i.m16476f(iM16079Q, (AbstractC3524f) object) : AbstractC3530i.m16462M(iM16079Q, (String) object);
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    if (!c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3515a0.m16242o(iM16079Q, unsafe.getObject(obj2, jM16080R), c3501m.m16114s(i10));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16476f(iM16079Q, (AbstractC3524f) unsafe.getObject(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16465P(iM16079Q, unsafe.getInt(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16480j(iM16079Q, unsafe.getInt(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case 13:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16486p = AbstractC3530i.m16454E(iM16079Q, 0);
                        i12 = i16 + iM16486p;
                        c3501m = this;
                        obj2 = obj;
                    }
                    c3501m = this;
                    obj2 = obj;
                    i12 = i16;
                    break;
                case 14:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16486p = AbstractC3530i.m16456G(iM16079Q, 0L);
                        i12 = i16 + iM16486p;
                        c3501m = this;
                        obj2 = obj;
                    }
                    c3501m = this;
                    obj2 = obj;
                    i12 = i16;
                    break;
                case 15:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16458I(iM16079Q, unsafe.getInt(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case 16:
                    if (c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        iM16493w = AbstractC3530i.m16460K(iM16079Q, unsafe.getLong(obj2, jM16080R));
                        i12 = i16 + iM16493w;
                        c3501m = this;
                    }
                    c3501m = this;
                    i12 = i16;
                    break;
                case 17:
                    if (!c3501m.m16119x(obj2, i10, i13, i11, i8)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16488r(iM16079Q, (InterfaceC3498J) unsafe.getObject(obj2, jM16080R), c3501m.m16114s(i10));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 18:
                    iM16478h = AbstractC3515a0.m16235h(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 19:
                    iM16478h = AbstractC3515a0.m16233f(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 20:
                    iM16478h = AbstractC3515a0.m16240m(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 21:
                    iM16478h = AbstractC3515a0.m16251x(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 22:
                    iM16478h = AbstractC3515a0.m16238k(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 23:
                    iM16478h = AbstractC3515a0.m16235h(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                    iM16478h = AbstractC3515a0.m16233f(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 25:
                    iM16478h = AbstractC3515a0.m16225a(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 26:
                    iM16478h = AbstractC3515a0.m16248u(iM16079Q, (List) unsafe.getObject(obj2, jM16080R));
                    i12 = i16 + iM16478h;
                    break;
                case 27:
                    iM16478h = AbstractC3515a0.m16243p(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), c3501m.m16114s(i10));
                    i12 = i16 + iM16478h;
                    break;
                case 28:
                    iM16478h = AbstractC3515a0.m16229c(iM16079Q, (List) unsafe.getObject(obj2, jM16080R));
                    i12 = i16 + iM16478h;
                    break;
                case 29:
                    iM16478h = AbstractC3515a0.m16249v(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 30:
                    iM16478h = AbstractC3515a0.m16231d(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 31:
                    iM16478h = AbstractC3515a0.m16233f(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 32:
                    iM16478h = AbstractC3515a0.m16235h(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 33:
                    iM16478h = AbstractC3515a0.m16244q(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 34:
                    iM16478h = AbstractC3515a0.m16246s(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), false);
                    i12 = i16 + iM16478h;
                    break;
                case 35:
                    iM16236i = AbstractC3515a0.m16236i((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 36:
                    iM16236i = AbstractC3515a0.m16234g((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 37:
                    iM16236i = AbstractC3515a0.m16241n((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 38:
                    iM16236i = AbstractC3515a0.m16252y((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 39:
                    iM16236i = AbstractC3515a0.m16239l((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 40:
                    iM16236i = AbstractC3515a0.m16236i((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 41:
                    iM16236i = AbstractC3515a0.m16234g((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 42:
                    iM16236i = AbstractC3515a0.m16227b((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 43:
                    iM16236i = AbstractC3515a0.m16250w((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 44:
                    iM16236i = AbstractC3515a0.m16232e((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 45:
                    iM16236i = AbstractC3515a0.m16234g((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 46:
                    iM16236i = AbstractC3515a0.m16236i((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 47:
                    iM16236i = AbstractC3515a0.m16245r((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 48:
                    iM16236i = AbstractC3515a0.m16247t((List) unsafe.getObject(obj2, jM16080R));
                    if (iM16236i <= 0) {
                        i12 = i16;
                    } else {
                        if (c3501m.f15142i) {
                            unsafe.putInt(obj2, i15, iM16236i);
                        }
                        iM16464O = AbstractC3530i.m16464O(iM16079Q);
                        iM16466Q = AbstractC3530i.m16466Q(iM16236i);
                        i12 = i16 + iM16464O + iM16466Q + iM16236i;
                    }
                    break;
                case 49:
                    iM16478h = AbstractC3515a0.m16237j(iM16079Q, (List) unsafe.getObject(obj2, jM16080R), c3501m.m16114s(i10));
                    i12 = i16 + iM16478h;
                    break;
                case 50:
                    iM16478h = c3501m.f15150q.mo16041f(iM16079Q, unsafe.getObject(obj2, jM16080R), c3501m.m16113r(i10));
                    i12 = i16 + iM16478h;
                    break;
                case 51:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16478h(iM16079Q, 0.0d);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 52:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16486p(iM16079Q, 0.0f);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 53:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16493w(iM16079Q, m16085W(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 54:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16467R(iM16079Q, m16085W(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 55:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16491u(iM16079Q, m16084V(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 56:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16484n(iM16079Q, 0L);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 57:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16482l(iM16079Q, 0);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 58:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16473c(iM16079Q, true);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 59:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        Object object2 = unsafe.getObject(obj2, jM16080R);
                        iM16478h = object2 instanceof AbstractC3524f ? AbstractC3530i.m16476f(iM16079Q, (AbstractC3524f) object2) : AbstractC3530i.m16462M(iM16079Q, (String) object2);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 60:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3515a0.m16242o(iM16079Q, unsafe.getObject(obj2, jM16080R), c3501m.m16114s(i10));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 61:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16476f(iM16079Q, (AbstractC3524f) unsafe.getObject(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 62:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16465P(iM16079Q, m16084V(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 63:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16480j(iM16079Q, m16084V(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 64:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16454E(iM16079Q, 0);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 65:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16456G(iM16079Q, 0L);
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 66:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16458I(iM16079Q, m16084V(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 67:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16460K(iM16079Q, m16085W(obj2, jM16080R));
                        i12 = i16 + iM16478h;
                    }
                    break;
                case 68:
                    if (!c3501m.m16066D(obj2, iM16079Q, i10)) {
                        i12 = i16;
                    } else {
                        iM16478h = AbstractC3530i.m16488r(iM16079Q, (InterfaceC3498J) unsafe.getObject(obj2, jM16080R), c3501m.m16114s(i10));
                        i12 = i16 + iM16478h;
                    }
                    break;
                default:
                    i12 = i16;
                    break;
            }
            i10 += 3;
            i9 = 1048575;
        }
        int iM16115t = i12 + c3501m.m16115t(c3501m.f15148o, obj2);
        return c3501m.f15139f ? iM16115t + c3501m.f15149p.mo16716c(obj2).m16742h() : iM16115t;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: h */
    public Object mo16129h() {
        return this.f15146m.mo16136a(this.f15138e);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3512Y
    /* JADX INFO: renamed from: i */
    public int mo16130i(Object obj) {
        int i8;
        int iM16799f;
        int length = this.f15134a.length;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iM16101k0 = m16101k0(i10);
            int iM16079Q = m16079Q(i10);
            long jM16080R = m16080R(iM16101k0);
            int iHashCode = 37;
            switch (m16099j0(iM16101k0)) {
                case 0:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16799f(Double.doubleToLongBits(AbstractC3531i0.m16593u(obj, jM16080R)));
                    i9 = i8 + iM16799f;
                    break;
                case 1:
                    i8 = i9 * 53;
                    iM16799f = Float.floatToIntBits(AbstractC3531i0.m16594v(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 2:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16799f(AbstractC3531i0.m16596x(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 3:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16799f(AbstractC3531i0.m16596x(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 4:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16595w(obj, jM16080R);
                    i9 = i8 + iM16799f;
                    break;
                case 5:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16799f(AbstractC3531i0.m16596x(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 6:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16595w(obj, jM16080R);
                    i9 = i8 + iM16799f;
                    break;
                case 7:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16796c(AbstractC3531i0.m16588p(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 8:
                    i8 = i9 * 53;
                    iM16799f = ((String) AbstractC3531i0.m16598z(obj, jM16080R)).hashCode();
                    i9 = i8 + iM16799f;
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    Object objM16598z = AbstractC3531i0.m16598z(obj, jM16080R);
                    if (objM16598z != null) {
                        iHashCode = objM16598z.hashCode();
                    }
                    i9 = (i9 * 53) + iHashCode;
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16598z(obj, jM16080R).hashCode();
                    i9 = i8 + iM16799f;
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16595w(obj, jM16080R);
                    i9 = i8 + iM16799f;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16595w(obj, jM16080R);
                    i9 = i8 + iM16799f;
                    break;
                case 13:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16595w(obj, jM16080R);
                    i9 = i8 + iM16799f;
                    break;
                case 14:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16799f(AbstractC3531i0.m16596x(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 15:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16595w(obj, jM16080R);
                    i9 = i8 + iM16799f;
                    break;
                case 16:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3546u.m16799f(AbstractC3531i0.m16596x(obj, jM16080R));
                    i9 = i8 + iM16799f;
                    break;
                case 17:
                    Object objM16598z2 = AbstractC3531i0.m16598z(obj, jM16080R);
                    if (objM16598z2 != null) {
                        iHashCode = objM16598z2.hashCode();
                    }
                    i9 = (i9 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16598z(obj, jM16080R).hashCode();
                    i9 = i8 + iM16799f;
                    break;
                case 50:
                    i8 = i9 * 53;
                    iM16799f = AbstractC3531i0.m16598z(obj, jM16080R).hashCode();
                    i9 = i8 + iM16799f;
                    break;
                case 51:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16799f(Double.doubleToLongBits(m16082T(obj, jM16080R)));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 52:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = Float.floatToIntBits(m16083U(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 53:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16799f(m16085W(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 54:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16799f(m16085W(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 55:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = m16084V(obj, jM16080R);
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 56:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16799f(m16085W(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 57:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = m16084V(obj, jM16080R);
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 58:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16796c(m16081S(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 59:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = ((String) AbstractC3531i0.m16598z(obj, jM16080R)).hashCode();
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 60:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3531i0.m16598z(obj, jM16080R).hashCode();
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 61:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3531i0.m16598z(obj, jM16080R).hashCode();
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 62:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = m16084V(obj, jM16080R);
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 63:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = m16084V(obj, jM16080R);
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 64:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = m16084V(obj, jM16080R);
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 65:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16799f(m16085W(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 66:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = m16084V(obj, jM16080R);
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 67:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3546u.m16799f(m16085W(obj, jM16080R));
                        i9 = i8 + iM16799f;
                    }
                    break;
                case 68:
                    if (m16066D(obj, iM16079Q, i10)) {
                        i8 = i9 * 53;
                        iM16799f = AbstractC3531i0.m16598z(obj, jM16080R).hashCode();
                        i9 = i8 + iM16799f;
                    }
                    break;
            }
        }
        int iHashCode2 = (i9 * 53) + this.f15148o.mo16325g(obj).hashCode();
        return this.f15139f ? (iHashCode2 * 53) + this.f15149p.mo16716c(obj).hashCode() : iHashCode2;
    }
}
