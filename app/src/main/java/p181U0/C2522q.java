package p181U0;

import android.net.Uri;
import java.io.InputStream;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p028D0.C0289i;
import p028D0.C0291k;
import p028D0.C0306z;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;
import p145Q0.C2102y;

/* JADX INFO: renamed from: U0.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2522q implements C2520o.e {

    /* JADX INFO: renamed from: a */
    public final long f10765a;

    /* JADX INFO: renamed from: b */
    public final C0291k f10766b;

    /* JADX INFO: renamed from: c */
    public final int f10767c;

    /* JADX INFO: renamed from: d */
    public final String f10768d;

    /* JADX INFO: renamed from: e */
    private final C0306z f10769e;

    /* JADX INFO: renamed from: f */
    private final c f10770f;

    /* JADX INFO: renamed from: g */
    private volatile Object f10771g;

    /* JADX INFO: renamed from: U0.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC0287g f10772a;

        /* JADX INFO: renamed from: b */
        private final C0291k f10773b;

        /* JADX INFO: renamed from: c */
        private final int f10774c;

        /* JADX INFO: renamed from: d */
        private final c f10775d;

        /* JADX INFO: renamed from: e */
        private String f10776e;

        public b(InterfaceC0287g interfaceC0287g, C0291k c0291k, int i8, c cVar) {
            this.f10772a = interfaceC0287g;
            this.f10773b = c0291k;
            this.f10774c = i8;
            this.f10775d = cVar;
        }

        /* JADX INFO: renamed from: f */
        public C2522q m12036f() {
            return new C2522q(this);
        }

        /* JADX INFO: renamed from: g */
        public b m12037g(String str) {
            this.f10776e = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: U0.q$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        Object mo7197a(Uri uri, InputStream inputStream);
    }

    @Override // p181U0.C2520o.e
    /* JADX INFO: renamed from: a */
    public final void mo9815a() {
        this.f10769e.m1291t();
        C0289i c0289i = new C0289i(this.f10769e, this.f10766b);
        try {
            c0289i.m1232b();
            this.f10771g = this.f10770f.mo7197a((Uri) AbstractC1315o.m5662p(this.f10769e.mo1220m()), c0289i);
        } finally {
            AbstractC0144e0.m408m(c0289i);
        }
    }

    /* JADX INFO: renamed from: b */
    public long m12027b() {
        return this.f10769e.m1288q();
    }

    /* JADX INFO: renamed from: d */
    public Map m12028d() {
        return this.f10769e.m1290s();
    }

    /* JADX INFO: renamed from: e */
    public final Object m12029e() {
        return this.f10771g;
    }

    /* JADX INFO: renamed from: f */
    public Uri m12030f() {
        return this.f10769e.m1289r();
    }

    public C2522q(InterfaceC0287g interfaceC0287g, C0291k c0291k, int i8, c cVar) {
        this.f10769e = new C0306z(interfaceC0287g);
        this.f10766b = c0291k;
        this.f10767c = i8;
        this.f10770f = cVar;
        this.f10768d = null;
        this.f10765a = C2102y.m10035b();
    }

    private C2522q(b bVar) {
        this.f10769e = new C0306z(bVar.f10772a);
        this.f10766b = bVar.f10773b;
        this.f10767c = bVar.f10774c;
        this.f10770f = bVar.f10775d;
        this.f10768d = bVar.f10776e;
        this.f10765a = C2102y.m10035b();
    }

    @Override // p181U0.C2520o.e
    /* JADX INFO: renamed from: c */
    public final void mo9817c() {
    }
}
