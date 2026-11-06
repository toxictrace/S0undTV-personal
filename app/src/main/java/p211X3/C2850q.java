package p211X3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.AbstractC3602q;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC3593h;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: X3.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2850q extends DialogInterfaceOnCancelListenerC3593h {

    /* JADX INFO: renamed from: G0 */
    private Dialog f11899G0;

    /* JADX INFO: renamed from: H0 */
    private DialogInterface.OnCancelListener f11900H0;

    /* JADX INFO: renamed from: I0 */
    private Dialog f11901I0;

    /* JADX INFO: renamed from: k2 */
    public static C2850q m13391k2(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C2850q c2850q = new C2850q();
        Dialog dialog2 = (Dialog) AbstractC3261n.m14644k(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c2850q.f11899G0 = dialog2;
        if (onCancelListener != null) {
            c2850q.f11900H0 = onCancelListener;
        }
        return c2850q;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3593h
    /* JADX INFO: renamed from: c2 */
    public Dialog mo13392c2(Bundle bundle) {
        Dialog dialog = this.f11899G0;
        if (dialog != null) {
            return dialog;
        }
        m17122h2(false);
        if (this.f11901I0 == null) {
            this.f11901I0 = new AlertDialog.Builder((Context) AbstractC3261n.m14643j(m17145C())).create();
        }
        return this.f11901I0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3593h
    /* JADX INFO: renamed from: j2 */
    public void mo13393j2(AbstractC3602q abstractC3602q, String str) {
        super.mo13393j2(abstractC3602q, str);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3593h, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f11900H0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
