package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.T1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4676T1 {

    /* JADX INFO: renamed from: a */
    public final C4676T1 f21172a;

    /* JADX INFO: renamed from: b */
    final C4955z f21173b;

    /* JADX INFO: renamed from: c */
    final Map f21174c = new HashMap();

    /* JADX INFO: renamed from: d */
    final Map f21175d = new HashMap();

    public C4676T1(C4676T1 c4676t1, C4955z c4955z) {
        this.f21172a = c4676t1;
        this.f21173b = c4955z;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4883r m23996a(InterfaceC4883r interfaceC4883r) {
        return this.f21173b.m25108b(this, interfaceC4883r);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC4883r m23997b(C4775f c4775f) {
        InterfaceC4883r interfaceC4883rM25108b = InterfaceC4883r.f21544c;
        Iterator itM24551v = c4775f.m24551v();
        while (itM24551v.hasNext()) {
            interfaceC4883rM25108b = this.f21173b.m25108b(this, c4775f.m24554y(((Integer) itM24551v.next()).intValue()));
            if (interfaceC4883rM25108b instanceof C4793h) {
                break;
            }
        }
        return interfaceC4883rM25108b;
    }

    /* JADX INFO: renamed from: c */
    public final C4676T1 m23998c() {
        return new C4676T1(this, this.f21173b);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m23999d(String str) {
        if (this.f21174c.containsKey(str)) {
            return true;
        }
        C4676T1 c4676t1 = this.f21172a;
        if (c4676t1 != null) {
            return c4676t1.m23999d(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m24000e(String str, InterfaceC4883r interfaceC4883r) {
        C4676T1 c4676t1;
        Map map = this.f21174c;
        if (!map.containsKey(str) && (c4676t1 = this.f21172a) != null && c4676t1.m23999d(str)) {
            c4676t1.m24000e(str, interfaceC4883r);
        } else {
            if (this.f21175d.containsKey(str)) {
                return;
            }
            if (interfaceC4883r == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC4883r);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24001f(String str, InterfaceC4883r interfaceC4883r) {
        if (this.f21175d.containsKey(str)) {
            return;
        }
        if (interfaceC4883r == null) {
            this.f21174c.remove(str);
        } else {
            this.f21174c.put(str, interfaceC4883r);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24002g(String str, InterfaceC4883r interfaceC4883r) {
        m24001f(str, interfaceC4883r);
        this.f21175d.put(str, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC4883r m24003h(String str) {
        Map map = this.f21174c;
        if (map.containsKey(str)) {
            return (InterfaceC4883r) map.get(str);
        }
        C4676T1 c4676t1 = this.f21172a;
        if (c4676t1 != null) {
            return c4676t1.m24003h(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }
}
