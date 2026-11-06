package p229Z3;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p220Y3.C2955b;
import p386p4.C6896m;

/* JADX INFO: renamed from: Z3.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3075Q extends AbstractC3065G {

    /* JADX INFO: renamed from: b */
    protected final C6896m f12756b;

    public AbstractC3075Q(int i8, C6896m c6896m) {
        super(i8);
        this.f12756b = c6896m;
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: a */
    public final void mo14069a(Status status) {
        this.f12756b.m32785c(new C2955b(status));
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: b */
    public final void mo14070b(Exception exc) {
        this.f12756b.m32785c(exc);
    }

    @Override // p229Z3.AbstractC3078U
    /* JADX INFO: renamed from: c */
    public final void mo14071c(C3111y c3111y) throws DeadObjectException {
        try {
            mo14072h(c3111y);
        } catch (DeadObjectException e9) {
            mo14069a(AbstractC3078U.m14074e(e9));
            throw e9;
        } catch (RemoteException e10) {
            mo14069a(AbstractC3078U.m14074e(e10));
        } catch (RuntimeException e11) {
            this.f12756b.m32785c(e11);
        }
    }

    /* JADX INFO: renamed from: h */
    protected abstract void mo14072h(C3111y c3111y);
}
