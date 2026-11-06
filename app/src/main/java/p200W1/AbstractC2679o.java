package p200W1;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import p169S6.AbstractC2370p;
import p196V6.AbstractC2639a;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: W1.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2679o {

    /* JADX INFO: renamed from: W1.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC2639a.m12416a(((C2678n.a) obj).f11251a, ((C2678n.a) obj2).f11251a);
        }
    }

    /* JADX INFO: renamed from: W1.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC2639a.m12416a(((C2678n.d) obj).f11264a, ((C2678n.d) obj2).f11264a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static final boolean m12632a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < str.length()) {
            char cCharAt = str.charAt(i8);
            int i11 = i10 + 1;
            if (i10 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i9++;
            } else if (cCharAt == ')' && (i9 = i9 - 1) == 0 && i10 != str.length() - 1) {
                return false;
            }
            i8++;
            i10 = i11;
        }
        return i9 == 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m12633b(String str, String str2) {
        AbstractC6232n.m31003e(str, "current");
        if (AbstractC6232n.m30999a(str, str2)) {
            return true;
        }
        if (!m12632a(str)) {
            return false;
        }
        String strSubstring = str.substring(1, str.length() - 1);
        AbstractC6232n.m31002d(strSubstring, "substring(...)");
        return AbstractC6232n.m30999a(AbstractC6817n.m32532X0(strSubstring).toString(), str2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m12634c(C2678n.a aVar, Object obj) {
        AbstractC6232n.m31003e(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof C2678n.a)) {
            return false;
        }
        C2678n.a aVar2 = (C2678n.a) obj;
        if (aVar.m12629a() != aVar2.m12629a() || !AbstractC6232n.m30999a(aVar.f11251a, aVar2.f11251a) || aVar.f11253c != aVar2.f11253c) {
            return false;
        }
        String str = aVar.f11255e;
        String str2 = aVar2.f11255e;
        if (aVar.f11256f == 1 && aVar2.f11256f == 2 && str != null && !m12633b(str, str2)) {
            return false;
        }
        if (aVar.f11256f == 2 && aVar2.f11256f == 1 && str2 != null && !m12633b(str2, str)) {
            return false;
        }
        int i8 = aVar.f11256f;
        return (i8 == 0 || i8 != aVar2.f11256f || (str == null ? str2 == null : m12633b(str, str2))) && aVar.f11257g == aVar2.f11257g;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m12635d(C2678n.c cVar, Object obj) {
        AbstractC6232n.m31003e(cVar, "<this>");
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof C2678n.c)) {
            return false;
        }
        C2678n.c cVar2 = (C2678n.c) obj;
        if (AbstractC6232n.m30999a(cVar.f11258a, cVar2.f11258a) && AbstractC6232n.m30999a(cVar.f11259b, cVar2.f11259b) && AbstractC6232n.m30999a(cVar.f11260c, cVar2.f11260c) && AbstractC6232n.m30999a(cVar.f11261d, cVar2.f11261d)) {
            return AbstractC6232n.m30999a(cVar.f11262e, cVar2.f11262e);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m12636e(C2678n.d dVar, Object obj) {
        AbstractC6232n.m31003e(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof C2678n.d)) {
            return false;
        }
        C2678n.d dVar2 = (C2678n.d) obj;
        if (dVar.f11265b == dVar2.f11265b && AbstractC6232n.m30999a(dVar.f11266c, dVar2.f11266c) && AbstractC6232n.m30999a(dVar.f11267d, dVar2.f11267d)) {
            return AbstractC6817n.m32633N(dVar.f11264a, "index_", false, 2, null) ? AbstractC6817n.m32633N(dVar2.f11264a, "index_", false, 2, null) : AbstractC6232n.m30999a(dVar.f11264a, dVar2.f11264a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m12637f(C2678n c2678n, Object obj) {
        Set set;
        AbstractC6232n.m31003e(c2678n, "<this>");
        if (c2678n == obj) {
            return true;
        }
        if (!(obj instanceof C2678n)) {
            return false;
        }
        C2678n c2678n2 = (C2678n) obj;
        if (!AbstractC6232n.m30999a(c2678n.f11246a, c2678n2.f11246a) || !AbstractC6232n.m30999a(c2678n.f11247b, c2678n2.f11247b) || !AbstractC6232n.m30999a(c2678n.f11248c, c2678n2.f11248c)) {
            return false;
        }
        Set set2 = c2678n.f11249d;
        if (set2 == null || (set = c2678n2.f11249d) == null) {
            return true;
        }
        return AbstractC6232n.m30999a(set2, set);
    }

    /* JADX INFO: renamed from: g */
    public static final String m12638g(Collection collection) {
        AbstractC6232n.m31003e(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return AbstractC6817n.m32607j(AbstractC2370p.m11073U(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    /* JADX INFO: renamed from: h */
    public static final int m12639h(C2678n.a aVar) {
        AbstractC6232n.m31003e(aVar, "<this>");
        return (((((aVar.f11251a.hashCode() * 31) + aVar.f11257g) * 31) + (aVar.f11253c ? 1231 : 1237)) * 31) + aVar.f11254d;
    }

    /* JADX INFO: renamed from: i */
    public static final int m12640i(C2678n.c cVar) {
        AbstractC6232n.m31003e(cVar, "<this>");
        return (((((((cVar.f11258a.hashCode() * 31) + cVar.f11259b.hashCode()) * 31) + cVar.f11260c.hashCode()) * 31) + cVar.f11261d.hashCode()) * 31) + cVar.f11262e.hashCode();
    }

    /* JADX INFO: renamed from: j */
    public static final int m12641j(C2678n.d dVar) {
        AbstractC6232n.m31003e(dVar, "<this>");
        return ((((((AbstractC6817n.m32633N(dVar.f11264a, "index_", false, 2, null) ? -1184239155 : dVar.f11264a.hashCode()) * 31) + (dVar.f11265b ? 1 : 0)) * 31) + dVar.f11266c.hashCode()) * 31) + dVar.f11267d.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public static final int m12642k(C2678n c2678n) {
        AbstractC6232n.m31003e(c2678n, "<this>");
        return (((c2678n.f11246a.hashCode() * 31) + c2678n.f11247b.hashCode()) * 31) + c2678n.f11248c.hashCode();
    }

    /* JADX INFO: renamed from: l */
    private static final String m12643l(Collection collection) {
        return AbstractC6817n.m32607j(AbstractC2370p.m11073U(collection, ",", null, null, 0, null, null, 62, null), null, 1, null) + AbstractC6817n.m32607j(" }", null, 1, null);
    }

    /* JADX INFO: renamed from: m */
    private static final String m12644m(Collection collection) {
        return AbstractC6817n.m32607j(AbstractC2370p.m11073U(collection, ",", null, null, 0, null, null, 62, null), null, 1, null) + AbstractC6817n.m32607j("},", null, 1, null);
    }

    /* JADX INFO: renamed from: n */
    public static final String m12645n(C2678n.a aVar) {
        AbstractC6232n.m31003e(aVar, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |Column {\n            |   name = '");
        sb.append(aVar.f11251a);
        sb.append("',\n            |   type = '");
        sb.append(aVar.f11252b);
        sb.append("',\n            |   affinity = '");
        sb.append(aVar.f11257g);
        sb.append("',\n            |   notNull = '");
        sb.append(aVar.f11253c);
        sb.append("',\n            |   primaryKeyPosition = '");
        sb.append(aVar.f11254d);
        sb.append("',\n            |   defaultValue = '");
        String str = aVar.f11255e;
        if (str == null) {
            str = "undefined";
        }
        sb.append(str);
        sb.append("'\n            |}\n        ");
        return AbstractC6817n.m32607j(AbstractC6817n.m32613p(sb.toString(), null, 1, null), null, 1, null);
    }

    /* JADX INFO: renamed from: o */
    public static final String m12646o(C2678n.c cVar) {
        AbstractC6232n.m31003e(cVar, "<this>");
        return AbstractC6817n.m32607j(AbstractC6817n.m32613p("\n            |ForeignKey {\n            |   referenceTable = '" + cVar.f11258a + "',\n            |   onDelete = '" + cVar.f11259b + "',\n            |   onUpdate = '" + cVar.f11260c + "',\n            |   columnNames = {" + m12644m(AbstractC2370p.m11084f0(cVar.f11261d)) + "\n            |   referenceColumnNames = {" + m12643l(AbstractC2370p.m11084f0(cVar.f11262e)) + "\n            |}\n        ", null, 1, null), null, 1, null);
    }

    /* JADX INFO: renamed from: p */
    public static final String m12647p(C2678n.d dVar) {
        AbstractC6232n.m31003e(dVar, "<this>");
        return AbstractC6817n.m32607j(AbstractC6817n.m32613p("\n            |Index {\n            |   name = '" + dVar.f11264a + "',\n            |   unique = '" + dVar.f11265b + "',\n            |   columns = {" + m12644m(dVar.f11266c) + "\n            |   orders = {" + m12643l(dVar.f11267d) + "\n            |}\n        ", null, 1, null), null, 1, null);
    }

    /* JADX INFO: renamed from: q */
    public static final String m12648q(C2678n c2678n) {
        List listJ;
        AbstractC6232n.m31003e(c2678n, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append("\n            |TableInfo {\n            |    name = '");
        sb.append(c2678n.f11246a);
        sb.append("',\n            |    columns = {");
        sb.append(m12638g(AbstractC2370p.m11085g0(c2678n.f11247b.values(), new a())));
        sb.append("\n            |    foreignKeys = {");
        sb.append(m12638g(c2678n.f11248c));
        sb.append("\n            |    indices = {");
        Set set = c2678n.f11249d;
        if (set == null || (listJ = AbstractC2370p.m11085g0(set, new b())) == null) {
            listJ = AbstractC2370p.m11036j();
        }
        sb.append(m12638g(listJ));
        sb.append("\n            |}\n        ");
        return AbstractC6817n.m32613p(sb.toString(), null, 1, null);
    }
}
