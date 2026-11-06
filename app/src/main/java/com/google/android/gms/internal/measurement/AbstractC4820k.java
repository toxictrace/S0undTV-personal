package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4820k implements InterfaceC4883r, InterfaceC4847n {

    /* JADX INFO: renamed from: n */
    protected final String f21445n;

    /* JADX INFO: renamed from: o */
    protected final Map f21446o = new HashMap();

    public AbstractC4820k(String str) {
        this.f21445n = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC4883r mo23789a(C4676T1 c4676t1, List list);

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        return this.f21445n;
    }

    /* JADX INFO: renamed from: c */
    public final String m24655c() {
        return this.f21445n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return AbstractC4838m.m24664b(this.f21446o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC4820k)) {
            return false;
        }
        AbstractC4820k abstractC4820k = (AbstractC4820k) obj;
        String str = this.f21445n;
        if (str != null) {
            return str.equals(abstractC4820k.f21445n);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        String str = this.f21445n;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: l */
    public final InterfaceC4883r mo24545l(String str) {
        Map map = this.f21446o;
        return map.containsKey(str) ? (InterfaceC4883r) map.get(str) : InterfaceC4883r.f21544c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: n */
    public final void mo24547n(String str, InterfaceC4883r interfaceC4883r) {
        if (interfaceC4883r == null) {
            this.f21446o.remove(str);
        } else {
            this.f21446o.put(str, interfaceC4883r);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        return "toString".equals(str) ? new C4919v(this.f21445n) : AbstractC4838m.m24663a(this, new C4919v(str), c4676t1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: r */
    public final boolean mo24549r(String str) {
        return this.f21446o.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public InterfaceC4883r mo24546m() {
        return this;
    }
}
