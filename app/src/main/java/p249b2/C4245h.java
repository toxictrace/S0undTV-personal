package p249b2;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.util.UUID;
import p160R6.AbstractC2276h;
import p160R6.C2280l;
import p160R6.InterfaceC2275g;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p237a2.C3143b;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3146e;
import p270d2.C5864a;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: b2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4245h implements InterfaceC3146e {

    /* JADX INFO: renamed from: u */
    public static final a f19908u = new a(null);

    /* JADX INFO: renamed from: n */
    private final Context f19909n;

    /* JADX INFO: renamed from: o */
    private final String f19910o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC3146e.a f19911p;

    /* JADX INFO: renamed from: q */
    private final boolean f19912q;

    /* JADX INFO: renamed from: r */
    private final boolean f19913r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC2275g f19914s;

    /* JADX INFO: renamed from: t */
    private boolean f19915t;

    /* JADX INFO: renamed from: b2.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b2.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private C4243f f19916a;

        public b(C4243f c4243f) {
            this.f19916a = c4243f;
        }

        /* JADX INFO: renamed from: a */
        public final C4243f m22276a() {
            return this.f19916a;
        }

        /* JADX INFO: renamed from: b */
        public final void m22277b(C4243f c4243f) {
            this.f19916a = c4243f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b2.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: u */
        public static final C8108c f19917u = new C8108c(null);

        /* JADX INFO: renamed from: n */
        private final Context f19918n;

        /* JADX INFO: renamed from: o */
        private final b f19919o;

        /* JADX INFO: renamed from: p */
        private final InterfaceC3146e.a f19920p;

        /* JADX INFO: renamed from: q */
        private final boolean f19921q;

        /* JADX INFO: renamed from: r */
        private boolean f19922r;

        /* JADX INFO: renamed from: s */
        private final C5864a f19923s;

        /* JADX INFO: renamed from: t */
        private boolean f19924t;

        /* JADX INFO: renamed from: b2.h$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class a extends RuntimeException {

            /* JADX INFO: renamed from: n */
            private final b f19925n;

            /* JADX INFO: renamed from: o */
            private final Throwable f19926o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, Throwable th) {
                super(th);
                AbstractC6232n.m31003e(bVar, "callbackName");
                AbstractC6232n.m31003e(th, "cause");
                this.f19925n = bVar;
                this.f19926o = th;
            }

            /* JADX INFO: renamed from: a */
            public final b m22284a() {
                return this.f19925n;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.f19926o;
            }
        }

        /* JADX INFO: renamed from: b2.h$c$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN;


            /* JADX INFO: renamed from: t */
            private static final /* synthetic */ InterfaceC2980a f19933t = AbstractC2981b.m13799a(m22285b());
        }

        /* JADX INFO: renamed from: b2.h$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8108c {
            public /* synthetic */ C8108c(AbstractC6226h abstractC6226h) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final C4243f m22286a(b bVar, SQLiteDatabase sQLiteDatabase) {
                AbstractC6232n.m31003e(bVar, "refHolder");
                AbstractC6232n.m31003e(sQLiteDatabase, "sqLiteDatabase");
                C4243f c4243fM22276a = bVar.m22276a();
                if (c4243fM22276a != null && c4243fM22276a.m22268X(sQLiteDatabase)) {
                    return c4243fM22276a;
                }
                C4243f c4243f = new C4243f(sQLiteDatabase);
                bVar.m22277b(c4243f);
                return c4243f;
            }

            private C8108c() {
            }
        }

        /* JADX INFO: renamed from: b2.h$c$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19934a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f19934a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b bVar, final InterfaceC3146e.a aVar, boolean z8) {
            String string;
            super(context, str, null, aVar.f12950a, new DatabaseErrorHandler() { // from class: b2.i
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    C4245h.c.m22279b(aVar, bVar, sQLiteDatabase);
                }
            });
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(bVar, "dbRef");
            AbstractC6232n.m31003e(aVar, "callback");
            this.f19918n = context;
            this.f19919o = bVar;
            this.f19920p = aVar;
            this.f19921q = z8;
            if (str == null) {
                string = UUID.randomUUID().toString();
                AbstractC6232n.m31002d(string, "toString(...)");
            } else {
                string = str;
            }
            this.f19923s = new C5864a(string, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final void m22279b(InterfaceC3146e.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            C8108c c8108c = f19917u;
            AbstractC6232n.m31000b(sQLiteDatabase);
            aVar.m14293c(c8108c.m22286a(bVar, sQLiteDatabase));
        }

        /* JADX INFO: renamed from: m */
        private final SQLiteDatabase m22280m(boolean z8) {
            if (z8) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                AbstractC6232n.m31000b(writableDatabase);
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            AbstractC6232n.m31000b(readableDatabase);
            return readableDatabase;
        }

        /* JADX INFO: renamed from: n */
        private final SQLiteDatabase m22281n(boolean z8) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z9 = this.f19924t;
            if (databaseName != null && !z9 && (parentFile = this.f19918n.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return m22280m(z8);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return m22280m(z8);
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof a) {
                        a aVar = (a) th;
                        Throwable cause = aVar.getCause();
                        int i8 = d.f19934a[aVar.m22284a().ordinal()];
                        if (i8 == 1 || i8 == 2 || i8 == 3 || i8 == 4) {
                            throw cause;
                        }
                        if (i8 != 5) {
                            throw new C2280l();
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f19921q) {
                        throw th;
                    }
                    this.f19918n.deleteDatabase(databaseName);
                    try {
                        return m22280m(z8);
                    } catch (a e9) {
                        throw e9.getCause();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC3145d m22282c(boolean z8) {
            InterfaceC3145d interfaceC3145dM22283k;
            try {
                this.f19923s.m29422b((this.f19924t || getDatabaseName() == null) ? false : true);
                this.f19922r = false;
                SQLiteDatabase sQLiteDatabaseM22281n = m22281n(z8);
                if (this.f19922r) {
                    close();
                    interfaceC3145dM22283k = m22282c(z8);
                } else {
                    interfaceC3145dM22283k = m22283k(sQLiteDatabaseM22281n);
                }
                return interfaceC3145dM22283k;
            } finally {
                this.f19923s.m29423d();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                C5864a.m29421c(this.f19923s, false, 1, null);
                super.close();
                this.f19919o.m22277b(null);
                this.f19924t = false;
            } finally {
                this.f19923s.m29423d();
            }
        }

        /* JADX INFO: renamed from: k */
        public final C4243f m22283k(SQLiteDatabase sQLiteDatabase) {
            AbstractC6232n.m31003e(sQLiteDatabase, "sqLiteDatabase");
            return f19917u.m22286a(this.f19919o, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            AbstractC6232n.m31003e(sQLiteDatabase, "db");
            if (!this.f19922r && this.f19920p.f12950a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.f19920p.mo10382b(m22283k(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            AbstractC6232n.m31003e(sQLiteDatabase, "sqLiteDatabase");
            try {
                this.f19920p.mo10383d(m22283k(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
            AbstractC6232n.m31003e(sQLiteDatabase, "db");
            this.f19922r = true;
            try {
                this.f19920p.mo10384e(m22283k(sQLiteDatabase), i8, i9);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            AbstractC6232n.m31003e(sQLiteDatabase, "db");
            if (!this.f19922r) {
                try {
                    this.f19920p.mo10385f(m22283k(sQLiteDatabase));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.f19924t = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
            AbstractC6232n.m31003e(sQLiteDatabase, "sqLiteDatabase");
            this.f19922r = true;
            try {
                this.f19920p.mo10386g(m22283k(sQLiteDatabase), i8, i9);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    public C4245h(Context context, String str, InterfaceC3146e.a aVar, boolean z8, boolean z9) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(aVar, "callback");
        this.f19909n = context;
        this.f19910o = str;
        this.f19911p = aVar;
        this.f19912q = z8;
        this.f19913r = z9;
        this.f19914s = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: b2.g
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C4245h.m22275c(this.f19907n);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    private final c m22274b() {
        return (c) this.f19914s.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final c m22275c(C4245h c4245h) {
        c cVar;
        if (c4245h.f19910o == null || !c4245h.f19912q) {
            cVar = new c(c4245h.f19909n, c4245h.f19910o, new b(null), c4245h.f19911p, c4245h.f19913r);
        } else {
            cVar = new c(c4245h.f19909n, new File(C3143b.m14290a(c4245h.f19909n), c4245h.f19910o).getAbsolutePath(), new b(null), c4245h.f19911p, c4245h.f19913r);
        }
        cVar.setWriteAheadLoggingEnabled(c4245h.f19915t);
        return cVar;
    }

    @Override // p237a2.InterfaceC3146e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f19914s.mo10680a()) {
            m22274b().close();
        }
    }

    @Override // p237a2.InterfaceC3146e
    public String getDatabaseName() {
        return this.f19910o;
    }

    @Override // p237a2.InterfaceC3146e
    /* JADX INFO: renamed from: o0 */
    public InterfaceC3145d mo12215o0() {
        return m22274b().m22282c(true);
    }

    @Override // p237a2.InterfaceC3146e
    public void setWriteAheadLoggingEnabled(boolean z8) {
        if (this.f19914s.mo10680a()) {
            m22274b().setWriteAheadLoggingEnabled(z8);
        }
        this.f19915t = z8;
    }
}
