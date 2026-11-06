package p100L0;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import p086J4.InterfaceC1321u;
import p091K0.InterfaceC1376g;
import p145Q0.InterfaceC2047O;
import p181U0.AbstractC2511f;
import p181U0.InterfaceC2509d;
import p181U0.InterfaceC2518m;
import p190V0.InterfaceC2570a;

/* JADX INFO: renamed from: L0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1526m {

    /* JADX INFO: renamed from: L0.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC1526m mo7006a(InterfaceC1376g interfaceC1376g, InterfaceC2518m interfaceC2518m, InterfaceC1525l interfaceC1525l, AbstractC2511f abstractC2511f, InterfaceC1321u interfaceC1321u);
    }

    /* JADX INFO: renamed from: L0.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: f */
        boolean mo7069f(Uri uri, InterfaceC2518m.c cVar, boolean z8);

        /* JADX INFO: renamed from: g */
        void mo7070g();
    }

    /* JADX INFO: renamed from: L0.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends IOException {

        /* JADX INFO: renamed from: n */
        public final Uri f6429n;

        public c(Uri uri) {
            this.f6429n = uri;
        }
    }

    /* JADX INFO: renamed from: L0.m$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends IOException {

        /* JADX INFO: renamed from: n */
        public final Uri f6430n;

        public d(Uri uri) {
            this.f6430n = uri;
        }
    }

    /* JADX INFO: renamed from: L0.m$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: i */
        void mo7203i(C1519f c1519f);
    }

    /* JADX INFO: renamed from: a */
    InterfaceC2570a mo7042a();

    /* JADX INFO: renamed from: b */
    boolean mo7043b(Uri uri);

    /* JADX INFO: renamed from: c */
    boolean mo7044c(Uri uri, long j8);

    /* JADX INFO: renamed from: d */
    void mo7045d(Uri uri);

    /* JADX INFO: renamed from: e */
    void mo7046e(Uri uri);

    /* JADX INFO: renamed from: f */
    void mo7048f(b bVar);

    /* JADX INFO: renamed from: g */
    List mo7050g(int i8);

    /* JADX INFO: renamed from: h */
    boolean mo7052h(C1527n c1527n, long j8);

    /* JADX INFO: renamed from: i */
    long mo7054i();

    /* JADX INFO: renamed from: j */
    boolean mo7055j();

    /* JADX INFO: renamed from: k */
    C1522i mo7056k();

    /* JADX INFO: renamed from: l */
    boolean mo7057l(Uri uri, long j8);

    /* JADX INFO: renamed from: m */
    void mo7058m();

    /* JADX INFO: renamed from: n */
    void mo7059n(Uri uri);

    /* JADX INFO: renamed from: o */
    void mo7060o(b bVar);

    /* JADX INFO: renamed from: q */
    C1527n mo7062q(Uri uri);

    void stop();

    /* JADX INFO: renamed from: t */
    C1519f mo7065t(Uri uri, boolean z8);

    /* JADX INFO: renamed from: u */
    void mo7066u(Uri uri, InterfaceC2047O.a aVar, e eVar, InterfaceC2509d interfaceC2509d);
}
