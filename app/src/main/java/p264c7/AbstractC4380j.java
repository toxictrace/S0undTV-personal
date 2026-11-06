package p264c7;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import p160R6.C2267A;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: c7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4380j extends AbstractC4379i {
    /* JADX INFO: renamed from: a */
    public static void m22951a(File file, byte[] bArr) throws IOException {
        AbstractC6232n.m31003e(file, "<this>");
        AbstractC6232n.m31003e(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            C2267A c2267a = C2267A.f9604a;
            AbstractC4373c.m22937a(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC4373c.m22937a(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
