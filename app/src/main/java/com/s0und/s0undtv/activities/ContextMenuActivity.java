package com.s0und.s0undtv.activities;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC3595j;
import com.s0und.s0undtv.AbstractC5843o;
import p115M6.AbstractC1617G;
import p115M6.C1635Z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ContextMenuActivity extends AbstractActivityC3595j {
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // androidx.fragment.app.AbstractActivityC3595j, androidx.activity.AbstractActivityC3315h, p018C.AbstractActivityC0215d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(C1635Z.m7694h());
        C1635Z.m7689b(this);
        setContentView(AbstractC5843o.f25983d);
    }
}
