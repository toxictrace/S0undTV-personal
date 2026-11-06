package p370n7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.coroutines.jvm.internal.AbstractC6557h;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: n7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6744e extends AbstractC6745f implements Iterator, InterfaceC2717e {

    /* JADX INFO: renamed from: n */
    private int f29560n;

    /* JADX INFO: renamed from: o */
    private Object f29561o;

    /* JADX INFO: renamed from: p */
    private Iterator f29562p;

    /* JADX INFO: renamed from: q */
    private InterfaceC2717e f29563q;

    /* JADX INFO: renamed from: f */
    private final Throwable m32372f() {
        int i8 = this.f29560n;
        if (i8 == 4) {
            return new NoSuchElementException();
        }
        if (i8 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f29560n);
    }

    /* JADX INFO: renamed from: g */
    private final Object m32373g() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // p370n7.AbstractC6745f
    /* JADX INFO: renamed from: c */
    public Object mo32374c(Object obj, InterfaceC2717e interfaceC2717e) {
        this.f29561o = obj;
        this.f29560n = 3;
        this.f29563q = interfaceC2717e;
        Object objE = AbstractC2870b.m13422e();
        if (objE == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objE == AbstractC2870b.m13422e() ? objE : C2267A.f9604a;
    }

    @Override // p370n7.AbstractC6745f
    /* JADX INFO: renamed from: d */
    public Object mo32375d(Iterator it, InterfaceC2717e interfaceC2717e) {
        if (!it.hasNext()) {
            return C2267A.f9604a;
        }
        this.f29562p = it;
        this.f29560n = 2;
        this.f29563q = interfaceC2717e;
        Object objE = AbstractC2870b.m13422e();
        if (objE == AbstractC2870b.m13422e()) {
            AbstractC6557h.m32030c(interfaceC2717e);
        }
        return objE == AbstractC2870b.m13422e() ? objE : C2267A.f9604a;
    }

    @Override // p205W6.InterfaceC2717e
    public InterfaceC2721i getContext() {
        return C2722j.f11421n;
    }

    /* JADX INFO: renamed from: h */
    public final void m32376h(InterfaceC2717e interfaceC2717e) {
        this.f29563q = interfaceC2717e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i8 = this.f29560n;
            if (i8 != 0) {
                if (i8 != 1) {
                    if (i8 == 2 || i8 == 3) {
                        return true;
                    }
                    if (i8 == 4) {
                        return false;
                    }
                    throw m32372f();
                }
                Iterator it = this.f29562p;
                AbstractC6232n.m31000b(it);
                if (it.hasNext()) {
                    this.f29560n = 2;
                    return true;
                }
                this.f29562p = null;
            }
            this.f29560n = 5;
            InterfaceC2717e interfaceC2717e = this.f29563q;
            AbstractC6232n.m31000b(interfaceC2717e);
            this.f29563q = null;
            interfaceC2717e.resumeWith(C2283o.m10694b(C2267A.f9604a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i8 = this.f29560n;
        if (i8 == 0 || i8 == 1) {
            return m32373g();
        }
        if (i8 == 2) {
            this.f29560n = 1;
            Iterator it = this.f29562p;
            AbstractC6232n.m31000b(it);
            return it.next();
        }
        if (i8 != 3) {
            throw m32372f();
        }
        this.f29560n = 0;
        Object obj = this.f29561o;
        this.f29561o = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p205W6.InterfaceC2717e
    public void resumeWith(Object obj) {
        AbstractC2284p.m10703b(obj);
        this.f29560n = 4;
    }
}
