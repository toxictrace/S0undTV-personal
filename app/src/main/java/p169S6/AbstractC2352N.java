package p169S6;

import java.util.Collections;
import java.util.Set;
import p178T6.C2475h;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2352N {
    /* JADX INFO: renamed from: a */
    public static Set m10937a(Set set) {
        AbstractC6232n.m31003e(set, "builder");
        return ((C2475h) set).m11710d();
    }

    /* JADX INFO: renamed from: b */
    public static Set m10938b() {
        return new C2475h();
    }

    /* JADX INFO: renamed from: c */
    public static Set m10939c(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        AbstractC6232n.m31002d(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
