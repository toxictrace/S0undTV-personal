package p264c7;

import java.io.File;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: c7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4382l extends AbstractC4381k {
    /* JADX INFO: renamed from: d */
    public static boolean m22954d(File file) {
        AbstractC6232n.m31003e(file, "<this>");
        while (true) {
            boolean z8 = true;
            for (File file2 : AbstractC4381k.m22953c(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z8) {
                    }
                }
                z8 = false;
            }
            return z8;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m22955e(File file) {
        AbstractC6232n.m31003e(file, "<this>");
        String name = file.getName();
        AbstractC6232n.m31002d(name, "getName(...)");
        return AbstractC6817n.m32520R0(name, '.', "");
    }
}
