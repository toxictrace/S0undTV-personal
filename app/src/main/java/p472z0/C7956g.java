package p472z0;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;
import org.joda.time.DateTimeConstants;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1322v;
import p086J4.InterfaceC1321u;
import p463y0.C7869d;

/* JADX INFO: renamed from: z0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7956g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1321u f35280a;

    /* JADX INFO: renamed from: b */
    private final Handler f35281b;

    /* JADX INFO: renamed from: c */
    private a f35282c;

    /* JADX INFO: renamed from: d */
    private C7869d f35283d;

    /* JADX INFO: renamed from: f */
    private int f35285f;

    /* JADX INFO: renamed from: h */
    private C7964o f35287h;

    /* JADX INFO: renamed from: i */
    private boolean f35288i;

    /* JADX INFO: renamed from: g */
    private float f35286g = 1.0f;

    /* JADX INFO: renamed from: e */
    private int f35284e = 0;

    /* JADX INFO: renamed from: z0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo19865c(float f9);

        /* JADX INFO: renamed from: e */
        void mo19866e(int i8);
    }

    public C7956g(final Context context, Looper looper, a aVar) {
        this.f35280a = AbstractC1322v.m5699a(new InterfaceC1321u() { // from class: z0.f
            @Override // p086J4.InterfaceC1321u
            public final Object get() {
                return AbstractC7970u.m37385c(context);
            }
        });
        this.f35282c = aVar;
        this.f35281b = new Handler(looper);
    }

    /* JADX INFO: renamed from: c */
    private void m37347c() {
        int i8 = this.f35284e;
        if (i8 == 1 || i8 == 0 || this.f35287h == null) {
            return;
        }
        AbstractC7970u.m37384b((AudioManager) this.f35280a.get(), this.f35287h);
    }

    /* JADX INFO: renamed from: d */
    private static int m37348d(C7869d c7869d) {
        if (c7869d == null) {
            return 0;
        }
        switch (c7869d.f34743c) {
            case 0:
                AbstractC0172u.m613h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case DateTimeConstants.NOVEMBER /* 11 */:
                if (c7869d.f34741a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
                return 3;
            case 15:
            default:
                AbstractC0172u.m613h("AudioFocusManager", "Unidentified audio usage: " + c7869d.f34743c);
                return 0;
            case 16:
                return 4;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m37349e(int i8) {
        a aVar = this.f35282c;
        if (aVar != null) {
            aVar.mo19866e(i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m37350g(int i8) {
        if (i8 == -3 || i8 == -2) {
            if (i8 != -2 && !m37355o()) {
                m37353l(4);
                return;
            } else {
                m37349e(0);
                m37353l(3);
                return;
            }
        }
        if (i8 == -1) {
            m37349e(-1);
            m37347c();
            m37353l(1);
        } else if (i8 == 1) {
            m37353l(2);
            m37349e(1);
        } else {
            AbstractC0172u.m613h("AudioFocusManager", "Unknown focus change type: " + i8);
        }
    }

    /* JADX INFO: renamed from: i */
    private int m37351i() {
        if (this.f35284e == 2) {
            return 1;
        }
        int iM37352j = m37352j();
        if (iM37352j == 1 || iM37352j == 2) {
            m37353l(2);
            return 1;
        }
        m37353l(1);
        return -1;
    }

    /* JADX INFO: renamed from: j */
    private int m37352j() {
        C7964o c7964o = this.f35287h;
        if (c7964o == null || this.f35288i) {
            this.f35287h = (c7964o == null ? new C7964o.b(this.f35285f) : c7964o.m37367a()).m37376c((C7869d) AbstractC1315o.m5662p(this.f35283d)).m37378e(m37355o()).m37375b(true).m37377d(new AudioManager.OnAudioFocusChangeListener() { // from class: z0.e
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i8) {
                    this.f35278a.m37350g(i8);
                }
            }, this.f35281b).m37374a();
            this.f35288i = false;
        }
        return AbstractC7970u.m37390h((AudioManager) this.f35280a.get(), this.f35287h);
    }

    /* JADX INFO: renamed from: l */
    private void m37353l(int i8) {
        if (this.f35284e == i8) {
            return;
        }
        this.f35284e = i8;
        float f9 = i8 == 4 ? 0.2f : 1.0f;
        if (this.f35286g == f9) {
            return;
        }
        this.f35286g = f9;
        a aVar = this.f35282c;
        if (aVar != null) {
            aVar.mo19865c(f9);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m37354m(int i8) {
        return i8 != 1 && this.f35285f == 1;
    }

    /* JADX INFO: renamed from: o */
    private boolean m37355o() {
        C7869d c7869d = this.f35283d;
        return c7869d != null && c7869d.f34741a == 1;
    }

    /* JADX INFO: renamed from: f */
    public float m37356f() {
        return this.f35286g;
    }

    /* JADX INFO: renamed from: h */
    public void m37357h() {
        this.f35282c = null;
        m37347c();
        m37353l(0);
    }

    /* JADX INFO: renamed from: k */
    public void m37358k(C7869d c7869d) {
        if (Objects.equals(this.f35283d, c7869d)) {
            return;
        }
        this.f35283d = c7869d;
        int iM37348d = m37348d(c7869d);
        this.f35285f = iM37348d;
        boolean z8 = true;
        if (iM37348d != 1 && iM37348d != 0) {
            z8 = false;
        }
        AbstractC1315o.m5651e(z8, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    /* JADX INFO: renamed from: n */
    public int m37359n(boolean z8, int i8) {
        if (!m37354m(i8)) {
            m37347c();
            m37353l(0);
            return 1;
        }
        if (z8) {
            return m37351i();
        }
        int i9 = this.f35284e;
        if (i9 != 1) {
            return i9 != 3 ? 1 : 0;
        }
        return -1;
    }
}
