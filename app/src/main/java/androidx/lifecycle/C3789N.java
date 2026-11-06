package androidx.lifecycle;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p099L.AbstractC1496d;
import p160R6.AbstractC2276h;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2345G;
import p209X1.AbstractC2783c;
import p209X1.AbstractC2790j;
import p209X1.C2786f;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3789N implements C2786f.b {

    /* JADX INFO: renamed from: a */
    private final C2786f f17237a;

    /* JADX INFO: renamed from: b */
    private boolean f17238b;

    /* JADX INFO: renamed from: c */
    private Bundle f17239c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2275g f17240d;

    public C3789N(C2786f c2786f, final InterfaceC3799Y interfaceC3799Y) {
        AbstractC6232n.m31003e(c2786f, "savedStateRegistry");
        AbstractC6232n.m31003e(interfaceC3799Y, "viewModelStoreOwner");
        this.f17237a = c2786f;
        this.f17240d = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: androidx.lifecycle.M
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C3789N.m18940f(interfaceC3799Y);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private final C3790O m18939d() {
        return (C3790O) this.f17240d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C3790O m18940f(InterfaceC3799Y interfaceC3799Y) {
        return AbstractC3787L.m18937e(interfaceC3799Y);
    }

    @Override // p209X1.C2786f.b
    /* JADX INFO: renamed from: a */
    public Bundle mo13173a() {
        C2282n[] c2282nArr;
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
        Bundle bundle = this.f17239c;
        if (bundle != null) {
            AbstractC2790j.m13199b(bundleM13198a, bundle);
        }
        for (Map.Entry entry2 : m18939d().m18943e().entrySet()) {
            String str = (String) entry2.getKey();
            Bundle bundleMo13173a = ((C3784I) entry2.getValue()).m18928a().mo13173a();
            if (!AbstractC2783c.m13180f(AbstractC2783c.m13175a(bundleMo13173a))) {
                AbstractC2790j.m13200c(bundleM13198a, str, bundleMo13173a);
            }
        }
        this.f17238b = false;
        return bundleM6976a;
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m18941c(String str) {
        C2282n[] c2282nArr;
        AbstractC6232n.m31003e(str, "key");
        m18942e();
        Bundle bundle = this.f17239c;
        if (bundle == null || !AbstractC2783c.m13176b(AbstractC2783c.m13175a(bundle), str)) {
            return null;
        }
        Bundle bundleM13178d = AbstractC2783c.m13178d(AbstractC2783c.m13175a(bundle), str);
        if (bundleM13178d == null) {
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
            bundleM13178d = AbstractC1496d.m6976a((C2282n[]) Arrays.copyOf(c2282nArr, c2282nArr.length));
            AbstractC2790j.m13198a(bundleM13178d);
        }
        AbstractC2790j.m13202e(AbstractC2790j.m13198a(bundle), str);
        if (AbstractC2783c.m13180f(AbstractC2783c.m13175a(bundle))) {
            this.f17239c = null;
        }
        return bundleM13178d;
    }

    /* JADX INFO: renamed from: e */
    public final void m18942e() {
        C2282n[] c2282nArr;
        if (this.f17238b) {
            return;
        }
        Bundle bundleM13184a = this.f17237a.m13184a("androidx.lifecycle.internal.SavedStateHandlesProvider");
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
        Bundle bundle = this.f17239c;
        if (bundle != null) {
            AbstractC2790j.m13199b(bundleM13198a, bundle);
        }
        if (bundleM13184a != null) {
            AbstractC2790j.m13199b(bundleM13198a, bundleM13184a);
        }
        this.f17239c = bundleM6976a;
        this.f17238b = true;
        m18939d();
    }
}
