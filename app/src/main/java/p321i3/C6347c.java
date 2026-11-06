package p321i3;

import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p174T2.C2440k;
import p174T2.C2451v;
import p291f3.C6070g;
import p366n3.C6724j;
import p408s.C7161a;

/* JADX INFO: renamed from: i3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6347c {

    /* JADX INFO: renamed from: c */
    private static final C2451v f28191c = new C2451v(Object.class, Object.class, Object.class, Collections.singletonList(new C2440k(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new C6070g(), null)), null);

    /* JADX INFO: renamed from: a */
    private final C7161a f28192a = new C7161a();

    /* JADX INFO: renamed from: b */
    private final AtomicReference f28193b = new AtomicReference();

    /* JADX INFO: renamed from: b */
    private C6724j m31352b(Class cls, Class cls2, Class cls3) {
        C6724j c6724j = (C6724j) this.f28193b.getAndSet(null);
        if (c6724j == null) {
            c6724j = new C6724j();
        }
        c6724j.m32297a(cls, cls2, cls3);
        return c6724j;
    }

    /* JADX INFO: renamed from: a */
    public C2451v m31353a(Class cls, Class cls2, Class cls3) {
        C2451v c2451v;
        C6724j c6724jM31352b = m31352b(cls, cls2, cls3);
        synchronized (this.f28192a) {
            c2451v = (C2451v) this.f28192a.get(c6724jM31352b);
        }
        this.f28193b.set(c6724jM31352b);
        return c2451v;
    }

    /* JADX INFO: renamed from: c */
    public boolean m31354c(C2451v c2451v) {
        return f28191c.equals(c2451v);
    }

    /* JADX INFO: renamed from: d */
    public void m31355d(Class cls, Class cls2, Class cls3, C2451v c2451v) {
        synchronized (this.f28192a) {
            C7161a c7161a = this.f28192a;
            C6724j c6724j = new C6724j(cls, cls2, cls3);
            if (c2451v == null) {
                c2451v = f28191c;
            }
            c7161a.put(c6724j, c2451v);
        }
    }
}
