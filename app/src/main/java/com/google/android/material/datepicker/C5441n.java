package com.google.android.material.datepicker;

import android.os.Bundle;
import android.support.v4.media.session.AbstractC3307b;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.google.android.material.datepicker.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5441n<S> extends AbstractC5447t {

    /* JADX INFO: renamed from: r0 */
    private int f23536r0;

    /* JADX INFO: renamed from: s0 */
    private C5428a f23537s0;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5446s {
        a() {
        }
    }

    /* JADX INFO: renamed from: Y1 */
    static C5441n m26947Y1(InterfaceC5431d interfaceC5431d, int i8, C5428a c5428a) {
        C5441n c5441n = new C5441n();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i8);
        bundle.putParcelable("DATE_SELECTOR_KEY", interfaceC5431d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c5428a);
        c5441n.m17163J1(bundle);
        return c5441n;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: D0 */
    public View mo17149D0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(m17145C(), this.f23536r0));
        new a();
        throw null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: V0 */
    public void mo14118V0(Bundle bundle) {
        super.mo14118V0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f23536r0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f23537s0);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC3594i
    /* JADX INFO: renamed from: z0 */
    public void mo14123z0(Bundle bundle) {
        super.mo14123z0(bundle);
        if (bundle == null) {
            bundle = m17140A();
        }
        this.f23536r0 = bundle.getInt("THEME_RES_ID_KEY");
        AbstractC3307b.m14783a(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.f23537s0 = (C5428a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }
}
