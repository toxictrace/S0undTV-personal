package p289f1;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p010B0.C0118I;
import p226Z0.C3029p;

/* JADX INFO: renamed from: f1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6058d extends AbstractC6059e {

    /* JADX INFO: renamed from: b */
    private long f27185b;

    /* JADX INFO: renamed from: c */
    private long[] f27186c;

    /* JADX INFO: renamed from: d */
    private long[] f27187d;

    public C6058d() {
        super(new C3029p());
        this.f27185b = -9223372036854775807L;
        this.f27186c = new long[0];
        this.f27187d = new long[0];
    }

    /* JADX INFO: renamed from: g */
    private static Boolean m30552g(C0118I c0118i) {
        return Boolean.valueOf(c0118i.m159T() == 1);
    }

    /* JADX INFO: renamed from: h */
    private static Object m30553h(C0118I c0118i, int i8) {
        if (i8 == 0) {
            return m30555j(c0118i);
        }
        if (i8 == 1) {
            return m30552g(c0118i);
        }
        if (i8 == 2) {
            return m30559n(c0118i);
        }
        if (i8 == 3) {
            return m30557l(c0118i);
        }
        if (i8 == 8) {
            return m30556k(c0118i);
        }
        if (i8 == 10) {
            return m30558m(c0118i);
        }
        if (i8 != 11) {
            return null;
        }
        return m30554i(c0118i);
    }

    /* JADX INFO: renamed from: i */
    private static Date m30554i(C0118I c0118i) {
        Date date = new Date((long) m30555j(c0118i).doubleValue());
        c0118i.m180j0(2);
        return date;
    }

    /* JADX INFO: renamed from: j */
    private static Double m30555j(C0118I c0118i) {
        return Double.valueOf(Double.longBitsToDouble(c0118i.m152M()));
    }

    /* JADX INFO: renamed from: k */
    private static HashMap m30556k(C0118I c0118i) {
        int iM163X = c0118i.m163X();
        HashMap map = new HashMap(iM163X);
        for (int i8 = 0; i8 < iM163X; i8++) {
            String strM30559n = m30559n(c0118i);
            Object objM30553h = m30553h(c0118i, m30560o(c0118i));
            if (objM30553h != null) {
                map.put(strM30559n, objM30553h);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: l */
    private static HashMap m30557l(C0118I c0118i) {
        HashMap map = new HashMap();
        while (true) {
            String strM30559n = m30559n(c0118i);
            int iM30560o = m30560o(c0118i);
            if (iM30560o == 9) {
                return map;
            }
            Object objM30553h = m30553h(c0118i, iM30560o);
            if (objM30553h != null) {
                map.put(strM30559n, objM30553h);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private static ArrayList m30558m(C0118I c0118i) {
        int iM163X = c0118i.m163X();
        ArrayList arrayList = new ArrayList(iM163X);
        for (int i8 = 0; i8 < iM163X; i8++) {
            Object objM30553h = m30553h(c0118i, m30560o(c0118i));
            if (objM30553h != null) {
                arrayList.add(objM30553h);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    private static String m30559n(C0118I c0118i) {
        int iM168b0 = c0118i.m168b0();
        int iM177h = c0118i.m177h();
        c0118i.m180j0(iM168b0);
        return new String(c0118i.m175g(), iM177h, iM168b0);
    }

    /* JADX INFO: renamed from: o */
    private static int m30560o(C0118I c0118i) {
        return c0118i.m159T();
    }

    @Override // p289f1.AbstractC6059e
    /* JADX INFO: renamed from: b */
    protected boolean mo30542b(C0118I c0118i) {
        return true;
    }

    @Override // p289f1.AbstractC6059e
    /* JADX INFO: renamed from: c */
    protected boolean mo30543c(C0118I c0118i, long j8) {
        if (m30560o(c0118i) != 2 || !"onMetaData".equals(m30559n(c0118i)) || c0118i.m167b() == 0 || m30560o(c0118i) != 8) {
            return false;
        }
        HashMap mapM30556k = m30556k(c0118i);
        Object obj = mapM30556k.get("duration");
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (dDoubleValue > 0.0d) {
                this.f27185b = (long) (dDoubleValue * 1000000.0d);
            }
        }
        Object obj2 = mapM30556k.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f27186c = new long[size];
                this.f27187d = new long[size];
                for (int i8 = 0; i8 < size; i8++) {
                    Object obj5 = list.get(i8);
                    Object obj6 = list2.get(i8);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f27186c = new long[0];
                        this.f27187d = new long[0];
                        break;
                    }
                    this.f27186c[i8] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f27187d[i8] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public long m30561d() {
        return this.f27185b;
    }

    /* JADX INFO: renamed from: e */
    public long[] m30562e() {
        return this.f27187d;
    }

    /* JADX INFO: renamed from: f */
    public long[] m30563f() {
        return this.f27186c;
    }
}
