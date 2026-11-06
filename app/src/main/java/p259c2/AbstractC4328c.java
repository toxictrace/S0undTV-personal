package p259c2;

import android.database.Cursor;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import p160R6.C2272d;
import p160R6.C2280l;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p227Z1.AbstractC3040a;
import p227Z1.AbstractC3043d;
import p227Z1.InterfaceC3044e;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3147f;
import p237a2.InterfaceC3148g;
import p237a2.InterfaceC3149h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: c2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4328c implements InterfaceC3044e {

    /* JADX INFO: renamed from: q */
    public static final a f20202q = new a(null);

    /* JADX INFO: renamed from: n */
    private final InterfaceC3145d f20203n;

    /* JADX INFO: renamed from: o */
    private final String f20204o;

    /* JADX INFO: renamed from: p */
    private boolean f20205p;

    /* JADX INFO: renamed from: c2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: c2.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static abstract class AbstractC8110a {

            /* JADX INFO: renamed from: c2.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final class C8111a extends AbstractC8110a {

                /* JADX INFO: renamed from: a */
                public static final C8111a f20206a = new C8111a();

                private C8111a() {
                    super(null);
                }
            }

            public /* synthetic */ AbstractC8110a(AbstractC6226h abstractC6226h) {
                this();
            }

            private AbstractC8110a() {
            }
        }

        /* JADX INFO: renamed from: c2.c$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private enum b {
            END,
            ROLLBACK,
            BEGIN_EXCLUSIVE,
            BEGIN_IMMEDIATE,
            BEGIN_DEFERRED;


            /* JADX INFO: renamed from: t */
            private static final /* synthetic */ InterfaceC2980a f20213t = AbstractC2981b.m13799a(m22728b());
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final AbstractC8110a m22722b(String str, String str2) {
            if (AbstractC6232n.m30999a(str, "PRA")) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
                if (AbstractC6817n.m32523T(AbstractC6817n.m32514O0(lowerCase, "journal_mode", ""), "=", false, 2, null)) {
                    return AbstractC8110a.C8111a.f20206a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        private final int m22723d(String str) {
            String str2;
            int i8;
            int length = str.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i9 = 0;
            while (i9 < length) {
                char cCharAt = str.charAt(i9);
                if (AbstractC6232n.m31004f(cCharAt, 32) <= 0) {
                    i9++;
                } else {
                    if (cCharAt != '-') {
                        str2 = str;
                        if (cCharAt == '/') {
                            int iE0 = i9 + 1;
                            if (str2.charAt(iE0) == '*') {
                                do {
                                    String str3 = str2;
                                    iE0 = AbstractC6817n.m32539e0(str3, '*', iE0 + 1, false, 4, null);
                                    str2 = str3;
                                    if (iE0 >= 0) {
                                        i8 = iE0 + 1;
                                        if (i8 >= length) {
                                            break;
                                        }
                                    } else {
                                        return -1;
                                    }
                                } while (str2.charAt(i8) != '/');
                                i9 = iE0 + 2;
                                str = str2;
                            }
                        }
                        return i9;
                    }
                    if (str.charAt(i9 + 1) != '-') {
                        return i9;
                    }
                    str2 = str;
                    int iE1 = AbstractC6817n.m32539e0(str2, '\n', i9 + 2, false, 4, null);
                    if (iE1 < 0) {
                        return -1;
                    }
                    i9 = iE1 + 1;
                    str = str2;
                }
            }
            return -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        
            if (r5.equals("END") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        
            if (r5.equals("COM") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            return p259c2.AbstractC4328c.a.b.f20207n;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final p259c2.AbstractC4328c.a.b m22724e(java.lang.String r5, java.lang.String r6) {
            /*
                r4 = this;
                int r0 = r5.hashCode()
                r1 = 2
                r2 = 0
                r3 = 0
                switch(r0) {
                    case 65636: goto L35;
                    case 66913: goto L29;
                    case 68795: goto L20;
                    case 81327: goto Lb;
                    default: goto La;
                }
            La:
                goto L3d
            Lb:
                java.lang.String r0 = "ROL"
                boolean r5 = r5.equals(r0)
                if (r5 != 0) goto L14
                goto L3d
            L14:
                java.lang.String r5 = " TO "
                boolean r5 = p379o7.AbstractC6817n.m32523T(r6, r5, r2, r1, r3)
                if (r5 == 0) goto L1d
                return r3
            L1d:
                c2.c$a$b r5 = p259c2.AbstractC4328c.a.b.ROLLBACK
                return r5
            L20:
                java.lang.String r6 = "END"
                boolean r5 = r5.equals(r6)
                if (r5 != 0) goto L32
                goto L3d
            L29:
                java.lang.String r6 = "COM"
                boolean r5 = r5.equals(r6)
                if (r5 != 0) goto L32
                goto L3d
            L32:
                c2.c$a$b r5 = p259c2.AbstractC4328c.a.b.END
                return r5
            L35:
                java.lang.String r0 = "BEG"
                boolean r5 = r5.equals(r0)
                if (r5 != 0) goto L3e
            L3d:
                return r3
            L3e:
                java.lang.String r5 = "EXCLUSIVE"
                boolean r5 = p379o7.AbstractC6817n.m32523T(r6, r5, r2, r1, r3)
                if (r5 == 0) goto L49
                c2.c$a$b r5 = p259c2.AbstractC4328c.a.b.BEGIN_EXCLUSIVE
                return r5
            L49:
                java.lang.String r5 = "IMMEDIATE"
                boolean r5 = p379o7.AbstractC6817n.m32523T(r6, r5, r2, r1, r3)
                if (r5 == 0) goto L54
                c2.c$a$b r5 = p259c2.AbstractC4328c.a.b.BEGIN_IMMEDIATE
                return r5
            L54:
                c2.c$a$b r5 = p259c2.AbstractC4328c.a.b.BEGIN_DEFERRED
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p259c2.AbstractC4328c.a.m22724e(java.lang.String, java.lang.String):c2.c$a$b");
        }

        /* JADX INFO: renamed from: f */
        private final boolean m22725f(String str) {
            int iHashCode = str.hashCode();
            if (iHashCode == 79487) {
                return str.equals("PRA");
            }
            if (iHashCode != 81978) {
                return iHashCode == 85954 && str.equals("WIT");
            }
            return str.equals("SEL");
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC4328c m22726a(InterfaceC3145d interfaceC3145d, String str) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            AbstractC6232n.m31003e(str, "sql");
            String upperCase = AbstractC6817n.m32532X0(str).toString().toUpperCase(Locale.ROOT);
            AbstractC6232n.m31002d(upperCase, "toUpperCase(...)");
            String strM22727c = m22727c(upperCase);
            if (strM22727c == null) {
                return new c(interfaceC3145d, str);
            }
            b bVarM22724e = m22724e(strM22727c, upperCase);
            if (bVarM22724e != null) {
                return new e(interfaceC3145d, str, bVarM22724e);
            }
            if (m22722b(strM22727c, upperCase) instanceof AbstractC8110a.C8111a) {
                return new b(interfaceC3145d, str, new d(interfaceC3145d, str));
            }
            return m22725f(strM22727c) ? new d(interfaceC3145d, str) : new c(interfaceC3145d, str);
        }

        /* JADX INFO: renamed from: c */
        public final String m22727c(String str) {
            AbstractC6232n.m31003e(str, "sql");
            int iM22723d = m22723d(str);
            if (iM22723d < 0 || iM22723d > str.length()) {
                return null;
            }
            String strSubstring = str.substring(iM22723d, Math.min(iM22723d + 3, str.length()));
            AbstractC6232n.m31002d(strSubstring, "substring(...)");
            return strSubstring;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c2.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends AbstractC4328c implements InterfaceC3044e {

        /* JADX INFO: renamed from: r */
        private final AbstractC4328c f20214r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC3145d interfaceC3145d, String str, AbstractC4328c abstractC4328c) {
            super(interfaceC3145d, str, null);
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            AbstractC6232n.m31003e(str, "sql");
            AbstractC6232n.m31003e(abstractC4328c, "delegate");
            this.f20214r = abstractC4328c;
        }

        @Override // p259c2.AbstractC4328c, p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: Q */
        public boolean mo11339Q(int i8) {
            return this.f20214r.mo11339Q(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: U0 */
        public boolean mo11340U0() {
            boolean zMo11340U0 = this.f20214r.mo11340U0();
            if (AbstractC6817n.m32622C(mo11345x0(0), "wal", true)) {
                m22718a().mo12230b0();
                return zMo11340U0;
            }
            m22718a().mo12224A();
            return zMo11340U0;
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: W */
        public void mo11341W(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            this.f20214r.mo11341W(i8, str);
        }

        @Override // p227Z1.InterfaceC3044e, java.lang.AutoCloseable
        public void close() {
            this.f20214r.close();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: g */
        public void mo11342g(int i8, long j8) {
            this.f20214r.mo11342g(i8, j8);
        }

        @Override // p227Z1.InterfaceC3044e
        public int getColumnCount() {
            return this.f20214r.getColumnCount();
        }

        @Override // p227Z1.InterfaceC3044e
        public String getColumnName(int i8) {
            return this.f20214r.getColumnName(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        public long getLong(int i8) {
            return this.f20214r.getLong(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: h */
        public void mo11343h(int i8) {
            this.f20214r.mo11343h(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        public boolean isNull(int i8) {
            return this.f20214r.isNull(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: l */
        public void mo11344l() {
            this.f20214r.mo11344l();
        }

        @Override // p227Z1.InterfaceC3044e
        public void reset() {
            this.f20214r.reset();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: x0 */
        public String mo11345x0(int i8) {
            return this.f20214r.mo11345x0(i8);
        }
    }

    /* JADX INFO: renamed from: c2.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends AbstractC4328c {

        /* JADX INFO: renamed from: r */
        private final InterfaceC3149h f20215r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC3145d interfaceC3145d, String str) {
            super(interfaceC3145d, str, null);
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            AbstractC6232n.m31003e(str, "sql");
            this.f20215r = interfaceC3145d.mo12227H(str);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: U0 */
        public boolean mo11340U0() {
            m22721k();
            this.f20215r.mo12257f();
            return false;
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: W */
        public void mo11341W(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            m22721k();
            this.f20215r.mo10398C(i8, str);
        }

        @Override // p227Z1.InterfaceC3044e, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f20215r.close();
            m22720c(true);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: g */
        public void mo11342g(int i8, long j8) {
            m22721k();
            this.f20215r.mo10402g(i8, j8);
        }

        @Override // p227Z1.InterfaceC3044e
        public int getColumnCount() {
            m22721k();
            return 0;
        }

        @Override // p227Z1.InterfaceC3044e
        public String getColumnName(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        public long getLong(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: h */
        public void mo11343h(int i8) {
            m22721k();
            this.f20215r.mo10403h(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        public boolean isNull(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: l */
        public void mo11344l() {
            m22721k();
            this.f20215r.mo12258l();
        }

        @Override // p227Z1.InterfaceC3044e
        public void reset() {
            m22721k();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: x0 */
        public String mo11345x0(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }
    }

    /* JADX INFO: renamed from: c2.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends AbstractC4328c {

        /* JADX INFO: renamed from: x */
        public static final a f20216x = new a(null);

        /* JADX INFO: renamed from: r */
        private int[] f20217r;

        /* JADX INFO: renamed from: s */
        private long[] f20218s;

        /* JADX INFO: renamed from: t */
        private double[] f20219t;

        /* JADX INFO: renamed from: u */
        private String[] f20220u;

        /* JADX INFO: renamed from: v */
        private byte[][] f20221v;

        /* JADX INFO: renamed from: w */
        private Cursor f20222w;

        /* JADX INFO: renamed from: c2.c$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: c2.c$d$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class b implements InterfaceC3148g {
            b() {
            }

            @Override // p237a2.InterfaceC3148g
            /* JADX INFO: renamed from: a */
            public void mo10400a(InterfaceC3147f interfaceC3147f) {
                AbstractC6232n.m31003e(interfaceC3147f, "statement");
                int length = d.this.f20217r.length;
                for (int i8 = 1; i8 < length; i8++) {
                    int i9 = d.this.f20217r[i8];
                    if (i9 == 1) {
                        interfaceC3147f.mo10402g(i8, d.this.f20218s[i8]);
                    } else if (i9 == 2) {
                        interfaceC3147f.mo10399K(i8, d.this.f20219t[i8]);
                    } else if (i9 == 3) {
                        String str = d.this.f20220u[i8];
                        AbstractC6232n.m31000b(str);
                        interfaceC3147f.mo10398C(i8, str);
                    } else if (i9 == 4) {
                        byte[] bArr = d.this.f20221v[i8];
                        AbstractC6232n.m31000b(bArr);
                        interfaceC3147f.mo10404j0(i8, bArr);
                    } else if (i9 == 5) {
                        interfaceC3147f.mo10403h(i8);
                    }
                }
            }

            @Override // p237a2.InterfaceC3148g
            /* JADX INFO: renamed from: b */
            public String mo10401b() {
                return d.this.m22719b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3145d interfaceC3145d, String str) {
            super(interfaceC3145d, str, null);
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            AbstractC6232n.m31003e(str, "sql");
            this.f20217r = new int[0];
            this.f20218s = new long[0];
            this.f20219t = new double[0];
            this.f20220u = new String[0];
            this.f20221v = new byte[0][];
        }

        /* JADX INFO: renamed from: O */
        private final void m22730O(int i8, int i9) {
            int i10 = i9 + 1;
            int[] iArr = this.f20217r;
            if (iArr.length < i10) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
                AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
                this.f20217r = iArrCopyOf;
            }
            if (i8 == 1) {
                long[] jArr = this.f20218s;
                if (jArr.length < i10) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
                    AbstractC6232n.m31002d(jArrCopyOf, "copyOf(...)");
                    this.f20218s = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i8 == 2) {
                double[] dArr = this.f20219t;
                if (dArr.length < i10) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i10);
                    AbstractC6232n.m31002d(dArrCopyOf, "copyOf(...)");
                    this.f20219t = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i8 == 3) {
                String[] strArr = this.f20220u;
                if (strArr.length < i10) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i10);
                    AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
                    this.f20220u = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i8 != 4) {
                return;
            }
            byte[][] bArr = this.f20221v;
            if (bArr.length < i10) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i10);
                AbstractC6232n.m31002d(objArrCopyOf2, "copyOf(...)");
                this.f20221v = (byte[][]) objArrCopyOf2;
            }
        }

        /* JADX INFO: renamed from: V */
        private final void m22731V() {
            if (this.f20222w == null) {
                this.f20222w = m22718a().mo12242z0(new b());
            }
        }

        /* JADX INFO: renamed from: X */
        private final void m22732X(Cursor cursor, int i8) {
            if (i8 < 0 || i8 >= cursor.getColumnCount()) {
                AbstractC3040a.m14028b(25, "column index out of range");
                throw new C2272d();
            }
        }

        /* JADX INFO: renamed from: Y */
        private final Cursor m22733Y() {
            Cursor cursor = this.f20222w;
            if (cursor != null) {
                return cursor;
            }
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: U0 */
        public boolean mo11340U0() {
            m22721k();
            m22731V();
            Cursor cursor = this.f20222w;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            throw new IllegalStateException("Required value was null.");
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: W */
        public void mo11341W(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            m22721k();
            m22730O(3, i8);
            this.f20217r[i8] = 3;
            this.f20220u[i8] = str;
        }

        @Override // p227Z1.InterfaceC3044e, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                mo11344l();
                reset();
            }
            m22720c(true);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: g */
        public void mo11342g(int i8, long j8) {
            m22721k();
            m22730O(1, i8);
            this.f20217r[i8] = 1;
            this.f20218s[i8] = j8;
        }

        @Override // p227Z1.InterfaceC3044e
        public int getColumnCount() {
            m22721k();
            m22731V();
            Cursor cursor = this.f20222w;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // p227Z1.InterfaceC3044e
        public String getColumnName(int i8) {
            m22721k();
            m22731V();
            Cursor cursor = this.f20222w;
            if (cursor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m22732X(cursor, i8);
            String columnName = cursor.getColumnName(i8);
            AbstractC6232n.m31002d(columnName, "getColumnName(...)");
            return columnName;
        }

        @Override // p227Z1.InterfaceC3044e
        public long getLong(int i8) {
            m22721k();
            Cursor cursorM22733Y = m22733Y();
            m22732X(cursorM22733Y, i8);
            return cursorM22733Y.getLong(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: h */
        public void mo11343h(int i8) {
            m22721k();
            m22730O(5, i8);
            this.f20217r[i8] = 5;
        }

        @Override // p227Z1.InterfaceC3044e
        public boolean isNull(int i8) {
            m22721k();
            Cursor cursorM22733Y = m22733Y();
            m22732X(cursorM22733Y, i8);
            return cursorM22733Y.isNull(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: l */
        public void mo11344l() {
            m22721k();
            this.f20217r = new int[0];
            this.f20218s = new long[0];
            this.f20219t = new double[0];
            this.f20220u = new String[0];
            this.f20221v = new byte[0][];
        }

        @Override // p227Z1.InterfaceC3044e
        public void reset() {
            m22721k();
            Cursor cursor = this.f20222w;
            if (cursor != null) {
                cursor.close();
            }
            this.f20222w = null;
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: x0 */
        public String mo11345x0(int i8) {
            m22721k();
            Cursor cursorM22733Y = m22733Y();
            m22732X(cursorM22733Y, i8);
            String string = cursorM22733Y.getString(i8);
            AbstractC6232n.m31002d(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: c2.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e extends AbstractC4328c {

        /* JADX INFO: renamed from: r */
        private final a.b f20224r;

        /* JADX INFO: renamed from: c2.c$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f20225a;

            static {
                int[] iArr = new int[a.b.values().length];
                try {
                    iArr[a.b.END.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.b.ROLLBACK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.b.BEGIN_EXCLUSIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.b.BEGIN_IMMEDIATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.b.BEGIN_DEFERRED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f20225a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC3145d interfaceC3145d, String str, a.b bVar) {
            super(interfaceC3145d, str, null);
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            AbstractC6232n.m31003e(str, "sql");
            AbstractC6232n.m31003e(bVar, "operation");
            this.f20224r = bVar;
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: U0 */
        public boolean mo11340U0() {
            int i8 = a.f20225a[this.f20224r.ordinal()];
            if (i8 == 1) {
                m22718a().mo12231e0();
                m22718a().mo12240t0();
                return false;
            }
            if (i8 == 2) {
                m22718a().mo12240t0();
                return false;
            }
            if (i8 == 3) {
                m22718a().mo12237o();
                return false;
            }
            if (i8 == 4) {
                m22718a().mo12233h0();
                return false;
            }
            if (i8 != 5) {
                throw new C2280l();
            }
            m22718a().mo12228L();
            return false;
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: W */
        public void mo11341W(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            m22721k();
            AbstractC3040a.m14028b(25, "column index out of range");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e, java.lang.AutoCloseable
        public void close() {
            m22720c(true);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: g */
        public void mo11342g(int i8, long j8) {
            m22721k();
            AbstractC3040a.m14028b(25, "column index out of range");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        public int getColumnCount() {
            m22721k();
            return 0;
        }

        @Override // p227Z1.InterfaceC3044e
        public String getColumnName(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        public long getLong(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: h */
        public void mo11343h(int i8) {
            m22721k();
            AbstractC3040a.m14028b(25, "column index out of range");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        public boolean isNull(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: l */
        public void mo11344l() {
            m22721k();
        }

        @Override // p227Z1.InterfaceC3044e
        public void reset() {
            m22721k();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: x0 */
        public String mo11345x0(int i8) {
            m22721k();
            AbstractC3040a.m14028b(21, "no row");
            throw new C2272d();
        }
    }

    public /* synthetic */ AbstractC4328c(InterfaceC3145d interfaceC3145d, String str, AbstractC6226h abstractC6226h) {
        this(interfaceC3145d, str);
    }

    @Override // p227Z1.InterfaceC3044e
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ boolean mo11339Q(int i8) {
        return AbstractC3043d.m14029a(this, i8);
    }

    /* JADX INFO: renamed from: a */
    protected final InterfaceC3145d m22718a() {
        return this.f20203n;
    }

    /* JADX INFO: renamed from: b */
    protected final String m22719b() {
        return this.f20204o;
    }

    /* JADX INFO: renamed from: c */
    protected final void m22720c(boolean z8) {
        this.f20205p = z8;
    }

    protected final boolean isClosed() {
        return this.f20205p;
    }

    /* JADX INFO: renamed from: k */
    protected final void m22721k() {
        if (this.f20205p) {
            AbstractC3040a.m14028b(21, "statement is closed");
            throw new C2272d();
        }
    }

    private AbstractC4328c(InterfaceC3145d interfaceC3145d, String str) {
        this.f20203n = interfaceC3145d;
        this.f20204o = str;
    }
}
