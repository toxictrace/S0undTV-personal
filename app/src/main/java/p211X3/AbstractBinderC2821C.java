package p211X3;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: X3.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractBinderC2821C extends AbstractBinderC2819A {

    /* JADX INFO: renamed from: f */
    private static final WeakReference f11839f = new WeakReference(null);

    /* JADX INFO: renamed from: e */
    private WeakReference f11840e;

    AbstractBinderC2821C(byte[] bArr) {
        super(bArr);
        this.f11840e = f11839f;
    }

    @Override // p211X3.AbstractBinderC2819A
    /* JADX INFO: renamed from: c0 */
    final byte[] mo13313c0() {
        byte[] bArrMo13315d0;
        synchronized (this) {
            try {
                bArrMo13315d0 = (byte[]) this.f11840e.get();
                if (bArrMo13315d0 == null) {
                    bArrMo13315d0 = mo13315d0();
                    this.f11840e = new WeakReference(bArrMo13315d0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrMo13315d0;
    }

    /* JADX INFO: renamed from: d0 */
    protected abstract byte[] mo13315d0();
}
