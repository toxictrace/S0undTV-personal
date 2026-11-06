package com.s0und.s0undtv.activities;

import android.content.Context;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.TransitionInflater;
import androidx.fragment.app.AbstractActivityC3595j;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5846r;
import p115M6.AbstractC1617G;
import p115M6.C1635Z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ChannelDetailsActivity extends AbstractActivityC3595j {
    /* JADX INFO: renamed from: S */
    private void m28474S() {
        Fade fade = (Fade) TransitionInflater.from(this).inflateTransition(AbstractC5846r.f26250a);
        getWindow().setExitTransition(fade);
        getWindow().setEnterTransition(fade);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // androidx.fragment.app.AbstractActivityC3595j, androidx.activity.AbstractActivityC3315h, p018C.AbstractActivityC0215d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().requestFeature(13);
        getWindow().requestFeature(12);
        m28474S();
        setTheme(C1635Z.m7695i());
        C1635Z.m7688a(this);
        setContentView(AbstractC5843o.f25982c);
    }
}
