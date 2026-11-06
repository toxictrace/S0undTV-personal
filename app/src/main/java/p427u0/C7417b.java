package p427u0;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import p099L.AbstractC1496d;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p209X1.AbstractC2790j;
import p209X1.C2786f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p425t7.InterfaceC7401v;

/* JADX INFO: renamed from: u0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7417b {

    /* JADX INFO: renamed from: a */
    private final Map f32158a;

    /* JADX INFO: renamed from: b */
    private final Map f32159b;

    /* JADX INFO: renamed from: c */
    private final Map f32160c;

    /* JADX INFO: renamed from: d */
    private final Map f32161d;

    /* JADX INFO: renamed from: e */
    private final C2786f.b f32162e;

    public C7417b(Map map) {
        AbstractC6232n.m31003e(map, "initialState");
        this.f32158a = AbstractC2345G.m10936u(map);
        this.f32159b = new LinkedHashMap();
        this.f32160c = new LinkedHashMap();
        this.f32161d = new LinkedHashMap();
        this.f32162e = new C2786f.b() { // from class: u0.a
            @Override // p209X1.C2786f.b
            /* JADX INFO: renamed from: a */
            public final Bundle mo13173a() {
                return C7417b.m34935c(this.f32157a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Bundle m34935c(C7417b c7417b) {
        C2282n[] c2282nArr;
        for (Map.Entry entry : AbstractC2345G.m10934s(c7417b.f32161d).entrySet()) {
            c7417b.m34937d((String) entry.getKey(), ((InterfaceC7401v) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : AbstractC2345G.m10934s(c7417b.f32159b).entrySet()) {
            c7417b.m34937d((String) entry2.getKey(), ((C2786f.b) entry2.getValue()).mo13173a());
        }
        Map map = c7417b.f32158a;
        if (map.isEmpty()) {
            c2282nArr = new C2282n[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry3 : map.entrySet()) {
                arrayList.add(AbstractC2287s.m10704a((String) entry3.getKey(), entry3.getValue()));
            }
            c2282nArr = (C2282n[]) arrayList.toArray(new C2282n[0]);
        }
        Bundle bundleM6976a = AbstractC1496d.m6976a((C2282n[]) Arrays.copyOf(c2282nArr, c2282nArr.length));
        AbstractC2790j.m13198a(bundleM6976a);
        return bundleM6976a;
    }

    /* JADX INFO: renamed from: b */
    public final C2786f.b m34936b() {
        return this.f32162e;
    }

    /* JADX INFO: renamed from: d */
    public final void m34937d(String str, Object obj) {
        AbstractC6232n.m31003e(str, "key");
        this.f32158a.put(str, obj);
        InterfaceC7401v interfaceC7401v = (InterfaceC7401v) this.f32160c.get(str);
        if (interfaceC7401v != null) {
            interfaceC7401v.setValue(obj);
        }
        InterfaceC7401v interfaceC7401v2 = (InterfaceC7401v) this.f32161d.get(str);
        if (interfaceC7401v2 != null) {
            interfaceC7401v2.setValue(obj);
        }
    }

    public /* synthetic */ C7417b(Map map, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? AbstractC2345G.m10924i() : map);
    }
}
