package p463y0;

import java.util.Arrays;
import java.util.List;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1317q;
import p086J4.InterfaceC1316p;
import p095K4.AbstractC1451w;
import p131O4.AbstractC1800j;

/* JADX INFO: renamed from: y0.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7847E {

    /* JADX INFO: renamed from: a */
    private final a[] f34435a;

    /* JADX INFO: renamed from: b */
    public final long f34436b;

    /* JADX INFO: renamed from: y0.E$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        C7889x mo863a();

        /* JADX INFO: renamed from: b */
        void mo864b(C7845C.b bVar);

        /* JADX INFO: renamed from: c */
        byte[] mo865c();
    }

    public C7847E(a... aVarArr) {
        this(-9223372036854775807L, aVarArr);
    }

    /* JADX INFO: renamed from: d */
    private a m36739d(a aVar, Class cls, InterfaceC1316p interfaceC1316p) {
        if (!cls.isAssignableFrom(aVar.getClass())) {
            return null;
        }
        a aVar2 = (a) cls.cast(aVar);
        if (interfaceC1316p.apply(aVar2)) {
            return aVar2;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C7847E m36740a(a... aVarArr) {
        return aVarArr.length == 0 ? this : new C7847E(this.f34436b, (a[]) AbstractC0144e0.m380c1(this.f34435a, aVarArr));
    }

    /* JADX INFO: renamed from: b */
    public C7847E m36741b(C7847E c7847e) {
        return c7847e == null ? this : m36740a(c7847e.f34435a);
    }

    /* JADX INFO: renamed from: c */
    public C7847E m36742c(long j8) {
        return this.f34436b == j8 ? this : new C7847E(j8, this.f34435a);
    }

    /* JADX INFO: renamed from: e */
    public a m36743e(int i8) {
        return this.f34435a[i8];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7847E.class == obj.getClass()) {
            C7847E c7847e = (C7847E) obj;
            if (Arrays.equals(this.f34435a, c7847e.f34435a) && this.f34436b == c7847e.f34436b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1451w m36744f(Class cls) {
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        for (a aVar : this.f34435a) {
            if (cls.isAssignableFrom(aVar.getClass())) {
                aVarM6726u.mo6354a((a) cls.cast(aVar));
            }
        }
        return aVarM6726u.m6738k();
    }

    /* JADX INFO: renamed from: g */
    public a m36745g(Class cls) {
        return m36746h(cls, AbstractC1317q.m5674b());
    }

    /* JADX INFO: renamed from: h */
    public a m36746h(Class cls, InterfaceC1316p interfaceC1316p) {
        for (a aVar : this.f34435a) {
            a aVarM36739d = m36739d(aVar, cls, interfaceC1316p);
            if (aVarM36739d != null) {
                return aVarM36739d;
            }
        }
        return null;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f34435a) * 31) + AbstractC1800j.m8581c(this.f34436b);
    }

    /* JADX INFO: renamed from: i */
    public AbstractC1451w m36747i(Class cls, InterfaceC1316p interfaceC1316p) {
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        for (a aVar : this.f34435a) {
            a aVarM36739d = m36739d(aVar, cls, interfaceC1316p);
            if (aVarM36739d != null) {
                aVarM6726u.mo6354a(aVarM36739d);
            }
        }
        return aVarM6726u.m6738k();
    }

    /* JADX INFO: renamed from: j */
    public int m36748j() {
        return this.f34435a.length;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f34435a));
        if (this.f34436b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f34436b;
        }
        sb.append(str);
        return sb.toString();
    }

    public C7847E(long j8, a... aVarArr) {
        this.f34436b = j8;
        this.f34435a = aVarArr;
    }

    public C7847E(List list) {
        this((a[]) list.toArray(new a[0]));
    }

    public C7847E(long j8, List list) {
        this(j8, (a[]) list.toArray(new a[0]));
    }
}
