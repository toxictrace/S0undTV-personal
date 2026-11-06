package p176T4;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C4912u1;
import com.google.firebase.analytics.connector.internal.AbstractC5584b;
import com.google.firebase.analytics.connector.internal.C5586d;
import com.google.firebase.analytics.connector.internal.C5588f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p149Q4.AbstractC2174b;
import p149Q4.C2178f;
import p239a4.AbstractC3261n;
import p349l4.C6574a;
import p358m4.AbstractC6638L;
import p358m4.AbstractC6662t;
import p414s5.AbstractC7246a;
import p414s5.InterfaceC7249d;

/* JADX INFO: renamed from: T4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2458b implements InterfaceC2457a {

    /* JADX INFO: renamed from: c */
    private static volatile InterfaceC2457a f10401c;

    /* JADX INFO: renamed from: a */
    final C6574a f10402a;

    /* JADX INFO: renamed from: b */
    final Map f10403b;

    /* JADX INFO: renamed from: T4.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC2457a.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f10404a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2458b f10405b;

        a(C2458b c2458b, String str) {
            this.f10404a = str;
            Objects.requireNonNull(c2458b);
            this.f10405b = c2458b;
        }
    }

    C2458b(C6574a c6574a) {
        AbstractC3261n.m14643j(c6574a);
        this.f10402a = c6574a;
        this.f10403b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC2457a m11559g(C2178f c2178f, Context context, InterfaceC7249d interfaceC7249d) {
        AbstractC3261n.m14643j(c2178f);
        AbstractC3261n.m14643j(context);
        AbstractC3261n.m14643j(interfaceC7249d);
        AbstractC3261n.m14643j(context.getApplicationContext());
        if (f10401c == null) {
            synchronized (C2458b.class) {
                try {
                    if (f10401c == null) {
                        Bundle bundle = new Bundle(1);
                        if (c2178f.m10312u()) {
                            interfaceC7249d.mo12407a(AbstractC2174b.class, ExecutorC2460d.f10407n, C2459c.f10406a);
                            bundle.putBoolean("dataCollectionDefaultEnabled", c2178f.m10311t());
                        }
                        f10401c = new C2458b(C4912u1.m24934o(context, bundle).m24951p());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10401c;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ void m11560h(AbstractC7246a abstractC7246a) {
        throw null;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m11561i(String str) {
        if (str.isEmpty()) {
            return false;
        }
        Map map = this.f10403b;
        return map.containsKey(str) && map.get(str) != null;
    }

    @Override // p176T4.InterfaceC2457a
    /* JADX INFO: renamed from: a */
    public InterfaceC2457a.a mo11552a(String str, InterfaceC2457a.b bVar) {
        Object c5588f;
        AbstractC3261n.m14643j(bVar);
        if (AbstractC5584b.m27786a(str) && !m11561i(str)) {
            C6574a c6574a = this.f10402a;
            if ("fiam".equals(str)) {
                c5588f = new C5586d(c6574a, bVar);
            } else {
                c5588f = "clx".equals(str) ? new C5588f(c6574a, bVar) : null;
            }
            if (c5588f != null) {
                this.f10403b.put(str, c5588f);
                return new a(this, str);
            }
        }
        return null;
    }

    @Override // p176T4.InterfaceC2457a
    /* JADX INFO: renamed from: b */
    public Map mo11553b(boolean z8) {
        return this.f10402a.m32041d(null, null, z8);
    }

    @Override // p176T4.InterfaceC2457a
    /* JADX INFO: renamed from: c */
    public void mo11554c(InterfaceC2457a.c cVar) {
        String str;
        int i8 = AbstractC5584b.f24181g;
        if (cVar == null || (str = cVar.f10386a) == null || str.isEmpty()) {
            return;
        }
        Object obj = cVar.f10388c;
        if ((obj == null || AbstractC6638L.m32162b(obj) != null) && AbstractC5584b.m27786a(str) && AbstractC5584b.m27789d(str, cVar.f10387b)) {
            String str2 = cVar.f10396k;
            if (str2 == null || (AbstractC5584b.m27787b(str2, cVar.f10397l) && AbstractC5584b.m27790e(str, cVar.f10396k, cVar.f10397l))) {
                String str3 = cVar.f10393h;
                if (str3 == null || (AbstractC5584b.m27787b(str3, cVar.f10394i) && AbstractC5584b.m27790e(str, cVar.f10393h, cVar.f10394i))) {
                    String str4 = cVar.f10391f;
                    if (str4 == null || (AbstractC5584b.m27787b(str4, cVar.f10392g) && AbstractC5584b.m27790e(str, cVar.f10391f, cVar.f10392g))) {
                        C6574a c6574a = this.f10402a;
                        Bundle bundle = new Bundle();
                        String str5 = cVar.f10386a;
                        if (str5 != null) {
                            bundle.putString("origin", str5);
                        }
                        String str6 = cVar.f10387b;
                        if (str6 != null) {
                            bundle.putString("name", str6);
                        }
                        Object obj2 = cVar.f10388c;
                        if (obj2 != null) {
                            AbstractC6662t.m32174a(bundle, obj2);
                        }
                        String str7 = cVar.f10389d;
                        if (str7 != null) {
                            bundle.putString("trigger_event_name", str7);
                        }
                        bundle.putLong("trigger_timeout", cVar.f10390e);
                        String str8 = cVar.f10391f;
                        if (str8 != null) {
                            bundle.putString("timed_out_event_name", str8);
                        }
                        Bundle bundle2 = cVar.f10392g;
                        if (bundle2 != null) {
                            bundle.putBundle("timed_out_event_params", bundle2);
                        }
                        String str9 = cVar.f10393h;
                        if (str9 != null) {
                            bundle.putString("triggered_event_name", str9);
                        }
                        Bundle bundle3 = cVar.f10394i;
                        if (bundle3 != null) {
                            bundle.putBundle("triggered_event_params", bundle3);
                        }
                        bundle.putLong("time_to_live", cVar.f10395j);
                        String str10 = cVar.f10396k;
                        if (str10 != null) {
                            bundle.putString("expired_event_name", str10);
                        }
                        Bundle bundle4 = cVar.f10397l;
                        if (bundle4 != null) {
                            bundle.putBundle("expired_event_params", bundle4);
                        }
                        bundle.putLong("creation_timestamp", cVar.f10398m);
                        bundle.putBoolean("active", cVar.f10399n);
                        bundle.putLong("triggered_timestamp", cVar.f10400o);
                        c6574a.m32044g(bundle);
                    }
                }
            }
        }
    }

    @Override // p176T4.InterfaceC2457a
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || AbstractC5584b.m27787b(str2, bundle)) {
            this.f10402a.m32038a(str, str2, bundle);
        }
    }

    @Override // p176T4.InterfaceC2457a
    /* JADX INFO: renamed from: d */
    public void mo11555d(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (AbstractC5584b.m27786a(str) && AbstractC5584b.m27787b(str2, bundle) && AbstractC5584b.m27790e(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f10402a.m32042e(str, str2, bundle);
        }
    }

    @Override // p176T4.InterfaceC2457a
    /* JADX INFO: renamed from: e */
    public int mo11556e(String str) {
        return this.f10402a.m32040c(str);
    }

    @Override // p176T4.InterfaceC2457a
    /* JADX INFO: renamed from: f */
    public List mo11557f(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f10402a.m32039b(str, str2)) {
            int i8 = AbstractC5584b.f24181g;
            AbstractC3261n.m14643j(bundle);
            InterfaceC2457a.c cVar = new InterfaceC2457a.c();
            cVar.f10386a = (String) AbstractC3261n.m14643j((String) AbstractC6662t.m32175b(bundle, "origin", String.class, null));
            cVar.f10387b = (String) AbstractC3261n.m14643j((String) AbstractC6662t.m32175b(bundle, "name", String.class, null));
            cVar.f10388c = AbstractC6662t.m32175b(bundle, "value", Object.class, null);
            cVar.f10389d = (String) AbstractC6662t.m32175b(bundle, "trigger_event_name", String.class, null);
            cVar.f10390e = ((Long) AbstractC6662t.m32175b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            cVar.f10391f = (String) AbstractC6662t.m32175b(bundle, "timed_out_event_name", String.class, null);
            cVar.f10392g = (Bundle) AbstractC6662t.m32175b(bundle, "timed_out_event_params", Bundle.class, null);
            cVar.f10393h = (String) AbstractC6662t.m32175b(bundle, "triggered_event_name", String.class, null);
            cVar.f10394i = (Bundle) AbstractC6662t.m32175b(bundle, "triggered_event_params", Bundle.class, null);
            cVar.f10395j = ((Long) AbstractC6662t.m32175b(bundle, "time_to_live", Long.class, 0L)).longValue();
            cVar.f10396k = (String) AbstractC6662t.m32175b(bundle, "expired_event_name", String.class, null);
            cVar.f10397l = (Bundle) AbstractC6662t.m32175b(bundle, "expired_event_params", Bundle.class, null);
            cVar.f10399n = ((Boolean) AbstractC6662t.m32175b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.f10398m = ((Long) AbstractC6662t.m32175b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            cVar.f10400o = ((Long) AbstractC6662t.m32175b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
