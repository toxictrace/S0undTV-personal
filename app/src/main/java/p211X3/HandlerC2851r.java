package p211X3;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p322i4.HandlerC6359i;

/* JADX INFO: renamed from: X3.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class HandlerC2851r extends HandlerC6359i {

    /* JADX INFO: renamed from: b */
    private final Context f11902b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C2843j f11903c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC2851r(C2843j c2843j, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f11903c = c2843j;
        this.f11902b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i8 = message.what;
        if (i8 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i8);
            return;
        }
        C2843j c2843j = this.f11903c;
        int iMo13355g = c2843j.mo13355g(this.f11902b);
        if (c2843j.mo13357j(iMo13355g)) {
            this.f11903c.m13361o(this.f11902b, iMo13355g);
        }
    }
}
