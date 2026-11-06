package p472z0;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p463y0.C7869d;

/* JADX INFO: renamed from: z0.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7964o {

    /* JADX INFO: renamed from: a */
    private final int f35289a;

    /* JADX INFO: renamed from: b */
    private final AudioManager.OnAudioFocusChangeListener f35290b;

    /* JADX INFO: renamed from: c */
    private final Handler f35291c;

    /* JADX INFO: renamed from: d */
    private final C7869d f35292d;

    /* JADX INFO: renamed from: e */
    private final boolean f35293e;

    /* JADX INFO: renamed from: f */
    private final boolean f35294f;

    /* JADX INFO: renamed from: g */
    private final Object f35295g;

    /* JADX INFO: renamed from: z0.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f35296a;

        /* JADX INFO: renamed from: b */
        private AudioManager.OnAudioFocusChangeListener f35297b;

        /* JADX INFO: renamed from: c */
        private Handler f35298c;

        /* JADX INFO: renamed from: d */
        private C7869d f35299d;

        /* JADX INFO: renamed from: e */
        private boolean f35300e;

        /* JADX INFO: renamed from: f */
        private boolean f35301f;

        /* JADX INFO: renamed from: a */
        public C7964o m37374a() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f35297b;
            if (onAudioFocusChangeListener != null) {
                return new C7964o(this.f35296a, onAudioFocusChangeListener, (Handler) AbstractC1315o.m5662p(this.f35298c), this.f35299d, this.f35300e, this.f35301f);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        /* JADX INFO: renamed from: b */
        public b m37375b(boolean z8) {
            this.f35301f = z8;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m37376c(C7869d c7869d) {
            AbstractC1315o.m5662p(c7869d);
            this.f35299d = c7869d;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m37377d(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            AbstractC1315o.m5662p(onAudioFocusChangeListener);
            AbstractC1315o.m5662p(handler);
            this.f35297b = onAudioFocusChangeListener;
            this.f35298c = handler;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m37378e(boolean z8) {
            this.f35300e = z8;
            return this;
        }

        public b(int i8) {
            this.f35299d = C7869d.f34733i;
            this.f35296a = i8;
        }

        private b(C7964o c7964o) {
            this.f35296a = c7964o.m37371e();
            this.f35297b = c7964o.m37372f();
            this.f35298c = c7964o.m37370d();
            this.f35299d = c7964o.m37368b();
            this.f35300e = c7964o.m37373g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a */
        private final Handler f35302a;

        /* JADX INFO: renamed from: b */
        private final AudioManager.OnAudioFocusChangeListener f35303b;

        c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.f35303b = onAudioFocusChangeListener;
            this.f35302a = AbstractC0144e0.m447z(handler.getLooper(), null);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i8) {
            AbstractC0144e0.m395h1(this.f35302a, new Runnable() { // from class: z0.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35304n.f35303b.onAudioFocusChange(i8);
                }
            });
        }
    }

    C7964o(int i8, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, C7869d c7869d, boolean z8, boolean z9) {
        this.f35289a = i8;
        this.f35291c = handler;
        this.f35292d = c7869d;
        this.f35293e = z8;
        this.f35294f = z9;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 26) {
            this.f35290b = new c(onAudioFocusChangeListener, handler);
        } else {
            this.f35290b = onAudioFocusChangeListener;
        }
        if (i9 >= 26) {
            this.f35295g = AbstractC7957h.m37360a(i8).setAudioAttributes(c7869d.m36957a()).setWillPauseWhenDucked(z8).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z9).build();
        } else {
            this.f35295g = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public b m37367a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public C7869d m37368b() {
        return this.f35292d;
    }

    /* JADX INFO: renamed from: c */
    AudioFocusRequest m37369c() {
        return AbstractC7963n.m37366a(AbstractC1315o.m5662p(this.f35295g));
    }

    /* JADX INFO: renamed from: d */
    public Handler m37370d() {
        return this.f35291c;
    }

    /* JADX INFO: renamed from: e */
    public int m37371e() {
        return this.f35289a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7964o)) {
            return false;
        }
        C7964o c7964o = (C7964o) obj;
        return this.f35289a == c7964o.f35289a && this.f35293e == c7964o.f35293e && Objects.equals(this.f35290b, c7964o.f35290b) && Objects.equals(this.f35291c, c7964o.f35291c) && Objects.equals(this.f35292d, c7964o.f35292d);
    }

    /* JADX INFO: renamed from: f */
    public AudioManager.OnAudioFocusChangeListener m37372f() {
        return this.f35290b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m37373g() {
        return this.f35293e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f35289a), this.f35290b, this.f35291c, this.f35292d, Boolean.valueOf(this.f35293e));
    }
}
