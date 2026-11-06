package p155R1;

import java.util.concurrent.Callable;
import p173T1.AbstractC2420k;
import p227Z1.InterfaceC3041b;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: R1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2225d {

    /* JADX INFO: renamed from: a */
    public static final a f9442a = new a(null);

    /* JADX INFO: renamed from: R1.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Object m10498c(Callable callable, InterfaceC3041b interfaceC3041b) {
            AbstractC6232n.m31003e(interfaceC3041b, "it");
            return callable.call();
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC7384e m10499b(AbstractC2246y abstractC2246y, boolean z8, String[] strArr, final Callable callable) {
            AbstractC6232n.m31003e(abstractC2246y, "db");
            AbstractC6232n.m31003e(strArr, "tableNames");
            AbstractC6232n.m31003e(callable, "callable");
            return AbstractC2420k.m11350a(abstractC2246y, z8, strArr, new InterfaceC6123l() { // from class: R1.c
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return AbstractC2225d.a.m10498c(callable, (InterfaceC3041b) obj);
                }
            });
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7384e m10496a(AbstractC2246y abstractC2246y, boolean z8, String[] strArr, Callable callable) {
        return f9442a.m10499b(abstractC2246y, z8, strArr, callable);
    }
}
