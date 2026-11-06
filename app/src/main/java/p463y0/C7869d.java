package p463y0;

import android.media.AudioAttributes;
import android.os.Build;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: y0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7869d {

    /* JADX INFO: renamed from: i */
    public static final C7869d f34733i = new d().m36964a();

    /* JADX INFO: renamed from: j */
    private static final String f34734j = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: k */
    private static final String f34735k = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: l */
    private static final String f34736l = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: m */
    private static final String f34737m = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: n */
    private static final String f34738n = AbstractC0144e0.m337I0(4);

    /* JADX INFO: renamed from: o */
    private static final String f34739o = AbstractC0144e0.m337I0(5);

    /* JADX INFO: renamed from: p */
    private static final String f34740p = AbstractC0144e0.m337I0(6);

    /* JADX INFO: renamed from: a */
    public final int f34741a;

    /* JADX INFO: renamed from: b */
    public final int f34742b;

    /* JADX INFO: renamed from: c */
    public final int f34743c;

    /* JADX INFO: renamed from: d */
    public final int f34744d;

    /* JADX INFO: renamed from: e */
    public final int f34745e;

    /* JADX INFO: renamed from: f */
    public final boolean f34746f;

    /* JADX INFO: renamed from: g */
    public final boolean f34747g;

    /* JADX INFO: renamed from: h */
    private AudioAttributes f34748h;

    /* JADX INFO: renamed from: y0.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {
        /* JADX INFO: renamed from: b */
        public static void m36960b(AudioAttributes.Builder builder, int i8) {
            builder.setAllowedCapturePolicy(i8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static void m36961c(AudioAttributes.Builder builder, boolean z8) {
            builder.setHapticChannelsMuted(z8);
        }
    }

    /* JADX INFO: renamed from: y0.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c {
        /* JADX INFO: renamed from: a */
        public static void m36962a(AudioAttributes.Builder builder, boolean z8) {
            builder.setIsContentSpatialized(z8);
        }

        /* JADX INFO: renamed from: b */
        public static void m36963b(AudioAttributes.Builder builder, int i8) {
            builder.setSpatializationBehavior(i8);
        }
    }

    /* JADX INFO: renamed from: y0.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private int f34749a = 0;

        /* JADX INFO: renamed from: b */
        private int f34750b = 0;

        /* JADX INFO: renamed from: c */
        private int f34751c = 1;

        /* JADX INFO: renamed from: d */
        private int f34752d = 1;

        /* JADX INFO: renamed from: e */
        private int f34753e = 0;

        /* JADX INFO: renamed from: f */
        private boolean f34754f = false;

        /* JADX INFO: renamed from: g */
        private boolean f34755g = true;

        /* JADX INFO: renamed from: a */
        public C7869d m36964a() {
            return new C7869d(this.f34749a, this.f34750b, this.f34751c, this.f34752d, this.f34753e, this.f34754f, this.f34755g);
        }
    }

    /* JADX INFO: renamed from: b */
    private int m36956b() {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                int volumeControlStream = m36957a().getVolumeControlStream();
                if (volumeControlStream == Integer.MIN_VALUE) {
                    return 3;
                }
                return volumeControlStream;
            } catch (RuntimeException unused) {
                return 3;
            }
        }
        if ((this.f34742b & 1) == 1) {
            return 1;
        }
        switch (this.f34743c) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
                return 5;
            case 6:
                return 2;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 10;
            case DateTimeConstants.DECEMBER /* 12 */:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public AudioAttributes m36957a() {
        if (this.f34748h == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f34741a).setFlags(this.f34742b).setUsage(this.f34743c);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 29) {
                b.m36960b(usage, this.f34744d);
                b.m36961c(usage, this.f34747g);
            }
            if (i8 >= 32) {
                c.m36963b(usage, this.f34745e);
                c.m36962a(usage, this.f34746f);
            }
            this.f34748h = usage.build();
        }
        return this.f34748h;
    }

    /* JADX INFO: renamed from: c */
    public int m36958c() {
        return m36956b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7869d.class == obj.getClass()) {
            C7869d c7869d = (C7869d) obj;
            if (this.f34741a == c7869d.f34741a && this.f34742b == c7869d.f34742b && this.f34743c == c7869d.f34743c && this.f34744d == c7869d.f34744d && this.f34745e == c7869d.f34745e && this.f34746f == c7869d.f34746f && this.f34747g == c7869d.f34747g) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((527 + this.f34741a) * 31) + this.f34742b) * 31) + this.f34743c) * 31) + this.f34744d) * 31) + this.f34745e) * 31) + (this.f34746f ? 1 : 0)) * 31) + (this.f34747g ? 1 : 0);
    }

    private C7869d(int i8, int i9, int i10, int i11, int i12, boolean z8, boolean z9) {
        this.f34741a = i8;
        this.f34742b = i9;
        this.f34743c = i10;
        this.f34744d = i11;
        this.f34745e = i12;
        this.f34746f = z8;
        this.f34747g = z9;
    }
}
