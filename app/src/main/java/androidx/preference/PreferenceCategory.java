package androidx.preference;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p144Q.C2031y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: L0 */
    public boolean mo20331L0() {
        return !super.mo20390M();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: M */
    public boolean mo20390M() {
        return false;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        if (Build.VERSION.SDK_INT >= 28) {
            c4033g.f18936n.setAccessibilityHeading(true);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: b0 */
    public void mo20403b0(C2031y c2031y) {
        C2031y.h hVarM9579t;
        super.mo20403b0(c2031y);
        if (Build.VERSION.SDK_INT >= 28 || (hVarM9579t = c2031y.m9579t()) == null) {
            return;
        }
        c2031y.m9580t0(C2031y.h.m9611f(hVarM9579t.m9614c(), hVarM9579t.m9615d(), hVarM9579t.m9612a(), hVarM9579t.m9613b(), true, hVarM9579t.m9616e()));
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6466e, R.attr.preferenceCategoryStyle));
    }
}
