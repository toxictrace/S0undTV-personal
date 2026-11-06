package p408s;

import java.util.LinkedHashMap;
import java.util.Map;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p417t.AbstractC7298d;
import p417t.C7296b;
import p417t.C7297c;

/* JADX INFO: renamed from: s.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7171k {

    /* JADX INFO: renamed from: a */
    private int f31219a;

    /* JADX INFO: renamed from: b */
    private final C7297c f31220b;

    /* JADX INFO: renamed from: c */
    private final C7296b f31221c;

    /* JADX INFO: renamed from: d */
    private int f31222d;

    /* JADX INFO: renamed from: e */
    private int f31223e;

    /* JADX INFO: renamed from: f */
    private int f31224f;

    /* JADX INFO: renamed from: g */
    private int f31225g;

    /* JADX INFO: renamed from: h */
    private int f31226h;

    /* JADX INFO: renamed from: i */
    private int f31227i;

    public C7171k(int i8) {
        this.f31219a = i8;
        if (!(i8 > 0)) {
            AbstractC7298d.m34310a("maxSize <= 0");
        }
        this.f31220b = new C7297c(0, 0.75f);
        this.f31221c = new C7296b();
    }

    /* JADX INFO: renamed from: h */
    private final int m33841h(Object obj, Object obj2) {
        int iM33848j = m33848j(obj, obj2);
        if (!(iM33848j >= 0)) {
            AbstractC7298d.m34311b("Negative size: " + obj + '=' + obj2);
        }
        return iM33848j;
    }

    /* JADX INFO: renamed from: a */
    protected Object mo11346a(Object obj) {
        AbstractC6232n.m31003e(obj, "key");
        return null;
    }

    /* JADX INFO: renamed from: b */
    protected void mo11347b(boolean z8, Object obj, Object obj2, Object obj3) {
        AbstractC6232n.m31003e(obj, "key");
        AbstractC6232n.m31003e(obj2, "oldValue");
    }

    /* JADX INFO: renamed from: c */
    public final void m33842c() {
        m33850l(-1);
    }

    /* JADX INFO: renamed from: d */
    public final Object m33843d(Object obj) {
        Object objM34308d;
        AbstractC6232n.m31003e(obj, "key");
        synchronized (this.f31221c) {
            Object objM34305a = this.f31220b.m34305a(obj);
            if (objM34305a != null) {
                this.f31226h++;
                return objM34305a;
            }
            this.f31227i++;
            Object objMo11346a = mo11346a(obj);
            if (objMo11346a == null) {
                return null;
            }
            synchronized (this.f31221c) {
                try {
                    this.f31224f++;
                    objM34308d = this.f31220b.m34308d(obj, objMo11346a);
                    if (objM34308d != null) {
                        this.f31220b.m34308d(obj, objM34308d);
                    } else {
                        this.f31222d += m33841h(obj, objMo11346a);
                        C2267A c2267a = C2267A.f9604a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objM34308d != null) {
                mo11347b(false, obj, objMo11346a, objM34308d);
                return objM34308d;
            }
            m33850l(this.f31219a);
            return objMo11346a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m33844e() {
        int i8;
        synchronized (this.f31221c) {
            i8 = this.f31219a;
        }
        return i8;
    }

    /* JADX INFO: renamed from: f */
    public final Object m33845f(Object obj, Object obj2) {
        Object objM34308d;
        AbstractC6232n.m31003e(obj, "key");
        AbstractC6232n.m31003e(obj2, "value");
        synchronized (this.f31221c) {
            try {
                this.f31223e++;
                this.f31222d += m33841h(obj, obj2);
                objM34308d = this.f31220b.m34308d(obj, obj2);
                if (objM34308d != null) {
                    this.f31222d -= m33841h(obj, objM34308d);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objM34308d != null) {
            mo11347b(false, obj, objM34308d, obj2);
        }
        m33850l(this.f31219a);
        return objM34308d;
    }

    /* JADX INFO: renamed from: g */
    public final Object m33846g(Object obj) {
        Object objM34309e;
        AbstractC6232n.m31003e(obj, "key");
        synchronized (this.f31221c) {
            try {
                objM34309e = this.f31220b.m34309e(obj);
                if (objM34309e != null) {
                    this.f31222d -= m33841h(obj, objM34309e);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objM34309e != null) {
            mo11347b(false, obj, objM34309e, null);
        }
        return objM34309e;
    }

    /* JADX INFO: renamed from: i */
    public final int m33847i() {
        int i8;
        synchronized (this.f31221c) {
            i8 = this.f31222d;
        }
        return i8;
    }

    /* JADX INFO: renamed from: j */
    protected int m33848j(Object obj, Object obj2) {
        AbstractC6232n.m31003e(obj, "key");
        AbstractC6232n.m31003e(obj2, "value");
        return 1;
    }

    /* JADX INFO: renamed from: k */
    public final Map m33849k() {
        LinkedHashMap linkedHashMap;
        synchronized (this.f31221c) {
            linkedHashMap = new LinkedHashMap(this.f31220b.m34306b().size());
            for (Map.Entry entry : this.f31220b.m34306b()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: l */
    public void m33850l(int i8) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f31221c) {
                try {
                    if (!(this.f31222d >= 0 && (!this.f31220b.m34307c() || this.f31222d == 0))) {
                        AbstractC7298d.m34311b("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f31222d <= i8 || this.f31220b.m34307c()) {
                        break;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) AbstractC2370p.m11067O(this.f31220b.m34306b());
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f31220b.m34309e(key);
                    this.f31222d -= m33841h(key, value);
                    this.f31225g++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            mo11347b(true, key, value, null);
        }
    }

    public String toString() {
        String str;
        synchronized (this.f31221c) {
            try {
                int i8 = this.f31226h;
                int i9 = this.f31227i + i8;
                str = "LruCache[maxSize=" + this.f31219a + ",hits=" + this.f31226h + ",misses=" + this.f31227i + ",hitRate=" + (i9 != 0 ? (i8 * 100) / i9 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
