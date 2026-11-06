package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import p010B0.AbstractC0144e0;
import p010B0.C0143e;
import p010B0.InterfaceC0149h;
import p055G0.AbstractC0630f;
import p055G0.AbstractC0637m;
import p055G0.AbstractC0639o;
import p055G0.AbstractC0644t;
import p055G0.AbstractC0645u;
import p055G0.AbstractC0647w;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: androidx.media3.exoplayer.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3888f implements InterfaceC3869R0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3869R0 f17727a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b implements InterfaceC3869R0 {

        /* JADX INFO: renamed from: a */
        private AudioManager f17728a;

        /* JADX INFO: renamed from: b */
        private AudioDeviceCallback f17729b;

        /* JADX INFO: renamed from: c */
        private C0143e f17730c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AudioDeviceCallback {
            a() {
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f17730c.m315g(Boolean.valueOf(b.this.m19531i()));
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                b.this.f17730c.m315g(Boolean.valueOf(b.this.m19531i()));
            }
        }

        private b() {
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m19527d(b bVar, Context context) {
            AudioManager audioManager;
            AbstractC1315o.m5662p(bVar.f17730c);
            if (AbstractC0144e0.m357S0(context) && (audioManager = (AudioManager) context.getSystemService("audio")) != null) {
                bVar.f17728a = audioManager;
                a aVar = bVar.new a();
                bVar.f17729b = aVar;
                audioManager.registerAudioDeviceCallback(aVar, new Handler((Looper) AbstractC1315o.m5662p(Looper.myLooper())));
                bVar.f17730c.m315g(Boolean.valueOf(bVar.m19531i()));
            }
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m19528e(b bVar) {
            AudioManager audioManager = bVar.f17728a;
            if (audioManager != null) {
                audioManager.unregisterAudioDeviceCallback((AudioDeviceCallback) AbstractC1315o.m5662p(bVar.f17729b));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public boolean m19531i() {
            for (AudioDeviceInfo audioDeviceInfo : ((AudioManager) AbstractC1315o.m5662p(this.f17728a)).getDevices(2)) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i8 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i8 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i8 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.InterfaceC3869R0
        /* JADX INFO: renamed from: a */
        public boolean mo19443a() {
            C0143e c0143e = this.f17730c;
            if (c0143e == null) {
                return true;
            }
            return ((Boolean) c0143e.m313d()).booleanValue();
        }

        @Override // androidx.media3.exoplayer.InterfaceC3869R0
        /* JADX INFO: renamed from: b */
        public void mo19444b(final InterfaceC3869R0.a aVar, final Context context, Looper looper, Looper looper2, InterfaceC0149h interfaceC0149h) {
            C0143e c0143e = new C0143e(Boolean.TRUE, looper2, looper, interfaceC0149h, new C0143e.a() { // from class: androidx.media3.exoplayer.h
                @Override // p010B0.C0143e.a
                /* JADX INFO: renamed from: a */
                public final void mo317a(Object obj, Object obj2) {
                    aVar.mo19078a(((Boolean) obj2).booleanValue());
                }
            });
            this.f17730c = c0143e;
            c0143e.m314e(new Runnable() { // from class: androidx.media3.exoplayer.i
                @Override // java.lang.Runnable
                public final void run() {
                    C3888f.b.m19527d(this.f17948n, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.InterfaceC3869R0
        /* JADX INFO: renamed from: g */
        public void mo19445g() {
            ((C0143e) AbstractC1315o.m5662p(this.f17730c)).m314e(new Runnable() { // from class: androidx.media3.exoplayer.g
                @Override // java.lang.Runnable
                public final void run() {
                    C3888f.b.m19528e(this.f17741n);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c implements InterfaceC3869R0 {

        /* JADX INFO: renamed from: e */
        private static final RouteDiscoveryPreference f17732e;

        /* JADX INFO: renamed from: a */
        private MediaRouter2 f17733a;

        /* JADX INFO: renamed from: b */
        private MediaRouter2$RouteCallback f17734b;

        /* JADX INFO: renamed from: c */
        private MediaRouter2$ControllerCallback f17735c;

        /* JADX INFO: renamed from: d */
        private C0143e f17736d;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.f$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends MediaRouter2$RouteCallback {
            a() {
            }
        }

        /* JADX INFO: renamed from: androidx.media3.exoplayer.f$c$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b extends MediaRouter2$ControllerCallback {
            b() {
            }

            public void onControllerUpdated(MediaRouter2.RoutingController routingController) {
                c.this.f17736d.m315g(Boolean.valueOf(c.m19539k(c.this.f17733a)));
            }
        }

        static {
            AbstractC0639o.m2895a();
            f17732e = AbstractC0630f.m2886a(AbstractC1451w.m6715B(), false).build();
        }

        private c() {
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m19532c(c cVar) {
            AbstractC0644t.m2900a(AbstractC1315o.m5662p(cVar.f17733a)).unregisterControllerCallback(AbstractC0645u.m2901a(AbstractC1315o.m5662p(cVar.f17735c)));
            cVar.f17735c = null;
            cVar.f17733a.unregisterRouteCallback(AbstractC0647w.m2903a(AbstractC1315o.m5662p(cVar.f17734b)));
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m19534e(c cVar, Context context) {
            AbstractC1315o.m5662p(cVar.f17736d);
            cVar.f17733a = MediaRouter2.getInstance(context);
            cVar.f17734b = cVar.new a();
            final C0143e c0143e = cVar.f17736d;
            Objects.requireNonNull(c0143e);
            Executor executor = new Executor() { // from class: G0.x
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    c0143e.m314e(runnable);
                }
            };
            cVar.f17733a.registerRouteCallback(executor, cVar.f17734b, f17732e);
            b bVar = cVar.new b();
            cVar.f17735c = bVar;
            cVar.f17733a.registerControllerCallback(executor, bVar);
            cVar.f17736d.m315g(Boolean.valueOf(m19539k(cVar.f17733a)));
        }

        /* JADX INFO: renamed from: j */
        private static boolean m19538j(MediaRoute2Info mediaRoute2Info, int i8, boolean z8) {
            int suitabilityStatus = mediaRoute2Info.getSuitabilityStatus();
            if (suitabilityStatus == 1) {
                return (i8 == 1 || i8 == 2) && z8;
            }
            return suitabilityStatus == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static boolean m19539k(MediaRouter2 mediaRouter2) {
            int transferReason = AbstractC0644t.m2900a(AbstractC1315o.m5662p(mediaRouter2)).getSystemController().getRoutingSessionInfo().getTransferReason();
            boolean zWasTransferInitiatedBySelf = mediaRouter2.getSystemController().wasTransferInitiatedBySelf();
            Iterator it = mediaRouter2.getSystemController().getSelectedRoutes().iterator();
            while (it.hasNext()) {
                if (m19538j(AbstractC0637m.m2893a(it.next()), transferReason, zWasTransferInitiatedBySelf)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.InterfaceC3869R0
        /* JADX INFO: renamed from: a */
        public boolean mo19443a() {
            C0143e c0143e = this.f17736d;
            if (c0143e == null) {
                return true;
            }
            return ((Boolean) c0143e.m313d()).booleanValue();
        }

        @Override // androidx.media3.exoplayer.InterfaceC3869R0
        /* JADX INFO: renamed from: b */
        public void mo19444b(final InterfaceC3869R0.a aVar, final Context context, Looper looper, Looper looper2, InterfaceC0149h interfaceC0149h) {
            C0143e c0143e = new C0143e(Boolean.TRUE, looper2, looper, interfaceC0149h, new C0143e.a() { // from class: androidx.media3.exoplayer.k
                @Override // p010B0.C0143e.a
                /* JADX INFO: renamed from: a */
                public final void mo317a(Object obj, Object obj2) {
                    aVar.mo19078a(((Boolean) obj2).booleanValue());
                }
            });
            this.f17736d = c0143e;
            c0143e.m314e(new Runnable() { // from class: androidx.media3.exoplayer.l
                @Override // java.lang.Runnable
                public final void run() {
                    C3888f.c.m19534e(this.f18054n, context);
                }
            });
        }

        @Override // androidx.media3.exoplayer.InterfaceC3869R0
        /* JADX INFO: renamed from: g */
        public void mo19445g() {
            ((C0143e) AbstractC1315o.m5662p(this.f17736d)).m314e(new Runnable() { // from class: androidx.media3.exoplayer.j
                @Override // java.lang.Runnable
                public final void run() {
                    C3888f.c.m19532c(this.f17952n);
                }
            });
        }
    }

    public C3888f() {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f17727a = new c();
        } else {
            this.f17727a = new b();
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC3869R0
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        return this.f17727a.mo19443a();
    }

    @Override // androidx.media3.exoplayer.InterfaceC3869R0
    /* JADX INFO: renamed from: b */
    public void mo19444b(InterfaceC3869R0.a aVar, Context context, Looper looper, Looper looper2, InterfaceC0149h interfaceC0149h) {
        this.f17727a.mo19444b(aVar, context, looper, looper2, interfaceC0149h);
    }

    @Override // androidx.media3.exoplayer.InterfaceC3869R0
    /* JADX INFO: renamed from: g */
    public void mo19445g() {
        this.f17727a.mo19445g();
    }
}
