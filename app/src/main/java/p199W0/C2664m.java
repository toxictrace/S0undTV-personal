package p199W0;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p073I0.ExecutorC1075j0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p463y0.C7869d;
import p463y0.C7889x;
import p472z0.AbstractC7970u;

/* JADX INFO: renamed from: W0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2664m {

    /* JADX INFO: renamed from: a */
    private final Spatializer f11192a;

    /* JADX INFO: renamed from: b */
    private final boolean f11193b;

    /* JADX INFO: renamed from: c */
    private final Handler f11194c;

    /* JADX INFO: renamed from: d */
    private final Spatializer$OnSpatializerStateChangedListener f11195d;

    /* JADX INFO: renamed from: W0.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Spatializer$OnSpatializerStateChangedListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f11196a;

        a(Runnable runnable) {
            this.f11196a = runnable;
        }

        public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z8) {
            this.f11196a.run();
        }

        public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z8) {
            this.f11196a.run();
        }
    }

    public C2664m(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerM37385c = context == null ? null : AbstractC7970u.m37385c(context);
        if (audioManagerM37385c == null || (bool != null && bool.booleanValue())) {
            this.f11192a = null;
            this.f11193b = false;
            this.f11194c = null;
            this.f11195d = null;
            return;
        }
        Spatializer spatializer = audioManagerM37385c.getSpatializer();
        this.f11192a = spatializer;
        this.f11193b = spatializer.getImmersiveAudioLevel() != 0;
        if (runnable == null) {
            this.f11194c = null;
            this.f11195d = null;
            return;
        }
        Handler handler = new Handler((Looper) AbstractC1315o.m5662p(Looper.myLooper()));
        this.f11194c = handler;
        a aVar = new a(runnable);
        this.f11195d = aVar;
        Objects.requireNonNull(handler);
        spatializer.addOnSpatializerStateChangedListener(new ExecutorC1075j0(handler), aVar);
    }

    /* JADX INFO: renamed from: a */
    public boolean m12571a(C7869d c7869d, C7889x c7889x) {
        int i8;
        if (!m12576f()) {
            return false;
        }
        if (Objects.equals(c7889x.f34893q, "audio/eac3-joc")) {
            i8 = c7889x.f34865K;
            if (i8 == 16) {
                i8 = 12;
            }
        } else if (Objects.equals(c7889x.f34893q, "audio/iamf")) {
            i8 = c7889x.f34865K;
            if (i8 == -1) {
                i8 = 6;
            }
        } else if (Objects.equals(c7889x.f34893q, "audio/ac4")) {
            i8 = c7889x.f34865K;
            if (i8 == 18 || i8 == 21) {
                i8 = 24;
            }
        } else {
            i8 = c7889x.f34865K;
        }
        int iM344M = c7889x.f34866L;
        if (iM344M == -1 || c7889x.f34865K != i8) {
            iM344M = AbstractC0144e0.m344M(i8);
        }
        if (iM344M == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iM344M);
        int i9 = c7889x.f34867M;
        if (i9 != -1) {
            channelMask.setSampleRate(i9);
        }
        return AbstractC2658g.m12565a(AbstractC1315o.m5662p(this.f11192a)).canBeSpatialized(c7869d.m36957a(), channelMask.build());
    }

    /* JADX INFO: renamed from: b */
    public List m12572b() {
        if (m12576f()) {
            return Build.VERSION.SDK_INT >= 36 ? AbstractC2658g.m12565a(AbstractC1315o.m5662p(this.f11192a)).getSpatializedChannelMasks() : AbstractC1451w.m6716C(252);
        }
        return AbstractC1451w.m6715B();
    }

    /* JADX INFO: renamed from: c */
    public boolean m12573c() {
        Spatializer spatializer = this.f11192a;
        return spatializer != null && spatializer.isAvailable();
    }

    /* JADX INFO: renamed from: d */
    public boolean m12574d() {
        Spatializer spatializer = this.f11192a;
        return spatializer != null && spatializer.isEnabled();
    }

    /* JADX INFO: renamed from: e */
    public boolean m12575e() {
        return this.f11193b;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12576f() {
        return this.f11192a != null && this.f11193b && m12573c() && m12574d();
    }

    /* JADX INFO: renamed from: g */
    public void m12577g() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Spatializer spatializer = this.f11192a;
        if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f11195d) == null || this.f11194c == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
        this.f11194c.removeCallbacksAndMessages(null);
    }
}
