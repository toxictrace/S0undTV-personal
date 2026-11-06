package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.AbstractC4057f;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.joda.time.DateTimeConstants;
import p280e2.InterfaceC5969a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC5969a {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C4050a {
        /* JADX INFO: renamed from: a */
        public static Handler m20604a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallerInitializer$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4051b {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static void m20601h(final Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new Runnable() { // from class: P1.f
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4057f.m20649h(context);
            }
        });
    }

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: a */
    public List mo16821a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C4051b mo16822b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new C4051b();
        }
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: P1.d
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j8) {
                this.f8328n.m20603g(applicationContext);
            }
        });
        return new C4051b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: g */
    public void m20603g(final Context context) {
        (Build.VERSION.SDK_INT >= 28 ? C4050a.m20604a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new Runnable() { // from class: P1.e
            @Override // java.lang.Runnable
            public final void run() {
                ProfileInstallerInitializer.m20601h(context);
            }
        }, new Random().nextInt(Math.max(DateTimeConstants.MILLIS_PER_SECOND, 1)) + 5000);
    }
}
