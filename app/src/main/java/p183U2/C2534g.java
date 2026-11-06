package p183U2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: U2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2534g {

    /* JADX INFO: renamed from: a */
    private final a f10792a = new a();

    /* JADX INFO: renamed from: b */
    private final Map f10793b = new HashMap();

    /* JADX INFO: renamed from: U2.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        final Object f10794a;

        /* JADX INFO: renamed from: b */
        private List f10795b;

        /* JADX INFO: renamed from: c */
        a f10796c;

        /* JADX INFO: renamed from: d */
        a f10797d;

        a() {
            this(null);
        }

        /* JADX INFO: renamed from: a */
        public void m12074a(Object obj) {
            if (this.f10795b == null) {
                this.f10795b = new ArrayList();
            }
            this.f10795b.add(obj);
        }

        /* JADX INFO: renamed from: b */
        public Object m12075b() {
            int iM12076c = m12076c();
            if (iM12076c > 0) {
                return this.f10795b.remove(iM12076c - 1);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public int m12076c() {
            List list = this.f10795b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        a(Object obj) {
            this.f10797d = this;
            this.f10796c = this;
            this.f10794a = obj;
        }
    }

    C2534g() {
    }

    /* JADX INFO: renamed from: b */
    private void m12067b(a aVar) {
        m12069e(aVar);
        a aVar2 = this.f10792a;
        aVar.f10797d = aVar2;
        aVar.f10796c = aVar2.f10796c;
        m12070g(aVar);
    }

    /* JADX INFO: renamed from: c */
    private void m12068c(a aVar) {
        m12069e(aVar);
        a aVar2 = this.f10792a;
        aVar.f10797d = aVar2.f10797d;
        aVar.f10796c = aVar2;
        m12070g(aVar);
    }

    /* JADX INFO: renamed from: e */
    private static void m12069e(a aVar) {
        a aVar2 = aVar.f10797d;
        aVar2.f10796c = aVar.f10796c;
        aVar.f10796c.f10797d = aVar2;
    }

    /* JADX INFO: renamed from: g */
    private static void m12070g(a aVar) {
        aVar.f10796c.f10797d = aVar;
        aVar.f10797d.f10796c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public Object m12071a(InterfaceC2539l interfaceC2539l) {
        a aVar = (a) this.f10793b.get(interfaceC2539l);
        if (aVar == null) {
            aVar = new a(interfaceC2539l);
            this.f10793b.put(interfaceC2539l, aVar);
        } else {
            interfaceC2539l.mo12090a();
        }
        m12067b(aVar);
        return aVar.m12075b();
    }

    /* JADX INFO: renamed from: d */
    public void m12072d(InterfaceC2539l interfaceC2539l, Object obj) {
        a aVar = (a) this.f10793b.get(interfaceC2539l);
        if (aVar == null) {
            aVar = new a(interfaceC2539l);
            m12068c(aVar);
            this.f10793b.put(interfaceC2539l, aVar);
        } else {
            interfaceC2539l.mo12090a();
        }
        aVar.m12074a(obj);
    }

    /* JADX INFO: renamed from: f */
    public Object m12073f() {
        for (a aVar = this.f10792a.f10797d; !aVar.equals(this.f10792a); aVar = aVar.f10797d) {
            Object objM12075b = aVar.m12075b();
            if (objM12075b != null) {
                return objM12075b;
            }
            m12069e(aVar);
            this.f10793b.remove(aVar.f10794a);
            ((InterfaceC2539l) aVar.f10794a).mo12090a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f10792a.f10796c;
        boolean z8 = false;
        while (!aVar.equals(this.f10792a)) {
            sb.append('{');
            sb.append(aVar.f10794a);
            sb.append(':');
            sb.append(aVar.m12076c());
            sb.append("}, ");
            aVar = aVar.f10796c;
            z8 = true;
        }
        if (z8) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
