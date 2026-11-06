package p010B0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: B0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0159m implements Iterable {

    /* JADX INFO: renamed from: n */
    private final Object f526n = new Object();

    /* JADX INFO: renamed from: o */
    private final Map f527o = new HashMap();

    /* JADX INFO: renamed from: p */
    private Set f528p = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: q */
    private List f529q = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: b */
    public void m528b(Object obj) {
        synchronized (this.f526n) {
            try {
                ArrayList arrayList = new ArrayList(this.f529q);
                arrayList.add(obj);
                this.f529q = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f527o.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f528p);
                    hashSet.add(obj);
                    this.f528p = Collections.unmodifiableSet(hashSet);
                }
                this.f527o.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m529d(Object obj) {
        synchronized (this.f526n) {
            try {
                Integer num = (Integer) this.f527o.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f529q);
                arrayList.remove(obj);
                this.f529q = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f527o.remove(obj);
                    HashSet hashSet = new HashSet(this.f528p);
                    hashSet.remove(obj);
                    this.f528p = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f527o.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public Set m530i() {
        Set set;
        synchronized (this.f526n) {
            set = this.f528p;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f526n) {
            it = this.f529q.iterator();
        }
        return it;
    }

    /* JADX INFO: renamed from: q */
    public int m531q(Object obj) {
        int iIntValue;
        synchronized (this.f526n) {
            try {
                iIntValue = this.f527o.containsKey(obj) ? ((Integer) this.f527o.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }
}
