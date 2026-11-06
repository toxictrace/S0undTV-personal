package p095K4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1321u;

/* JADX INFO: renamed from: K4.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1406L {

    /* JADX INFO: renamed from: K4.L$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f5857a;

        a(int i8) {
            this.f5857a = i8;
        }

        @Override // p095K4.AbstractC1406L.e
        /* JADX INFO: renamed from: c */
        Map mo6466c() {
            return AbstractC1416W.m6533c(this.f5857a);
        }
    }

    /* JADX INFO: renamed from: K4.L$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Comparator f5858a;

        b(Comparator comparator) {
            this.f5858a = comparator;
        }

        @Override // p095K4.AbstractC1406L.e
        /* JADX INFO: renamed from: c */
        Map mo6466c() {
            return new TreeMap(this.f5858a);
        }
    }

    /* JADX INFO: renamed from: K4.L$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC1321u, Serializable {

        /* JADX INFO: renamed from: n */
        private final int f5859n;

        c(int i8) {
            this.f5859n = AbstractC1436i.m6617b(i8, "expectedValuesPerKey");
        }

        @Override // p086J4.InterfaceC1321u
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List get() {
            return new ArrayList(this.f5859n);
        }
    }

    /* JADX INFO: renamed from: K4.L$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class d extends AbstractC1406L {
        d() {
            super(null);
        }

        /* JADX INFO: renamed from: e */
        public abstract InterfaceC1401G mo6468e();
    }

    /* JADX INFO: renamed from: K4.L$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {

        /* JADX INFO: renamed from: K4.L$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends d {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f5860a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ e f5861b;

            a(e eVar, int i8) {
                this.f5860a = i8;
                this.f5861b = eVar;
            }

            @Override // p095K4.AbstractC1406L.d
            /* JADX INFO: renamed from: e */
            public InterfaceC1401G mo6468e() {
                return AbstractC1407M.m6472b(this.f5861b.mo6466c(), new c(this.f5860a));
            }
        }

        e() {
        }

        /* JADX INFO: renamed from: a */
        public d m6469a() {
            return m6470b(2);
        }

        /* JADX INFO: renamed from: b */
        public d m6470b(int i8) {
            AbstractC1436i.m6617b(i8, "expectedValuesPerKey");
            return new a(this, i8);
        }

        /* JADX INFO: renamed from: c */
        abstract Map mo6466c();
    }

    /* synthetic */ AbstractC1406L(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static e m6462a() {
        return m6463b(8);
    }

    /* JADX INFO: renamed from: b */
    public static e m6463b(int i8) {
        AbstractC1436i.m6617b(i8, "expectedKeys");
        return new a(i8);
    }

    /* JADX INFO: renamed from: c */
    public static e m6464c() {
        return m6465d(AbstractC1415V.m6526d());
    }

    /* JADX INFO: renamed from: d */
    public static e m6465d(Comparator comparator) {
        AbstractC1315o.m5662p(comparator);
        return new b(comparator);
    }

    private AbstractC1406L() {
    }
}
