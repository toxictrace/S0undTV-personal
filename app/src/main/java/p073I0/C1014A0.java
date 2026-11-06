package p073I0;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7848F;
import p463y0.C7869d;
import p463y0.C7889x;
import p472z0.AbstractC7970u;

/* JADX INFO: renamed from: I0.A0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1014A0 implements C1020D0.b {

    /* JADX INFO: renamed from: a */
    private final Context f3968a;

    /* JADX INFO: renamed from: b */
    private Boolean f3969b;

    public C1014A0(Context context) {
        this.f3968a = context == null ? null : context.getApplicationContext();
    }

    /* JADX INFO: renamed from: b */
    private static C1094t m4391b(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z8) {
        return !AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes) ? C1094t.f4273d : new C1094t.b().m4842e(true).m4844g(z8).m4841d();
    }

    /* JADX INFO: renamed from: c */
    private static C1094t m4392c(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z8) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return C1094t.f4273d;
        }
        return new C1094t.b().m4842e(true).m4843f(Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2).m4844g(z8).m4841d();
    }

    /* JADX INFO: renamed from: d */
    private static C1094t m4393d(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z8) {
        int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormat, audioAttributes);
        if ((directPlaybackSupport & 1) == 0) {
            return C1094t.f4273d;
        }
        return new C1094t.b().m4842e(true).m4843f((directPlaybackSupport & 3) == 3).m4844g(z8).m4841d();
    }

    /* JADX INFO: renamed from: e */
    private boolean m4394e(Context context) {
        Boolean bool = this.f3969b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = AbstractC7970u.m37385c(context).getParameters("offloadVariableRateSupported");
            this.f3969b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.f3969b = Boolean.FALSE;
        }
        return this.f3969b.booleanValue();
    }

    @Override // p073I0.C1020D0.b
    /* JADX INFO: renamed from: a */
    public C1094t mo4395a(C7889x c7889x, C7869d c7869d) {
        AbstractC1315o.m5662p(c7889x);
        AbstractC1315o.m5662p(c7869d);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 29 || c7889x.f34867M == -1) {
            return C1094t.f4273d;
        }
        boolean zM4394e = m4394e(this.f3968a);
        int iM36754f = AbstractC7848F.m36754f((String) AbstractC1315o.m5662p(c7889x.f34893q), c7889x.f34888l);
        if (iM36754f == 0 || i8 < AbstractC0144e0.m340K(iM36754f)) {
            return C1094t.f4273d;
        }
        int iM346N = AbstractC0144e0.m346N(c7889x);
        if (iM346N == 0) {
            return C1094t.f4273d;
        }
        try {
            AudioFormat audioFormatM342L = AbstractC0144e0.m342L(c7889x.f34867M, iM346N, iM36754f);
            if (i8 >= 33) {
                return m4393d(audioFormatM342L, c7869d.m36957a(), zM4394e);
            }
            return i8 >= 31 ? m4392c(audioFormatM342L, c7869d.m36957a(), zM4394e) : m4391b(audioFormatM342L, c7869d.m36957a(), zM4394e);
        } catch (IllegalArgumentException unused) {
            return C1094t.f4273d;
        }
    }
}
