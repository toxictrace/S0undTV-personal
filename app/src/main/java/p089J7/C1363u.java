package p089J7;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import p098K7.AbstractC1492m;
import p255b8.AbstractC4314a;
import p276d8.C5920e;
import p276d8.InterfaceC5922f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1363u extends AbstractC1335G {

    /* JADX INFO: renamed from: e */
    public static final b f5658e = new b(null);

    /* JADX INFO: renamed from: f */
    private static final C1331C f5659f = C1331C.f5239e.m5776a("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: c */
    private final List f5660c;

    /* JADX INFO: renamed from: d */
    private final List f5661d;

    /* JADX INFO: renamed from: J7.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    public C1363u(List list, List list2) {
        AbstractC6232n.m31003e(list, "encodedNames");
        AbstractC6232n.m31003e(list2, "encodedValues");
        this.f5660c = AbstractC1492m.m6970y(list);
        this.f5661d = AbstractC1492m.m6970y(list2);
    }

    /* JADX INFO: renamed from: h */
    private final long m6160h(InterfaceC5922f interfaceC5922f, boolean z8) throws EOFException {
        C5920e c5920eMo29628d;
        if (z8) {
            c5920eMo29628d = new C5920e();
        } else {
            AbstractC6232n.m31000b(interfaceC5922f);
            c5920eMo29628d = interfaceC5922f.mo29628d();
        }
        int size = this.f5660c.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 > 0) {
                c5920eMo29628d.writeByte(38);
            }
            c5920eMo29628d.mo29629m0((String) this.f5660c.get(i8));
            c5920eMo29628d.writeByte(61);
            c5920eMo29628d.mo29629m0((String) this.f5661d.get(i8));
        }
        if (!z8) {
            return 0L;
        }
        long size2 = c5920eMo29628d.size();
        c5920eMo29628d.m29735a();
        return size2;
    }

    @Override // p089J7.AbstractC1335G
    /* JADX INFO: renamed from: a */
    public long mo5897a() {
        return m6160h(null, true);
    }

    @Override // p089J7.AbstractC1335G
    /* JADX INFO: renamed from: b */
    public C1331C mo5898b() {
        return f5659f;
    }

    @Override // p089J7.AbstractC1335G
    /* JADX INFO: renamed from: g */
    public void mo5901g(InterfaceC5922f interfaceC5922f) throws EOFException {
        AbstractC6232n.m31003e(interfaceC5922f, "sink");
        m6160h(interfaceC5922f, false);
    }

    /* JADX INFO: renamed from: J7.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Charset f5662a;

        /* JADX INFO: renamed from: b */
        private final List f5663b;

        /* JADX INFO: renamed from: c */
        private final List f5664c;

        public a(Charset charset) {
            this.f5662a = charset;
            this.f5663b = new ArrayList();
            this.f5664c = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public final a m6161a(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            this.f5663b.add(AbstractC4314a.m22618d(str, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, this.f5662a, 91, null));
            this.f5664c.add(AbstractC4314a.m22618d(str2, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, this.f5662a, 91, null));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C1363u m6162b() {
            return new C1363u(this.f5663b, this.f5664c);
        }

        public /* synthetic */ a(Charset charset, int i8, AbstractC6226h abstractC6226h) {
            this((i8 & 1) != 0 ? null : charset);
        }
    }
}
