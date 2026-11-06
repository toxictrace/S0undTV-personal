package com.s0und.s0undtv.activities;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.AbstractActivityC3595j;
import androidx.preference.C4032f;
import com.s0und.s0undtv.AbstractC5843o;
import com.s0und.s0undtv.AbstractC5847s;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1638b;
import p115M6.C1635Z;
import p124N6.C1757c;
import p296f8.C6137c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends AbstractActivityC3595j {

    /* JADX INFO: renamed from: N */
    protected String f24959N = "platform_ATV";

    /* JADX INFO: renamed from: S */
    protected void m28510S() {
        try {
            AbstractC1638b.m7719a(this, this.f24959N);
            AbstractC1638b.m7719a(this, "standalone");
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // androidx.fragment.app.AbstractActivityC3595j, androidx.activity.AbstractActivityC3315h, p018C.AbstractActivityC0215d, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isTaskRoot()) {
            finish();
            return;
        }
        m28510S();
        C4032f.m20545o(this, AbstractC5847s.f26252b, false);
        setTheme(C1635Z.m7695i());
        C1635Z.m7688a(this);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(128);
        setContentView(AbstractC5843o.f25988i);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if ((i8 == 46 || i8 == 85 || i8 == 126) && action == 0) {
            C6137c.m30717c().m30730k(new C1757c(C1757c.a.REFRESH));
            return true;
        }
        if ((i8 == 47 || i8 == 89 || i8 == 88) && action == 0) {
            C6137c.m30717c().m30730k(new C1757c(C1757c.a.SETTINGS));
            return true;
        }
        if (i8 == 82 && action == 0) {
            C6137c.m30717c().m30730k(new C1757c(C1757c.a.CONTEXT_MENU));
            return true;
        }
        if (i8 != 4) {
            return super.onKeyDown(i8, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i8, KeyEvent keyEvent) {
        if (i8 != 4) {
            return super.onKeyLongPress(i8, keyEvent);
        }
        C6137c.m30717c().m30730k(new C1757c(C1757c.a.CONTEXT_MENU));
        return true;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i8, KeyEvent keyEvent) {
        return super.onKeyUp(i8, keyEvent);
    }
}
