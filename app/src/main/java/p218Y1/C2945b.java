package p218Y1;

import android.os.Bundle;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p099L.AbstractC1496d;
import p160R6.AbstractC2287s;
import p160R6.C2267A;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p209X1.AbstractC2783c;
import p209X1.AbstractC2790j;
import p209X1.C2786f;
import p209X1.InterfaceC2789i;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2945b {

    /* JADX INFO: renamed from: i */
    private static final a f12373i = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2789i f12374a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6112a f12375b;

    /* JADX INFO: renamed from: c */
    private final C2946c f12376c;

    /* JADX INFO: renamed from: d */
    private final Map f12377d;

    /* JADX INFO: renamed from: e */
    private boolean f12378e;

    /* JADX INFO: renamed from: f */
    private Bundle f12379f;

    /* JADX INFO: renamed from: g */
    private boolean f12380g;

    /* JADX INFO: renamed from: h */
    private boolean f12381h;

    /* JADX INFO: renamed from: Y1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2945b(InterfaceC2789i interfaceC2789i, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC2789i, "owner");
        AbstractC6232n.m31003e(interfaceC6112a, "onAttach");
        this.f12374a = interfaceC2789i;
        this.f12375b = interfaceC6112a;
        this.f12376c = new C2946c();
        this.f12377d = new LinkedHashMap();
        this.f12381h = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m13675g(C2945b c2945b, InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "<unused var>");
        AbstractC6232n.m31003e(aVar, "event");
        if (aVar == AbstractC3816m.a.ON_START) {
            c2945b.f12381h = true;
        } else if (aVar == AbstractC3816m.a.ON_STOP) {
            c2945b.f12381h = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m13676c(String str) {
        AbstractC6232n.m31003e(str, "key");
        if (!this.f12380g) {
            throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle = this.f12379f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM13175a = AbstractC2783c.m13175a(bundle);
        Bundle bundleM13177c = AbstractC2783c.m13176b(bundleM13175a, str) ? AbstractC2783c.m13177c(bundleM13175a, str) : null;
        AbstractC2790j.m13202e(AbstractC2790j.m13198a(bundle), str);
        if (AbstractC2783c.m13180f(AbstractC2783c.m13175a(bundle))) {
            this.f12379f = null;
        }
        return bundleM13177c;
    }

    /* JADX INFO: renamed from: d */
    public final C2786f.b m13677d(String str) {
        C2786f.b bVar;
        AbstractC6232n.m31003e(str, "key");
        synchronized (this.f12376c) {
            Iterator it = this.f12377d.entrySet().iterator();
            do {
                bVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                C2786f.b bVar2 = (C2786f.b) entry.getValue();
                if (AbstractC6232n.m30999a(str2, str)) {
                    bVar = bVar2;
                }
            } while (bVar == null);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m13678e() {
        return this.f12381h;
    }

    /* JADX INFO: renamed from: f */
    public final void m13679f() {
        if (this.f12374a.mo14807s().mo19018b() != AbstractC3816m.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f12378e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f12375b.mo1354c();
        this.f12374a.mo14807s().mo19017a(new InterfaceC3818o() { // from class: Y1.a
            @Override // androidx.lifecycle.InterfaceC3818o
            /* JADX INFO: renamed from: c */
            public final void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
                C2945b.m13675g(this.f12372n, interfaceC3820q, aVar);
            }
        });
        this.f12378e = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m13680h(Bundle bundle) {
        if (!this.f12378e) {
            m13679f();
        }
        if (this.f12374a.mo14807s().mo19018b().m19025f(AbstractC3816m.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + this.f12374a.mo14807s().mo19018b()).toString());
        }
        if (this.f12380g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleM13177c = null;
        if (bundle != null) {
            Bundle bundleM13175a = AbstractC2783c.m13175a(bundle);
            if (AbstractC2783c.m13176b(bundleM13175a, "androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                bundleM13177c = AbstractC2783c.m13177c(bundleM13175a, "androidx.lifecycle.BundlableSavedStateRegistry.key");
            }
        }
        this.f12379f = bundleM13177c;
        this.f12380g = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m13681i(Bundle bundle) {
        C2282n[] c2282nArr;
        AbstractC6232n.m31003e(bundle, "outBundle");
        Map mapI = AbstractC2345G.m10924i();
        if (mapI.isEmpty()) {
            c2282nArr = new C2282n[0];
        } else {
            ArrayList arrayList = new ArrayList(mapI.size());
            for (Map.Entry entry : mapI.entrySet()) {
                arrayList.add(AbstractC2287s.m10704a((String) entry.getKey(), entry.getValue()));
            }
            c2282nArr = (C2282n[]) arrayList.toArray(new C2282n[0]);
        }
        Bundle bundleM6976a = AbstractC1496d.m6976a((C2282n[]) Arrays.copyOf(c2282nArr, c2282nArr.length));
        Bundle bundleM13198a = AbstractC2790j.m13198a(bundleM6976a);
        Bundle bundle2 = this.f12379f;
        if (bundle2 != null) {
            AbstractC2790j.m13199b(bundleM13198a, bundle2);
        }
        synchronized (this.f12376c) {
            try {
                for (Map.Entry entry2 : this.f12377d.entrySet()) {
                    AbstractC2790j.m13200c(bundleM13198a, (String) entry2.getKey(), ((C2786f.b) entry2.getValue()).mo13173a());
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (AbstractC2783c.m13180f(AbstractC2783c.m13175a(bundleM6976a))) {
            return;
        }
        AbstractC2790j.m13200c(AbstractC2790j.m13198a(bundle), "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM6976a);
    }

    /* JADX INFO: renamed from: j */
    public final void m13682j(String str, C2786f.b bVar) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(bVar, "provider");
        synchronized (this.f12376c) {
            if (this.f12377d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.f12377d.put(str, bVar);
            C2267A c2267a = C2267A.f9604a;
        }
    }
}
