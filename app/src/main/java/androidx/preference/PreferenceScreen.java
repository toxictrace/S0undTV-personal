package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: k0 */
    private boolean f18588k0;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6468g, R.attr.preferenceScreenStyle));
        this.f18588k0 = true;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: X */
    protected void mo20325X() {
        C4032f.b bVarM20552h;
        if (m20427u() != null || m20423s() != null || m20451W0() == 0 || (bVarM20552h = m20377E().m20552h()) == null) {
            return;
        }
        bVarM20552h.mo20497c(this);
    }

    @Override // androidx.preference.PreferenceGroup
    /* JADX INFO: renamed from: X0 */
    protected boolean mo20452X0() {
        return false;
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m20460e1() {
        return this.f18588k0;
    }
}
