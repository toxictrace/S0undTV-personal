package p434u7;

import java.util.Arrays;
import p160R6.C2267A;
import p160R6.C2283o;
import p205W6.InterfaceC2717e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: u7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7457b {

    /* JADX INFO: renamed from: n */
    private AbstractC7459d[] f32469n;

    /* JADX INFO: renamed from: o */
    private int f32470o;

    /* JADX INFO: renamed from: p */
    private int f32471p;

    /* JADX INFO: renamed from: g */
    protected final AbstractC7459d m35115g() {
        AbstractC7459d abstractC7459dMo34714h;
        synchronized (this) {
            try {
                AbstractC7459d[] abstractC7459dArrMo34715i = this.f32469n;
                if (abstractC7459dArrMo34715i == null) {
                    abstractC7459dArrMo34715i = mo34715i(2);
                    this.f32469n = abstractC7459dArrMo34715i;
                } else if (this.f32470o >= abstractC7459dArrMo34715i.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC7459dArrMo34715i, abstractC7459dArrMo34715i.length * 2);
                    AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
                    this.f32469n = (AbstractC7459d[]) objArrCopyOf;
                    abstractC7459dArrMo34715i = (AbstractC7459d[]) objArrCopyOf;
                }
                int i8 = this.f32471p;
                do {
                    abstractC7459dMo34714h = abstractC7459dArrMo34715i[i8];
                    if (abstractC7459dMo34714h == null) {
                        abstractC7459dMo34714h = mo34714h();
                        abstractC7459dArrMo34715i[i8] = abstractC7459dMo34714h;
                    }
                    i8++;
                    if (i8 >= abstractC7459dArrMo34715i.length) {
                        i8 = 0;
                    }
                    AbstractC6232n.m31001c(abstractC7459dMo34714h, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!abstractC7459dMo34714h.mo34706a(this));
                this.f32471p = i8;
                this.f32470o++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC7459dMo34714h;
    }

    /* JADX INFO: renamed from: h */
    protected abstract AbstractC7459d mo34714h();

    /* JADX INFO: renamed from: i */
    protected abstract AbstractC7459d[] mo34715i(int i8);

    /* JADX INFO: renamed from: j */
    protected final void m35116j(AbstractC7459d abstractC7459d) {
        int i8;
        InterfaceC2717e[] interfaceC2717eArrMo34707b;
        synchronized (this) {
            try {
                int i9 = this.f32470o - 1;
                this.f32470o = i9;
                if (i9 == 0) {
                    this.f32471p = 0;
                }
                AbstractC6232n.m31001c(abstractC7459d, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                interfaceC2717eArrMo34707b = abstractC7459d.mo34707b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC2717e interfaceC2717e : interfaceC2717eArrMo34707b) {
            if (interfaceC2717e != null) {
                C2283o.a aVar = C2283o.f9622o;
                interfaceC2717e.resumeWith(C2283o.m10694b(C2267A.f9604a));
            }
        }
    }

    /* JADX INFO: renamed from: k */
    protected final int m35117k() {
        return this.f32470o;
    }

    /* JADX INFO: renamed from: l */
    protected final AbstractC7459d[] m35118l() {
        return this.f32469n;
    }
}
