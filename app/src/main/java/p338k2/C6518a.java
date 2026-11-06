package p338k2;

import java.util.HashMap;
import java.util.Map;
import p320i2.AbstractC6340v;
import p320i2.InterfaceC6304I;
import p320i2.InterfaceC6320b;
import p329j2.InterfaceC6459v;
import p402r2.C7123w;

/* JADX INFO: renamed from: k2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6518a {

    /* JADX INFO: renamed from: e */
    static final String f28735e = AbstractC6340v.m31331i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a */
    final InterfaceC6459v f28736a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6304I f28737b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6320b f28738c;

    /* JADX INFO: renamed from: d */
    private final Map f28739d = new HashMap();

    /* JADX INFO: renamed from: k2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C7123w f28740n;

        a(C7123w c7123w) {
            this.f28740n = c7123w;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6340v.m31329e().mo31332a(C6518a.f28735e, "Scheduling work " + this.f28740n.f31015a);
            C6518a.this.f28736a.mo31665a(this.f28740n);
        }
    }

    public C6518a(InterfaceC6459v interfaceC6459v, InterfaceC6304I interfaceC6304I, InterfaceC6320b interfaceC6320b) {
        this.f28736a = interfaceC6459v;
        this.f28737b = interfaceC6304I;
        this.f28738c = interfaceC6320b;
    }

    /* JADX INFO: renamed from: a */
    public void m31870a(C7123w c7123w, long j8) {
        Runnable runnable = (Runnable) this.f28739d.remove(c7123w.f31015a);
        if (runnable != null) {
            this.f28737b.mo31229b(runnable);
        }
        a aVar = new a(c7123w);
        this.f28739d.put(c7123w.f31015a, aVar);
        this.f28737b.mo31228a(j8 - this.f28738c.mo31230a(), aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m31871b(String str) {
        Runnable runnable = (Runnable) this.f28739d.remove(str);
        if (runnable != null) {
            this.f28737b.mo31229b(runnable);
        }
    }
}
