package p403r3;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: r3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7129c {

    /* JADX INFO: renamed from: r3.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo33611a(Context context, String[] strArr, String str, File file, C7130d c7130d);
    }

    /* JADX INFO: renamed from: r3.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        String mo33614a(String str);

        /* JADX INFO: renamed from: b */
        void mo33615b(String str);

        /* JADX INFO: renamed from: c */
        String mo33616c(String str);

        /* JADX INFO: renamed from: d */
        String[] mo33617d();

        /* JADX INFO: renamed from: e */
        void mo33618e(String str);
    }

    /* JADX INFO: renamed from: r3.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
    }

    /* JADX INFO: renamed from: a */
    public static void m33612a(Context context, String str) {
        m33613b(context, str, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m33613b(Context context, String str, String str2, c cVar) {
        new C7130d().m33625f(context, str, str2, cVar);
    }
}
