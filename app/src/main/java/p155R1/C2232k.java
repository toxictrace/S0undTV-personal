package p155R1;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2232k {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f9467a;

    /* JADX INFO: renamed from: b */
    private final Set f9468b;

    public C2232k(AbstractC2246y abstractC2246y) {
        AbstractC6232n.m31003e(abstractC2246y, "database");
        this.f9467a = abstractC2246y;
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        AbstractC6232n.m31002d(setNewSetFromMap, "newSetFromMap(...)");
        this.f9468b = setNewSetFromMap;
    }
}
