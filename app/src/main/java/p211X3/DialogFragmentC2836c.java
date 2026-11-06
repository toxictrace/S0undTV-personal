package p211X3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import p239a4.AbstractC3261n;

/* JADX INFO: renamed from: X3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC2836c extends DialogFragment {

    /* JADX INFO: renamed from: n */
    private Dialog f11876n;

    /* JADX INFO: renamed from: o */
    private DialogInterface.OnCancelListener f11877o;

    /* JADX INFO: renamed from: p */
    private Dialog f11878p;

    /* JADX INFO: renamed from: a */
    public static DialogFragmentC2836c m13343a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC2836c dialogFragmentC2836c = new DialogFragmentC2836c();
        Dialog dialog2 = (Dialog) AbstractC3261n.m14644k(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC2836c.f11876n = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC2836c.f11877o = onCancelListener;
        }
        return dialogFragmentC2836c;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f11877o;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f11876n;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f11878p == null) {
            this.f11878p = new AlertDialog.Builder((Context) AbstractC3261n.m14643j(getActivity())).create();
        }
        return this.f11878p;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
