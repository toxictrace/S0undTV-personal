package p366n3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: n3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6722h {

    /* JADX INFO: renamed from: a */
    private final Map f29495a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b */
    private final long f29496b;

    /* JADX INFO: renamed from: c */
    private long f29497c;

    /* JADX INFO: renamed from: d */
    private long f29498d;

    /* JADX INFO: renamed from: n3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        final Object f29499a;

        /* JADX INFO: renamed from: b */
        final int f29500b;

        a(Object obj, int i8) {
            this.f29499a = obj;
            this.f29500b = i8;
        }
    }

    public C6722h(long j8) {
        this.f29496b = j8;
        this.f29497c = j8;
    }

    /* JADX INFO: renamed from: g */
    private void m32287g() {
        m32294n(this.f29497c);
    }

    /* JADX INFO: renamed from: b */
    public void m32288b() {
        m32294n(0L);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m32289c(float f9) {
        try {
            if (f9 < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            this.f29497c = Math.round(this.f29496b * f9);
            m32287g();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized Object m32290h(Object obj) {
        a aVar;
        aVar = (a) this.f29495a.get(obj);
        return aVar != null ? aVar.f29499a : null;
    }

    /* JADX INFO: renamed from: i */
    public synchronized long m32291i() {
        return this.f29497c;
    }

    /* JADX INFO: renamed from: j */
    protected int mo12278j(Object obj) {
        return 1;
    }

    /* JADX INFO: renamed from: l */
    public synchronized Object m32292l(Object obj, Object obj2) {
        int iMo12278j = mo12278j(obj2);
        long j8 = iMo12278j;
        if (j8 >= this.f29497c) {
            mo12279k(obj, obj2);
            return null;
        }
        if (obj2 != null) {
            this.f29498d += j8;
        }
        a aVar = (a) this.f29495a.put(obj, obj2 == null ? null : new a(obj2, iMo12278j));
        if (aVar != null) {
            this.f29498d -= (long) aVar.f29500b;
            if (!aVar.f29499a.equals(obj2)) {
                mo12279k(obj, aVar.f29499a);
            }
        }
        m32287g();
        return aVar != null ? aVar.f29499a : null;
    }

    /* JADX INFO: renamed from: m */
    public synchronized Object m32293m(Object obj) {
        a aVar = (a) this.f29495a.remove(obj);
        if (aVar == null) {
            return null;
        }
        this.f29498d -= (long) aVar.f29500b;
        return aVar.f29499a;
    }

    /* JADX INFO: renamed from: n */
    protected synchronized void m32294n(long j8) {
        while (this.f29498d > j8) {
            Iterator it = this.f29495a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f29498d -= (long) aVar.f29500b;
            Object key = entry.getKey();
            it.remove();
            mo12279k(key, aVar.f29499a);
        }
    }

    /* JADX INFO: renamed from: k */
    protected void mo12279k(Object obj, Object obj2) {
    }
}
