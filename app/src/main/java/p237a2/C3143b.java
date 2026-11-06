package p237a2;

import android.content.Context;
import java.io.File;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3143b {

    /* JADX INFO: renamed from: a */
    public static final C3143b f12948a = new C3143b();

    private C3143b() {
    }

    /* JADX INFO: renamed from: a */
    public static final File m14290a(Context context) {
        AbstractC6232n.m31003e(context, "context");
        File noBackupFilesDir = context.getNoBackupFilesDir();
        AbstractC6232n.m31002d(noBackupFilesDir, "getNoBackupFilesDir(...)");
        return noBackupFilesDir;
    }
}
