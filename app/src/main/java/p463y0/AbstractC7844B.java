package p463y0;

import java.util.HashSet;

/* JADX INFO: renamed from: y0.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7844B {

    /* JADX INFO: renamed from: a */
    private static boolean f34324a = true;

    /* JADX INFO: renamed from: b */
    private static final HashSet f34325b = new HashSet();

    /* JADX INFO: renamed from: c */
    private static String f34326c = "media3.common";

    /* JADX INFO: renamed from: a */
    public static boolean m36653a() {
        return f34324a;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m36654b(String str) {
        if (f34325b.add(str)) {
            f34326c += ", " + str;
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized String m36655c() {
        return f34326c;
    }
}
