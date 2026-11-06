package p252b5;

import android.content.Context;

/* JADX INFO: renamed from: b5.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4268N {

    /* JADX INFO: renamed from: a */
    private String f20008a;

    C4268N() {
    }

    /* JADX INFO: renamed from: b */
    private static String m22446b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    /* JADX INFO: renamed from: a */
    synchronized String m22447a(Context context) {
        try {
            if (this.f20008a == null) {
                this.f20008a = m22446b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return "".equals(this.f20008a) ? null : this.f20008a;
    }
}
