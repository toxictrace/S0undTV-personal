package p416s7;

import p160R6.AbstractC2269a;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6215C;
import p443v7.AbstractC7653x;
import p443v7.C7629T;

/* JADX INFO: renamed from: s7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7287s extends C7273e {

    /* JADX INFO: renamed from: A */
    private final EnumC7269a f31516A;

    /* JADX INFO: renamed from: z */
    private final int f31517z;

    public C7287s(int i8, EnumC7269a enumC7269a, InterfaceC6123l interfaceC6123l) {
        super(i8, interfaceC6123l);
        this.f31517z = i8;
        this.f31516A = enumC7269a;
        if (enumC7269a == EnumC7269a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + AbstractC6215C.m30953b(C7273e.class).mo30987b() + " instead").toString());
        }
        if (i8 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i8 + " was specified").toString());
    }

    /* JADX INFO: renamed from: o1 */
    static /* synthetic */ Object m34288o1(C7287s c7287s, Object obj, InterfaceC2717e interfaceC2717e) throws Throwable {
        C7629T c7629tM35321c;
        Object objM34290q1 = c7287s.m34290q1(obj, true);
        if (!(objM34290q1 instanceof C7279k.a)) {
            return C2267A.f9604a;
        }
        C7279k.m34259e(objM34290q1);
        InterfaceC6123l interfaceC6123l = c7287s.f31467o;
        if (interfaceC6123l == null || (c7629tM35321c = AbstractC7653x.m35321c(interfaceC6123l, obj, null, 2, null)) == null) {
            throw c7287s.m34200j0();
        }
        AbstractC2269a.m10681a(c7629tM35321c, c7287s.m34200j0());
        throw c7629tM35321c;
    }

    /* JADX INFO: renamed from: p1 */
    private final Object m34289p1(Object obj, boolean z8) {
        InterfaceC6123l interfaceC6123l;
        C7629T c7629tM35321c;
        Object objMo34205t = super.mo34205t(obj);
        if (C7279k.m34263i(objMo34205t) || C7279k.m34262h(objMo34205t)) {
            return objMo34205t;
        }
        if (!z8 || (interfaceC6123l = this.f31467o) == null || (c7629tM35321c = AbstractC7653x.m35321c(interfaceC6123l, obj, null, 2, null)) == null) {
            return C7279k.f31506b.m34268c(C2267A.f9604a);
        }
        throw c7629tM35321c;
    }

    /* JADX INFO: renamed from: q1 */
    private final Object m34290q1(Object obj, boolean z8) {
        return this.f31516A == EnumC7269a.DROP_LATEST ? m34289p1(obj, z8) : m34194e1(obj);
    }

    @Override // p416s7.C7273e, p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: i */
    public Object mo34197i(Object obj, InterfaceC2717e interfaceC2717e) {
        return m34288o1(this, obj, interfaceC2717e);
    }

    @Override // p416s7.C7273e, p416s7.InterfaceC7293y
    /* JADX INFO: renamed from: t */
    public Object mo34205t(Object obj) {
        return m34290q1(obj, false);
    }

    @Override // p416s7.C7273e
    /* JADX INFO: renamed from: x0 */
    protected boolean mo34208x0() {
        return this.f31516A == EnumC7269a.DROP_OLDEST;
    }
}
