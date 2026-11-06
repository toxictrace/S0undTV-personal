package p200W1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2351M;
import p169S6.AbstractC2370p;
import p196V6.AbstractC2639a;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p275d7.AbstractC5886a;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: W1.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2677m {

    /* JADX INFO: renamed from: a */
    private static final String[] f11244a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: renamed from: W1.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC2639a.m12416a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* JADX INFO: renamed from: W1.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC2639a.m12416a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m12620a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        AbstractC6232n.m31002d(upperCase, "toUpperCase(...)");
        if (AbstractC6817n.m32523T(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (AbstractC6817n.m32523T(upperCase, "CHAR", false, 2, null) || AbstractC6817n.m32523T(upperCase, "CLOB", false, 2, null) || AbstractC6817n.m32523T(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (AbstractC6817n.m32523T(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (AbstractC6817n.m32523T(upperCase, "REAL", false, 2, null) || AbstractC6817n.m32523T(upperCase, "FLOA", false, 2, null) || AbstractC6817n.m32523T(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    /* JADX INFO: renamed from: b */
    private static final Map m12621b(InterfaceC3041b interfaceC3041b, String str) throws Exception {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("PRAGMA table_info(`" + str + "`)");
        try {
            if (!interfaceC3044eMo11331b1.mo11340U0()) {
                Map mapI = AbstractC2345G.m10924i();
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
                return mapI;
            }
            int iM12613a = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "name");
            int iM12613a2 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "type");
            int iM12613a3 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "notnull");
            int iM12613a4 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "pk");
            int iM12613a5 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "dflt_value");
            Map mapC = AbstractC2345G.m10918c();
            do {
                String strMo11345x0 = interfaceC3044eMo11331b1.mo11345x0(iM12613a);
                mapC.put(strMo11345x0, new C2678n.a(strMo11345x0, interfaceC3044eMo11331b1.mo11345x0(iM12613a2), interfaceC3044eMo11331b1.getLong(iM12613a3) != 0, (int) interfaceC3044eMo11331b1.getLong(iM12613a4), interfaceC3044eMo11331b1.isNull(iM12613a5) ? null : interfaceC3044eMo11331b1.mo11345x0(iM12613a5), 2));
            } while (interfaceC3044eMo11331b1.mo11340U0());
            Map mapB = AbstractC2345G.m10917b(mapC);
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return mapB;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static final List m12622c(InterfaceC3044e interfaceC3044e) {
        int iM12613a = AbstractC2674j.m12613a(interfaceC3044e, "id");
        int iM12613a2 = AbstractC2674j.m12613a(interfaceC3044e, "seq");
        int iM12613a3 = AbstractC2674j.m12613a(interfaceC3044e, "from");
        int iM12613a4 = AbstractC2674j.m12613a(interfaceC3044e, "to");
        List listC = AbstractC2370p.m11029c();
        while (interfaceC3044e.mo11340U0()) {
            listC.add(new C2670f((int) interfaceC3044e.getLong(iM12613a), (int) interfaceC3044e.getLong(iM12613a2), interfaceC3044e.mo11345x0(iM12613a3), interfaceC3044e.mo11345x0(iM12613a4)));
        }
        return AbstractC2370p.m11084f0(AbstractC2370p.m11027a(listC));
    }

    /* JADX INFO: renamed from: d */
    private static final Set m12623d(InterfaceC3041b interfaceC3041b, String str) throws Exception {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iM12613a = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "id");
            int iM12613a2 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "seq");
            int iM12613a3 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "table");
            int iM12613a4 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "on_delete");
            int iM12613a5 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "on_update");
            List listM12622c = m12622c(interfaceC3044eMo11331b1);
            interfaceC3044eMo11331b1.reset();
            Set setB = AbstractC2351M.m10938b();
            while (interfaceC3044eMo11331b1.mo11340U0()) {
                if (interfaceC3044eMo11331b1.getLong(iM12613a2) == 0) {
                    int i8 = (int) interfaceC3044eMo11331b1.getLong(iM12613a);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listM12622c) {
                        if (((C2670f) obj).m12604i() == i8) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList3.get(i9);
                        i9++;
                        C2670f c2670f = (C2670f) obj2;
                        arrayList.add(c2670f.m12603f());
                        arrayList2.add(c2670f.m12605j());
                    }
                    setB.add(new C2678n.c(interfaceC3044eMo11331b1.mo11345x0(iM12613a3), interfaceC3044eMo11331b1.mo11345x0(iM12613a4), interfaceC3044eMo11331b1.mo11345x0(iM12613a5), arrayList, arrayList2));
                }
            }
            Set setA = AbstractC2351M.m10937a(setB);
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return setA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static final C2678n.d m12624e(InterfaceC3041b interfaceC3041b, String str, boolean z8) throws Exception {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iM12613a = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "seqno");
            int iM12613a2 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "cid");
            int iM12613a3 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "name");
            int iM12613a4 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "desc");
            if (iM12613a != -1 && iM12613a2 != -1 && iM12613a3 != -1 && iM12613a4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (interfaceC3044eMo11331b1.mo11340U0()) {
                    if (((int) interfaceC3044eMo11331b1.getLong(iM12613a2)) >= 0) {
                        int i8 = (int) interfaceC3044eMo11331b1.getLong(iM12613a);
                        String strMo11345x0 = interfaceC3044eMo11331b1.mo11345x0(iM12613a3);
                        String str2 = interfaceC3044eMo11331b1.getLong(iM12613a4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i8), strMo11345x0);
                        linkedHashMap2.put(Integer.valueOf(i8), str2);
                    }
                }
                List listG0 = AbstractC2370p.m11085g0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(listG0, 10));
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listK0 = AbstractC2370p.m11089k0(arrayList);
                List listG1 = AbstractC2370p.m11085g0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(listG1, 10));
                Iterator it2 = listG1.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                C2678n.d dVar = new C2678n.d(str, z8, listK0, AbstractC2370p.m11089k0(arrayList2));
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
                return dVar;
            }
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static final Set m12625f(InterfaceC3041b interfaceC3041b, String str) throws Exception {
        InterfaceC3044e interfaceC3044eMo11331b1 = interfaceC3041b.mo11331b1("PRAGMA index_list(`" + str + "`)");
        try {
            int iM12613a = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "name");
            int iM12613a2 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "origin");
            int iM12613a3 = AbstractC2674j.m12613a(interfaceC3044eMo11331b1, "unique");
            if (iM12613a != -1 && iM12613a2 != -1 && iM12613a3 != -1) {
                Set setB = AbstractC2351M.m10938b();
                while (interfaceC3044eMo11331b1.mo11340U0()) {
                    if (AbstractC6232n.m30999a("c", interfaceC3044eMo11331b1.mo11345x0(iM12613a2))) {
                        C2678n.d dVarM12624e = m12624e(interfaceC3041b, interfaceC3044eMo11331b1.mo11345x0(iM12613a), interfaceC3044eMo11331b1.getLong(iM12613a3) == 1);
                        if (dVarM12624e == null) {
                            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
                            return null;
                        }
                        setB.add(dVarM12624e);
                    }
                }
                Set setA = AbstractC2351M.m10937a(setB);
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
                return setA;
            }
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static final C2678n m12626g(InterfaceC3041b interfaceC3041b, String str) {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        AbstractC6232n.m31003e(str, "tableName");
        return new C2678n(str, m12621b(interfaceC3041b, str), m12623d(interfaceC3041b, str), m12625f(interfaceC3041b, str));
    }
}
