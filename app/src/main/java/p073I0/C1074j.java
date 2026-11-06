package p073I0;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import java.util.List;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p199W0.C2664m;
import p463y0.C7869d;
import p472z0.AbstractC7970u;

/* JADX INFO: renamed from: I0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1074j {

    /* JADX INFO: renamed from: a */
    private final Context f4255a;

    /* JADX INFO: renamed from: b */
    private final e f4256b;

    /* JADX INFO: renamed from: c */
    private final Handler f4257c;

    /* JADX INFO: renamed from: d */
    private final b f4258d;

    /* JADX INFO: renamed from: e */
    private final BroadcastReceiver f4259e;

    /* JADX INFO: renamed from: f */
    private final c f4260f;

    /* JADX INFO: renamed from: g */
    private C2664m f4261g;

    /* JADX INFO: renamed from: h */
    private C1064e f4262h;

    /* JADX INFO: renamed from: i */
    private AudioDeviceInfo f4263i;

    /* JADX INFO: renamed from: j */
    private C7869d f4264j;

    /* JADX INFO: renamed from: k */
    private boolean f4265k;

    /* JADX INFO: renamed from: I0.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b extends AudioDeviceCallback {
        private b() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            C1074j.this.m4814o();
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (AbstractC0144e0.m426s(audioDeviceInfoArr, C1074j.this.f4263i)) {
                C1074j.this.f4263i = null;
            }
            C1074j.this.m4814o();
        }
    }

    /* JADX INFO: renamed from: I0.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class c extends ContentObserver {

        /* JADX INFO: renamed from: a */
        private final ContentResolver f4267a;

        /* JADX INFO: renamed from: b */
        private final Uri f4268b;

        public c(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f4267a = contentResolver;
            this.f4268b = uri;
        }

        /* JADX INFO: renamed from: a */
        public void m4820a() {
            this.f4267a.registerContentObserver(this.f4268b, false, this);
        }

        /* JADX INFO: renamed from: b */
        public void m4821b() {
            this.f4267a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z8) {
            C1074j.this.m4814o();
        }
    }

    /* JADX INFO: renamed from: I0.j$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            List listM4812h = C1074j.this.m4812h();
            C1074j c1074j = C1074j.this;
            c1074j.m4813i(C1064e.m4782e(context, intent, c1074j.f4264j, C1074j.this.f4263i, listM4812h));
        }
    }

    /* JADX INFO: renamed from: I0.j$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo4822a(C1064e c1064e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1074j(Context context, e eVar, C7869d c7869d, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f4255a = applicationContext;
        this.f4256b = (e) AbstractC1315o.m5662p(eVar);
        this.f4264j = c7869d;
        this.f4263i = audioDeviceInfo;
        Handler handlerM324C = AbstractC0144e0.m324C();
        this.f4257c = handlerM324C;
        this.f4258d = new b();
        this.f4259e = new d();
        Uri uriM4785i = C1064e.m4785i();
        this.f4260f = uriM4785i != null ? new c(handlerM324C, applicationContext.getContentResolver(), uriM4785i) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public List m4812h() {
        C2664m c2664m;
        return (Build.VERSION.SDK_INT < 32 || (c2664m = this.f4261g) == null) ? AbstractC1451w.m6715B() : c2664m.m12572b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m4813i(C1064e c1064e) {
        if (!this.f4265k || c1064e.equals(this.f4262h)) {
            return;
        }
        this.f4262h = c1064e;
        this.f4256b.mo4822a(c1064e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m4814o() {
        m4813i(C1064e.m4783f(this.f4255a, this.f4264j, this.f4263i, m4812h()));
    }

    /* JADX INFO: renamed from: j */
    public void m4815j(C1064e c1064e) {
        m4813i(c1064e);
    }

    /* JADX INFO: renamed from: k */
    public C1064e m4816k() {
        if (this.f4265k) {
            return (C1064e) AbstractC1315o.m5662p(this.f4262h);
        }
        this.f4265k = true;
        c cVar = this.f4260f;
        if (cVar != null) {
            cVar.m4820a();
        }
        AbstractC7970u.m37385c(this.f4255a).registerAudioDeviceCallback(this.f4258d, this.f4257c);
        if (Build.VERSION.SDK_INT >= 32 && this.f4261g == null) {
            this.f4261g = new C2664m(this.f4255a, new Runnable() { // from class: I0.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4254n.m4814o();
                }
            }, Boolean.valueOf(AbstractC0144e0.m355R0(this.f4255a)));
        }
        C1064e c1064eM4782e = C1064e.m4782e(this.f4255a, this.f4255a.registerReceiver(this.f4259e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f4257c), this.f4264j, this.f4263i, m4812h());
        this.f4262h = c1064eM4782e;
        return c1064eM4782e;
    }

    /* JADX INFO: renamed from: l */
    public void m4817l(C7869d c7869d) {
        if (Objects.equals(c7869d, this.f4264j)) {
            return;
        }
        this.f4264j = c7869d;
        m4813i(C1064e.m4783f(this.f4255a, c7869d, this.f4263i, m4812h()));
    }

    /* JADX INFO: renamed from: m */
    public void m4818m(AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.f4263i)) {
            return;
        }
        this.f4263i = audioDeviceInfo;
        m4813i(C1064e.m4783f(this.f4255a, this.f4264j, audioDeviceInfo, m4812h()));
    }

    /* JADX INFO: renamed from: n */
    public void m4819n() {
        C2664m c2664m;
        if (this.f4265k) {
            this.f4262h = null;
            AbstractC7970u.m37385c(this.f4255a).unregisterAudioDeviceCallback(this.f4258d);
            if (Build.VERSION.SDK_INT >= 32 && (c2664m = this.f4261g) != null) {
                c2664m.m12577g();
                this.f4261g = null;
            }
            this.f4255a.unregisterReceiver(this.f4259e);
            c cVar = this.f4260f;
            if (cVar != null) {
                cVar.m4821b();
            }
            this.f4265k = false;
        }
    }
}
