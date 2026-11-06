package p229Z3;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p211X3.C2837d;
import p386p4.C6896m;

/* JADX INFO: renamed from: Z3.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3076S extends AbstractC3065G {

    /* JADX INFO: renamed from: b */
    private final AbstractC3100n f12757b;

    /* JADX INFO: renamed from: c */
    private final C6896m f12758c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC3099m f12759d;

    public C3076S(int i8, AbstractC3100n abstractC3100n, C6896m c6896m, InterfaceC3099m interfaceC3099m) {
        super(i8);
        this.f12758c = c6896m;
        this.f12757b = abstractC3100n;
        this.f12759d = interfaceC3099m;
        if (i8 == 2 && abstractC3100n.m14165c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: a */
    public final void mo14069a(Status status) {
        this.f12758c.m32785c(this.f12759d.mo14094a(status));
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: b */
    public final void mo14070b(Exception exc) {
        this.f12758c.m32785c(exc);
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: c */
    public final void mo14071c(C3111y c3111y) throws DeadObjectException {
        try {
            this.f12757b.mo14068b(c3111y.m14217v(), this.f12758c);
        } catch (DeadObjectException e9) {
            throw e9;
        } catch (RemoteException e10) {
            mo14069a(AbstractC3078U.m14074e(e10));
        } catch (RuntimeException e11) {
            this.f12758c.m32785c(e11);
        }
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: d */
    public final void mo14073d(C3102p c3102p, boolean z8) {
        c3102p.m14175b(this.f12758c, z8);
    }

    @Override // p229Z3.AbstractC3065G
    /* JADX INFO: renamed from: f */
    public final boolean mo14056f(C3111y c3111y) {
        return this.f12757b.m14165c();
    }

    @Override // p229Z3.AbstractC3065G
    /* JADX INFO: renamed from: g */
    public final C2837d[] mo14057g(C3111y c3111y) {
        return this.f12757b.m14167e();
    }
}
