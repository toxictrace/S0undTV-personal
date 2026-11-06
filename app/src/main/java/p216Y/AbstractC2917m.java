package p216Y;

import android.os.Build;
import java.io.File;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2917m {
    /* JADX INFO: renamed from: a */
    public static final boolean m13579a(File file, File file2) {
        AbstractC6232n.m31003e(file, "<this>");
        AbstractC6232n.m31003e(file2, "toFile");
        return Build.VERSION.SDK_INT >= 26 ? C2905a.f12021a.m13507a(file, file2) : file.renameTo(file2);
    }
}
