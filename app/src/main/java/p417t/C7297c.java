package p417t;

import java.util.LinkedHashMap;
import java.util.Set;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: t.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7297c {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f31528a;

    public C7297c(int i8, float f9) {
        this.f31528a = new LinkedHashMap(i8, f9, true);
    }

    /* JADX INFO: renamed from: a */
    public final Object m34305a(Object obj) {
        AbstractC6232n.m31003e(obj, "key");
        return this.f31528a.get(obj);
    }

    /* JADX INFO: renamed from: b */
    public final Set m34306b() {
        Set setEntrySet = this.f31528a.entrySet();
        AbstractC6232n.m31002d(setEntrySet, "<get-entries>(...)");
        return setEntrySet;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m34307c() {
        return this.f31528a.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final Object m34308d(Object obj, Object obj2) {
        AbstractC6232n.m31003e(obj, "key");
        AbstractC6232n.m31003e(obj2, "value");
        return this.f31528a.put(obj, obj2);
    }

    /* JADX INFO: renamed from: e */
    public final Object m34309e(Object obj) {
        AbstractC6232n.m31003e(obj, "key");
        return this.f31528a.remove(obj);
    }
}
