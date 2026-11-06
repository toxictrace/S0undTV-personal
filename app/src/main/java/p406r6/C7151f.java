package p406r6;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p141P5.C1995v;
import p204W5.C2697a;
import p204W5.C2704h;
import p388p6.C6921j;
import p388p6.EnumC6917f;
import p388p6.EnumC6919h;

/* JADX INFO: renamed from: r6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7151f {

    /* JADX INFO: renamed from: a */
    private final String f31145a;

    /* JADX INFO: renamed from: b */
    private final boolean f31146b;

    /* JADX INFO: renamed from: c */
    private final C2704h f31147c;

    /* JADX INFO: renamed from: d */
    private final EnumC6917f f31148d;

    /* JADX INFO: renamed from: r6.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f31149a;

        static {
            int[] iArr = new int[EnumC6919h.values().length];
            f31149a = iArr;
            try {
                iArr[EnumC6919h.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31149a[EnumC6919h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31149a[EnumC6919h.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31149a[EnumC6919h.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31149a[EnumC6919h.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: r6.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b {

        /* JADX INFO: renamed from: a */
        private final EnumC6919h f31150a;

        /* JADX INFO: renamed from: b */
        private final int f31151b;

        /* JADX INFO: renamed from: c */
        private final int f31152c;

        /* JADX INFO: renamed from: d */
        private final int f31153d;

        /* JADX INFO: renamed from: e */
        private final b f31154e;

        /* JADX INFO: renamed from: f */
        private final int f31155f;

        /* synthetic */ b(C7151f c7151f, EnumC6919h enumC6919h, int i8, int i9, int i10, b bVar, C6921j c6921j, a aVar) {
            this(enumC6919h, i8, i9, i10, bVar, c6921j);
        }

        private b(EnumC6919h enumC6919h, int i8, int i9, int i10, b bVar, C6921j c6921j) {
            this.f31150a = enumC6919h;
            this.f31151b = i8;
            EnumC6919h enumC6919h2 = EnumC6919h.BYTE;
            int i11 = (enumC6919h == enumC6919h2 || bVar == null) ? i9 : bVar.f31152c;
            this.f31152c = i11;
            this.f31153d = i10;
            this.f31154e = bVar;
            boolean z8 = false;
            int iM32843j = bVar != null ? bVar.f31155f : 0;
            if ((enumC6919h == enumC6919h2 && bVar == null && i11 != 0) || (bVar != null && i11 != bVar.f31152c)) {
                z8 = true;
            }
            iM32843j = (bVar == null || enumC6919h != bVar.f31150a || z8) ? iM32843j + enumC6919h.m32843j(c6921j) + 4 : iM32843j;
            int i12 = a.f31149a[enumC6919h.ordinal()];
            if (i12 == 1) {
                iM32843j += 13;
            } else if (i12 == 2) {
                iM32843j += i10 == 1 ? 6 : 11;
            } else if (i12 == 3) {
                iM32843j += i10 != 1 ? i10 == 2 ? 7 : 10 : 4;
            } else if (i12 == 4) {
                iM32843j += C7151f.this.f31147c.m12746c(C7151f.this.f31145a.substring(i8, i10 + i8), i9).length * 8;
                if (z8) {
                    iM32843j += 12;
                }
            }
            this.f31155f = iM32843j;
        }
    }

    /* JADX INFO: renamed from: r6.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class c {

        /* JADX INFO: renamed from: a */
        private final List f31157a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final C6921j f31158b;

        /* JADX INFO: renamed from: r6.f$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final class a {

            /* JADX INFO: renamed from: a */
            private final EnumC6919h f31160a;

            /* JADX INFO: renamed from: b */
            private final int f31161b;

            /* JADX INFO: renamed from: c */
            private final int f31162c;

            /* JADX INFO: renamed from: d */
            private final int f31163d;

            a(EnumC6919h enumC6919h, int i8, int i9, int i10) {
                this.f31160a = enumC6919h;
                this.f31161b = i8;
                this.f31162c = i9;
                this.f31163d = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public void m33765d(C2697a c2697a) {
                c2697a.m12680c(this.f31160a.m32842i(), 4);
                if (this.f31163d > 0) {
                    c2697a.m12680c(m33766e(), this.f31160a.m32843j(c.this.f31158b));
                }
                if (this.f31160a == EnumC6919h.ECI) {
                    c2697a.m12680c(C7151f.this.f31147c.m12748e(this.f31162c), 8);
                } else if (this.f31163d > 0) {
                    String str = C7151f.this.f31145a;
                    int i8 = this.f31161b;
                    AbstractC7148c.m33688c(str.substring(i8, this.f31163d + i8), this.f31160a, c2697a, C7151f.this.f31147c.m12747d(this.f31162c));
                }
            }

            /* JADX INFO: renamed from: e */
            private int m33766e() {
                if (this.f31160a != EnumC6919h.BYTE) {
                    return this.f31163d;
                }
                C2704h c2704h = C7151f.this.f31147c;
                String str = C7151f.this.f31145a;
                int i8 = this.f31161b;
                return c2704h.m12746c(str.substring(i8, this.f31163d + i8), this.f31162c).length;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: f */
            public int m33767f(C6921j c6921j) {
                int iM33766e;
                int iM32843j = this.f31160a.m32843j(c6921j);
                int i8 = iM32843j + 4;
                int i9 = a.f31149a[this.f31160a.ordinal()];
                if (i9 != 1) {
                    int i10 = 0;
                    if (i9 == 2) {
                        int i11 = this.f31163d;
                        return i8 + ((i11 / 2) * 11) + (i11 % 2 == 1 ? 6 : 0);
                    }
                    if (i9 == 3) {
                        int i12 = this.f31163d;
                        int i13 = i8 + ((i12 / 3) * 10);
                        int i14 = i12 % 3;
                        if (i14 == 1) {
                            i10 = 4;
                        } else if (i14 == 2) {
                            i10 = 7;
                        }
                        return i13 + i10;
                    }
                    if (i9 != 4) {
                        return i9 != 5 ? i8 : iM32843j + 12;
                    }
                    iM33766e = m33766e() * 8;
                } else {
                    iM33766e = this.f31163d * 13;
                }
                return i8 + iM33766e;
            }

            /* JADX INFO: renamed from: g */
            private String m33768g(String str) {
                StringBuilder sb = new StringBuilder();
                for (int i8 = 0; i8 < str.length(); i8++) {
                    if (str.charAt(i8) < ' ' || str.charAt(i8) > '~') {
                        sb.append('.');
                    } else {
                        sb.append(str.charAt(i8));
                    }
                }
                return sb.toString();
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f31160a);
                sb.append('(');
                if (this.f31160a == EnumC6919h.ECI) {
                    sb.append(C7151f.this.f31147c.m12747d(this.f31162c).displayName());
                } else {
                    String str = C7151f.this.f31145a;
                    int i8 = this.f31161b;
                    sb.append(m33768g(str.substring(i8, this.f31163d + i8)));
                }
                sb.append(')');
                return sb.toString();
            }
        }

        c(C6921j c6921j, b bVar) {
            int i8;
            int i9;
            int i10;
            b bVar2 = bVar;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                i8 = 1;
                if (bVar2 == null) {
                    break;
                }
                int i13 = i11 + bVar2.f31153d;
                b bVar3 = bVar2.f31154e;
                boolean z8 = (bVar2.f31150a == EnumC6919h.BYTE && bVar3 == null && bVar2.f31152c != 0) || !(bVar3 == null || bVar2.f31152c == bVar3.f31152c);
                i8 = z8 ? 1 : i12;
                if (bVar3 == null || bVar3.f31150a != bVar2.f31150a || z8) {
                    this.f31157a.add(0, new a(bVar2.f31150a, bVar2.f31151b, bVar2.f31152c, i13));
                    i10 = 0;
                } else {
                    i10 = i13;
                }
                if (z8) {
                    this.f31157a.add(0, new a(EnumC6919h.ECI, bVar2.f31151b, bVar2.f31152c, 0));
                }
                i12 = i8;
                bVar2 = bVar3;
                i11 = i10;
            }
            if (C7151f.this.f31146b) {
                a aVar = (a) this.f31157a.get(0);
                if (aVar != null) {
                    EnumC6919h enumC6919h = aVar.f31160a;
                    int i14 = i12;
                    EnumC6919h enumC6919h2 = EnumC6919h.ECI;
                    if (enumC6919h != enumC6919h2 && i14 != 0) {
                        this.f31157a.add(0, new a(enumC6919h2, 0, 0, 0));
                    }
                }
                this.f31157a.add(((a) this.f31157a.get(0)).f31160a == EnumC6919h.ECI ? 1 : 0, new a(EnumC6919h.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iM32854j = c6921j.m32854j();
            int iOrdinal = C7151f.m33742m(c6921j).ordinal();
            if (iOrdinal == 0) {
                i9 = 9;
            } else if (iOrdinal != 1) {
                i8 = 27;
                i9 = 40;
            } else {
                i8 = 10;
                i9 = 26;
            }
            int iM33758d = m33758d(c6921j);
            while (iM32854j < i9 && !AbstractC7148c.m33707v(iM33758d, C6921j.m32848i(iM32854j), C7151f.this.f31148d)) {
                iM32854j++;
            }
            while (iM32854j > i8 && AbstractC7148c.m33707v(iM33758d, C6921j.m32848i(iM32854j - 1), C7151f.this.f31148d)) {
                iM32854j--;
            }
            this.f31158b = C6921j.m32848i(iM32854j);
        }

        /* JADX INFO: renamed from: d */
        private int m33758d(C6921j c6921j) {
            Iterator it = this.f31157a.iterator();
            int iM33767f = 0;
            while (it.hasNext()) {
                iM33767f += ((a) it.next()).m33767f(c6921j);
            }
            return iM33767f;
        }

        /* JADX INFO: renamed from: b */
        void m33759b(C2697a c2697a) {
            Iterator it = this.f31157a.iterator();
            while (it.hasNext()) {
                ((a) it.next()).m33765d(c2697a);
            }
        }

        /* JADX INFO: renamed from: c */
        int m33760c() {
            return m33758d(this.f31158b);
        }

        /* JADX INFO: renamed from: e */
        C6921j m33761e() {
            return this.f31158b;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f31157a) {
                if (aVar != null) {
                    sb.append(",");
                }
                sb.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: r6.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum d {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");


        /* JADX INFO: renamed from: n */
        private final String f31169n;

        d(String str) {
            this.f31169n = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f31169n;
        }
    }

    C7151f(String str, Charset charset, boolean z8, EnumC6917f enumC6917f) {
        this.f31145a = str;
        this.f31146b = z8;
        this.f31147c = new C2704h(str, charset, -1);
        this.f31148d = enumC6917f;
    }

    /* JADX INFO: renamed from: h */
    static c m33739h(String str, C6921j c6921j, Charset charset, boolean z8, EnumC6917f enumC6917f) {
        return new C7151f(str, charset, z8, enumC6917f).m33749i(c6921j);
    }

    /* JADX INFO: renamed from: k */
    static int m33740k(EnumC6919h enumC6919h) {
        int i8;
        if (enumC6919h == null || (i8 = a.f31149a[enumC6919h.ordinal()]) == 1) {
            return 0;
        }
        if (i8 == 2) {
            return 1;
        }
        if (i8 == 3) {
            return 2;
        }
        if (i8 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + enumC6919h);
    }

    /* JADX INFO: renamed from: l */
    static C6921j m33741l(d dVar) {
        int iOrdinal = dVar.ordinal();
        if (iOrdinal != 0) {
            return iOrdinal != 1 ? C6921j.m32848i(40) : C6921j.m32848i(26);
        }
        return C6921j.m32848i(9);
    }

    /* JADX INFO: renamed from: m */
    static d m33742m(C6921j c6921j) {
        if (c6921j.m32854j() <= 9) {
            return d.SMALL;
        }
        return c6921j.m32854j() <= 26 ? d.MEDIUM : d.LARGE;
    }

    /* JADX INFO: renamed from: n */
    static boolean m33743n(char c9) {
        return AbstractC7148c.m33701p(c9) != -1;
    }

    /* JADX INFO: renamed from: o */
    static boolean m33744o(char c9) {
        return AbstractC7148c.m33704s(String.valueOf(c9));
    }

    /* JADX INFO: renamed from: p */
    static boolean m33745p(char c9) {
        return c9 >= '0' && c9 <= '9';
    }

    /* JADX INFO: renamed from: e */
    void m33746e(b[][][] bVarArr, int i8, b bVar) {
        b[] bVarArr2 = bVarArr[i8 + bVar.f31153d][bVar.f31152c];
        int iM33740k = m33740k(bVar.f31150a);
        b bVar2 = bVarArr2[iM33740k];
        if (bVar2 == null || bVar2.f31155f > bVar.f31155f) {
            bVarArr2[iM33740k] = bVar;
        }
    }

    /* JADX INFO: renamed from: f */
    void m33747f(C6921j c6921j, b[][][] bVarArr, int i8, b bVar) {
        int i9;
        int iM12750g = this.f31147c.m12750g();
        int iM12749f = this.f31147c.m12749f();
        if (iM12749f < 0 || !this.f31147c.m12744a(this.f31145a.charAt(i8), iM12749f)) {
            iM12749f = 0;
        } else {
            iM12750g = iM12749f + 1;
        }
        int i10 = iM12750g;
        for (int i11 = iM12749f; i11 < i10; i11++) {
            if (this.f31147c.m12744a(this.f31145a.charAt(i8), i11)) {
                m33746e(bVarArr, i8, new b(this, EnumC6919h.BYTE, i8, i11, 1, bVar, c6921j, null));
            }
        }
        EnumC6919h enumC6919h = EnumC6919h.KANJI;
        if (m33748g(enumC6919h, this.f31145a.charAt(i8))) {
            m33746e(bVarArr, i8, new b(this, enumC6919h, i8, 0, 1, bVar, c6921j, null));
        }
        int length = this.f31145a.length();
        EnumC6919h enumC6919h2 = EnumC6919h.ALPHANUMERIC;
        int i12 = 2;
        if (m33748g(enumC6919h2, this.f31145a.charAt(i8))) {
            int i13 = i8 + 1;
            m33746e(bVarArr, i8, new b(this, enumC6919h2, i8, 0, (i13 >= length || !m33748g(enumC6919h2, this.f31145a.charAt(i13))) ? 1 : 2, bVar, c6921j, null));
        }
        EnumC6919h enumC6919h3 = EnumC6919h.NUMERIC;
        if (m33748g(enumC6919h3, this.f31145a.charAt(i8))) {
            int i14 = i8 + 1;
            if (i14 >= length || !m33748g(enumC6919h3, this.f31145a.charAt(i14))) {
                i9 = 1;
            } else {
                int i15 = i8 + 2;
                if (i15 < length && m33748g(enumC6919h3, this.f31145a.charAt(i15))) {
                    i12 = 3;
                }
                i9 = i12;
            }
            m33746e(bVarArr, i8, new b(this, enumC6919h3, i8, 0, i9, bVar, c6921j, null));
        }
    }

    /* JADX INFO: renamed from: g */
    boolean m33748g(EnumC6919h enumC6919h, char c9) {
        int i8 = a.f31149a[enumC6919h.ordinal()];
        if (i8 == 1) {
            return m33744o(c9);
        }
        if (i8 == 2) {
            return m33743n(c9);
        }
        if (i8 != 3) {
            return i8 == 4;
        }
        return m33745p(c9);
    }

    /* JADX INFO: renamed from: i */
    c m33749i(C6921j c6921j) throws C1995v {
        if (c6921j != null) {
            c cVarM33750j = m33750j(c6921j);
            if (AbstractC7148c.m33707v(cVarM33750j.m33760c(), m33741l(m33742m(cVarM33750j.m33761e())), this.f31148d)) {
                return cVarM33750j;
            }
            throw new C1995v("Data too big for version" + c6921j);
        }
        C6921j[] c6921jArr = {m33741l(d.SMALL), m33741l(d.MEDIUM), m33741l(d.LARGE)};
        c[] cVarArr = {m33750j(c6921jArr[0]), m33750j(c6921jArr[1]), m33750j(c6921jArr[2])};
        int i8 = Integer.MAX_VALUE;
        int i9 = -1;
        for (int i10 = 0; i10 < 3; i10++) {
            int iM33760c = cVarArr[i10].m33760c();
            if (AbstractC7148c.m33707v(iM33760c, c6921jArr[i10], this.f31148d) && iM33760c < i8) {
                i8 = iM33760c;
                i9 = i10;
            }
        }
        if (i9 >= 0) {
            return cVarArr[i9];
        }
        throw new C1995v("Data too big for any version");
    }

    /* JADX INFO: renamed from: j */
    c m33750j(C6921j c6921j) throws C1995v {
        int length = this.f31145a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.f31147c.m12750g(), 4);
        m33747f(c6921j, bVarArr, 0, null);
        for (int i8 = 1; i8 <= length; i8++) {
            for (int i9 = 0; i9 < this.f31147c.m12750g(); i9++) {
                for (int i10 = 0; i10 < 4; i10++) {
                    b bVar = bVarArr[i8][i9][i10];
                    if (bVar != null && i8 < length) {
                        m33747f(c6921j, bVarArr, i8, bVar);
                    }
                }
            }
        }
        int i11 = -1;
        int i12 = Integer.MAX_VALUE;
        int i13 = -1;
        for (int i14 = 0; i14 < this.f31147c.m12750g(); i14++) {
            for (int i15 = 0; i15 < 4; i15++) {
                b bVar2 = bVarArr[length][i14][i15];
                if (bVar2 != null && bVar2.f31155f < i12) {
                    i12 = bVar2.f31155f;
                    i11 = i14;
                    i13 = i15;
                }
            }
        }
        if (i11 >= 0) {
            return new c(c6921j, bVarArr[length][i11][i13]);
        }
        throw new C1995v("Internal error: failed to encode \"" + this.f31145a + "\"");
    }
}
