package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4856o implements InterfaceC4883r, InterfaceC4847n {

    /* JADX INFO: renamed from: n */
    final Map f21494n = new HashMap();

    /* JADX INFO: renamed from: a */
    public final List m24678a() {
        return new ArrayList(this.f21494n.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return AbstractC4838m.m24664b(this.f21494n);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4856o) {
            return this.f21494n.equals(((C4856o) obj).f21494n);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        return Boolean.TRUE;
    }

    public final int hashCode() {
        return this.f21494n.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: l */
    public final InterfaceC4883r mo24545l(String str) {
        Map map = this.f21494n;
        return map.containsKey(str) ? (InterfaceC4883r) map.get(str) : InterfaceC4883r.f21544c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        C4856o c4856o = new C4856o();
        for (Map.Entry entry : this.f21494n.entrySet()) {
            if (entry.getValue() instanceof InterfaceC4847n) {
                c4856o.f21494n.put((String) entry.getKey(), (InterfaceC4883r) entry.getValue());
            } else {
                c4856o.f21494n.put((String) entry.getKey(), ((InterfaceC4883r) entry.getValue()).mo24546m());
            }
        }
        return c4856o;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: n */
    public final void mo24547n(String str, InterfaceC4883r interfaceC4883r) {
        if (interfaceC4883r == null) {
            this.f21494n.remove(str);
        } else {
            this.f21494n.put(str, interfaceC4883r);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        return "toString".equals(str) ? new C4919v(toString()) : AbstractC4838m.m24663a(this, new C4919v(str), c4676t1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4847n
    /* JADX INFO: renamed from: r */
    public final boolean mo24549r(String str) {
        return this.f21494n.containsKey(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        Map map = this.f21494n;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
