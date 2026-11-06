package p095K4;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: K4.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1445q extends AbstractC1446r implements Map {
    protected AbstractC1445q() {
    }

    /* JADX INFO: renamed from: b */
    protected abstract Map mo1276b();

    /* JADX INFO: renamed from: c */
    protected boolean m6702c(Object obj) {
        return AbstractC1403I.m6431f(this, obj);
    }

    @Override // java.util.Map
    public void clear() {
        mo1276b().clear();
    }

    public boolean containsKey(Object obj) {
        return mo1276b().containsKey(obj);
    }

    /* JADX INFO: renamed from: d */
    protected boolean m6703d(Object obj) {
        return AbstractC1403I.m6432g(this, obj);
    }

    /* JADX INFO: renamed from: e */
    protected int m6704e() {
        return AbstractC1427d0.m6604d(entrySet());
    }

    public Set entrySet() {
        return mo1276b().entrySet();
    }

    public Object get(Object obj) {
        return mo1276b().get(obj);
    }

    public boolean isEmpty() {
        return mo1276b().isEmpty();
    }

    public Set keySet() {
        return mo1276b().keySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return mo1276b().put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        mo1276b().putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return mo1276b().remove(obj);
    }

    public int size() {
        return mo1276b().size();
    }

    @Override // java.util.Map
    public Collection values() {
        return mo1276b().values();
    }
}
