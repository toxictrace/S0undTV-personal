package p391q0;

import android.app.Fragment;
import android.os.Bundle;
import androidx.preference.DialogPreference;

/* JADX INFO: renamed from: q0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC6938c extends Fragment {

    /* JADX INFO: renamed from: n */
    private DialogPreference f30042n;

    public FragmentC6938c() {
        AbstractC6940e.m32964a(this);
    }

    /* JADX INFO: renamed from: a */
    public DialogPreference m32962a() {
        if (this.f30042n == null) {
            this.f30042n = (DialogPreference) ((DialogPreference.InterfaceC4005a) getTargetFragment()).mo20326a(getArguments().getString("key"));
        }
        return this.f30042n;
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Fragment targetFragment = getTargetFragment();
        if (targetFragment instanceof DialogPreference.InterfaceC4005a) {
            return;
        }
        throw new IllegalStateException("Target fragment " + targetFragment + " must implement TargetFragment interface");
    }
}
