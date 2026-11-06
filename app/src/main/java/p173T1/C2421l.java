package p173T1;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p155R1.InterfaceC2215N;
import p155R1.InterfaceC2216O;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2280l;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p227Z1.AbstractC3040a;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p275d7.AbstractC5886a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T1.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2421l implements InterfaceC2216O, InterfaceC2426q {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6127p f10050a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3041b f10051b;

    /* JADX INFO: renamed from: c */
    private AtomicInteger f10052c;

    /* JADX INFO: renamed from: d */
    private InterfaceC2216O.a f10053d;

    /* JADX INFO: renamed from: T1.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC2215N, InterfaceC2426q {
        public a() {
        }

        @Override // p155R1.InterfaceC2238q
        /* JADX INFO: renamed from: b */
        public Object mo10533b(String str, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            return C2421l.this.mo10533b(str, interfaceC6123l, interfaceC2717e);
        }

        @Override // p173T1.InterfaceC2426q
        /* JADX INFO: renamed from: c */
        public InterfaceC3041b mo11354c() {
            return C2421l.this.mo11354c();
        }
    }

    /* JADX INFO: renamed from: T1.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10055a;

        static {
            int[] iArr = new int[InterfaceC2216O.a.values().length];
            try {
                iArr[InterfaceC2216O.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC2216O.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC2216O.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f10055a = iArr;
        }
    }

    /* JADX INFO: renamed from: T1.l$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        int f10056n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f10057o;

        /* JADX INFO: renamed from: q */
        int f10059q;

        c(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10057o = obj;
            this.f10059q |= Integer.MIN_VALUE;
            return C2421l.this.m11353g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: T1.l$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f10060n;

        /* JADX INFO: renamed from: o */
        Object f10061o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f10062p;

        /* JADX INFO: renamed from: r */
        int f10064r;

        d(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10062p = obj;
            this.f10064r |= Integer.MIN_VALUE;
            return C2421l.this.mo10533b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: T1.l$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e extends AbstractC6562m implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        int f10065n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ String f10067p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6123l f10068q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            super(1, interfaceC2717e);
            this.f10067p = str;
            this.f10068q = interfaceC6123l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
            return C2421l.this.new e(this.f10067p, this.f10068q, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo103a(InterfaceC2717e interfaceC2717e) {
            return ((e) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Exception {
            AbstractC2870b.m13422e();
            if (this.f10065n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC3044e interfaceC3044eMo11331b1 = C2421l.this.m11355f().mo11331b1(this.f10067p);
            try {
                Object objMo103a = this.f10068q.mo103a(interfaceC3044eMo11331b1);
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
                return objMo103a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: T1.l$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f extends AbstractC6562m implements InterfaceC6123l {

        /* JADX INFO: renamed from: n */
        int f10069n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC2216O.a f10071p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6127p f10072q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(InterfaceC2216O.a aVar, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
            super(1, interfaceC2717e);
            this.f10071p = aVar;
            this.f10072q = interfaceC6127p;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
            return C2421l.this.new f(this.f10071p, this.f10072q, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo103a(InterfaceC2717e interfaceC2717e) {
            return ((f) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f10069n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            C2421l c2421l = C2421l.this;
            InterfaceC2216O.a aVar = this.f10071p;
            InterfaceC6127p interfaceC6127p = this.f10072q;
            this.f10069n = 1;
            Object objM11353g = c2421l.m11353g(aVar, interfaceC6127p, this);
            return objM11353g == objE ? objE : objM11353g;
        }
    }

    public C2421l(InterfaceC6127p interfaceC6127p, InterfaceC3041b interfaceC3041b) {
        AbstractC6232n.m31003e(interfaceC3041b, "delegate");
        this.f10050a = interfaceC6127p;
        this.f10051b = interfaceC3041b;
        this.f10052c = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m11353g(InterfaceC2216O.a aVar, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) throws Exception {
        c cVar;
        if (interfaceC2717e instanceof c) {
            cVar = (c) interfaceC2717e;
            int i8 = cVar.f10059q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                cVar.f10059q = i8 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2717e);
            }
        } else {
            cVar = new c(interfaceC2717e);
        }
        Object objInvoke = cVar.f10057o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = cVar.f10059q;
        int i10 = 1;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(objInvoke);
                int i11 = b.f10055a[aVar.ordinal()];
                if (i11 == 1) {
                    AbstractC3040a.m14027a(this.f10051b, "BEGIN DEFERRED TRANSACTION");
                } else if (i11 == 2) {
                    AbstractC3040a.m14027a(this.f10051b, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i11 != 3) {
                        throw new C2280l();
                    }
                    AbstractC3040a.m14027a(this.f10051b, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (this.f10052c.incrementAndGet() > 0) {
                    this.f10053d = aVar;
                }
                Object aVar2 = new a();
                cVar.f10056n = 1;
                cVar.f10059q = 1;
                objInvoke = interfaceC6127p.invoke(aVar2, cVar);
                if (objInvoke == objE) {
                    return objE;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = cVar.f10056n;
                AbstractC2284p.m10703b(objInvoke);
            }
            if (this.f10052c.decrementAndGet() == 0) {
                this.f10053d = null;
            }
            if (i10 != 0) {
                AbstractC3040a.m14027a(this.f10051b, "END TRANSACTION");
                return objInvoke;
            }
            AbstractC3040a.m14027a(this.f10051b, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    if (this.f10052c.decrementAndGet() == 0) {
                        this.f10053d = null;
                    }
                    AbstractC3040a.m14027a(this.f10051b, "ROLLBACK TRANSACTION");
                } catch (SQLException e9) {
                    AbstractC2269a.m10681a(th, e9);
                }
                throw th2;
            }
        }
    }

    @Override // p155R1.InterfaceC2216O
    /* JADX INFO: renamed from: a */
    public Object mo10423a(InterfaceC2216O.a aVar, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        InterfaceC6127p interfaceC6127p2 = this.f10050a;
        if (interfaceC6127p2 == null) {
            return m11353g(aVar, interfaceC6127p, interfaceC2717e);
        }
        Object objInvoke = interfaceC6127p2.invoke(new f(aVar, interfaceC6127p, null), interfaceC2717e);
        AbstractC2870b.m13422e();
        return objInvoke;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p155R1.InterfaceC2238q
    /* JADX INFO: renamed from: b */
    public Object mo10533b(String str, InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) throws Exception {
        d dVar;
        InterfaceC6127p interfaceC6127p;
        if (interfaceC2717e instanceof d) {
            dVar = (d) interfaceC2717e;
            int i8 = dVar.f10064r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                dVar.f10064r = i8 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2717e);
            }
        } else {
            dVar = new d(interfaceC2717e);
        }
        Object objMo10424d = dVar.f10062p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = dVar.f10064r;
        if (i9 == 0) {
            AbstractC2284p.m10703b(objMo10424d);
            dVar.f10060n = str;
            dVar.f10061o = interfaceC6123l;
            dVar.f10064r = 1;
            objMo10424d = mo10424d(dVar);
            if (objMo10424d != objE) {
            }
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(objMo10424d);
            return objMo10424d;
        }
        interfaceC6123l = (InterfaceC6123l) dVar.f10061o;
        str = (String) dVar.f10060n;
        AbstractC2284p.m10703b(objMo10424d);
        if (((Boolean) objMo10424d).booleanValue() && (interfaceC6127p = this.f10050a) != null) {
            e eVar = new e(str, interfaceC6123l, null);
            dVar.f10060n = null;
            dVar.f10061o = null;
            dVar.f10064r = 2;
            Object objInvoke = interfaceC6127p.invoke(eVar, dVar);
            return objInvoke == objE ? objE : objInvoke;
        }
        InterfaceC3044e interfaceC3044eMo11331b1 = this.f10051b.mo11331b1(str);
        try {
            Object objMo103a = interfaceC6123l.mo103a(interfaceC3044eMo11331b1);
            AbstractC5886a.m29544a(interfaceC3044eMo11331b1, null);
            return objMo103a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC5886a.m29544a(interfaceC3044eMo11331b1, th);
                throw th2;
            }
        }
    }

    @Override // p173T1.InterfaceC2426q
    /* JADX INFO: renamed from: c */
    public InterfaceC3041b mo11354c() {
        return this.f10051b;
    }

    @Override // p155R1.InterfaceC2216O
    /* JADX INFO: renamed from: d */
    public Object mo10424d(InterfaceC2717e interfaceC2717e) {
        return AbstractC6551b.m32017a(this.f10053d != null || this.f10051b.mo11333j());
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC3041b m11355f() {
        return this.f10051b;
    }
}
