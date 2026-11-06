package p028D0;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0292l implements InterfaceC0287g {

    /* JADX INFO: renamed from: a */
    private final Context f1112a;

    /* JADX INFO: renamed from: b */
    private final List f1113b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final InterfaceC0287g f1114c;

    /* JADX INFO: renamed from: d */
    private InterfaceC0287g f1115d;

    /* JADX INFO: renamed from: e */
    private InterfaceC0287g f1116e;

    /* JADX INFO: renamed from: f */
    private InterfaceC0287g f1117f;

    /* JADX INFO: renamed from: g */
    private InterfaceC0287g f1118g;

    /* JADX INFO: renamed from: h */
    private InterfaceC0287g f1119h;

    /* JADX INFO: renamed from: i */
    private InterfaceC0287g f1120i;

    /* JADX INFO: renamed from: j */
    private InterfaceC0287g f1121j;

    /* JADX INFO: renamed from: k */
    private InterfaceC0287g f1122k;

    /* JADX INFO: renamed from: D0.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC0287g.a {

        /* JADX INFO: renamed from: a */
        private final Context f1123a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC0287g.a f1124b;

        /* JADX INFO: renamed from: c */
        private InterfaceC0279A f1125c;

        public a(Context context) {
            this(context, new C0294n.b());
        }

        @Override // p028D0.InterfaceC0287g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0292l mo1230a() {
            C0292l c0292l = new C0292l(this.f1123a, this.f1124b.mo1230a());
            InterfaceC0279A interfaceC0279A = this.f1125c;
            if (interfaceC0279A != null) {
                c0292l.mo1223n(interfaceC0279A);
            }
            return c0292l;
        }

        public a(Context context, InterfaceC0287g.a aVar) {
            this.f1123a = context.getApplicationContext();
            this.f1124b = (InterfaceC0287g.a) AbstractC1315o.m5662p(aVar);
        }
    }

    public C0292l(Context context, InterfaceC0287g interfaceC0287g) {
        this.f1112a = context.getApplicationContext();
        this.f1114c = (InterfaceC0287g) AbstractC1315o.m5662p(interfaceC0287g);
    }

    /* JADX INFO: renamed from: q */
    private void m1250q(InterfaceC0287g interfaceC0287g) {
        for (int i8 = 0; i8 < this.f1113b.size(); i8++) {
            interfaceC0287g.mo1223n((InterfaceC0279A) this.f1113b.get(i8));
        }
    }

    /* JADX INFO: renamed from: r */
    private InterfaceC0287g m1251r() {
        if (this.f1116e == null) {
            C0281a c0281a = new C0281a(this.f1112a);
            this.f1116e = c0281a;
            m1250q(c0281a);
        }
        return this.f1116e;
    }

    /* JADX INFO: renamed from: s */
    private InterfaceC0287g m1252s() {
        if (this.f1117f == null) {
            C0284d c0284d = new C0284d(this.f1112a);
            this.f1117f = c0284d;
            m1250q(c0284d);
        }
        return this.f1117f;
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC0287g m1253t() {
        if (this.f1120i == null) {
            C0285e c0285e = new C0285e();
            this.f1120i = c0285e;
            m1250q(c0285e);
        }
        return this.f1120i;
    }

    /* JADX INFO: renamed from: u */
    private InterfaceC0287g m1254u() {
        if (this.f1115d == null) {
            C0297q c0297q = new C0297q();
            this.f1115d = c0297q;
            m1250q(c0297q);
        }
        return this.f1115d;
    }

    /* JADX INFO: renamed from: v */
    private InterfaceC0287g m1255v() {
        if (this.f1121j == null) {
            C0305y c0305y = new C0305y(this.f1112a);
            this.f1121j = c0305y;
            m1250q(c0305y);
        }
        return this.f1121j;
    }

    /* JADX INFO: renamed from: w */
    private InterfaceC0287g m1256w() {
        if (this.f1118g == null) {
            try {
                InterfaceC0287g interfaceC0287g = (InterfaceC0287g) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f1118g = interfaceC0287g;
                m1250q(interfaceC0287g);
            } catch (ClassNotFoundException unused) {
                AbstractC0172u.m613h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e9) {
                throw new RuntimeException("Error instantiating RTMP extension", e9);
            }
            if (this.f1118g == null) {
                this.f1118g = this.f1114c;
            }
        }
        return this.f1118g;
    }

    /* JADX INFO: renamed from: x */
    private InterfaceC0287g m1257x() {
        if (this.f1119h == null) {
            C0280B c0280b = new C0280B();
            this.f1119h = c0280b;
            m1250q(c0280b);
        }
        return this.f1119h;
    }

    /* JADX INFO: renamed from: y */
    private void m1258y(InterfaceC0287g interfaceC0287g, InterfaceC0279A interfaceC0279A) {
        if (interfaceC0287g != null) {
            interfaceC0287g.mo1223n(interfaceC0279A);
        }
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        InterfaceC0287g interfaceC0287g = this.f1122k;
        if (interfaceC0287g != null) {
            try {
                interfaceC0287g.close();
            } finally {
                this.f1122k = null;
            }
        }
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: i */
    public Map mo1222i() {
        InterfaceC0287g interfaceC0287g = this.f1122k;
        return interfaceC0287g == null ? Collections.EMPTY_MAP : interfaceC0287g.mo1222i();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        InterfaceC0287g interfaceC0287g = this.f1122k;
        if (interfaceC0287g == null) {
            return null;
        }
        return interfaceC0287g.mo1220m();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: n */
    public void mo1223n(InterfaceC0279A interfaceC0279A) {
        AbstractC1315o.m5662p(interfaceC0279A);
        this.f1114c.mo1223n(interfaceC0279A);
        this.f1113b.add(interfaceC0279A);
        m1258y(this.f1115d, interfaceC0279A);
        m1258y(this.f1116e, interfaceC0279A);
        m1258y(this.f1117f, interfaceC0279A);
        m1258y(this.f1118g, interfaceC0279A);
        m1258y(this.f1119h, interfaceC0279A);
        m1258y(this.f1120i, interfaceC0279A);
        m1258y(this.f1121j, interfaceC0279A);
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) {
        AbstractC1315o.m5667u(this.f1122k == null);
        String scheme = c0291k.f1091a.getScheme();
        if (AbstractC0144e0.m351P0(c0291k.f1091a)) {
            String path = c0291k.f1091a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f1122k = m1254u();
            } else {
                this.f1122k = m1251r();
            }
        } else if ("asset".equals(scheme)) {
            this.f1122k = m1251r();
        } else if ("content".equals(scheme)) {
            this.f1122k = m1252s();
        } else if ("rtmp".equals(scheme)) {
            this.f1122k = m1256w();
        } else if ("udp".equals(scheme)) {
            this.f1122k = m1257x();
        } else if ("data".equals(scheme)) {
            this.f1122k = m1253t();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f1122k = m1255v();
        } else {
            this.f1122k = this.f1114c;
        }
        return this.f1122k.mo1221o(c0291k);
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) {
        return ((InterfaceC0287g) AbstractC1315o.m5662p(this.f1122k)).read(bArr, i8, i9);
    }
}
