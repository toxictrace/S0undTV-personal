package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3307b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3542q {

    /* JADX INFO: renamed from: d */
    private static final C3542q f15328d = new C3542q(true);

    /* JADX INFO: renamed from: a */
    private final AbstractC3517b0 f15329a;

    /* JADX INFO: renamed from: b */
    private boolean f15330b;

    /* JADX INFO: renamed from: c */
    private boolean f15331c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f15332a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f15333b;

        static {
            int[] iArr = new int[AbstractC3535k0.b.values().length];
            f15333b = iArr;
            try {
                iArr[AbstractC3535k0.b.f15293p.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15294q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15295r.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15296s.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15297t.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15298u.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15299v.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15300w.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15302y.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15303z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15301x.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15285A.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15286B.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15288D.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15289E.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15290F.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15291G.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f15333b[AbstractC3535k0.b.f15287C.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[AbstractC3535k0.c.values().length];
            f15332a = iArr2;
            try {
                iArr2[AbstractC3535k0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f15332a[AbstractC3535k0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f15332a[AbstractC3535k0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f15332a[AbstractC3535k0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f15332a[AbstractC3535k0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f15332a[AbstractC3535k0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f15332a[AbstractC3535k0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f15332a[AbstractC3535k0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f15332a[AbstractC3535k0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b extends Comparable {
        /* JADX INFO: renamed from: e */
        int m16749e();

        /* JADX INFO: renamed from: g */
        boolean m16750g();

        /* JADX INFO: renamed from: h */
        AbstractC3535k0.b m16751h();

        /* JADX INFO: renamed from: l */
        boolean m16752l();
    }

    private C3542q() {
        this.f15329a = AbstractC3517b0.m16263q();
    }

    /* JADX INFO: renamed from: b */
    static int m16727b(AbstractC3535k0.b bVar, int i8, Object obj) {
        int iM16464O = AbstractC3530i.m16464O(i8);
        if (bVar == AbstractC3535k0.b.f15302y) {
            iM16464O *= 2;
        }
        return iM16464O + m16728c(bVar, obj);
    }

    /* JADX INFO: renamed from: c */
    static int m16728c(AbstractC3535k0.b bVar, Object obj) {
        switch (a.f15333b[bVar.ordinal()]) {
            case 1:
                return AbstractC3530i.m16479i(((Double) obj).doubleValue());
            case 2:
                return AbstractC3530i.m16487q(((Float) obj).floatValue());
            case 3:
                return AbstractC3530i.m16494x(((Long) obj).longValue());
            case 4:
                return AbstractC3530i.m16468S(((Long) obj).longValue());
            case 5:
                return AbstractC3530i.m16492v(((Integer) obj).intValue());
            case 6:
                return AbstractC3530i.m16485o(((Long) obj).longValue());
            case 7:
                return AbstractC3530i.m16483m(((Integer) obj).intValue());
            case 8:
                return AbstractC3530i.m16474d(((Boolean) obj).booleanValue());
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return AbstractC3530i.m16489s((InterfaceC3498J) obj);
            case DateTimeConstants.OCTOBER /* 10 */:
                return AbstractC3530i.m16450A((InterfaceC3498J) obj);
            case DateTimeConstants.NOVEMBER /* 11 */:
                return obj instanceof AbstractC3524f ? AbstractC3530i.m16477g((AbstractC3524f) obj) : AbstractC3530i.m16463N((String) obj);
            case DateTimeConstants.DECEMBER /* 12 */:
                return obj instanceof AbstractC3524f ? AbstractC3530i.m16477g((AbstractC3524f) obj) : AbstractC3530i.m16475e((byte[]) obj);
            case 13:
                return AbstractC3530i.m16466Q(((Integer) obj).intValue());
            case 14:
                return AbstractC3530i.m16455F(((Integer) obj).intValue());
            case 15:
                return AbstractC3530i.m16457H(((Long) obj).longValue());
            case 16:
                return AbstractC3530i.m16459J(((Integer) obj).intValue());
            case 17:
                return AbstractC3530i.m16461L(((Long) obj).longValue());
            case 18:
                return AbstractC3530i.m16481k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m16729d(b bVar, Object obj) {
        AbstractC3535k0.b bVarM16751h = bVar.m16751h();
        int iM16749e = bVar.m16749e();
        if (!bVar.m16750g()) {
            return m16727b(bVarM16751h, iM16749e, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i8 = 0;
        if (!bVar.m16752l()) {
            int iM16727b = 0;
            while (i8 < size) {
                iM16727b += m16727b(bVarM16751h, iM16749e, list.get(i8));
                i8++;
            }
            return iM16727b;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iM16728c = 0;
        while (i8 < size) {
            iM16728c += m16728c(bVarM16751h, list.get(i8));
            i8++;
        }
        return AbstractC3530i.m16464O(iM16749e) + iM16728c + AbstractC3530i.m16466Q(iM16728c);
    }

    /* JADX INFO: renamed from: g */
    private int m16730g(Map.Entry entry) {
        AbstractC3307b.m14783a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* JADX INFO: renamed from: i */
    static int m16731i(AbstractC3535k0.b bVar, boolean z8) {
        if (z8) {
            return 2;
        }
        return bVar.m16708f();
    }

    /* JADX INFO: renamed from: l */
    private static boolean m16732l(Map.Entry entry) {
        AbstractC3307b.m14783a(entry.getKey());
        throw null;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m16733m(AbstractC3535k0.b bVar, Object obj) {
        AbstractC3546u.m16794a(obj);
        switch (a.f15332a[bVar.m16707b().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof AbstractC3524f) || (obj instanceof byte[]);
            case 8:
                return obj instanceof Integer;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return obj instanceof InterfaceC3498J;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m16734q(Map.Entry entry) {
        AbstractC3307b.m14783a(entry.getKey());
        entry.getValue();
        throw null;
    }

    /* JADX INFO: renamed from: r */
    public static C3542q m16735r() {
        return new C3542q();
    }

    /* JADX INFO: renamed from: t */
    private void m16736t(b bVar, Object obj) {
        if (!m16733m(bVar.m16751h(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.m16749e()), bVar.m16751h().m16707b(), obj.getClass().getName()));
        }
    }

    /* JADX INFO: renamed from: u */
    static void m16737u(AbstractC3530i abstractC3530i, AbstractC3535k0.b bVar, int i8, Object obj) {
        if (bVar == AbstractC3535k0.b.f15302y) {
            abstractC3530i.m16534q0(i8, (InterfaceC3498J) obj);
        } else {
            abstractC3530i.mo16509M0(i8, m16731i(bVar, false));
            m16738v(abstractC3530i, bVar, obj);
        }
    }

    /* JADX INFO: renamed from: v */
    static void m16738v(AbstractC3530i abstractC3530i, AbstractC3535k0.b bVar, Object obj) {
        switch (a.f15333b[bVar.ordinal()]) {
            case 1:
                abstractC3530i.m16525h0(((Double) obj).doubleValue());
                break;
            case 2:
                abstractC3530i.m16533p0(((Float) obj).floatValue());
                break;
            case 3:
                abstractC3530i.m16541x0(((Long) obj).longValue());
                break;
            case 4:
                abstractC3530i.mo16513Q0(((Long) obj).longValue());
                break;
            case 5:
                abstractC3530i.mo16539v0(((Integer) obj).intValue());
                break;
            case 6:
                abstractC3530i.mo16531n0(((Long) obj).longValue());
                break;
            case 7:
                abstractC3530i.mo16529l0(((Integer) obj).intValue());
                break;
            case 8:
                abstractC3530i.m16519b0(((Boolean) obj).booleanValue());
                break;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                abstractC3530i.m16536s0((InterfaceC3498J) obj);
                break;
            case DateTimeConstants.OCTOBER /* 10 */:
                abstractC3530i.mo16543z0((InterfaceC3498J) obj);
                break;
            case DateTimeConstants.NOVEMBER /* 11 */:
                if (!(obj instanceof AbstractC3524f)) {
                    abstractC3530i.mo16508L0((String) obj);
                } else {
                    abstractC3530i.mo16523f0((AbstractC3524f) obj);
                }
                break;
            case DateTimeConstants.DECEMBER /* 12 */:
                if (!(obj instanceof AbstractC3524f)) {
                    abstractC3530i.m16520c0((byte[]) obj);
                } else {
                    abstractC3530i.mo16523f0((AbstractC3524f) obj);
                }
                break;
            case 13:
                abstractC3530i.mo16511O0(((Integer) obj).intValue());
                break;
            case 14:
                abstractC3530i.m16500D0(((Integer) obj).intValue());
                break;
            case 15:
                abstractC3530i.m16502F0(((Long) obj).longValue());
                break;
            case 16:
                abstractC3530i.m16504H0(((Integer) obj).intValue());
                break;
            case 17:
                abstractC3530i.m16506J0(((Long) obj).longValue());
                break;
            case 18:
                abstractC3530i.m16527j0(((Integer) obj).intValue());
                break;
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C3542q clone() {
        C3542q c3542qM16735r = m16735r();
        int iM16267k = this.f15329a.m16267k();
        for (int i8 = 0; i8 < iM16267k; i8++) {
            Map.Entry entryM16266j = this.f15329a.m16266j(i8);
            AbstractC3307b.m14783a(entryM16266j.getKey());
            c3542qM16735r.m16748s(null, entryM16266j.getValue());
        }
        for (Map.Entry entry : this.f15329a.m16269m()) {
            AbstractC3307b.m14783a(entry.getKey());
            c3542qM16735r.m16748s(null, entry.getValue());
        }
        c3542qM16735r.f15331c = this.f15331c;
        return c3542qM16735r;
    }

    /* JADX INFO: renamed from: e */
    Iterator m16740e() {
        if (m16743j()) {
            return Collections.emptyIterator();
        }
        return this.f15331c ? new C3549x(this.f15329a.m16265h().iterator()) : this.f15329a.m16265h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3542q) {
            return this.f15329a.equals(((C3542q) obj).f15329a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m16741f() {
        int iM16267k = this.f15329a.m16267k();
        int iM16730g = 0;
        for (int i8 = 0; i8 < iM16267k; i8++) {
            iM16730g += m16730g(this.f15329a.m16266j(i8));
        }
        Iterator it = this.f15329a.m16269m().iterator();
        while (it.hasNext()) {
            iM16730g += m16730g((Map.Entry) it.next());
        }
        return iM16730g;
    }

    /* JADX INFO: renamed from: h */
    public int m16742h() {
        int iM16267k = this.f15329a.m16267k();
        int iM16729d = 0;
        for (int i8 = 0; i8 < iM16267k; i8++) {
            Map.Entry entryM16266j = this.f15329a.m16266j(i8);
            AbstractC3307b.m14783a(entryM16266j.getKey());
            iM16729d += m16729d(null, entryM16266j.getValue());
        }
        for (Map.Entry entry : this.f15329a.m16269m()) {
            AbstractC3307b.m14783a(entry.getKey());
            iM16729d += m16729d(null, entry.getValue());
        }
        return iM16729d;
    }

    public int hashCode() {
        return this.f15329a.hashCode();
    }

    /* JADX INFO: renamed from: j */
    boolean m16743j() {
        return this.f15329a.isEmpty();
    }

    /* JADX INFO: renamed from: k */
    public boolean m16744k() {
        int iM16267k = this.f15329a.m16267k();
        for (int i8 = 0; i8 < iM16267k; i8++) {
            if (!m16732l(this.f15329a.m16266j(i8))) {
                return false;
            }
        }
        Iterator it = this.f15329a.m16269m().iterator();
        while (it.hasNext()) {
            if (!m16732l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public Iterator m16745n() {
        if (m16743j()) {
            return Collections.emptyIterator();
        }
        return this.f15331c ? new C3549x(this.f15329a.entrySet().iterator()) : this.f15329a.entrySet().iterator();
    }

    /* JADX INFO: renamed from: o */
    public void m16746o() {
        if (this.f15330b) {
            return;
        }
        int iM16267k = this.f15329a.m16267k();
        for (int i8 = 0; i8 < iM16267k; i8++) {
            Map.Entry entryM16266j = this.f15329a.m16266j(i8);
            if (entryM16266j.getValue() instanceof AbstractC3545t) {
                ((AbstractC3545t) entryM16266j.getValue()).m16768D();
            }
        }
        this.f15329a.mo16271p();
        this.f15330b = true;
    }

    /* JADX INFO: renamed from: p */
    public void m16747p(C3542q c3542q) {
        int iM16267k = c3542q.f15329a.m16267k();
        for (int i8 = 0; i8 < iM16267k; i8++) {
            m16734q(c3542q.f15329a.m16266j(i8));
        }
        Iterator it = c3542q.f15329a.m16269m().iterator();
        while (it.hasNext()) {
            m16734q((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: s */
    public void m16748s(b bVar, Object obj) {
        if (!bVar.m16750g()) {
            m16736t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                m16736t(bVar, obj2);
            }
            obj = arrayList;
        }
        this.f15329a.m16272r(bVar, obj);
    }

    private C3542q(boolean z8) {
        this(AbstractC3517b0.m16263q());
        m16746o();
    }

    private C3542q(AbstractC3517b0 abstractC3517b0) {
        this.f15329a = abstractC3517b0;
        m16746o();
    }
}
