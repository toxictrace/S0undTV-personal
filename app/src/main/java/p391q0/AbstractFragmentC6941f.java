package p391q0;

import android.app.Fragment;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.leanback.preference.LeanbackSettingsRootView;
import androidx.preference.AbstractFragmentC4029c;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.Preference;

/* JADX INFO: renamed from: q0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFragmentC6941f extends Fragment implements AbstractFragmentC4029c.e, AbstractFragmentC4029c.f, AbstractFragmentC4029c.d {

    /* JADX INFO: renamed from: n */
    private final a f30043n = new a();

    /* JADX INFO: renamed from: q0.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a implements View.OnKeyListener {
        a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            if (i8 == 4) {
                return AbstractFragmentC6941f.this.getChildFragmentManager().popBackStackImmediate();
            }
            return false;
        }
    }

    @Override // androidx.preference.AbstractFragmentC4029c.d
    /* JADX INFO: renamed from: d */
    public boolean mo20520d(AbstractFragmentC4029c abstractFragmentC4029c, Preference preference) {
        if (abstractFragmentC4029c == null) {
            throw new IllegalArgumentException("Cannot display dialog for preference " + preference + ", Caller must not be null!");
        }
        if (preference instanceof ListPreference) {
            FragmentC6937b fragmentC6937bM32953c = FragmentC6937b.m32953c(((ListPreference) preference).m20428v());
            fragmentC6937bM32953c.setTargetFragment(abstractFragmentC4029c, 0);
            m32965f(fragmentC6937bM32953c);
            return true;
        }
        if (!(preference instanceof MultiSelectListPreference)) {
            return false;
        }
        FragmentC6937b fragmentC6937bM32952b = FragmentC6937b.m32952b(((MultiSelectListPreference) preference).m20428v());
        fragmentC6937bM32952b.setTargetFragment(abstractFragmentC4029c, 0);
        m32965f(fragmentC6937bM32952b);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo28998e();

    /* JADX INFO: renamed from: f */
    public void m32965f(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        if (getChildFragmentManager().findFragmentByTag("androidx.leanback.preference.LeanbackSettingsFragment.PREFERENCE_FRAGMENT") != null) {
            fragmentTransactionBeginTransaction.addToBackStack(null).replace(AbstractC6942g.f30049e, fragment, "androidx.leanback.preference.LeanbackSettingsFragment.PREFERENCE_FRAGMENT");
        } else {
            fragmentTransactionBeginTransaction.add(AbstractC6942g.f30049e, fragment, "androidx.leanback.preference.LeanbackSettingsFragment.PREFERENCE_FRAGMENT");
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(AbstractC6943h.f30055f, viewGroup, false);
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        LeanbackSettingsRootView leanbackSettingsRootView = (LeanbackSettingsRootView) getView();
        if (leanbackSettingsRootView != null) {
            leanbackSettingsRootView.setOnBackKeyListener(null);
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        LeanbackSettingsRootView leanbackSettingsRootView = (LeanbackSettingsRootView) getView();
        if (leanbackSettingsRootView != null) {
            leanbackSettingsRootView.setOnBackKeyListener(this.f30043n);
        }
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            mo28998e();
        }
    }
}
