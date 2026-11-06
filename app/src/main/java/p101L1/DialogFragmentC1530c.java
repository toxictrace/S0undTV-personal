package p101L1;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.preference.AbstractDialogFragmentC4028b;
import androidx.preference.MultiSelectListPreference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: L1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC1530c extends AbstractDialogFragmentC4028b {

    /* JADX INFO: renamed from: v */
    Set f6453v = new HashSet();

    /* JADX INFO: renamed from: w */
    boolean f6454w;

    /* JADX INFO: renamed from: x */
    CharSequence[] f6455x;

    /* JADX INFO: renamed from: y */
    CharSequence[] f6456y;

    /* JADX INFO: renamed from: L1.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements DialogInterface.OnMultiChoiceClickListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnMultiChoiceClickListener
        public void onClick(DialogInterface dialogInterface, int i8, boolean z8) {
            if (z8) {
                DialogFragmentC1530c dialogFragmentC1530c = DialogFragmentC1530c.this;
                dialogFragmentC1530c.f6454w = dialogFragmentC1530c.f6453v.add(dialogFragmentC1530c.f6456y[i8].toString()) | dialogFragmentC1530c.f6454w;
            } else {
                DialogFragmentC1530c dialogFragmentC1530c2 = DialogFragmentC1530c.this;
                dialogFragmentC1530c2.f6454w = dialogFragmentC1530c2.f6453v.remove(dialogFragmentC1530c2.f6456y[i8].toString()) | dialogFragmentC1530c2.f6454w;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private MultiSelectListPreference m7229h() {
        return (MultiSelectListPreference) m20491a();
    }

    /* JADX INFO: renamed from: i */
    public static DialogFragmentC1530c m7230i(String str) {
        DialogFragmentC1530c dialogFragmentC1530c = new DialogFragmentC1530c();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        dialogFragmentC1530c.setArguments(bundle);
        return dialogFragmentC1530c;
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: e */
    public void mo7225e(boolean z8) {
        MultiSelectListPreference multiSelectListPreferenceM7229h = m7229h();
        if (z8 && this.f6454w) {
            Set set = this.f6453v;
            if (multiSelectListPreferenceM7229h.m20406f(set)) {
                multiSelectListPreferenceM7229h.m20359Z0(set);
            }
        }
        this.f6454w = false;
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: f */
    protected void mo7228f(AlertDialog.Builder builder) {
        super.mo7228f(builder);
        int length = this.f6456y.length;
        boolean[] zArr = new boolean[length];
        for (int i8 = 0; i8 < length; i8++) {
            zArr[i8] = this.f6453v.contains(this.f6456y[i8].toString());
        }
        builder.setMultiChoiceItems(this.f6455x, zArr, new a());
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f6453v.clear();
            this.f6453v.addAll(bundle.getStringArrayList("MultiSelectListPreferenceDialogFragment.values"));
            this.f6454w = bundle.getBoolean("MultiSelectListPreferenceDialogFragment.changed", false);
            this.f6455x = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries");
            this.f6456y = bundle.getCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues");
            return;
        }
        MultiSelectListPreference multiSelectListPreferenceM7229h = m7229h();
        if (multiSelectListPreferenceM7229h.m20356W0() == null || multiSelectListPreferenceM7229h.m20357X0() == null) {
            throw new IllegalStateException("MultiSelectListPreference requires an entries array and an entryValues array.");
        }
        this.f6453v.clear();
        this.f6453v.addAll(multiSelectListPreferenceM7229h.m20358Y0());
        this.f6454w = false;
        this.f6455x = multiSelectListPreferenceM7229h.m20356W0();
        this.f6456y = multiSelectListPreferenceM7229h.m20357X0();
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList("MultiSelectListPreferenceDialogFragment.values", new ArrayList<>(this.f6453v));
        bundle.putBoolean("MultiSelectListPreferenceDialogFragment.changed", this.f6454w);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entries", this.f6455x);
        bundle.putCharSequenceArray("MultiSelectListPreferenceDialogFragment.entryValues", this.f6456y);
    }
}
