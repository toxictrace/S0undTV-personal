package p102L2;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: L2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1541a {

    /* JADX INFO: renamed from: a */
    private static Handler f6648a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: L2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ d f6649n;

        a(d dVar) {
            this.f6649n = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6649n.mo95a();
        }
    }

    /* JADX INFO: renamed from: L2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ c f6650n;

        b(c cVar) {
            this.f6650n = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6650n.mo96a();
        }
    }

    /* JADX INFO: renamed from: L2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo96a();
    }

    /* JADX INFO: renamed from: L2.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo95a();
    }

    /* JADX INFO: renamed from: a */
    public static void m7235a(c cVar) {
        new Thread(new b(cVar)).start();
    }

    /* JADX INFO: renamed from: b */
    public static void m7236b(d dVar) {
        f6648a.post(new a(dVar));
    }
}
