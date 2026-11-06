package p276d8;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import p160R6.AbstractC2269a;
import p169S6.AbstractC2370p;
import p286e8.AbstractC6042r;
import p286e8.C6038n;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.h0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5927h0 extends AbstractC5932l {

    /* JADX INFO: renamed from: v */
    private static final a f26441v = new a(null);

    /* JADX INFO: renamed from: w */
    private static final C5906U f26442w = C5906U.a.m29612e(C5906U.f26374o, "/", false, 1, null);

    /* JADX INFO: renamed from: r */
    private final C5906U f26443r;

    /* JADX INFO: renamed from: s */
    private final AbstractC5932l f26444s;

    /* JADX INFO: renamed from: t */
    private final Map f26445t;

    /* JADX INFO: renamed from: u */
    private final String f26446u;

    /* JADX INFO: renamed from: d8.h0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C5927h0(C5906U c5906u, AbstractC5932l abstractC5932l, Map map, String str) {
        AbstractC6232n.m31003e(c5906u, "zipPath");
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(map, "entries");
        this.f26443r = c5906u;
        this.f26444s = abstractC5932l;
        this.f26445t = map;
        this.f26446u = str;
    }

    /* JADX INFO: renamed from: A0 */
    private final C5906U m29801A0(C5906U c5906u) {
        return f26442w.m29607q(c5906u, true);
    }

    /* JADX INFO: renamed from: D0 */
    private final List m29802D0(C5906U c5906u, boolean z8) throws IOException {
        C6038n c6038n = (C6038n) this.f26445t.get(m29801A0(c5906u));
        if (c6038n != null) {
            return AbstractC2370p.m11089k0(c6038n.m30479c());
        }
        if (!z8) {
            return null;
        }
        throw new IOException("not a directory: " + c5906u);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: J */
    public void mo29803J(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: V */
    public List mo29804V(C5906U c5906u) throws IOException {
        AbstractC6232n.m31003e(c5906u, "dir");
        List listM29802D0 = m29802D0(c5906u, true);
        AbstractC6232n.m31000b(listM29802D0);
        return listM29802D0;
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Y */
    public C5931k mo29559Y(C5906U c5906u) throws Throwable {
        Throwable th;
        Throwable th2;
        AbstractC6232n.m31003e(c5906u, "path");
        C6038n c6038nM30501n = (C6038n) this.f26445t.get(m29801A0(c5906u));
        if (c6038nM30501n == null) {
            return null;
        }
        if (c6038nM30501n.m30485i() != -1) {
            AbstractC5930j abstractC5930jMo29805Z = this.f26444s.mo29805Z(this.f26443r);
            try {
                InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(abstractC5930jMo29805Z.m29827c0(c6038nM30501n.m30485i()));
                try {
                    c6038nM30501n = AbstractC6042r.m30501n(interfaceC5924gM29563c, c6038nM30501n);
                    if (interfaceC5924gM29563c != null) {
                        try {
                            interfaceC5924gM29563c.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    th2 = null;
                } catch (Throwable th4) {
                    if (interfaceC5924gM29563c != null) {
                        try {
                            interfaceC5924gM29563c.close();
                        } catch (Throwable th5) {
                            AbstractC2269a.m10681a(th4, th5);
                        }
                    }
                    th2 = th4;
                    c6038nM30501n = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                if (abstractC5930jMo29805Z != null) {
                    try {
                        abstractC5930jMo29805Z.close();
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                th = null;
            } catch (Throwable th7) {
                if (abstractC5930jMo29805Z != null) {
                    try {
                        abstractC5930jMo29805Z.close();
                    } catch (Throwable th8) {
                        AbstractC2269a.m10681a(th7, th8);
                    }
                }
                th = th7;
                c6038nM30501n = null;
            }
            if (th != null) {
                throw th;
            }
        }
        return new C5931k(!c6038nM30501n.m30487k(), c6038nM30501n.m30487k(), null, c6038nM30501n.m30487k() ? null : Long.valueOf(c6038nM30501n.m30486j()), c6038nM30501n.m30482f(), c6038nM30501n.m30484h(), c6038nM30501n.m30483g(), null, 128, null);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Z */
    public AbstractC5930j mo29805Z(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: b */
    public InterfaceC5917c0 mo29806b(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: c */
    public void mo29560c(C5906U c5906u, C5906U c5906u2) throws IOException {
        AbstractC6232n.m31003e(c5906u, "source");
        AbstractC6232n.m31003e(c5906u2, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: d0 */
    public AbstractC5930j mo29807d0(C5906U c5906u, boolean z8, boolean z9) throws IOException {
        AbstractC6232n.m31003e(c5906u, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: n */
    public void mo29808n(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: n0 */
    public InterfaceC5917c0 mo7942n0(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: y0 */
    public InterfaceC5921e0 mo29809y0(C5906U c5906u) throws Throwable {
        InterfaceC5924g interfaceC5924g;
        AbstractC6232n.m31003e(c5906u, "file");
        C6038n c6038n = (C6038n) this.f26445t.get(m29801A0(c5906u));
        if (c6038n == null) {
            throw new FileNotFoundException("no such file: " + c5906u);
        }
        AbstractC5930j abstractC5930jMo29805Z = this.f26444s.mo29805Z(this.f26443r);
        Throwable th = null;
        try {
            InterfaceC5924g interfaceC5924gM29563c = AbstractC5900N.m29563c(abstractC5930jMo29805Z.m29827c0(c6038n.m30485i()));
            if (abstractC5930jMo29805Z != null) {
                try {
                    abstractC5930jMo29805Z.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            interfaceC5924g = interfaceC5924gM29563c;
        } catch (Throwable th3) {
            if (abstractC5930jMo29805Z != null) {
                try {
                    abstractC5930jMo29805Z.close();
                } catch (Throwable th4) {
                    AbstractC2269a.m10681a(th3, th4);
                }
            }
            interfaceC5924g = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        AbstractC6042r.m30505r(interfaceC5924g);
        return c6038n.m30481e() == 0 ? AbstractC5902P.m29584e(interfaceC5924g, c6038n.m30486j(), false, 2, null) : AbstractC5900N.m29564d(new C5938r(AbstractC5902P.m29584e(interfaceC5924g, c6038n.m30480d(), false, 2, null), new Inflater(true)), c6038n.m30486j(), true);
    }
}
