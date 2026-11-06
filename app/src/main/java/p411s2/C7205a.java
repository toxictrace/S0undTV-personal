package p411s2;

import android.app.Application;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7205a {

    /* JADX INFO: renamed from: a */
    public static final C7205a f31359a = new C7205a();

    private C7205a() {
    }

    /* JADX INFO: renamed from: a */
    public final String m33966a() {
        String processName = Application.getProcessName();
        AbstractC6232n.m31002d(processName, "getProcessName()");
        return processName;
    }
}
