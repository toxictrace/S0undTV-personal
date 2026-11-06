package p409s0;

import java.util.ArrayList;

/* JADX INFO: renamed from: s0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7179a {

    /* JADX INFO: renamed from: a */
    final ArrayList f31244a = new ArrayList();

    /* JADX INFO: renamed from: b */
    final ArrayList f31245b = new ArrayList();

    /* JADX INFO: renamed from: c */
    final ArrayList f31246c = new ArrayList();

    /* JADX INFO: renamed from: s0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        final String f31247a;

        public a(String str) {
            this.f31247a = str;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo17616a();
    }

    /* JADX INFO: renamed from: s0.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        final String f31248a;

        public b(String str) {
            this.f31248a = str;
        }
    }

    /* JADX INFO: renamed from: s0.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        final String f31249a;

        /* JADX INFO: renamed from: b */
        final boolean f31250b;

        /* JADX INFO: renamed from: c */
        final boolean f31251c;

        /* JADX INFO: renamed from: d */
        int f31252d;

        /* JADX INFO: renamed from: e */
        int f31253e;

        /* JADX INFO: renamed from: f */
        ArrayList f31254f;

        /* JADX INFO: renamed from: g */
        ArrayList f31255g;

        public c(String str) {
            this(str, false, true);
        }

        /* JADX INFO: renamed from: a */
        void m33901a(d dVar) {
            if (this.f31254f == null) {
                this.f31254f = new ArrayList();
            }
            this.f31254f.add(dVar);
        }

        /* JADX INFO: renamed from: b */
        void m33902b(d dVar) {
            if (this.f31255g == null) {
                this.f31255g = new ArrayList();
            }
            this.f31255g.add(dVar);
        }

        /* JADX INFO: renamed from: c */
        final boolean m33903c() {
            ArrayList arrayList = this.f31254f;
            if (arrayList == null) {
                return true;
            }
            if (this.f31251c) {
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    if (((d) obj).f31260e != 1) {
                        return false;
                    }
                }
                return true;
            }
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                if (((d) obj2).f31260e == 1) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        final boolean m33904e() {
            if (this.f31252d == 1 || !m33903c()) {
                return false;
            }
            this.f31252d = 1;
            mo17615d();
            m33905f();
            return true;
        }

        /* JADX INFO: renamed from: f */
        final void m33905f() {
            a aVar;
            ArrayList arrayList = this.f31255g;
            if (arrayList != null) {
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    d dVar = (d) obj;
                    if (dVar.f31258c == null && ((aVar = dVar.f31259d) == null || aVar.mo17616a())) {
                        this.f31253e++;
                        dVar.f31260e = 1;
                        if (!this.f31250b) {
                            return;
                        }
                    }
                }
            }
        }

        public String toString() {
            return "[" + this.f31249a + " " + this.f31252d + "]";
        }

        public c(String str, boolean z8, boolean z9) {
            this.f31252d = 0;
            this.f31253e = 0;
            this.f31249a = str;
            this.f31250b = z8;
            this.f31251c = z9;
        }

        /* JADX INFO: renamed from: d */
        public void mo17615d() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33894a(c cVar) {
        if (this.f31244a.contains(cVar)) {
            return;
        }
        this.f31244a.add(cVar);
    }

    /* JADX INFO: renamed from: b */
    public void m33895b(c cVar, c cVar2) {
        d dVar = new d(cVar, cVar2);
        cVar2.m33901a(dVar);
        cVar.m33902b(dVar);
    }

    /* JADX INFO: renamed from: c */
    public void m33896c(c cVar, c cVar2, a aVar) {
        d dVar = new d(cVar, cVar2, aVar);
        cVar2.m33901a(dVar);
        cVar.m33902b(dVar);
    }

    /* JADX INFO: renamed from: d */
    public void m33897d(c cVar, c cVar2, b bVar) {
        d dVar = new d(cVar, cVar2, bVar);
        cVar2.m33901a(dVar);
        cVar.m33902b(dVar);
    }

    /* JADX INFO: renamed from: e */
    public void m33898e(b bVar) {
        for (int i8 = 0; i8 < this.f31245b.size(); i8++) {
            c cVar = (c) this.f31245b.get(i8);
            ArrayList arrayList = cVar.f31255g;
            if (arrayList != null && (cVar.f31250b || cVar.f31253e <= 0)) {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    d dVar = (d) obj;
                    if (dVar.f31260e != 1 && dVar.f31258c == bVar) {
                        dVar.f31260e = 1;
                        cVar.f31253e++;
                        if (!cVar.f31250b) {
                            break;
                        }
                    }
                }
            }
        }
        m33899f();
    }

    /* JADX INFO: renamed from: f */
    void m33899f() {
        boolean z8;
        do {
            z8 = false;
            for (int size = this.f31246c.size() - 1; size >= 0; size--) {
                c cVar = (c) this.f31246c.get(size);
                if (cVar.m33904e()) {
                    this.f31246c.remove(size);
                    this.f31245b.add(cVar);
                    z8 = true;
                }
            }
        } while (z8);
    }

    /* JADX INFO: renamed from: g */
    public void m33900g() {
        this.f31246c.addAll(this.f31244a);
        m33899f();
    }

    /* JADX INFO: renamed from: s0.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d {

        /* JADX INFO: renamed from: a */
        final c f31256a;

        /* JADX INFO: renamed from: b */
        final c f31257b;

        /* JADX INFO: renamed from: c */
        final b f31258c;

        /* JADX INFO: renamed from: d */
        final a f31259d;

        /* JADX INFO: renamed from: e */
        int f31260e;

        d(c cVar, c cVar2, b bVar) {
            this.f31260e = 0;
            if (bVar == null) {
                throw new IllegalArgumentException();
            }
            this.f31256a = cVar;
            this.f31257b = cVar2;
            this.f31258c = bVar;
            this.f31259d = null;
        }

        public String toString() {
            String str;
            b bVar = this.f31258c;
            if (bVar != null) {
                str = bVar.f31248a;
            } else {
                a aVar = this.f31259d;
                str = aVar != null ? aVar.f31247a : "auto";
            }
            return "[" + this.f31256a.f31249a + " -> " + this.f31257b.f31249a + " <" + str + ">]";
        }

        d(c cVar, c cVar2) {
            this.f31260e = 0;
            this.f31256a = cVar;
            this.f31257b = cVar2;
            this.f31258c = null;
            this.f31259d = null;
        }

        d(c cVar, c cVar2, a aVar) {
            this.f31260e = 0;
            if (aVar != null) {
                this.f31256a = cVar;
                this.f31257b = cVar2;
                this.f31258c = null;
                this.f31259d = aVar;
                return;
            }
            throw new IllegalArgumentException();
        }
    }
}
