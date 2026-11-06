package p472z0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import p010B0.InterfaceC0149h;
import p010B0.InterfaceC0167q;

/* JADX INFO: renamed from: z0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7952c {

    /* JADX INFO: renamed from: a */
    private final Context f35270a;

    /* JADX INFO: renamed from: b */
    private final b f35271b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0167q f35272c;

    /* JADX INFO: renamed from: d */
    private boolean f35273d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private final c f35274a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC0167q f35275b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m37344b() {
            if (C7952c.this.f35273d) {
                this.f35274a.mo19422C();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f35275b.mo252a(new Runnable() { // from class: z0.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f35277n.m37344b();
                    }
                });
            }
        }

        private b(InterfaceC0167q interfaceC0167q, c cVar) {
            this.f35275b = interfaceC0167q;
            this.f35274a = cVar;
        }
    }

    /* JADX INFO: renamed from: z0.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: C */
        void mo19422C();
    }

    public C7952c(Context context, Looper looper, Looper looper2, c cVar, InterfaceC0149h interfaceC0149h) {
        this.f35270a = context.getApplicationContext();
        this.f35272c = interfaceC0149h.mo247e(looper, null);
        this.f35271b = new b(interfaceC0149h.mo247e(looper2, null), cVar);
    }

    /* JADX INFO: renamed from: d */
    public void m37342d(boolean z8) {
        if (z8 == this.f35273d) {
            return;
        }
        if (z8) {
            this.f35272c.mo252a(new Runnable() { // from class: z0.a
                @Override // java.lang.Runnable
                public final void run() {
                    C7952c c7952c = this.f35268n;
                    c7952c.f35270a.registerReceiver(c7952c.f35271b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                }
            });
            this.f35273d = true;
        } else {
            this.f35272c.mo252a(new Runnable() { // from class: z0.b
                @Override // java.lang.Runnable
                public final void run() {
                    C7952c c7952c = this.f35269n;
                    c7952c.f35270a.unregisterReceiver(c7952c.f35271b);
                }
            });
            this.f35273d = false;
        }
    }
}
