package p237a2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: a2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3146e extends Closeable {

    /* JADX INFO: renamed from: a2.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {

        /* JADX INFO: renamed from: b */
        public static final C8083a f12949b = new C8083a(null);

        /* JADX INFO: renamed from: a */
        public final int f12950a;

        /* JADX INFO: renamed from: a2.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8083a {
            public /* synthetic */ C8083a(AbstractC6226h abstractC6226h) {
                this();
            }

            private C8083a() {
            }
        }

        public a(int i8) {
            this.f12950a = i8;
        }

        /* JADX INFO: renamed from: a */
        private final void m14292a(String str) {
            if (AbstractC6817n.m32622C(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i8 = 0;
            boolean z8 = false;
            while (i8 <= length) {
                boolean z9 = AbstractC6232n.m31004f(str.charAt(!z8 ? i8 : length), 32) <= 0;
                if (z8) {
                    if (!z9) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z9) {
                    i8++;
                } else {
                    z8 = true;
                }
            }
            if (str.subSequence(i8, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e9) {
                Log.w("SupportSQLite", "delete failed: ", e9);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo10382b(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
        }

        /* JADX INFO: renamed from: c */
        public void m14293c(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + interfaceC3145d + ".path");
            if (!interfaceC3145d.isOpen()) {
                String strMo12234i = interfaceC3145d.mo12234i();
                if (strMo12234i != null) {
                    m14292a(strMo12234i);
                    return;
                }
                return;
            }
            List listMo12241w = null;
            try {
                try {
                    listMo12241w = interfaceC3145d.mo12241w();
                } catch (SQLiteException unused) {
                }
                try {
                    interfaceC3145d.close();
                } catch (IOException unused2) {
                }
                if (listMo12241w != null) {
                    return;
                }
            } finally {
                if (listMo12241w != null) {
                    Iterator it = listMo12241w.iterator();
                    while (it.hasNext()) {
                        Object obj = ((Pair) it.next()).second;
                        AbstractC6232n.m31002d(obj, "second");
                        m14292a((String) obj);
                    }
                } else {
                    String strMo12234i2 = interfaceC3145d.mo12234i();
                    if (strMo12234i2 != null) {
                        m14292a(strMo12234i2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo10383d(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: e */
        public abstract void mo10384e(InterfaceC3145d interfaceC3145d, int i8, int i9);

        /* JADX INFO: renamed from: f */
        public void mo10385f(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo10386g(InterfaceC3145d interfaceC3145d, int i8, int i9);
    }

    /* JADX INFO: renamed from: a2.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: f */
        public static final C8084b f12951f = new C8084b(null);

        /* JADX INFO: renamed from: a */
        public final Context f12952a;

        /* JADX INFO: renamed from: b */
        public final String f12953b;

        /* JADX INFO: renamed from: c */
        public final a f12954c;

        /* JADX INFO: renamed from: d */
        public final boolean f12955d;

        /* JADX INFO: renamed from: e */
        public final boolean f12956e;

        /* JADX INFO: renamed from: a2.e$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private final Context f12957a;

            /* JADX INFO: renamed from: b */
            private String f12958b;

            /* JADX INFO: renamed from: c */
            private a f12959c;

            /* JADX INFO: renamed from: d */
            private boolean f12960d;

            /* JADX INFO: renamed from: e */
            private boolean f12961e;

            public a(Context context) {
                AbstractC6232n.m31003e(context, "context");
                this.f12957a = context;
            }

            /* JADX INFO: renamed from: a */
            public a m14295a(boolean z8) {
                this.f12961e = z8;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public b m14296b() {
                String str;
                a aVar = this.f12959c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.f12960d && ((str = this.f12958b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.f12957a, this.f12958b, aVar, this.f12960d, this.f12961e);
            }

            /* JADX INFO: renamed from: c */
            public a m14297c(a aVar) {
                AbstractC6232n.m31003e(aVar, "callback");
                this.f12959c = aVar;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m14298d(String str) {
                this.f12958b = str;
                return this;
            }

            /* JADX INFO: renamed from: e */
            public a m14299e(boolean z8) {
                this.f12960d = z8;
                return this;
            }
        }

        /* JADX INFO: renamed from: a2.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8084b {
            public /* synthetic */ C8084b(AbstractC6226h abstractC6226h) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m14300a(Context context) {
                AbstractC6232n.m31003e(context, "context");
                return new a(context);
            }

            private C8084b() {
            }
        }

        public b(Context context, String str, a aVar, boolean z8, boolean z9) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(aVar, "callback");
            this.f12952a = context;
            this.f12953b = str;
            this.f12954c = aVar;
            this.f12955d = z8;
            this.f12956e = z9;
        }

        /* JADX INFO: renamed from: a */
        public static final a m14294a(Context context) {
            return f12951f.m14300a(context);
        }
    }

    /* JADX INFO: renamed from: a2.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC3146e mo12259a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    /* JADX INFO: renamed from: o0 */
    InterfaceC3145d mo12215o0();

    void setWriteAheadLoggingEnabled(boolean z8);
}
