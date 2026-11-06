package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Looper;
import p010B0.AbstractC0172u;
import p010B0.C0143e;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p472z0.AbstractC7970u;

/* JADX INFO: renamed from: androidx.media3.exoplayer.P0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3866P0 {

    /* JADX INFO: renamed from: a */
    private final Context f17612a;

    /* JADX INFO: renamed from: b */
    private final b f17613b;

    /* JADX INFO: renamed from: c */
    private final C0143e f17614c;

    /* JADX INFO: renamed from: d */
    private AudioManager f17615d;

    /* JADX INFO: renamed from: e */
    private d f17616e;

    /* JADX INFO: renamed from: f */
    private int f17617f;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.P0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: I */
        void mo19423I(int i8, boolean z8);

        /* JADX INFO: renamed from: i */
        void mo19424i(int i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.P0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final int f17618a;

        /* JADX INFO: renamed from: b */
        public final int f17619b;

        /* JADX INFO: renamed from: c */
        public final boolean f17620c;

        /* JADX INFO: renamed from: d */
        public final int f17621d;

        /* JADX INFO: renamed from: e */
        public final int f17622e;

        public c(int i8, int i9, boolean z8, int i10, int i11) {
            this.f17618a = i8;
            this.f17619b = i9;
            this.f17620c = z8;
            this.f17621d = i10;
            this.f17622e = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.exoplayer.P0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class d extends BroadcastReceiver {
        private d() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m19442a(d dVar) {
            if (C3866P0.this.f17616e == null) {
                return;
            }
            C3866P0.this.f17614c.m315g(C3866P0.this.m19437h(((c) C3866P0.this.f17614c.m313d()).f17618a));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C3866P0.this.f17614c.m314e(new Runnable() { // from class: androidx.media3.exoplayer.Q0
                @Override // java.lang.Runnable
                public final void run() {
                    C3866P0.d.m19442a(this.f17628n);
                }
            });
        }
    }

    public C3866P0(Context context, b bVar, final int i8, Looper looper, Looper looper2, InterfaceC0149h interfaceC0149h) {
        this.f17612a = context.getApplicationContext();
        this.f17613b = bVar;
        C0143e c0143e = new C0143e(new c(i8, 0, false, 0, 0), looper, looper2, interfaceC0149h, new C0143e.a() { // from class: androidx.media3.exoplayer.L0
            @Override // p010B0.C0143e.a
            /* JADX INFO: renamed from: a */
            public final void mo317a(Object obj, Object obj2) {
                this.f17508a.m19438k((C3866P0.c) obj, (C3866P0.c) obj2);
            }
        });
        this.f17614c = c0143e;
        c0143e.m314e(new Runnable() { // from class: androidx.media3.exoplayer.M0
            @Override // java.lang.Runnable
            public final void run() {
                C3866P0.m19433d(this.f17510n, i8);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ c m19431b(C3866P0 c3866p0, c cVar) {
        d dVar = c3866p0.f17616e;
        if (dVar != null) {
            try {
                c3866p0.f17612a.unregisterReceiver(dVar);
            } catch (RuntimeException e9) {
                AbstractC0172u.m614i("StreamVolumeManager", "Error unregistering stream volume receiver", e9);
            }
            c3866p0.f17616e = null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m19433d(C3866P0 c3866p0, int i8) {
        c3866p0.f17615d = (AudioManager) AbstractC1315o.m5662p((AudioManager) c3866p0.f17612a.getSystemService("audio"));
        d dVar = new d();
        try {
            c3866p0.f17612a.registerReceiver(dVar, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            c3866p0.f17616e = dVar;
        } catch (RuntimeException e9) {
            AbstractC0172u.m614i("StreamVolumeManager", "Error registering stream volume receiver", e9);
        }
        c3866p0.f17614c.m315g(c3866p0.m19437h(i8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public c m19437h(int i8) {
        AbstractC1315o.m5662p(this.f17615d);
        return new c(i8, AbstractC7970u.m37388f(this.f17615d, i8), AbstractC7970u.m37389g(this.f17615d, i8), AbstractC7970u.m37387e(this.f17615d, i8), AbstractC7970u.m37386d(this.f17615d, i8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m19438k(c cVar, c cVar2) {
        boolean z8 = cVar.f17620c;
        if (!z8 && cVar2.f17620c) {
            this.f17617f = cVar.f17619b;
        }
        int i8 = cVar.f17619b;
        int i9 = cVar2.f17619b;
        if (i8 != i9 || z8 != cVar2.f17620c) {
            this.f17613b.mo19423I(i9, cVar2.f17620c);
        }
        int i10 = cVar.f17618a;
        int i11 = cVar2.f17618a;
        if (i10 == i11 && cVar.f17621d == cVar2.f17621d && cVar.f17622e == cVar2.f17622e) {
            return;
        }
        this.f17613b.mo19424i(i11);
    }

    /* JADX INFO: renamed from: i */
    public int m19439i() {
        return ((c) this.f17614c.m313d()).f17622e;
    }

    /* JADX INFO: renamed from: j */
    public int m19440j() {
        return ((c) this.f17614c.m313d()).f17621d;
    }

    /* JADX INFO: renamed from: l */
    public void m19441l() {
        this.f17614c.m316h(new InterfaceC1306f() { // from class: androidx.media3.exoplayer.N0
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return C3866P0.m19430a((C3866P0.c) obj);
            }
        }, new InterfaceC1306f() { // from class: androidx.media3.exoplayer.O0
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return C3866P0.m19431b(this.f17514n, (C3866P0.c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ c m19430a(c cVar) {
        return cVar;
    }
}
