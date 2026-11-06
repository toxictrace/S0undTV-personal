package p211X3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: X3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC2834a implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    boolean f11869a = false;

    /* JADX INFO: renamed from: b */
    private final BlockingQueue f11870b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: a */
    public IBinder m13336a(long j8, TimeUnit timeUnit) throws TimeoutException {
        AbstractC3261n.m14642i("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f11869a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f11869a = true;
        IBinder iBinder = (IBinder) this.f11870b.poll(j8, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f11870b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
