package p191V1;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.util.Arrays;
import java.util.List;
import p155R1.InterfaceC2227f;
import p160R6.C2267A;
import p237a2.AbstractC3144c;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3146e;
import p237a2.InterfaceC3147f;
import p237a2.InterfaceC3148g;
import p237a2.InterfaceC3149h;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6238t;

/* JADX INFO: renamed from: V1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2586g implements InterfaceC3146e, InterfaceC2227f {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3146e f10977n;

    /* JADX INFO: renamed from: o */
    private final C2581b f10978o;

    /* JADX INFO: renamed from: p */
    private final a f10979p;

    /* JADX INFO: renamed from: V1.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC3145d {

        /* JADX INFO: renamed from: n */
        private final C2581b f10980n;

        /* JADX INFO: renamed from: V1.g$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final /* synthetic */ class b extends AbstractC6230l implements InterfaceC6123l {

            /* JADX INFO: renamed from: w */
            public static final b f10982w = new b();

            b() {
                super(1, InterfaceC3145d.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final Boolean mo103a(InterfaceC3145d interfaceC3145d) {
                AbstractC6232n.m31003e(interfaceC3145d, "p0");
                return Boolean.valueOf(interfaceC3145d.mo12236j());
            }
        }

        public a(C2581b c2581b) {
            AbstractC6232n.m31003e(c2581b, "autoCloser");
            this.f10980n = c2581b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: J */
        public static final int m12216J(String str, int i8, ContentValues contentValues, String str2, Object[] objArr, InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            return interfaceC3145d.mo12235i0(str, i8, contentValues, str2, objArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final C2267A m12221m(String str, InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            interfaceC3145d.mo12225B(str);
            return C2267A.f9604a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final C2267A m12222n(String str, Object[] objArr, InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            interfaceC3145d.mo12232f0(str, objArr);
            return C2267A.f9604a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public static final Object m12223v(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "it");
            return null;
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: A */
        public void mo12224A() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: B */
        public void mo12225B(final String str) {
            AbstractC6232n.m31003e(str, "sql");
            this.f10980n.m12207h(new InterfaceC6123l() { // from class: V1.e
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C2586g.a.m12221m(str, (InterfaceC3145d) obj);
                }
            });
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: E */
        public Cursor mo12226E(InterfaceC3148g interfaceC3148g, CancellationSignal cancellationSignal) {
            AbstractC6232n.m31003e(interfaceC3148g, "query");
            try {
                return new c(this.f10980n.m12209j().mo12226E(interfaceC3148g, cancellationSignal), this.f10980n);
            } catch (Throwable th) {
                this.f10980n.m12206g();
                throw th;
            }
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: H */
        public InterfaceC3149h mo12227H(String str) {
            AbstractC6232n.m31003e(str, "sql");
            return new b(str, this.f10980n);
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: L */
        public /* synthetic */ void mo12228L() {
            AbstractC3144c.m14291a(this);
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: Q0 */
        public boolean mo12229Q0() {
            return ((Boolean) this.f10980n.m12207h(new AbstractC6238t() { // from class: V1.g.a.c
                @Override // p361m7.InterfaceC6681f
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC3145d) obj).mo12229Q0());
                }
            })).booleanValue();
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: b0 */
        public boolean mo12230b0() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f10980n.m12205f();
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: e0 */
        public void mo12231e0() {
            InterfaceC3145d interfaceC3145dM12208i = this.f10980n.m12208i();
            AbstractC6232n.m31000b(interfaceC3145dM12208i);
            interfaceC3145dM12208i.mo12231e0();
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: f0 */
        public void mo12232f0(final String str, final Object[] objArr) {
            AbstractC6232n.m31003e(str, "sql");
            AbstractC6232n.m31003e(objArr, "bindArgs");
            this.f10980n.m12207h(new InterfaceC6123l() { // from class: V1.f
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C2586g.a.m12222n(str, objArr, (InterfaceC3145d) obj);
                }
            });
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: h0 */
        public void mo12233h0() {
            try {
                this.f10980n.m12209j().mo12233h0();
            } catch (Throwable th) {
                this.f10980n.m12206g();
                throw th;
            }
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: i */
        public String mo12234i() {
            return (String) this.f10980n.m12207h(new AbstractC6238t() { // from class: V1.g.a.d
                @Override // p361m7.InterfaceC6681f
                public Object get(Object obj) {
                    return ((InterfaceC3145d) obj).mo12234i();
                }
            });
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: i0 */
        public int mo12235i0(final String str, final int i8, final ContentValues contentValues, final String str2, final Object[] objArr) {
            AbstractC6232n.m31003e(str, "table");
            AbstractC6232n.m31003e(contentValues, "values");
            return ((Number) this.f10980n.m12207h(new InterfaceC6123l() { // from class: V1.d
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return Integer.valueOf(C2586g.a.m12216J(str, i8, contentValues, str2, objArr, (InterfaceC3145d) obj));
                }
            })).intValue();
        }

        @Override // p237a2.InterfaceC3145d
        public boolean isOpen() {
            return this.f10980n.m12212m();
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: j */
        public boolean mo12236j() {
            if (this.f10980n.m12208i() == null) {
                return false;
            }
            return ((Boolean) this.f10980n.m12207h(b.f10982w)).booleanValue();
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: o */
        public void mo12237o() {
            try {
                this.f10980n.m12209j().mo12237o();
            } catch (Throwable th) {
                this.f10980n.m12206g();
                throw th;
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m12238r() {
            this.f10980n.m12207h(new InterfaceC6123l() { // from class: V1.c
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C2586g.a.m12223v((InterfaceC3145d) obj);
                }
            });
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: r0 */
        public Cursor mo12239r0(String str) {
            AbstractC6232n.m31003e(str, "query");
            try {
                return new c(this.f10980n.m12209j().mo12239r0(str), this.f10980n);
            } catch (Throwable th) {
                this.f10980n.m12206g();
                throw th;
            }
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: t0 */
        public void mo12240t0() {
            try {
                InterfaceC3145d interfaceC3145dM12208i = this.f10980n.m12208i();
                AbstractC6232n.m31000b(interfaceC3145dM12208i);
                interfaceC3145dM12208i.mo12240t0();
            } finally {
                this.f10980n.m12206g();
            }
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: w */
        public List mo12241w() {
            return (List) this.f10980n.m12207h(new AbstractC6238t() { // from class: V1.g.a.a
                @Override // p361m7.InterfaceC6681f
                public Object get(Object obj) {
                    return ((InterfaceC3145d) obj).mo12241w();
                }
            });
        }

        @Override // p237a2.InterfaceC3145d
        /* JADX INFO: renamed from: z0 */
        public Cursor mo12242z0(InterfaceC3148g interfaceC3148g) {
            AbstractC6232n.m31003e(interfaceC3148g, "query");
            try {
                return new c(this.f10980n.m12209j().mo12242z0(interfaceC3148g), this.f10980n);
            } catch (Throwable th) {
                this.f10980n.m12206g();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V1.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC3149h {

        /* JADX INFO: renamed from: u */
        public static final a f10985u = new a(null);

        /* JADX INFO: renamed from: n */
        private final String f10986n;

        /* JADX INFO: renamed from: o */
        private final C2581b f10987o;

        /* JADX INFO: renamed from: p */
        private int[] f10988p;

        /* JADX INFO: renamed from: q */
        private long[] f10989q;

        /* JADX INFO: renamed from: r */
        private double[] f10990r;

        /* JADX INFO: renamed from: s */
        private String[] f10991s;

        /* JADX INFO: renamed from: t */
        private byte[][] f10992t;

        /* JADX INFO: renamed from: V1.g$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            private a() {
            }
        }

        public b(String str, C2581b c2581b) {
            AbstractC6232n.m31003e(str, "sql");
            AbstractC6232n.m31003e(c2581b, "autoCloser");
            this.f10986n = str;
            this.f10987o = c2581b;
            this.f10988p = new int[0];
            this.f10989q = new long[0];
            this.f10990r = new double[0];
            this.f10991s = new String[0];
            this.f10992t = new byte[0][];
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: J */
        public static final int m12244J(InterfaceC3149h interfaceC3149h) {
            AbstractC6232n.m31003e(interfaceC3149h, "obj");
            return interfaceC3149h.mo12255G();
        }

        /* JADX INFO: renamed from: O */
        private final Object m12245O(final InterfaceC6123l interfaceC6123l) {
            return this.f10987o.m12207h(new InterfaceC6123l() { // from class: V1.j
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C2586g.b.m12246V(this.f10995n, interfaceC6123l, (InterfaceC3145d) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: V */
        public static final Object m12246V(b bVar, InterfaceC6123l interfaceC6123l, InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            InterfaceC3149h interfaceC3149hMo12227H = interfaceC3145d.mo12227H(bVar.f10986n);
            bVar.m12251m(interfaceC3149hMo12227H);
            return interfaceC6123l.mo103a(interfaceC3149hMo12227H);
        }

        /* JADX INFO: renamed from: m */
        private final void m12251m(InterfaceC3147f interfaceC3147f) {
            int length = this.f10988p.length;
            for (int i8 = 1; i8 < length; i8++) {
                int i9 = this.f10988p[i8];
                if (i9 == 1) {
                    interfaceC3147f.mo10402g(i8, this.f10989q[i8]);
                } else if (i9 == 2) {
                    interfaceC3147f.mo10399K(i8, this.f10990r[i8]);
                } else if (i9 == 3) {
                    String str = this.f10991s[i8];
                    AbstractC6232n.m31000b(str);
                    interfaceC3147f.mo10398C(i8, str);
                } else if (i9 == 4) {
                    byte[] bArr = this.f10992t[i8];
                    AbstractC6232n.m31000b(bArr);
                    interfaceC3147f.mo10404j0(i8, bArr);
                } else if (i9 == 5) {
                    interfaceC3147f.mo10403h(i8);
                }
            }
        }

        /* JADX INFO: renamed from: n */
        private final void m12252n(int i8, int i9) {
            int i10 = i9 + 1;
            int[] iArr = this.f10988p;
            if (iArr.length < i10) {
                int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
                AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
                this.f10988p = iArrCopyOf;
            }
            if (i8 == 1) {
                long[] jArr = this.f10989q;
                if (jArr.length < i10) {
                    long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
                    AbstractC6232n.m31002d(jArrCopyOf, "copyOf(...)");
                    this.f10989q = jArrCopyOf;
                    return;
                }
                return;
            }
            if (i8 == 2) {
                double[] dArr = this.f10990r;
                if (dArr.length < i10) {
                    double[] dArrCopyOf = Arrays.copyOf(dArr, i10);
                    AbstractC6232n.m31002d(dArrCopyOf, "copyOf(...)");
                    this.f10990r = dArrCopyOf;
                    return;
                }
                return;
            }
            if (i8 == 3) {
                String[] strArr = this.f10991s;
                if (strArr.length < i10) {
                    Object[] objArrCopyOf = Arrays.copyOf(strArr, i10);
                    AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
                    this.f10991s = (String[]) objArrCopyOf;
                    return;
                }
                return;
            }
            if (i8 != 4) {
                return;
            }
            byte[][] bArr = this.f10992t;
            if (bArr.length < i10) {
                Object[] objArrCopyOf2 = Arrays.copyOf(bArr, i10);
                AbstractC6232n.m31002d(objArrCopyOf2, "copyOf(...)");
                this.f10992t = (byte[][]) objArrCopyOf2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final C2267A m12253r(InterfaceC3149h interfaceC3149h) {
            AbstractC6232n.m31003e(interfaceC3149h, "statement");
            interfaceC3149h.mo12257f();
            return C2267A.f9604a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public static final long m12254v(InterfaceC3149h interfaceC3149h) {
            AbstractC6232n.m31003e(interfaceC3149h, "obj");
            return interfaceC3149h.mo12256Y0();
        }

        @Override // p237a2.InterfaceC3147f
        /* JADX INFO: renamed from: C */
        public void mo10398C(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            m12252n(3, i8);
            this.f10988p[i8] = 3;
            this.f10991s[i8] = str;
        }

        @Override // p237a2.InterfaceC3149h
        /* JADX INFO: renamed from: G */
        public int mo12255G() {
            return ((Number) m12245O(new InterfaceC6123l() { // from class: V1.h
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return Integer.valueOf(C2586g.b.m12244J((InterfaceC3149h) obj));
                }
            })).intValue();
        }

        @Override // p237a2.InterfaceC3147f
        /* JADX INFO: renamed from: K */
        public void mo10399K(int i8, double d9) {
            m12252n(2, i8);
            this.f10988p[i8] = 2;
            this.f10990r[i8] = d9;
        }

        @Override // p237a2.InterfaceC3149h
        /* JADX INFO: renamed from: Y0 */
        public long mo12256Y0() {
            return ((Number) m12245O(new InterfaceC6123l() { // from class: V1.i
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return Long.valueOf(C2586g.b.m12254v((InterfaceC3149h) obj));
                }
            })).longValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            mo12258l();
        }

        @Override // p237a2.InterfaceC3149h
        /* JADX INFO: renamed from: f */
        public void mo12257f() {
            m12245O(new InterfaceC6123l() { // from class: V1.k
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C2586g.b.m12253r((InterfaceC3149h) obj);
                }
            });
        }

        @Override // p237a2.InterfaceC3147f
        /* JADX INFO: renamed from: g */
        public void mo10402g(int i8, long j8) {
            m12252n(1, i8);
            this.f10988p[i8] = 1;
            this.f10989q[i8] = j8;
        }

        @Override // p237a2.InterfaceC3147f
        /* JADX INFO: renamed from: h */
        public void mo10403h(int i8) {
            m12252n(5, i8);
            this.f10988p[i8] = 5;
        }

        @Override // p237a2.InterfaceC3147f
        /* JADX INFO: renamed from: j0 */
        public void mo10404j0(int i8, byte[] bArr) {
            AbstractC6232n.m31003e(bArr, "value");
            m12252n(4, i8);
            this.f10988p[i8] = 4;
            this.f10992t[i8] = bArr;
        }

        @Override // p237a2.InterfaceC3147f
        /* JADX INFO: renamed from: l */
        public void mo12258l() {
            this.f10988p = new int[0];
            this.f10989q = new long[0];
            this.f10990r = new double[0];
            this.f10991s = new String[0];
            this.f10992t = new byte[0][];
        }
    }

    /* JADX INFO: renamed from: V1.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements Cursor {

        /* JADX INFO: renamed from: n */
        private final Cursor f10993n;

        /* JADX INFO: renamed from: o */
        private final C2581b f10994o;

        public c(Cursor cursor, C2581b c2581b) {
            AbstractC6232n.m31003e(cursor, "delegate");
            AbstractC6232n.m31003e(c2581b, "autoCloser");
            this.f10993n = cursor;
            this.f10994o = c2581b;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f10993n.close();
            this.f10994o.m12206g();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i8, CharArrayBuffer charArrayBuffer) {
            this.f10993n.copyStringToBuffer(i8, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f10993n.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i8) {
            return this.f10993n.getBlob(i8);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f10993n.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f10993n.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f10993n.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i8) {
            return this.f10993n.getColumnName(i8);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f10993n.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f10993n.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i8) {
            return this.f10993n.getDouble(i8);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f10993n.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i8) {
            return this.f10993n.getFloat(i8);
        }

        @Override // android.database.Cursor
        public int getInt(int i8) {
            return this.f10993n.getInt(i8);
        }

        @Override // android.database.Cursor
        public long getLong(int i8) {
            return this.f10993n.getLong(i8);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.f10993n.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f10993n.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i8) {
            return this.f10993n.getShort(i8);
        }

        @Override // android.database.Cursor
        public String getString(int i8) {
            return this.f10993n.getString(i8);
        }

        @Override // android.database.Cursor
        public int getType(int i8) {
            return this.f10993n.getType(i8);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f10993n.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f10993n.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f10993n.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f10993n.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f10993n.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f10993n.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i8) {
            return this.f10993n.isNull(i8);
        }

        @Override // android.database.Cursor
        public boolean move(int i8) {
            return this.f10993n.move(i8);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f10993n.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f10993n.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f10993n.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i8) {
            return this.f10993n.moveToPosition(i8);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f10993n.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f10993n.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f10993n.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f10993n.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f10993n.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.f10993n.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f10993n.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f10993n.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f10993n.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public C2586g(InterfaceC3146e interfaceC3146e, C2581b c2581b) {
        AbstractC6232n.m31003e(interfaceC3146e, "delegate");
        AbstractC6232n.m31003e(c2581b, "autoCloser");
        this.f10977n = interfaceC3146e;
        this.f10978o = c2581b;
        this.f10979p = new a(c2581b);
        c2581b.m12211l(mo10507a());
    }

    @Override // p155R1.InterfaceC2227f
    /* JADX INFO: renamed from: a */
    public InterfaceC3146e mo10507a() {
        return this.f10977n;
    }

    /* JADX INFO: renamed from: b */
    public final C2581b m12214b() {
        return this.f10978o;
    }

    @Override // p237a2.InterfaceC3146e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10979p.close();
    }

    @Override // p237a2.InterfaceC3146e
    public String getDatabaseName() {
        return this.f10977n.getDatabaseName();
    }

    @Override // p237a2.InterfaceC3146e
    /* JADX INFO: renamed from: o0 */
    public InterfaceC3145d mo12215o0() {
        this.f10979p.m12238r();
        return this.f10979p;
    }

    @Override // p237a2.InterfaceC3146e
    public void setWriteAheadLoggingEnabled(boolean z8) {
        this.f10977n.setWriteAheadLoggingEnabled(z8);
    }
}
