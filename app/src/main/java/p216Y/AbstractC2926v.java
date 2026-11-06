package p216Y;

import java.io.File;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2926v {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC2924t m13594a(File file) {
        AbstractC6232n.m31003e(file, "file");
        String absolutePath = file.getCanonicalFile().getAbsolutePath();
        AbstractC6232n.m31002d(absolutePath, "file.canonicalFile.absolutePath");
        return AbstractC2925u.m13593a(absolutePath);
    }
}
