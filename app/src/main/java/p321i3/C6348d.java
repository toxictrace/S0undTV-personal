package p321i3;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p366n3.C6724j;
import p408s.C7161a;

/* JADX INFO: renamed from: i3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6348d {

    /* JADX INFO: renamed from: a */
    private final AtomicReference f28194a = new AtomicReference();

    /* JADX INFO: renamed from: b */
    private final C7161a f28195b = new C7161a();

    /* JADX INFO: renamed from: a */
    public List m31356a(Class cls, Class cls2, Class cls3) {
        List list;
        C6724j c6724j = (C6724j) this.f28194a.getAndSet(null);
        if (c6724j == null) {
            c6724j = new C6724j(cls, cls2, cls3);
        } else {
            c6724j.m32297a(cls, cls2, cls3);
        }
        synchronized (this.f28195b) {
            list = (List) this.f28195b.get(c6724j);
        }
        this.f28194a.set(c6724j);
        return list;
    }

    /* JADX INFO: renamed from: b */
    public void m31357b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f28195b) {
            this.f28195b.put(new C6724j(cls, cls2, cls3), list);
        }
    }
}
