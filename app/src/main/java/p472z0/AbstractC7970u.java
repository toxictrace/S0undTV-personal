package p472z0;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import p010B0.AbstractC0135a;
import p010B0.AbstractC0172u;
import p010B0.C0155k;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: z0.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7970u {

    /* JADX INFO: renamed from: a */
    private static AudioManager f35308a;

    /* JADX INFO: renamed from: b */
    private static Context f35309b;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m37383a(Context context, C0155k c0155k) {
        f35308a = (AudioManager) context.getSystemService("audio");
        c0155k.m524f();
    }

    /* JADX INFO: renamed from: b */
    public static int m37384b(AudioManager audioManager, C7964o c7964o) {
        return Build.VERSION.SDK_INT >= 26 ? audioManager.abandonAudioFocusRequest(c7964o.m37369c()) : audioManager.abandonAudioFocus(c7964o.m37372f());
    }

    /* JADX INFO: renamed from: c */
    public static synchronized AudioManager m37385c(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (f35309b != applicationContext) {
                f35308a = null;
            }
            AudioManager audioManager = f35308a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final C0155k c0155k = new C0155k();
                AbstractC0135a.m305a().execute(new Runnable() { // from class: z0.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC7970u.m37383a(applicationContext, c0155k);
                    }
                });
                c0155k.m520b();
                return (AudioManager) AbstractC1315o.m5662p(f35308a);
            }
            AudioManager audioManager2 = (AudioManager) applicationContext.getSystemService("audio");
            f35308a = audioManager2;
            return (AudioManager) AbstractC1315o.m5662p(audioManager2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m37386d(AudioManager audioManager, int i8) {
        return audioManager.getStreamMaxVolume(i8);
    }

    /* JADX INFO: renamed from: e */
    public static int m37387e(AudioManager audioManager, int i8) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static int m37388f(AudioManager audioManager, int i8) {
        try {
            return audioManager.getStreamVolume(i8);
        } catch (RuntimeException e9) {
            AbstractC0172u.m614i("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i8, e9);
            return audioManager.getStreamMaxVolume(i8);
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m37389g(AudioManager audioManager, int i8) {
        return audioManager.isStreamMute(i8);
    }

    /* JADX INFO: renamed from: h */
    public static int m37390h(AudioManager audioManager, C7964o c7964o) {
        return Build.VERSION.SDK_INT >= 26 ? audioManager.requestAudioFocus(c7964o.m37369c()) : audioManager.requestAudioFocus(c7964o.m37372f(), c7964o.m37368b().m36958c(), c7964o.m37371e());
    }
}
