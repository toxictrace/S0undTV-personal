package p229Z3;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: Z3.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3078U {

    /* JADX INFO: renamed from: a */
    public final int f12760a;

    public AbstractC3078U(int i8) {
        this.f12760a = i8;
    }

    /* JADX INFO: renamed from: e */
    static /* bridge */ /* synthetic */ Status m14074e(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo14069a(Status status);

    /* JADX INFO: renamed from: b */
    public abstract void mo14070b(Exception exc);

    /* JADX INFO: renamed from: c */
    public abstract void mo14071c(C3111y c3111y);

    /* JADX INFO: renamed from: d */
    public abstract void mo14073d(C3102p c3102p, boolean z8);
}
