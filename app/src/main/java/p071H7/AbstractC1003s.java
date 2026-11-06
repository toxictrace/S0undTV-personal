package p071H7;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p035D7.AbstractC0370f;
import p035D7.AbstractC0371g;
import p035D7.InterfaceC0368d;
import p062G7.AbstractC0739b;
import p062G7.AbstractC0745h;
import p062G7.InterfaceC0743f;
import p062G7.InterfaceC0744g;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1003s {

    /* JADX INFO: renamed from: a */
    private static final C0995k.a f3936a = new C0995k.a();

    /* JADX INFO: renamed from: b */
    private static final C0995k.a f3937b = new C0995k.a();

    /* JADX INFO: renamed from: b */
    private static final Map m4358b(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM4360d = m4360d(abstractC0739b, interfaceC0368d);
        m4366j(interfaceC0368d, abstractC0739b);
        int iMo1628f = interfaceC0368d.mo1628f();
        for (int i8 = 0; i8 < iMo1628f; i8++) {
            List listMo1631i = interfaceC0368d.mo1631i(i8);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo1631i) {
                if (obj instanceof InterfaceC0743f) {
                    arrayList.add(obj);
                }
            }
            InterfaceC0743f interfaceC0743f = (InterfaceC0743f) AbstractC2370p.m11083e0(arrayList);
            if (interfaceC0743f != null && (strArrNames = interfaceC0743f.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zM4360d) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        AbstractC6232n.m31002d(lowerCase2, "toLowerCase(...)");
                    }
                    m4359c(linkedHashMap, interfaceC0368d, lowerCase2, i8);
                }
            }
            if (zM4360d) {
                lowerCase = interfaceC0368d.mo1629g(i8).toLowerCase(Locale.ROOT);
                AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                m4359c(linkedHashMap, interfaceC0368d, lowerCase, i8);
            }
        }
        return linkedHashMap.isEmpty() ? AbstractC2345G.m10924i() : linkedHashMap;
    }

    /* JADX INFO: renamed from: c */
    private static final void m4359c(Map map, InterfaceC0368d interfaceC0368d, String str, int i8) {
        String str2 = AbstractC6232n.m30999a(interfaceC0368d.mo1627e(), AbstractC0370f.b.f1428a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i8));
            return;
        }
        throw new C1000p("The suggested name '" + str + "' for " + str2 + ' ' + interfaceC0368d.mo1629g(i8) + " is already one of the names for " + str2 + ' ' + interfaceC0368d.mo1629g(((Number) AbstractC2345G.m10925j(map, str)).intValue()) + " in " + interfaceC0368d);
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m4360d(AbstractC0739b abstractC0739b, InterfaceC0368d interfaceC0368d) {
        return abstractC0739b.m3487c().m3497h() && AbstractC6232n.m30999a(interfaceC0368d.mo1627e(), AbstractC0370f.b.f1428a);
    }

    /* JADX INFO: renamed from: e */
    public static final Map m4361e(final AbstractC0739b abstractC0739b, final InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(abstractC0739b, "<this>");
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        return (Map) AbstractC0745h.m3508a(abstractC0739b).m4337b(interfaceC0368d, f3936a, new InterfaceC6112a() { // from class: H7.r
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return AbstractC1003s.m4362f(interfaceC0368d, abstractC0739b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Map m4362f(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b) {
        return m4358b(interfaceC0368d, abstractC0739b);
    }

    /* JADX INFO: renamed from: g */
    public static final String m4363g(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b, int i8) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        m4366j(interfaceC0368d, abstractC0739b);
        return interfaceC0368d.mo1629g(i8);
    }

    /* JADX INFO: renamed from: h */
    public static final int m4364h(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b, String str) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        AbstractC6232n.m31003e(str, "name");
        if (m4360d(abstractC0739b, interfaceC0368d)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            AbstractC6232n.m31002d(lowerCase, "toLowerCase(...)");
            return m4365i(interfaceC0368d, abstractC0739b, lowerCase);
        }
        m4366j(interfaceC0368d, abstractC0739b);
        int iMo1626d = interfaceC0368d.mo1626d(str);
        return (iMo1626d == -3 && abstractC0739b.m3487c().m3504o()) ? m4365i(interfaceC0368d, abstractC0739b, str) : iMo1626d;
    }

    /* JADX INFO: renamed from: i */
    private static final int m4365i(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b, String str) {
        Integer num = (Integer) m4361e(abstractC0739b, interfaceC0368d).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC0744g m4366j(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        if (AbstractC6232n.m30999a(interfaceC0368d.mo1627e(), AbstractC0371g.a.f1429a)) {
            abstractC0739b.m3487c().m3501l();
        }
        return null;
    }
}
