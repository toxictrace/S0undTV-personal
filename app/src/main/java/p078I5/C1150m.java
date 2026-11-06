package p078I5;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p051F5.InterfaceC0513Y;
import p118N0.AbstractC1725j;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.InterfaceC2271c;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2913i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.C6219a;
import p305g7.InterfaceC6227i;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7050j;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC7001O;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: I5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1150m implements InterfaceC1149l {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2721i f4577a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0513Y f4578b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2913i f4579c;

    /* JADX INFO: renamed from: d */
    private final AtomicReference f4580d;

    /* JADX INFO: renamed from: I5.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f4581n;

        /* JADX INFO: renamed from: I5.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        /* synthetic */ class C8028a implements InterfaceC7385f, InterfaceC6227i {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ AtomicReference f4583n;

            C8028a(AtomicReference atomicReference) {
                this.f4583n = atomicReference;
            }

            @Override // p305g7.InterfaceC6227i
            /* JADX INFO: renamed from: a */
            public final InterfaceC2271c mo5138a() {
                return new C6219a(2, this.f4583n, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            }

            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object mo2556b(C1145h c1145h, InterfaceC2717e interfaceC2717e) {
                Object objM5137h = a.m5137h(this.f4583n, c1145h, interfaceC2717e);
                return objM5137h == AbstractC2870b.m13422e() ? objM5137h : C2267A.f9604a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC7385f) && (obj instanceof InterfaceC6227i)) {
                    return AbstractC6232n.m30999a(mo5138a(), ((InterfaceC6227i) obj).mo5138a());
                }
                return false;
            }

            public final int hashCode() {
                return mo5138a().hashCode();
            }
        }

        a(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final /* synthetic */ Object m5137h(AtomicReference atomicReference, C1145h c1145h, InterfaceC2717e interfaceC2717e) {
            atomicReference.set(c1145h);
            return C2267A.f9604a;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C1150m.this.new a(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f4581n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e data = C1150m.this.f4579c.getData();
                C8028a c8028a = new C8028a(C1150m.this.f4580d);
                this.f4581n = 1;
                if (data.mo11351a(c8028a, this) == objE) {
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

    /* JADX INFO: renamed from: I5.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f4584n;

        b(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C1150m.this.new b(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f4584n;
            if (i8 != 0) {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                return obj;
            }
            AbstractC2284p.m10703b(obj);
            InterfaceC7384e data = C1150m.this.f4579c.getData();
            this.f4584n = 1;
            Object objM34745n = AbstractC7386g.m34745n(data, this);
            return objM34745n == objE ? objE : objM34745n;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: I5.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f4586n;

        /* JADX INFO: renamed from: p */
        int f4588p;

        c(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f4586n = obj;
            this.f4588p |= Integer.MIN_VALUE;
            return C1150m.this.mo5129b(null, this);
        }
    }

    /* JADX INFO: renamed from: I5.m$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f4589n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C1145h f4590o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(C1145h c1145h, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f4590o = c1145h;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new d(this.f4590o, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C1145h c1145h, InterfaceC2717e interfaceC2717e) {
            return ((d) create(c1145h, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f4589n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            return this.f4590o;
        }
    }

    public C1150m(InterfaceC2721i interfaceC2721i, InterfaceC0513Y interfaceC0513Y, InterfaceC2913i interfaceC2913i) {
        AbstractC6232n.m31003e(interfaceC2721i, "backgroundDispatcher");
        AbstractC6232n.m31003e(interfaceC0513Y, "timeProvider");
        AbstractC6232n.m31003e(interfaceC2913i, "sessionConfigsDataStore");
        this.f4577a = interfaceC2721i;
        this.f4578b = interfaceC0513Y;
        this.f4579c = interfaceC2913i;
        this.f4580d = new AtomicReference();
        AbstractC7052k.m33295d(AbstractC7003P.m33195a(interfaceC2721i), null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: h */
    private final C1145h m5135h() {
        if (this.f4580d.get() == null) {
            AbstractC1725j.m8233a(this.f4580d, null, AbstractC7050j.m33291b(null, new b(null), 1, null));
        }
        Object obj = this.f4580d.get();
        AbstractC6232n.m31002d(obj, "get(...)");
        return (C1145h) obj;
    }

    @Override // p078I5.InterfaceC1149l
    /* JADX INFO: renamed from: a */
    public Double mo5128a() {
        return m5135h().m5112c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p078I5.InterfaceC1149l
    /* JADX INFO: renamed from: b */
    public Object mo5129b(C1145h c1145h, InterfaceC2717e interfaceC2717e) {
        c cVar;
        if (interfaceC2717e instanceof c) {
            cVar = (c) interfaceC2717e;
            int i8 = cVar.f4588p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                cVar.f4588p = i8 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2717e);
            }
        } else {
            cVar = new c(interfaceC2717e);
        }
        Object obj = cVar.f4586n;
        Object objE = AbstractC2870b.m13422e();
        int i9 = cVar.f4588p;
        try {
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC2913i interfaceC2913i = this.f4579c;
                d dVar = new d(c1145h, null);
                cVar.f4588p = 1;
                if (interfaceC2913i.mo13524a(dVar, cVar) == objE) {
                    return objE;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
        } catch (IOException e9) {
            Log.w("FirebaseSessions", "Failed to update config values: " + e9);
        }
        return C2267A.f9604a;
    }

    @Override // p078I5.InterfaceC1149l
    /* JADX INFO: renamed from: c */
    public Integer mo5130c() {
        return m5135h().m5113d();
    }

    @Override // p078I5.InterfaceC1149l
    /* JADX INFO: renamed from: d */
    public boolean mo5131d() {
        Long lM5111b = m5135h().m5111b();
        Integer numM5110a = m5135h().m5110a();
        return lM5111b == null || numM5110a == null || this.f4578b.mo2569a().m2564a() - lM5111b.longValue() >= ((long) numM5110a.intValue());
    }

    @Override // p078I5.InterfaceC1149l
    /* JADX INFO: renamed from: e */
    public Boolean mo5132e() {
        return m5135h().m5114e();
    }
}
