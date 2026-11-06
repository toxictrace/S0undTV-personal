package p273d5;

import java.io.File;
import p313h5.C6276g;

/* JADX INFO: renamed from: d5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5874f {

    /* JADX INFO: renamed from: c */
    private static final b f26314c = new b();

    /* JADX INFO: renamed from: a */
    private final C6276g f26315a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5872d f26316b;

    public C5874f(C6276g c6276g) {
        this.f26315a = c6276g;
        this.f26316b = f26314c;
    }

    /* JADX INFO: renamed from: d */
    private File m29456d(String str) {
        return this.f26315a.m31178q(str, "userlog");
    }

    /* JADX INFO: renamed from: a */
    public void m29457a() {
        this.f26316b.mo29449d();
    }

    /* JADX INFO: renamed from: b */
    public byte[] m29458b() {
        return this.f26316b.mo29448c();
    }

    /* JADX INFO: renamed from: c */
    public String m29459c() {
        return this.f26316b.mo29447b();
    }

    /* JADX INFO: renamed from: e */
    public final void m29460e(String str) {
        this.f26316b.mo29446a();
        this.f26316b = f26314c;
        if (str == null) {
            return;
        }
        m29461f(m29456d(str), 65536);
    }

    /* JADX INFO: renamed from: f */
    void m29461f(File file, int i8) {
        this.f26316b = new C5877i(file, i8);
    }

    /* JADX INFO: renamed from: g */
    public void m29462g(long j8, String str) {
        this.f26316b.mo29450e(j8, str);
    }

    public C5874f(C6276g c6276g, String str) {
        this(c6276g);
        m29460e(str);
    }

    /* JADX INFO: renamed from: d5.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC5872d {
        private b() {
        }

        @Override // p273d5.InterfaceC5872d
        /* JADX INFO: renamed from: b */
        public String mo29447b() {
            return null;
        }

        @Override // p273d5.InterfaceC5872d
        /* JADX INFO: renamed from: c */
        public byte[] mo29448c() {
            return null;
        }

        @Override // p273d5.InterfaceC5872d
        /* JADX INFO: renamed from: a */
        public void mo29446a() {
        }

        @Override // p273d5.InterfaceC5872d
        /* JADX INFO: renamed from: d */
        public void mo29449d() {
        }

        @Override // p273d5.InterfaceC5872d
        /* JADX INFO: renamed from: e */
        public void mo29450e(long j8, String str) {
        }
    }
}
