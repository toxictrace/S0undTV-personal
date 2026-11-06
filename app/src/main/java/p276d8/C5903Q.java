package p276d8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p169S6.AbstractC2358d;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5903Q extends AbstractC2358d implements RandomAccess {

    /* JADX INFO: renamed from: q */
    public static final a f26369q = new a(null);

    /* JADX INFO: renamed from: o */
    private final C5926h[] f26370o;

    /* JADX INFO: renamed from: p */
    private final int[] f26371p;

    /* JADX INFO: renamed from: d8.Q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final void m29592a(long j8, C5920e c5920e, int i8, List list, int i9, int i10, List list2) {
            int i11;
            int i12;
            int i13;
            long j9;
            int i14 = i8;
            if (i9 >= i10) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i15 = i9; i15 < i10; i15++) {
                if (((C5926h) list.get(i15)).size() < i14) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C5926h c5926h = (C5926h) list.get(i9);
            C5926h c5926h2 = (C5926h) list.get(i10 - 1);
            if (i14 == c5926h.size()) {
                int iIntValue = ((Number) list2.get(i9)).intValue();
                int i16 = i9 + 1;
                C5926h c5926h3 = (C5926h) list.get(i16);
                i11 = i16;
                i12 = iIntValue;
                c5926h = c5926h3;
            } else {
                i11 = i9;
                i12 = -1;
            }
            if (c5926h.m29788n(i14) == c5926h2.m29788n(i14)) {
                int iMin = Math.min(c5926h.size(), c5926h2.size());
                int i17 = 0;
                for (int i18 = i14; i18 < iMin && c5926h.m29788n(i18) == c5926h2.m29788n(i18); i18++) {
                    i17++;
                }
                long jM29594c = j8 + m29594c(c5920e) + ((long) 2) + ((long) i17) + 1;
                c5920e.writeInt(-i17);
                c5920e.writeInt(i12);
                int i19 = i14 + i17;
                while (i14 < i19) {
                    c5920e.writeInt(c5926h.m29788n(i14) & 255);
                    i14++;
                }
                if (i11 + 1 == i10) {
                    if (i19 != ((C5926h) list.get(i11)).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c5920e.writeInt(((Number) list2.get(i11)).intValue());
                    return;
                } else {
                    C5920e c5920e2 = new C5920e();
                    c5920e.writeInt(((int) (m29594c(c5920e2) + jM29594c)) * (-1));
                    m29592a(jM29594c, c5920e2, i19, list, i11, i10, list2);
                    c5920e.mo29624P(c5920e2);
                    return;
                }
            }
            int i20 = 1;
            for (int i21 = i11 + 1; i21 < i10; i21++) {
                if (((C5926h) list.get(i21 - 1)).m29788n(i14) != ((C5926h) list.get(i21)).m29788n(i14)) {
                    i20++;
                }
            }
            long jM29594c2 = j8 + m29594c(c5920e) + ((long) 2) + ((long) (i20 * 2));
            c5920e.writeInt(i20);
            c5920e.writeInt(i12);
            for (int i22 = i11; i22 < i10; i22++) {
                byte bM29788n = ((C5926h) list.get(i22)).m29788n(i14);
                if (i22 == i11 || bM29788n != ((C5926h) list.get(i22 - 1)).m29788n(i14)) {
                    c5920e.writeInt(bM29788n & 255);
                }
            }
            C5920e c5920e3 = new C5920e();
            while (i11 < i10) {
                byte bM29788n2 = ((C5926h) list.get(i11)).m29788n(i14);
                int i23 = i11 + 1;
                int i24 = i23;
                while (true) {
                    if (i24 >= i10) {
                        i13 = i10;
                        break;
                    } else {
                        if (bM29788n2 != ((C5926h) list.get(i24)).m29788n(i14)) {
                            i13 = i24;
                            break;
                        }
                        i24++;
                    }
                }
                if (i23 == i13 && i14 + 1 == ((C5926h) list.get(i11)).size()) {
                    c5920e.writeInt(((Number) list2.get(i11)).intValue());
                    j9 = jM29594c2;
                } else {
                    c5920e.writeInt(((int) (m29594c(c5920e3) + jM29594c2)) * (-1));
                    j9 = jM29594c2;
                    m29592a(j9, c5920e3, i14 + 1, list, i11, i13, list2);
                }
                jM29594c2 = j9;
                i11 = i13;
            }
            c5920e.mo29624P(c5920e3);
        }

        /* JADX INFO: renamed from: b */
        static /* synthetic */ void m29593b(a aVar, long j8, C5920e c5920e, int i8, List list, int i9, int i10, List list2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j8 = 0;
            }
            aVar.m29592a(j8, c5920e, (i11 & 4) != 0 ? 0 : i8, list, (i11 & 16) != 0 ? 0 : i9, (i11 & 32) != 0 ? list.size() : i10, list2);
        }

        /* JADX INFO: renamed from: c */
        private final long m29594c(C5920e c5920e) {
            return c5920e.size() / ((long) 4);
        }

        /* JADX INFO: renamed from: d */
        public final C5903Q m29595d(C5926h... c5926hArr) {
            AbstractC6232n.m31003e(c5926hArr, "byteStrings");
            AbstractC6226h abstractC6226h = null;
            if (c5926hArr.length == 0) {
                return new C5903Q(new C5926h[0], new int[]{0, -1}, abstractC6226h);
            }
            List listU = AbstractC2364j.m11021U(c5926hArr);
            AbstractC2370p.m11049w(listU);
            int size = listU.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i8 = 0; i8 < size; i8++) {
                arrayList.add(-1);
            }
            int length = c5926hArr.length;
            int i9 = 0;
            int i10 = 0;
            while (i9 < length) {
                arrayList.set(AbstractC2370p.m11035i(listU, c5926hArr[i9], 0, 0, 6, null), Integer.valueOf(i10));
                i9++;
                i10++;
            }
            if (((C5926h) listU.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i11 = 0;
            while (i11 < listU.size()) {
                C5926h c5926h = (C5926h) listU.get(i11);
                int i12 = i11 + 1;
                int i13 = i12;
                while (i13 < listU.size()) {
                    C5926h c5926h2 = (C5926h) listU.get(i13);
                    if (!c5926h2.m29784I(c5926h)) {
                        break;
                    }
                    if (c5926h2.size() == c5926h.size()) {
                        throw new IllegalArgumentException(("duplicate option: " + c5926h2).toString());
                    }
                    if (((Number) arrayList.get(i13)).intValue() > ((Number) arrayList.get(i11)).intValue()) {
                        listU.remove(i13);
                        ((Number) arrayList.remove(i13)).intValue();
                    } else {
                        i13++;
                    }
                }
                i11 = i12;
            }
            C5920e c5920e = new C5920e();
            m29593b(this, 0L, c5920e, 0, listU, 0, 0, arrayList, 53, null);
            int iM29594c = (int) m29594c(c5920e);
            int[] iArr = new int[iM29594c];
            for (int i14 = 0; i14 < iM29594c; i14++) {
                iArr[i14] = c5920e.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(c5926hArr, c5926hArr.length);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            return new C5903Q((C5926h[]) objArrCopyOf, iArr, abstractC6226h);
        }

        private a() {
        }
    }

    public /* synthetic */ C5903Q(C5926h[] c5926hArr, int[] iArr, AbstractC6226h abstractC6226h) {
        this(c5926hArr, iArr);
    }

    /* JADX INFO: renamed from: u */
    public static final C5903Q m29585u(C5926h... c5926hArr) {
        return f26369q.m29595d(c5926hArr);
    }

    @Override // p169S6.AbstractC2356b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C5926h) {
            return m29586f((C5926h) obj);
        }
        return false;
    }

    @Override // p169S6.AbstractC2356b
    /* JADX INFO: renamed from: d */
    public int mo10946d() {
        return this.f26370o.length;
    }

    /* JADX INFO: renamed from: f */
    public /* bridge */ boolean m29586f(C5926h c5926h) {
        return super.contains(c5926h);
    }

    @Override // p169S6.AbstractC2358d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C5926h) {
            return m29590o((C5926h) obj);
        }
        return -1;
    }

    @Override // p169S6.AbstractC2358d, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C5926h get(int i8) {
        return this.f26370o[i8];
    }

    @Override // p169S6.AbstractC2358d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C5926h) {
            return m29591r((C5926h) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final C5926h[] m29588m() {
        return this.f26370o;
    }

    /* JADX INFO: renamed from: n */
    public final int[] m29589n() {
        return this.f26371p;
    }

    /* JADX INFO: renamed from: o */
    public /* bridge */ int m29590o(C5926h c5926h) {
        return super.indexOf(c5926h);
    }

    /* JADX INFO: renamed from: r */
    public /* bridge */ int m29591r(C5926h c5926h) {
        return super.lastIndexOf(c5926h);
    }

    private C5903Q(C5926h[] c5926hArr, int[] iArr) {
        this.f26370o = c5926hArr;
        this.f26371p = iArr;
    }
}
