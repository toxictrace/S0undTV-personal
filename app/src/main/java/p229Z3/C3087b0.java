package p229Z3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import p331j4.HandlerC6480f;
import p408s.C7161a;

/* JADX INFO: renamed from: Z3.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3087b0 {

    /* JADX INFO: renamed from: a */
    private final Map f12780a = Collections.synchronizedMap(new C7161a());

    /* JADX INFO: renamed from: b */
    private int f12781b = 0;

    /* JADX INFO: renamed from: c */
    private Bundle f12782c;

    C3087b0() {
    }

    /* JADX INFO: renamed from: c */
    final AbstractC3093g m14099c(String str, Class cls) {
        return (AbstractC3093g) cls.cast(this.f12780a.get(str));
    }

    /* JADX INFO: renamed from: d */
    final void m14100d(String str, AbstractC3093g abstractC3093g) {
        if (this.f12780a.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f12780a.put(str, abstractC3093g);
        if (this.f12781b > 0) {
            new HandlerC6480f(Looper.getMainLooper()).post(new RunnableC3085a0(this, abstractC3093g, str));
        }
    }

    /* JADX INFO: renamed from: e */
    final void m14101e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f12780a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3093g) it.next()).m14160a(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* JADX INFO: renamed from: f */
    final void m14102f(int i8, int i9, Intent intent) {
        Iterator it = this.f12780a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3093g) it.next()).mo14082e(i8, i9, intent);
        }
    }

    /* JADX INFO: renamed from: g */
    final void m14103g(Bundle bundle) {
        this.f12781b = 1;
        this.f12782c = bundle;
        for (Map.Entry entry : this.f12780a.entrySet()) {
            ((AbstractC3093g) entry.getValue()).mo14083f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* JADX INFO: renamed from: h */
    final void m14104h() {
        this.f12781b = 5;
        Iterator it = this.f12780a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3093g) it.next()).m14162g();
        }
    }

    /* JADX INFO: renamed from: i */
    final void m14105i() {
        this.f12781b = 3;
        Iterator it = this.f12780a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3093g) it.next()).mo14163h();
        }
    }

    /* JADX INFO: renamed from: j */
    final void m14106j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f12780a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((AbstractC3093g) entry.getValue()).mo14084i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    /* JADX INFO: renamed from: k */
    final void m14107k() {
        this.f12781b = 2;
        Iterator it = this.f12780a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3093g) it.next()).mo14085j();
        }
    }

    /* JADX INFO: renamed from: l */
    final void m14108l() {
        this.f12781b = 4;
        Iterator it = this.f12780a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3093g) it.next()).mo14086k();
        }
    }
}
