package com.s0und.s0undtv.fragments;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.preference.AbstractFragmentC4029c;
import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.s0und.s0undtv.AbstractC5839k;
import com.s0und.s0undtv.AbstractC5847s;
import p034D6.C0358h;
import p088J6.C1328b;
import p115M6.AbstractC1642e;
import p391q0.AbstractFragmentC6939d;
import p391q0.AbstractFragmentC6941f;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class DialogMenuFragment extends AbstractFragmentC6941f implements DialogPreference.InterfaceC4005a {

    /* JADX INFO: renamed from: p */
    private static EnumC5785b f25444p;

    /* JADX INFO: renamed from: q */
    private static C0358h f25445q;

    /* JADX INFO: renamed from: o */
    private AbstractFragmentC4029c f25446o;

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.DialogMenuFragment$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum EnumC5785b {
        UNFOLLOW
    }

    /* JADX INFO: renamed from: i */
    private AbstractFragmentC4029c m29029i(int i8, String str) {
        FragmentC5784a fragmentC5784a = new FragmentC5784a();
        Bundle bundle = new Bundle();
        bundle.putInt("preferenceResource", i8);
        bundle.putString("root", str);
        fragmentC5784a.setArguments(bundle);
        return fragmentC5784a;
    }

    @Override // androidx.preference.DialogPreference.InterfaceC4005a
    /* JADX INFO: renamed from: a */
    public Preference mo20326a(CharSequence charSequence) {
        return null;
    }

    @Override // androidx.preference.AbstractFragmentC4029c.e
    /* JADX INFO: renamed from: b */
    public boolean mo20521b(AbstractFragmentC4029c abstractFragmentC4029c, Preference preference) {
        return false;
    }

    @Override // androidx.preference.AbstractFragmentC4029c.f
    /* JADX INFO: renamed from: c */
    public boolean mo20522c(AbstractFragmentC4029c abstractFragmentC4029c, PreferenceScreen preferenceScreen) {
        return false;
    }

    @Override // p391q0.AbstractFragmentC6941f
    /* JADX INFO: renamed from: e */
    public void mo28998e() {
        if (isAdded()) {
            EnumC5785b enumC5785b = EnumC5785b.values()[getActivity().getIntent().getIntExtra("type", 0)];
            f25444p = enumC5785b;
            if (enumC5785b == EnumC5785b.UNFOLLOW) {
                f25445q = (C0358h) getActivity().getIntent().getSerializableExtra("Stream");
            }
        }
        AbstractFragmentC4029c abstractFragmentC4029cM29029i = m29029i(AbstractC5847s.f26251a, null);
        this.f25446o = abstractFragmentC4029cM29029i;
        m32965f(abstractFragmentC4029cM29029i);
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.fragments.DialogMenuFragment$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class FragmentC5784a extends AbstractFragmentC6939d {
        /* JADX INFO: renamed from: x */
        private void m29030x(ContextThemeWrapper contextThemeWrapper, PreferenceScreen preferenceScreen) {
            if (DialogMenuFragment.f25445q == null) {
                getActivity().finish();
            } else {
                new C1328b(contextThemeWrapper, preferenceScreen, DialogMenuFragment.f25445q.m1531j()).m5707b();
            }
        }

        /* JADX INFO: renamed from: y */
        private void m29031y(boolean z8) {
            Intent intent = new Intent();
            intent.putExtra("isSuccessful", z8);
            getActivity().setResult(36797, intent);
            getActivity().finish();
        }

        @Override // androidx.preference.AbstractFragmentC4029c, androidx.preference.C4032f.c
        /* JADX INFO: renamed from: d */
        public boolean mo20498d(Preference preference) {
            String strM20428v = preference.m20428v();
            try {
                int iHashCode = strM20428v.hashCode();
                if (iHashCode != 94682770) {
                    if (iHashCode == 1942716598 && strM20428v.equals("key_unfollow_no")) {
                        m29031y(false);
                    }
                } else if (strM20428v.equals("key_unfollow_yes")) {
                    m29032z();
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
            return super.mo20498d(preference);
        }

        @Override // androidx.preference.AbstractFragmentC4029c
        /* JADX INFO: renamed from: m */
        public void mo20507m(Bundle bundle, String str) {
            try {
                Activity activity = getActivity();
                PreferenceScreen preferenceScreenM20548a = m20503i().m20548a(activity);
                m20512t(preferenceScreenM20548a);
                TypedValue typedValue = new TypedValue();
                activity.getTheme().resolveAttribute(AbstractC5839k.f25662a, typedValue, true);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(activity, typedValue.resourceId);
                if (DialogMenuFragment.f25444p.ordinal() != 0) {
                    return;
                }
                m29030x(contextThemeWrapper, preferenceScreenM20548a);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }

        /* JADX INFO: renamed from: z */
        private void m29032z() {
        }
    }
}
