package p239a4;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import p229Z3.InterfaceC3094h;

/* JADX INFO: renamed from: a4.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogInterfaceOnClickListenerC3211B implements DialogInterface.OnClickListener {
    /* JADX INFO: renamed from: b */
    public static AbstractDialogInterfaceOnClickListenerC3211B m14492b(Activity activity, Intent intent, int i8) {
        return new C3277z(intent, activity, i8);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractDialogInterfaceOnClickListenerC3211B m14493c(InterfaceC3094h interfaceC3094h, Intent intent, int i8) {
        return new C3210A(intent, interfaceC3094h, 2);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo14491a();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        try {
            try {
                mo14491a();
            } catch (ActivityNotFoundException e9) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e9);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
