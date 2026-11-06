package p216Y;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2905a {

    /* JADX INFO: renamed from: a */
    public static final C2905a f12021a = new C2905a();

    private C2905a() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13507a(File file, File file2) {
        AbstractC6232n.m31003e(file, "srcFile");
        AbstractC6232n.m31003e(file2, "dstFile");
        try {
            Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
