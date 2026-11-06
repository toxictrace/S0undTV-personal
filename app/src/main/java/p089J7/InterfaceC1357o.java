package p089J7;

import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1357o {

    /* JADX INFO: renamed from: a */
    public static final a f5636a = a.f5638a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1357o f5637b = new a.C8036a();

    /* JADX INFO: renamed from: J7.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f5638a = new a();

        /* JADX INFO: renamed from: J7.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class C8036a implements InterfaceC1357o {
            @Override // p089J7.InterfaceC1357o
            /* JADX INFO: renamed from: a */
            public List mo6101a(C1329A c1329a) {
                AbstractC6232n.m31003e(c1329a, "url");
                return AbstractC2370p.m11036j();
            }

            @Override // p089J7.InterfaceC1357o
            /* JADX INFO: renamed from: b */
            public void mo6102b(C1329A c1329a, List list) {
                AbstractC6232n.m31003e(c1329a, "url");
                AbstractC6232n.m31003e(list, "cookies");
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    List mo6101a(C1329A c1329a);

    /* JADX INFO: renamed from: b */
    void mo6102b(C1329A c1329a, List list);
}
