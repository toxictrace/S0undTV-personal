package p101L1;

import android.R;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.preference.AbstractDialogFragmentC4028b;
import androidx.preference.EditTextPreference;

/* JADX INFO: renamed from: L1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC1528a extends AbstractDialogFragmentC4028b {

    /* JADX INFO: renamed from: v */
    private EditText f6447v;

    /* JADX INFO: renamed from: w */
    private CharSequence f6448w;

    /* JADX INFO: renamed from: h */
    private EditTextPreference m7221h() {
        return (EditTextPreference) m20491a();
    }

    /* JADX INFO: renamed from: i */
    public static DialogFragmentC1528a m7222i(String str) {
        DialogFragmentC1528a dialogFragmentC1528a = new DialogFragmentC1528a();
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        dialogFragmentC1528a.setArguments(bundle);
        return dialogFragmentC1528a;
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: b */
    protected boolean mo7223b() {
        return true;
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: c */
    protected void mo7224c(View view) {
        super.mo7224c(view);
        EditText editText = (EditText) view.findViewById(R.id.edit);
        this.f6447v = editText;
        editText.requestFocus();
        EditText editText2 = this.f6447v;
        if (editText2 == null) {
            throw new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
        }
        editText2.setText(this.f6448w);
        EditText editText3 = this.f6447v;
        editText3.setSelection(editText3.getText().length());
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b
    /* JADX INFO: renamed from: e */
    public void mo7225e(boolean z8) {
        if (z8) {
            String string = this.f6447v.getText().toString();
            if (m7221h().m20406f(string)) {
                m7221h().mo20333X0(string);
            }
        }
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b, android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.f6448w = m7221h().m20332W0();
        } else {
            this.f6448w = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
        }
    }

    @Override // androidx.preference.AbstractDialogFragmentC4028b, android.app.DialogFragment, android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", this.f6448w);
    }
}
