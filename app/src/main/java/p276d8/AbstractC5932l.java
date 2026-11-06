package p276d8;

import java.io.Closeable;
import java.util.List;
import p286e8.AbstractC6028d;
import p286e8.C6036l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5932l implements Closeable {

    /* JADX INFO: renamed from: n */
    public static final a f26468n = new a(null);

    /* JADX INFO: renamed from: o */
    public static final AbstractC5932l f26469o;

    /* JADX INFO: renamed from: p */
    public static final C5906U f26470p;

    /* JADX INFO: renamed from: q */
    public static final AbstractC5932l f26471q;

    /* JADX INFO: renamed from: d8.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    static {
        AbstractC5932l c5941u;
        try {
            Class.forName("java.nio.file.Files");
            c5941u = new C5899M();
        } catch (ClassNotFoundException unused) {
            c5941u = new C5941u();
        }
        f26469o = c5941u;
        C5906U.a aVar = C5906U.f26374o;
        String property = System.getProperty("java.io.tmpdir");
        AbstractC6232n.m31002d(property, "getProperty(...)");
        f26470p = C5906U.a.m29612e(aVar, property, false, 1, null);
        ClassLoader classLoader = C6036l.class.getClassLoader();
        AbstractC6232n.m31002d(classLoader, "getClassLoader(...)");
        f26471q = new C6036l(classLoader, false, null, 4, null);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m29836r(AbstractC5932l abstractC5932l, C5906U c5906u, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i8 & 2) != 0) {
            z8 = false;
        }
        abstractC5932l.mo29808n(c5906u, z8);
    }

    /* JADX INFO: renamed from: J */
    public abstract void mo29803J(C5906U c5906u, boolean z8);

    /* JADX INFO: renamed from: O */
    public final boolean m29837O(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "path");
        return AbstractC6028d.m30429b(this, c5906u);
    }

    /* JADX INFO: renamed from: V */
    public abstract List mo29804V(C5906U c5906u);

    /* JADX INFO: renamed from: X */
    public final C5931k m29838X(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "path");
        return AbstractC6028d.m30430c(this, c5906u);
    }

    /* JADX INFO: renamed from: Y */
    public abstract C5931k mo29559Y(C5906U c5906u);

    /* JADX INFO: renamed from: Z */
    public abstract AbstractC5930j mo29805Z(C5906U c5906u);

    /* JADX INFO: renamed from: a */
    public final InterfaceC5917c0 m29839a(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return mo29806b(c5906u, false);
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceC5917c0 mo29806b(C5906U c5906u, boolean z8);

    /* JADX INFO: renamed from: c */
    public abstract void mo29560c(C5906U c5906u, C5906U c5906u2);

    /* JADX INFO: renamed from: c0 */
    public final AbstractC5930j m29840c0(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return mo29807d0(c5906u, false, false);
    }

    /* JADX INFO: renamed from: d0 */
    public abstract AbstractC5930j mo29807d0(C5906U c5906u, boolean z8, boolean z9);

    /* JADX INFO: renamed from: k */
    public final void m29841k(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "dir");
        m29843m(c5906u, false);
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC5917c0 m29842k0(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return mo7942n0(c5906u, false);
    }

    /* JADX INFO: renamed from: m */
    public final void m29843m(C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "dir");
        AbstractC6028d.m30428a(this, c5906u, z8);
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo29808n(C5906U c5906u, boolean z8);

    /* JADX INFO: renamed from: n0 */
    public abstract InterfaceC5917c0 mo7942n0(C5906U c5906u, boolean z8);

    /* JADX INFO: renamed from: v */
    public final void m29844v(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "path");
        mo29803J(c5906u, false);
    }

    /* JADX INFO: renamed from: y0 */
    public abstract InterfaceC5921e0 mo29809y0(C5906U c5906u);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
