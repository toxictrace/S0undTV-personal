package p024C5;

import android.util.Log;
import com.google.firebase.remoteconfig.internal.C5624f;
import com.google.firebase.remoteconfig.internal.C5625g;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p015B5.C0196j;
import p042E5.AbstractC0413e;
import p042E5.InterfaceC0414f;
import p386p4.AbstractC6895l;
import p386p4.InterfaceC6891h;

/* JADX INFO: renamed from: C5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0269e {

    /* JADX INFO: renamed from: a */
    private C5624f f1040a;

    /* JADX INFO: renamed from: b */
    private C0265a f1041b;

    /* JADX INFO: renamed from: c */
    private Executor f1042c;

    /* JADX INFO: renamed from: d */
    private Set f1043d = Collections.newSetFromMap(new ConcurrentHashMap());

    public C0269e(C5624f c5624f, C0265a c0265a, Executor executor) {
        this.f1040a = c5624f;
        this.f1041b = c0265a;
        this.f1042c = executor;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m1124a(C0269e c0269e, AbstractC6895l abstractC6895l, final InterfaceC0414f interfaceC0414f, C5625g c5625g) {
        c0269e.getClass();
        try {
            C5625g c5625g2 = (C5625g) abstractC6895l.mo32767j();
            if (c5625g2 != null) {
                final AbstractC0413e abstractC0413eM1122b = c0269e.f1041b.m1122b(c5625g2);
                c0269e.f1042c.execute(new Runnable() { // from class: C5.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC0414f.mo1902a(abstractC0413eM1122b);
                    }
                });
            }
        } catch (C0196j e9) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e9);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m1127d(C5625g c5625g) {
        try {
            final AbstractC0413e abstractC0413eM1122b = this.f1041b.m1122b(c5625g);
            for (final InterfaceC0414f interfaceC0414f : this.f1043d) {
                this.f1042c.execute(new Runnable() { // from class: C5.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC0414f.mo1902a(abstractC0413eM1122b);
                    }
                });
            }
        } catch (C0196j e9) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e9);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m1128e(final InterfaceC0414f interfaceC0414f) {
        this.f1043d.add(interfaceC0414f);
        final AbstractC6895l abstractC6895lM27959e = this.f1040a.m27959e();
        abstractC6895lM27959e.mo32763f(this.f1042c, new InterfaceC6891h() { // from class: C5.b
            @Override // p386p4.InterfaceC6891h
            /* JADX INFO: renamed from: a */
            public final void mo1123a(Object obj) {
                C0269e.m1124a(this.f1033a, abstractC6895lM27959e, interfaceC0414f, (C5625g) obj);
            }
        });
    }
}
