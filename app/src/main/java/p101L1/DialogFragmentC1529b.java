package p101L1;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.preference.AbstractDialogFragmentC4028b;
import androidx.preference.ListPreference;

/* JADX INFO: renamed from: L1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC1529b extends AbstractDialogFragmentC4028b {

    /* JADX INFO: renamed from: v */
    int f6449v;

    /* JADX INFO: renamed from: w */
    private CharSequence[] f6450w;

    /* JADX INFO: renamed from: x */
    private CharSequence[] f6451x;

    /* JADX INFO: renamed from: L1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements DialogInterface.OnClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i8) {
            DialogFragmentC1529b dialogFragmentC1529b = DialogFragmentC1529b.this;
            dialogFragmentC1529b.f6449v = i8;
            dialogFragmentC1529b.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: h */
    private ListPreference m7226h() {
        return (ListPreference) m20491a();
    }

    /* JADX INFO: renamed from: i */
    public static DialogFragmentC1529b m7227i(String str) {
        DialogFragmentC1529b dialogFragmentC1529b = new DialogFragmentC1529b();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        dialogFragmentC1529b.setArguments(bundle);
        return dialogFragmentC1529b;
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: e */
    public void mo7225e(boolean z8) {
        int i8;
        ListPreference listPreferenceM7226h = m7226h();
        if (!z8 || (i8 = this.f6449v) < 0) {
            return;
        }
        String string = this.f6451x[i8].toString();
        if (listPreferenceM7226h.m20406f(string)) {
            listPreferenceM7226h.m20351c1(string);
        }
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: f */
    protected void mo7228f(AlertDialog.Builder builder) {
        super.mo7228f(builder);
        builder.setSingleChoiceItems(this.f6450w, this.f6449v, new a());
        builder.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f6449v = bundle.getInt("ListPreferenceDialogFragment.index", 0);
            this.f6450w = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.f6451x = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            return;
        }
        ListPreference listPreferenceM7226h = m7226h();
        if (listPreferenceM7226h.m20347X0() == null || listPreferenceM7226h.m20349Z0() == null) {
            throw new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
        }
        this.f6449v = listPreferenceM7226h.m20346W0(listPreferenceM7226h.m20350a1());
        this.f6450w = listPreferenceM7226h.m20347X0();
        this.f6451x = listPreferenceM7226h.m20349Z0();
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("ListPreferenceDialogFragment.index", this.f6449v);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", this.f6450w);
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", this.f6451x);
    }
}
