package p205W6;

import androidx.activity.AbstractC3325r;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2718f extends InterfaceC2721i.b {

    /* JADX INFO: renamed from: a */
    public static final b f11419a = b.f11420n;

    /* JADX INFO: renamed from: W6.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static InterfaceC2721i.b m12797a(InterfaceC2718f interfaceC2718f, InterfaceC2721i.c cVar) {
            AbstractC6232n.m31003e(cVar, "key");
            if (!(cVar instanceof AbstractC2714b)) {
                if (InterfaceC2718f.f11419a != cVar) {
                    return null;
                }
                AbstractC6232n.m31001c(interfaceC2718f, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return interfaceC2718f;
            }
            AbstractC2714b abstractC2714b = (AbstractC2714b) cVar;
            if (abstractC2714b.m12788a(interfaceC2718f.getKey())) {
                InterfaceC2721i.b bVarM12789b = abstractC2714b.m12789b(interfaceC2718f);
                if (AbstractC3325r.m14835a(bVarM12789b)) {
                    return bVarM12789b;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC2721i m12798b(InterfaceC2718f interfaceC2718f, InterfaceC2721i.c cVar) {
            AbstractC6232n.m31003e(cVar, "key");
            if (!(cVar instanceof AbstractC2714b)) {
                return InterfaceC2718f.f11419a == cVar ? C2722j.f11421n : interfaceC2718f;
            }
            AbstractC2714b abstractC2714b = (AbstractC2714b) cVar;
            return (!abstractC2714b.m12788a(interfaceC2718f.getKey()) || abstractC2714b.m12789b(interfaceC2718f) == null) ? interfaceC2718f : C2722j.f11421n;
        }
    }

    /* JADX INFO: renamed from: W6.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC2721i.c {

        /* JADX INFO: renamed from: n */
        static final /* synthetic */ b f11420n = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: d0 */
    InterfaceC2717e mo12795d0(InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: k0 */
    void mo12796k0(InterfaceC2717e interfaceC2717e);
}
