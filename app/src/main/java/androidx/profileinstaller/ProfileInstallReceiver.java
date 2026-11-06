package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import androidx.privacysandbox.ads.adservices.measurement.ExecutorC4044k;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C4049a implements AbstractC4057f.c {
        C4049a() {
        }

        @Override // androidx.profileinstaller.AbstractC4057f.c
        /* JADX INFO: renamed from: a */
        public void mo20596a(int i8, Object obj) {
            AbstractC4057f.f18715b.mo20596a(i8, obj);
        }

        @Override // androidx.profileinstaller.AbstractC4057f.c
        /* JADX INFO: renamed from: b */
        public void mo20597b(int i8, Object obj) {
            AbstractC4057f.f18715b.mo20597b(i8, obj);
            ProfileInstallReceiver.this.setResultCode(i8);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m20595a(AbstractC4057f.c cVar) {
        if (Build.VERSION.SDK_INT < 24) {
            cVar.mo20597b(13, null);
        } else {
            Process.sendSignal(Process.myPid(), 10);
            cVar.mo20597b(12, null);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            AbstractC4057f.m20651j(context, new ExecutorC4044k(), new C4049a(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    AbstractC4057f.m20652k(context, new ExecutorC4044k(), new C4049a());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        AbstractC4057f.m20644c(context, new ExecutorC4044k(), new C4049a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            m20595a(new C4049a());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        C4049a c4049a = new C4049a();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            AbstractC4052a.m20606b(context, c4049a);
        } else {
            c4049a.mo20597b(16, null);
        }
    }
}
