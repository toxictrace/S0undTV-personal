package p071H7;

import p160R6.C2267A;
import p169S6.C2363i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0989e {

    /* JADX INFO: renamed from: a */
    private final C2363i f3922a = new C2363i();

    /* JADX INFO: renamed from: b */
    private int f3923b;

    /* JADX INFO: renamed from: a */
    protected final void m4312a(char[] cArr) {
        AbstractC6232n.m31003e(cArr, "array");
        synchronized (this) {
            try {
                if (this.f3923b + cArr.length < AbstractC0987c.f3920a) {
                    this.f3923b += cArr.length;
                    this.f3922a.addLast(cArr);
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected final char[] m4313b(int i8) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f3922a.m10977x();
            if (cArr != null) {
                this.f3923b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i8] : cArr;
    }
}
