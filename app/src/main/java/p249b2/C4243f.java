package p249b2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import p160R6.AbstractC2276h;
import p160R6.EnumC2279k;
import p160R6.InterfaceC2275g;
import p237a2.C3142a;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3148g;
import p237a2.InterfaceC3149h;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6129r;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: b2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4243f implements InterfaceC3145d {

    /* JADX INFO: renamed from: o */
    private static final a f19901o = new a(null);

    /* JADX INFO: renamed from: p */
    private static final String[] f19902p = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: q */
    private static final String[] f19903q = new String[0];

    /* JADX INFO: renamed from: r */
    private static final InterfaceC2275g f19904r;

    /* JADX INFO: renamed from: s */
    private static final InterfaceC2275g f19905s;

    /* JADX INFO: renamed from: n */
    private final SQLiteDatabase f19906n;

    /* JADX INFO: renamed from: b2.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final Method m22271c() {
            return (Method) C4243f.f19905s.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final Method m22272d() {
            return (Method) C4243f.f19904r.getValue();
        }

        private a() {
        }
    }

    static {
        EnumC2279k enumC2279k = EnumC2279k.PUBLICATION;
        f19904r = AbstractC2276h.m10686a(enumC2279k, new InterfaceC6112a() { // from class: b2.d
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C4243f.m22254O();
            }
        });
        f19905s = AbstractC2276h.m10686a(enumC2279k, new InterfaceC6112a() { // from class: b2.e
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C4243f.m22266v();
            }
        });
    }

    public C4243f(SQLiteDatabase sQLiteDatabase) {
        AbstractC6232n.m31003e(sQLiteDatabase, "delegate");
        this.f19906n = sQLiteDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Method m22254O() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m22255V(SQLiteTransactionListener sQLiteTransactionListener) throws IllegalAccessException, InvocationTargetException {
        a aVar = f19901o;
        if (aVar.m22271c() == null || aVar.m22272d() == null) {
            if (sQLiteTransactionListener != null) {
                m22267J(sQLiteTransactionListener);
                return;
            } else {
                mo12237o();
                return;
            }
        }
        Method methodM22271c = aVar.m22271c();
        AbstractC6232n.m31000b(methodM22271c);
        Method methodM22272d = aVar.m22272d();
        AbstractC6232n.m31000b(methodM22272d);
        Object objInvoke = methodM22272d.invoke(this.f19906n, null);
        if (objInvoke == null) {
            throw new IllegalStateException("Required value was null.");
        }
        methodM22271c.invoke(objInvoke, 0, sQLiteTransactionListener, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final SQLiteCursor m22256Y(InterfaceC3148g interfaceC3148g, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        AbstractC6232n.m31000b(sQLiteQuery);
        interfaceC3148g.mo10400a(new C4248k(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final Cursor m22257Z(InterfaceC6129r interfaceC6129r, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) interfaceC6129r.mo22253i(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Cursor m22261c0(InterfaceC3148g interfaceC3148g, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        AbstractC6232n.m31000b(sQLiteQuery);
        interfaceC3148g.mo10400a(new C4248k(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final Method m22266v() {
        Class<?> returnType;
        try {
            Method methodM22272d = f19901o.m22272d();
            if (methodM22272d == null || (returnType = methodM22272d.getReturnType()) == null) {
                return null;
            }
            Class<?> cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: A */
    public void mo12224A() {
        this.f19906n.disableWriteAheadLogging();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: B */
    public void mo12225B(String str) {
        AbstractC6232n.m31003e(str, "sql");
        this.f19906n.execSQL(str);
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: E */
    public Cursor mo12226E(final InterfaceC3148g interfaceC3148g, CancellationSignal cancellationSignal) {
        AbstractC6232n.m31003e(interfaceC3148g, "query");
        SQLiteDatabase sQLiteDatabase = this.f19906n;
        SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: b2.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C4243f.m22261c0(interfaceC3148g, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        String strMo10401b = interfaceC3148g.mo10401b();
        String[] strArr = f19903q;
        AbstractC6232n.m31000b(cancellationSignal);
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, strMo10401b, strArr, null, cancellationSignal);
        AbstractC6232n.m31002d(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: H */
    public InterfaceC3149h mo12227H(String str) {
        AbstractC6232n.m31003e(str, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.f19906n.compileStatement(str);
        AbstractC6232n.m31002d(sQLiteStatementCompileStatement, "compileStatement(...)");
        return new C4249l(sQLiteStatementCompileStatement);
    }

    /* JADX INFO: renamed from: J */
    public void m22267J(SQLiteTransactionListener sQLiteTransactionListener) {
        AbstractC6232n.m31003e(sQLiteTransactionListener, "transactionListener");
        this.f19906n.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: L */
    public void mo12228L() throws IllegalAccessException, InvocationTargetException {
        m22255V(null);
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: Q0 */
    public boolean mo12229Q0() {
        return this.f19906n.isWriteAheadLoggingEnabled();
    }

    /* JADX INFO: renamed from: X */
    public final boolean m22268X(SQLiteDatabase sQLiteDatabase) {
        AbstractC6232n.m31003e(sQLiteDatabase, "sqLiteDatabase");
        return AbstractC6232n.m30999a(this.f19906n, sQLiteDatabase);
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: b0 */
    public boolean mo12230b0() {
        return this.f19906n.enableWriteAheadLogging();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19906n.close();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: e0 */
    public void mo12231e0() {
        this.f19906n.setTransactionSuccessful();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: f0 */
    public void mo12232f0(String str, Object[] objArr) {
        AbstractC6232n.m31003e(str, "sql");
        AbstractC6232n.m31003e(objArr, "bindArgs");
        this.f19906n.execSQL(str, objArr);
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: h0 */
    public void mo12233h0() {
        this.f19906n.beginTransactionNonExclusive();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: i */
    public String mo12234i() {
        return this.f19906n.getPath();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: i0 */
    public int mo12235i0(String str, int i8, ContentValues contentValues, String str2, Object[] objArr) {
        AbstractC6232n.m31003e(str, "table");
        AbstractC6232n.m31003e(contentValues, "values");
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(f19902p[i8]);
        sb.append(str);
        sb.append(" SET ");
        int i9 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i9 > 0 ? "," : "");
            sb.append(str3);
            objArr2[i9] = contentValues.get(str3);
            sb.append("=?");
            i9++;
        }
        if (objArr != null) {
            for (int i10 = size; i10 < length; i10++) {
                objArr2[i10] = objArr[i10 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        InterfaceC3149h interfaceC3149hMo12227H = mo12227H(sb.toString());
        C3142a.f12945p.m14289b(interfaceC3149hMo12227H, objArr2);
        return interfaceC3149hMo12227H.mo12255G();
    }

    @Override // p237a2.InterfaceC3145d
    public boolean isOpen() {
        return this.f19906n.isOpen();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: j */
    public boolean mo12236j() {
        return this.f19906n.inTransaction();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: o */
    public void mo12237o() {
        this.f19906n.beginTransaction();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: r0 */
    public Cursor mo12239r0(String str) {
        AbstractC6232n.m31003e(str, "query");
        return mo12242z0(new C3142a(str));
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: t0 */
    public void mo12240t0() {
        this.f19906n.endTransaction();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: w */
    public List mo12241w() {
        return this.f19906n.getAttachedDbs();
    }

    @Override // p237a2.InterfaceC3145d
    /* JADX INFO: renamed from: z0 */
    public Cursor mo12242z0(final InterfaceC3148g interfaceC3148g) {
        AbstractC6232n.m31003e(interfaceC3148g, "query");
        final InterfaceC6129r interfaceC6129r = new InterfaceC6129r() { // from class: b2.b
            @Override // p295f7.InterfaceC6129r
            /* JADX INFO: renamed from: i */
            public final Object mo22253i(Object obj, Object obj2, Object obj3, Object obj4) {
                return C4243f.m22256Y(interfaceC3148g, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
            }
        };
        Cursor cursorRawQueryWithFactory = this.f19906n.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: b2.c
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C4243f.m22257Z(interfaceC6129r, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC3148g.mo10401b(), f19903q, null);
        AbstractC6232n.m31002d(cursorRawQueryWithFactory, "rawQueryWithFactory(...)");
        return cursorRawQueryWithFactory;
    }
}
