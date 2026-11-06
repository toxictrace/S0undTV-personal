package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.V2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4693V2 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4883r m24043a(Object obj) {
        if (obj == null) {
            return InterfaceC4883r.f21545d;
        }
        if (obj instanceof String) {
            return new C4919v((String) obj);
        }
        if (obj instanceof Double) {
            return new C4811j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C4811j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C4811j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C4784g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C4775f c4775f = new C4775f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c4775f.m24555z(c4775f.m24552w(), m24043a(it.next()));
            }
            return c4775f;
        }
        C4856o c4856o = new C4856o();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC4883r interfaceC4883rM24043a = m24043a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c4856o.mo24547n((String) string, interfaceC4883rM24043a);
            }
        }
        return c4856o;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4883r m24044b(C4517B3 c4517b3) {
        if (c4517b3 == null) {
            return InterfaceC4883r.f21544c;
        }
        int iM23554O = c4517b3.m23554O() - 1;
        if (iM23554O == 1) {
            return c4517b3.m23548H() ? new C4919v(c4517b3.m23549I()) : InterfaceC4883r.f21551j;
        }
        if (iM23554O == 2) {
            return c4517b3.m23552L() ? new C4811j(Double.valueOf(c4517b3.m23553M())) : new C4811j(null);
        }
        if (iM23554O == 3) {
            return c4517b3.m23550J() ? new C4784g(Boolean.valueOf(c4517b3.m23551K())) : new C4784g(null);
        }
        if (iM23554O != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listM23546F = c4517b3.m23546F();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM23546F.iterator();
        while (it.hasNext()) {
            arrayList.add(m24044b((C4517B3) it.next()));
        }
        return new C4892s(c4517b3.m23547G(), arrayList);
    }
}
