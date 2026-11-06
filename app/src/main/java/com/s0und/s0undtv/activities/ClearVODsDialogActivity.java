package com.s0und.s0undtv.activities;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.leanback.app.C3621j;
import com.s0und.s0undtv.AbstractC5845q;
import p007A6.C0104z;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1640c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ClearVODsDialogActivity extends AbstractActivityC3595j {
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // androidx.fragment.app.AbstractActivityC3595j, androidx.activity.AbstractActivityC3315h, p018C.AbstractActivityC0215d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#21272A")));
        switch (AbstractC1640c.f7064N) {
            case 0:
                setTheme(AbstractC5845q.f26241r);
                break;
            case 1:
                setTheme(AbstractC5845q.f26231l);
                break;
            case 2:
                setTheme(AbstractC5845q.f26240q);
                break;
            case 3:
                setTheme(AbstractC5845q.f26233m);
                break;
            case 4:
                setTheme(AbstractC5845q.f26239p);
                break;
            case 5:
                setTheme(AbstractC5845q.f26237o);
                break;
            case 6:
                setTheme(AbstractC5845q.f26242s);
                break;
            case 7:
                setTheme(AbstractC5845q.f26235n);
                break;
        }
        if (bundle == null) {
            C3621j.m17759W1(this, new C0104z(), R.id.content);
        }
    }
}
