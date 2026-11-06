package p086J4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: J4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1302b implements Iterator {

    /* JADX INFO: renamed from: n */
    private a f5155n = a.NOT_READY;

    /* JADX INFO: renamed from: o */
    private Object f5156o;

    /* JADX INFO: renamed from: J4.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1302b() {
    }

    /* JADX INFO: renamed from: e */
    private boolean m5587e() {
        this.f5155n = a.FAILED;
        this.f5156o = mo5588c();
        if (this.f5155n == a.DONE) {
            return false;
        }
        this.f5155n = a.READY;
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo5588c();

    /* JADX INFO: renamed from: d */
    protected final Object m5589d() {
        this.f5155n = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC1315o.m5667u(this.f5155n != a.FAILED);
        int iOrdinal = this.f5155n.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m5587e();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5155n = a.NOT_READY;
        Object objM5636a = AbstractC1310j.m5636a(this.f5156o);
        this.f5156o = null;
        return objM5636a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
