package p135P;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: renamed from: P.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1905j0 {

    /* JADX INFO: renamed from: P.j0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m9162a(Window window, boolean z8) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z8 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: renamed from: P.j0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static void m9163a(Window window, boolean z8) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z8 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z8);
        }
    }

    /* JADX INFO: renamed from: P.j0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        static void m9164a(Window window, boolean z8) {
            window.setDecorFitsSystemWindows(z8);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1887b1 m9160a(Window window, View view) {
        return new C1887b1(window, view);
    }

    /* JADX INFO: renamed from: b */
    public static void m9161b(Window window, boolean z8) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 35) {
            c.m9164a(window, z8);
        } else if (i8 >= 30) {
            b.m9163a(window, z8);
        } else {
            a.m9162a(window, z8);
        }
    }
}
