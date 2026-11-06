package p155R1;

import android.database.Cursor;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2370p;
import p182U1.AbstractC2527b;
import p237a2.C3142a;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3146e;
import p259c2.C4326a;
import p264c7.AbstractC4373c;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: R1.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2208G extends InterfaceC3146e.a {

    /* JADX INFO: renamed from: h */
    public static final a f9312h = new a(null);

    /* JADX INFO: renamed from: c */
    private C2226e f9313c;

    /* JADX INFO: renamed from: d */
    private final List f9314d;

    /* JADX INFO: renamed from: e */
    private final b f9315e;

    /* JADX INFO: renamed from: f */
    private final String f9316f;

    /* JADX INFO: renamed from: g */
    private final String f9317g;

    /* JADX INFO: renamed from: R1.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m10387a(InterfaceC3145d interfaceC3145d) throws IOException {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            Cursor cursorMo12239r0 = interfaceC3145d.mo12239r0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                List listC = AbstractC2370p.m11029c();
                while (cursorMo12239r0.moveToNext()) {
                    String string = cursorMo12239r0.getString(0);
                    AbstractC6232n.m31000b(string);
                    if (!AbstractC6817n.m32633N(string, "sqlite_", false, 2, null) && !AbstractC6232n.m30999a(string, "android_metadata")) {
                        listC.add(AbstractC2287s.m10704a(string, Boolean.valueOf(AbstractC6232n.m30999a(cursorMo12239r0.getString(1), "view"))));
                    }
                }
                List<C2282n> listA = AbstractC2370p.m11027a(listC);
                AbstractC4373c.m22937a(cursorMo12239r0, null);
                for (C2282n c2282n : listA) {
                    String str = (String) c2282n.m10689a();
                    if (((Boolean) c2282n.m10690b()).booleanValue()) {
                        interfaceC3145d.mo12225B("DROP VIEW IF EXISTS " + str);
                    } else {
                        interfaceC3145d.mo12225B("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(cursorMo12239r0, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m10388b(InterfaceC3145d interfaceC3145d) throws IOException {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            Cursor cursorMo12239r0 = interfaceC3145d.mo12239r0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z8 = false;
                if (cursorMo12239r0.moveToFirst() && cursorMo12239r0.getInt(0) == 0) {
                    z8 = true;
                }
                AbstractC4373c.m22937a(cursorMo12239r0, null);
                return z8;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(cursorMo12239r0, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m10389c(InterfaceC3145d interfaceC3145d) throws IOException {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
            Cursor cursorMo12239r0 = interfaceC3145d.mo12239r0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z8 = false;
                if (cursorMo12239r0.moveToFirst() && cursorMo12239r0.getInt(0) != 0) {
                    z8 = true;
                }
                AbstractC4373c.m22937a(cursorMo12239r0, null);
                return z8;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(cursorMo12239r0, th);
                    throw th2;
                }
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: R1.G$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final int f9318a;

        public b(int i8) {
            this.f9318a = i8;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo10390a(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: b */
        public abstract void mo10391b(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: c */
        public abstract void mo10392c(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: d */
        public abstract void mo10393d(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: e */
        public abstract void mo10394e(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: f */
        public abstract void mo10395f(InterfaceC3145d interfaceC3145d);

        /* JADX INFO: renamed from: g */
        public abstract c mo10396g(InterfaceC3145d interfaceC3145d);
    }

    /* JADX INFO: renamed from: R1.G$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final boolean f9319a;

        /* JADX INFO: renamed from: b */
        public final String f9320b;

        public c(boolean z8, String str) {
            this.f9319a = z8;
            this.f9320b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2208G(C2226e c2226e, b bVar, String str, String str2) {
        super(bVar.f9318a);
        AbstractC6232n.m31003e(c2226e, "configuration");
        AbstractC6232n.m31003e(bVar, "delegate");
        AbstractC6232n.m31003e(str, "identityHash");
        AbstractC6232n.m31003e(str2, "legacyHash");
        this.f9314d = c2226e.f9447e;
        this.f9313c = c2226e;
        this.f9315e = bVar;
        this.f9316f = str;
        this.f9317g = str2;
    }

    /* JADX INFO: renamed from: h */
    private final void m10379h(InterfaceC3145d interfaceC3145d) throws IOException {
        if (!f9312h.m10389c(interfaceC3145d)) {
            c cVarMo10396g = this.f9315e.mo10396g(interfaceC3145d);
            if (cVarMo10396g.f9319a) {
                this.f9315e.mo10394e(interfaceC3145d);
                m10381j(interfaceC3145d);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarMo10396g.f9320b);
            }
        }
        Cursor cursorMo12242z0 = interfaceC3145d.mo12242z0(new C3142a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorMo12242z0.moveToFirst() ? cursorMo12242z0.getString(0) : null;
            AbstractC4373c.m22937a(cursorMo12242z0, null);
            if (AbstractC6232n.m30999a(this.f9316f, string) || AbstractC6232n.m30999a(this.f9317g, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f9316f + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC4373c.m22937a(cursorMo12242z0, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m10380i(InterfaceC3145d interfaceC3145d) {
        interfaceC3145d.mo12225B("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* JADX INFO: renamed from: j */
    private final void m10381j(InterfaceC3145d interfaceC3145d) {
        m10380i(interfaceC3145d);
        interfaceC3145d.mo12225B(C2205D.m10368a(this.f9316f));
    }

    @Override // p237a2.InterfaceC3146e.a
    /* JADX INFO: renamed from: b */
    public void mo10382b(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        super.mo10382b(interfaceC3145d);
    }

    @Override // p237a2.InterfaceC3146e.a
    /* JADX INFO: renamed from: d */
    public void mo10383d(InterfaceC3145d interfaceC3145d) throws IOException {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        boolean zM10388b = f9312h.m10388b(interfaceC3145d);
        this.f9315e.mo10390a(interfaceC3145d);
        if (!zM10388b) {
            c cVarMo10396g = this.f9315e.mo10396g(interfaceC3145d);
            if (!cVarMo10396g.f9319a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarMo10396g.f9320b);
            }
        }
        m10381j(interfaceC3145d);
        this.f9315e.mo10392c(interfaceC3145d);
        List list = this.f9314d;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC2246y.b) it.next()).m10606b(interfaceC3145d);
            }
        }
    }

    @Override // p237a2.InterfaceC3146e.a
    /* JADX INFO: renamed from: e */
    public void mo10384e(InterfaceC3145d interfaceC3145d, int i8, int i9) throws IOException {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        mo10386g(interfaceC3145d, i8, i9);
    }

    @Override // p237a2.InterfaceC3146e.a
    /* JADX INFO: renamed from: f */
    public void mo10385f(InterfaceC3145d interfaceC3145d) throws IOException {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        super.mo10385f(interfaceC3145d);
        m10379h(interfaceC3145d);
        this.f9315e.mo10393d(interfaceC3145d);
        List list = this.f9314d;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC2246y.b) it.next()).mo10545f(interfaceC3145d);
            }
        }
        this.f9313c = null;
    }

    @Override // p237a2.InterfaceC3146e.a
    /* JADX INFO: renamed from: g */
    public void mo10386g(InterfaceC3145d interfaceC3145d, int i8, int i9) throws IOException {
        List listM10615d;
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        C2226e c2226e = this.f9313c;
        if (c2226e != null && (listM10615d = c2226e.f9446d.m10615d(i8, i9)) != null) {
            this.f9315e.mo10395f(interfaceC3145d);
            Iterator it = listM10615d.iterator();
            while (it.hasNext()) {
                ((AbstractC2527b) it.next()).m12046a(new C4326a(interfaceC3145d));
            }
            c cVarMo10396g = this.f9315e.mo10396g(interfaceC3145d);
            if (cVarMo10396g.f9319a) {
                this.f9315e.mo10394e(interfaceC3145d);
                m10381j(interfaceC3145d);
                return;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + cVarMo10396g.f9320b);
            }
        }
        C2226e c2226e2 = this.f9313c;
        if (c2226e2 == null || c2226e2.m10505f(i8, i9)) {
            throw new IllegalStateException("A migration from " + i8 + " to " + i9 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (c2226e2.f9461s) {
            f9312h.m10387a(interfaceC3145d);
        } else {
            this.f9315e.mo10391b(interfaceC3145d);
        }
        List list = this.f9314d;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((AbstractC2246y.b) it2.next()).m10608d(interfaceC3145d);
            }
        }
        this.f9315e.mo10390a(interfaceC3145d);
    }
}
