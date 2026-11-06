package p095K4;

import java.util.NoSuchElementException;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1422b extends AbstractC1435h0 {

    /* JADX INFO: renamed from: n */
    private a f5909n = a.NOT_READY;

    /* JADX INFO: renamed from: o */
    private Object f5910o;

    /* JADX INFO: renamed from: K4.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected AbstractC1422b() {
    }

    /* JADX INFO: renamed from: e */
    private boolean m6550e() {
        this.f5909n = a.FAILED;
        this.f5910o = mo6413c();
        if (this.f5909n == a.DONE) {
            return false;
        }
        this.f5909n = a.READY;
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo6413c();

    /* JADX INFO: renamed from: d */
    protected final Object m6551d() {
        this.f5909n = a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        AbstractC1315o.m5667u(this.f5909n != a.FAILED);
        int iOrdinal = this.f5909n.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m6550e();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5909n = a.NOT_READY;
        Object objM6495a = AbstractC1412S.m6495a(this.f5910o);
        this.f5910o = null;
        return objM6495a;
    }
}
