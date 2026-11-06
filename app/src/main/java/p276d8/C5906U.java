package p276d8;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import p286e8.AbstractC6029e;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5906U implements Comparable {

    /* JADX INFO: renamed from: o */
    public static final a f26374o = new a(null);

    /* JADX INFO: renamed from: p */
    public static final String f26375p;

    /* JADX INFO: renamed from: n */
    private final C5926h f26376n;

    /* JADX INFO: renamed from: d8.U$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ C5906U m29611d(a aVar, File file, boolean z8, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                z8 = false;
            }
            return aVar.m29614a(file, z8);
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ C5906U m29612e(a aVar, String str, boolean z8, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                z8 = false;
            }
            return aVar.m29615b(str, z8);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ C5906U m29613f(a aVar, Path path, boolean z8, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                z8 = false;
            }
            return aVar.m29616c(path, z8);
        }

        /* JADX INFO: renamed from: a */
        public final C5906U m29614a(File file, boolean z8) {
            AbstractC6232n.m31003e(file, "<this>");
            String string = file.toString();
            AbstractC6232n.m31002d(string, "toString(...)");
            return m29615b(string, z8);
        }

        /* JADX INFO: renamed from: b */
        public final C5906U m29615b(String str, boolean z8) {
            AbstractC6232n.m31003e(str, "<this>");
            return AbstractC6029e.m30441k(str, z8);
        }

        /* JADX INFO: renamed from: c */
        public final C5906U m29616c(Path path, boolean z8) {
            AbstractC6232n.m31003e(path, "<this>");
            return m29615b(path.toString(), z8);
        }

        private a() {
        }
    }

    static {
        String str = File.separator;
        AbstractC6232n.m31002d(str, "separator");
        f26375p = str;
    }

    public C5906U(C5926h c5926h) {
        AbstractC6232n.m31003e(c5926h, "bytes");
        this.f26376n = c5926h;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ C5906U m29597s(C5906U c5906u, C5906U c5906u2, boolean z8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        return c5906u.m29607q(c5906u2, z8);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "other");
        return m29599f().compareTo(c5906u.m29599f());
    }

    public boolean equals(Object obj) {
        return (obj instanceof C5906U) && AbstractC6232n.m30999a(((C5906U) obj).m29599f(), m29599f());
    }

    /* JADX INFO: renamed from: f */
    public final C5926h m29599f() {
        return this.f26376n;
    }

    public int hashCode() {
        return m29599f().hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final C5906U m29600i() {
        int iM30445o = AbstractC6029e.m30445o(this);
        if (iM30445o == -1) {
            return null;
        }
        return new C5906U(m29599f().mo29681K(0, iM30445o));
    }

    public final boolean isAbsolute() {
        return AbstractC6029e.m30445o(this) != -1;
    }

    /* JADX INFO: renamed from: j */
    public final List m29601j() {
        ArrayList arrayList = new ArrayList();
        int iM30445o = AbstractC6029e.m30445o(this);
        if (iM30445o == -1) {
            iM30445o = 0;
        } else if (iM30445o < m29599f().size() && m29599f().m29788n(iM30445o) == 92) {
            iM30445o++;
        }
        int size = m29599f().size();
        int i8 = iM30445o;
        while (iM30445o < size) {
            if (m29599f().m29788n(iM30445o) == 47 || m29599f().m29788n(iM30445o) == 92) {
                arrayList.add(m29599f().mo29681K(i8, iM30445o));
                i8 = iM30445o + 1;
            }
            iM30445o++;
        }
        if (i8 < m29599f().size()) {
            arrayList.add(m29599f().mo29681K(i8, m29599f().size()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final String m29602k() {
        return m29603m().m29785O();
    }

    /* JADX INFO: renamed from: m */
    public final C5926h m29603m() {
        int iM30442l = AbstractC6029e.m30442l(this);
        if (iM30442l != -1) {
            return C5926h.m29775L(m29599f(), iM30442l + 1, 0, 2, null);
        }
        return (m29610u() == null || m29599f().size() != 2) ? m29599f() : C5926h.f26437r;
    }

    /* JADX INFO: renamed from: n */
    public final C5906U m29604n() {
        return f26374o.m29615b(toString(), true);
    }

    /* JADX INFO: renamed from: o */
    public final C5906U m29605o() {
        if (AbstractC6232n.m30999a(m29599f(), AbstractC6029e.f27097d) || AbstractC6232n.m30999a(m29599f(), AbstractC6029e.f27094a) || AbstractC6232n.m30999a(m29599f(), AbstractC6029e.f27095b) || AbstractC6029e.m30444n(this)) {
            return null;
        }
        int iM30442l = AbstractC6029e.m30442l(this);
        if (iM30442l == 2 && m29610u() != null) {
            if (m29599f().size() == 3) {
                return null;
            }
            return new C5906U(C5926h.m29775L(m29599f(), 0, 3, 1, null));
        }
        if (iM30442l == 1 && m29599f().m29784I(AbstractC6029e.f27095b)) {
            return null;
        }
        if (iM30442l != -1 || m29610u() == null) {
            if (iM30442l == -1) {
                return new C5906U(AbstractC6029e.f27097d);
            }
            return iM30442l == 0 ? new C5906U(C5926h.m29775L(m29599f(), 0, 1, 1, null)) : new C5906U(C5926h.m29775L(m29599f(), 0, iM30442l, 1, null));
        }
        if (m29599f().size() == 2) {
            return null;
        }
        return new C5906U(C5926h.m29775L(m29599f(), 0, 2, 1, null));
    }

    /* JADX INFO: renamed from: p */
    public final C5906U m29606p(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "other");
        if (!AbstractC6232n.m30999a(m29600i(), c5906u.m29600i())) {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + c5906u).toString());
        }
        List listM29601j = m29601j();
        List listM29601j2 = c5906u.m29601j();
        int iMin = Math.min(listM29601j.size(), listM29601j2.size());
        int i8 = 0;
        while (i8 < iMin && AbstractC6232n.m30999a(listM29601j.get(i8), listM29601j2.get(i8))) {
            i8++;
        }
        if (i8 == iMin && m29599f().size() == c5906u.m29599f().size()) {
            return a.m29612e(f26374o, ".", false, 1, null);
        }
        if (listM29601j2.subList(i8, listM29601j2.size()).indexOf(AbstractC6029e.f27098e) != -1) {
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + c5906u).toString());
        }
        if (AbstractC6232n.m30999a(c5906u.m29599f(), AbstractC6029e.f27097d)) {
            return this;
        }
        C5920e c5920e = new C5920e();
        C5926h c5926hM30443m = AbstractC6029e.m30443m(c5906u);
        if (c5926hM30443m == null && (c5926hM30443m = AbstractC6029e.m30443m(this)) == null) {
            c5926hM30443m = AbstractC6029e.m30449s(f26375p);
        }
        int size = listM29601j2.size();
        for (int i9 = i8; i9 < size; i9++) {
            c5920e.mo29623N(AbstractC6029e.f27098e);
            c5920e.mo29623N(c5926hM30443m);
        }
        int size2 = listM29601j.size();
        while (i8 < size2) {
            c5920e.mo29623N((C5926h) listM29601j.get(i8));
            c5920e.mo29623N(c5926hM30443m);
            i8++;
        }
        return AbstractC6029e.m30447q(c5920e, false);
    }

    /* JADX INFO: renamed from: q */
    public final C5906U m29607q(C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "child");
        return AbstractC6029e.m30440j(this, c5906u, z8);
    }

    /* JADX INFO: renamed from: r */
    public final C5906U m29608r(String str) {
        AbstractC6232n.m31003e(str, "child");
        return AbstractC6029e.m30440j(this, AbstractC6029e.m30447q(new C5920e().mo29629m0(str), false), false);
    }

    /* JADX INFO: renamed from: t */
    public final Path m29609t() {
        Path path = Paths.get(toString(), new String[0]);
        AbstractC6232n.m31002d(path, "get(...)");
        return path;
    }

    public final File toFile() {
        return new File(toString());
    }

    public String toString() {
        return m29599f().m29785O();
    }

    /* JADX INFO: renamed from: u */
    public final Character m29610u() {
        if (C5926h.m29778v(m29599f(), AbstractC6029e.f27094a, 0, 2, null) != -1 || m29599f().size() < 2 || m29599f().m29788n(1) != 58) {
            return null;
        }
        char cM29788n = (char) m29599f().m29788n(0);
        if (('a' > cM29788n || cM29788n >= '{') && ('A' > cM29788n || cM29788n >= '[')) {
            return null;
        }
        return Character.valueOf(cM29788n);
    }
}
