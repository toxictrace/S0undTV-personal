package p434u7;

import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p205W6.C2722j;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7010T;
import p398q7.EnumC7005Q;
import p398q7.InterfaceC7001O;
import p416s7.AbstractC7288t;
import p416s7.EnumC7269a;
import p416s7.InterfaceC7290v;
import p416s7.InterfaceC7292x;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7460e implements InterfaceC7470o {

    /* JADX INFO: renamed from: n */
    public final InterfaceC2721i f32473n;

    /* JADX INFO: renamed from: o */
    public final int f32474o;

    /* JADX INFO: renamed from: p */
    public final EnumC7269a f32475p;

    /* JADX INFO: renamed from: u7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f32476n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f32477o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC7385f f32478p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ AbstractC7460e f32479q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC7385f interfaceC7385f, AbstractC7460e abstractC7460e, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f32478p = interfaceC7385f;
            this.f32479q = abstractC7460e;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f32478p, this.f32479q, interfaceC2717e);
            aVar.f32477o = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f32476n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7001O interfaceC7001O = (InterfaceC7001O) this.f32477o;
                InterfaceC7385f interfaceC7385f = this.f32478p;
                InterfaceC7292x interfaceC7292xMo35123k = this.f32479q.mo35123k(interfaceC7001O);
                this.f32476n = 1;
                if (AbstractC7386g.m34742k(interfaceC7385f, interfaceC7292xMo35123k, this) == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: u7.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f32480n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f32481o;

        b(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            b bVar = AbstractC7460e.this.new b(interfaceC2717e);
            bVar.f32481o = obj;
            return bVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7290v, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f32480n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7290v interfaceC7290v = (InterfaceC7290v) this.f32481o;
                AbstractC7460e abstractC7460e = AbstractC7460e.this;
                this.f32480n = 1;
                if (abstractC7460e.mo34729g(interfaceC7290v, this) == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            return C2267A.f9604a;
        }
    }

    public AbstractC7460e(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        this.f32473n = interfaceC2721i;
        this.f32474o = i8;
        this.f32475p = enumC7269a;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ Object m35119f(AbstractC7460e abstractC7460e, InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        Object objM33198d = AbstractC7003P.m33198d(new a(interfaceC7385f, abstractC7460e, null), interfaceC2717e);
        return objM33198d == AbstractC2870b.m13422e() ? objM33198d : C2267A.f9604a;
    }

    @Override // p425t7.InterfaceC7384e
    /* JADX INFO: renamed from: a */
    public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        return m35119f(this, interfaceC7385f, interfaceC2717e);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // p434u7.InterfaceC7470o
    /* JADX INFO: renamed from: c */
    public InterfaceC7384e mo34712c(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        InterfaceC2721i interfaceC2721iMo10364W0 = interfaceC2721i.mo10364W0(this.f32473n);
        if (enumC7269a == EnumC7269a.SUSPEND) {
            int i9 = this.f32474o;
            if (i9 != -3) {
                if (i8 == -3) {
                    i8 = i9;
                } else if (i9 != -2) {
                    if (i8 == -2) {
                        i8 = i9;
                    } else {
                        i8 += i9;
                        if (i8 < 0) {
                            i8 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC7269a = this.f32475p;
        }
        return (AbstractC6232n.m30999a(interfaceC2721iMo10364W0, this.f32473n) && i8 == this.f32474o && enumC7269a == this.f32475p) ? this : mo34730h(interfaceC2721iMo10364W0, i8, enumC7269a);
    }

    /* JADX INFO: renamed from: e */
    protected String m35120e() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected abstract Object mo34729g(InterfaceC7290v interfaceC7290v, InterfaceC2717e interfaceC2717e);

    /* JADX INFO: renamed from: h */
    protected abstract AbstractC7460e mo34730h(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a);

    /* JADX INFO: renamed from: i */
    public final InterfaceC6127p m35121i() {
        return new b(null);
    }

    /* JADX INFO: renamed from: j */
    public final int m35122j() {
        int i8 = this.f32474o;
        if (i8 == -3) {
            return -2;
        }
        return i8;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC7292x mo35123k(InterfaceC7001O interfaceC7001O) {
        return AbstractC7288t.m34294d(interfaceC7001O, this.f32473n, m35122j(), this.f32475p, EnumC7005Q.ATOMIC, null, m35121i(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strM35120e = m35120e();
        if (strM35120e != null) {
            arrayList.add(strM35120e);
        }
        if (this.f32473n != C2722j.f11421n) {
            arrayList.add("context=" + this.f32473n);
        }
        if (this.f32474o != -3) {
            arrayList.add("capacity=" + this.f32474o);
        }
        if (this.f32475p != EnumC7269a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f32475p);
        }
        return AbstractC7010T.m33204a(this) + '[' + AbstractC2370p.m11073U(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
