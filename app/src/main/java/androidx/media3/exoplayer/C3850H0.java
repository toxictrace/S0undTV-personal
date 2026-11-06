package androidx.media3.exoplayer;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p010B0.AbstractC0144e0;
import p055G0.AbstractC0625a;
import p145Q0.AbstractC2100w;
import p145Q0.InterfaceC2077j0;
import p463y0.AbstractC7856N;
import p463y0.C7867b;

/* JADX INFO: renamed from: androidx.media3.exoplayer.H0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3850H0 extends AbstractC0625a {

    /* JADX INFO: renamed from: h */
    private final int f17486h;

    /* JADX INFO: renamed from: i */
    private final int f17487i;

    /* JADX INFO: renamed from: j */
    private final int[] f17488j;

    /* JADX INFO: renamed from: k */
    private final int[] f17489k;

    /* JADX INFO: renamed from: l */
    private final AbstractC7856N[] f17490l;

    /* JADX INFO: renamed from: m */
    private final Object[] f17491m;

    /* JADX INFO: renamed from: n */
    private final HashMap f17492n;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.H0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2100w {

        /* JADX INFO: renamed from: f */
        private final AbstractC7856N.c f17493f;

        a(AbstractC7856N abstractC7856N) {
            super(abstractC7856N);
            this.f17493f = new AbstractC7856N.c();
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: g */
        public AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
            AbstractC7856N.b bVarMo2859g = super.mo2859g(i8, bVar, z8);
            if (super.m36845n(bVarMo2859g.f34501c, this.f17493f).m36873f()) {
                bVarMo2859g.m36867t(bVar.f34499a, bVar.f34500b, bVar.f34501c, bVar.f34502d, bVar.f34503e, C7867b.f34697g, true);
                return bVarMo2859g;
            }
            bVarMo2859g.f34504f = true;
            return bVarMo2859g;
        }
    }

    public C3850H0(Collection collection, InterfaceC2077j0 interfaceC2077j0) {
        this(m19171G(collection), m19172H(collection), interfaceC2077j0);
    }

    /* JADX INFO: renamed from: G */
    private static AbstractC7856N[] m19171G(Collection collection) {
        AbstractC7856N[] abstractC7856NArr = new AbstractC7856N[collection.size()];
        Iterator it = collection.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            abstractC7856NArr[i8] = ((InterfaceC3926q0) it.next()).mo19123b();
            i8++;
        }
        return abstractC7856NArr;
    }

    /* JADX INFO: renamed from: H */
    private static Object[] m19172H(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            objArr[i8] = ((InterfaceC3926q0) it.next()).mo19122a();
            i8++;
        }
        return objArr;
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: A */
    protected int mo2853A(int i8) {
        return this.f17489k[i8];
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: D */
    protected AbstractC7856N mo2854D(int i8) {
        return this.f17490l[i8];
    }

    /* JADX INFO: renamed from: E */
    public C3850H0 m19173E(InterfaceC2077j0 interfaceC2077j0) {
        AbstractC7856N[] abstractC7856NArr = new AbstractC7856N[this.f17490l.length];
        int i8 = 0;
        while (true) {
            AbstractC7856N[] abstractC7856NArr2 = this.f17490l;
            if (i8 >= abstractC7856NArr2.length) {
                return new C3850H0(abstractC7856NArr, this.f17491m, interfaceC2077j0);
            }
            abstractC7856NArr[i8] = new a(abstractC7856NArr2[i8]);
            i8++;
        }
    }

    /* JADX INFO: renamed from: F */
    List m19174F() {
        return Arrays.asList(this.f17490l);
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: i */
    public int mo9639i() {
        return this.f17487i;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: p */
    public int mo9640p() {
        return this.f17486h;
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: s */
    protected int mo2864s(Object obj) {
        Integer num = (Integer) this.f17492n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: t */
    protected int mo2865t(int i8) {
        return AbstractC0144e0.m390g(this.f17488j, i8 + 1, false, false);
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: u */
    protected int mo2866u(int i8) {
        return AbstractC0144e0.m390g(this.f17489k, i8 + 1, false, false);
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: x */
    protected Object mo2867x(int i8) {
        return this.f17491m[i8];
    }

    @Override // p055G0.AbstractC0625a
    /* JADX INFO: renamed from: z */
    protected int mo2868z(int i8) {
        return this.f17488j[i8];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C3850H0(AbstractC7856N[] abstractC7856NArr, Object[] objArr, InterfaceC2077j0 interfaceC2077j0) {
        super(false, interfaceC2077j0);
        int i8 = 0;
        int length = abstractC7856NArr.length;
        this.f17490l = abstractC7856NArr;
        this.f17488j = new int[length];
        this.f17489k = new int[length];
        this.f17491m = objArr;
        this.f17492n = new HashMap();
        int length2 = abstractC7856NArr.length;
        int iMo9640p = 0;
        int iMo9639i = 0;
        int i9 = 0;
        while (i8 < length2) {
            AbstractC7856N abstractC7856N = abstractC7856NArr[i8];
            this.f17490l[i9] = abstractC7856N;
            this.f17489k[i9] = iMo9640p;
            this.f17488j[i9] = iMo9639i;
            iMo9640p += abstractC7856N.mo9640p();
            iMo9639i += this.f17490l[i9].mo9639i();
            this.f17492n.put(objArr[i9], Integer.valueOf(i9));
            i8++;
            i9++;
        }
        this.f17486h = iMo9640p;
        this.f17487i = iMo9639i;
    }
}
