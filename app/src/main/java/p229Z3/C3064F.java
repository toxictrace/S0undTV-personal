package p229Z3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: Z3.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3064F extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    Context f12730a;

    /* JADX INFO: renamed from: b */
    private final AbstractC3063E f12731b;

    public C3064F(AbstractC3063E abstractC3063E) {
        this.f12731b = abstractC3063E;
    }

    /* JADX INFO: renamed from: a */
    public final void m14054a(Context context) {
        this.f12730a = context;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m14055b() {
        try {
            Context context = this.f12730a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f12730a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f12731b.mo14053a();
            m14055b();
        }
    }
}
