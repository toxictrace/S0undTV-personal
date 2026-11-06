package p191V1;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3146e;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7022Z;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: V1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2581b {

    /* JADX INFO: renamed from: l */
    public static final a f10955l = new a(null);

    /* JADX INFO: renamed from: a */
    private final b f10956a;

    /* JADX INFO: renamed from: b */
    private InterfaceC3146e f10957b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7001O f10958c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6112a f10959d;

    /* JADX INFO: renamed from: e */
    private final Object f10960e;

    /* JADX INFO: renamed from: f */
    private final long f10961f;

    /* JADX INFO: renamed from: g */
    private final AtomicInteger f10962g;

    /* JADX INFO: renamed from: h */
    private AtomicLong f10963h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3145d f10964i;

    /* JADX INFO: renamed from: j */
    private boolean f10965j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6976B0 f10966k;

    /* JADX INFO: renamed from: V1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: V1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        long getMillis();
    }

    /* JADX INFO: renamed from: V1.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f10967n;

        c(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C2581b.this.new c(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f10967n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                long j8 = C2581b.this.f10961f;
                this.f10967n = 1;
                if (AbstractC7022Z.m33234a(j8, this) == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            C2581b.this.m12204e();
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((c) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C2581b(long j8, TimeUnit timeUnit, b bVar) {
        AbstractC6232n.m31003e(timeUnit, "timeUnit");
        AbstractC6232n.m31003e(bVar, "watch");
        this.f10956a = bVar;
        this.f10960e = new Object();
        this.f10961f = timeUnit.toMillis(j8);
        this.f10962g = new AtomicInteger(0);
        this.f10963h = new AtomicLong(bVar.getMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final long m12201b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m12204e() {
        synchronized (this.f10960e) {
            try {
                if (this.f10956a.getMillis() - this.f10963h.get() < this.f10961f) {
                    return;
                }
                if (this.f10962g.get() != 0) {
                    return;
                }
                InterfaceC6112a interfaceC6112a = this.f10959d;
                if (interfaceC6112a == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should  have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                interfaceC6112a.mo1354c();
                InterfaceC3145d interfaceC3145d = this.f10964i;
                if (interfaceC3145d != null && interfaceC3145d.isOpen()) {
                    interfaceC3145d.close();
                }
                this.f10964i = null;
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m12205f() {
        synchronized (this.f10960e) {
            try {
                this.f10965j = true;
                InterfaceC6976B0 interfaceC6976B0 = this.f10966k;
                if (interfaceC6976B0 != null) {
                    InterfaceC6976B0.a.m33052a(interfaceC6976B0, null, 1, null);
                }
                this.f10966k = null;
                InterfaceC3145d interfaceC3145d = this.f10964i;
                if (interfaceC3145d != null) {
                    interfaceC3145d.close();
                }
                this.f10964i = null;
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12206g() {
        InterfaceC7001O interfaceC7001O;
        int iDecrementAndGet = this.f10962g.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Unbalanced reference count.");
        }
        this.f10963h.set(this.f10956a.getMillis());
        if (iDecrementAndGet == 0) {
            InterfaceC7001O interfaceC7001O2 = this.f10958c;
            if (interfaceC7001O2 == null) {
                AbstractC6232n.m31013o("coroutineScope");
                interfaceC7001O = null;
            } else {
                interfaceC7001O = interfaceC7001O2;
            }
            this.f10966k = AbstractC7052k.m33295d(interfaceC7001O, null, null, new c(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final Object m12207h(InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6123l, "block");
        try {
            return interfaceC6123l.mo103a(m12209j());
        } finally {
            m12206g();
        }
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC3145d m12208i() {
        return this.f10964i;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC3145d m12209j() {
        InterfaceC6976B0 interfaceC6976B0 = this.f10966k;
        InterfaceC3146e interfaceC3146e = null;
        if (interfaceC6976B0 != null) {
            InterfaceC6976B0.a.m33052a(interfaceC6976B0, null, 1, null);
        }
        this.f10966k = null;
        this.f10962g.incrementAndGet();
        if (this.f10965j) {
            throw new IllegalStateException("Attempting to open already closed database.");
        }
        synchronized (this.f10960e) {
            InterfaceC3145d interfaceC3145d = this.f10964i;
            if (interfaceC3145d != null && interfaceC3145d.isOpen()) {
                return interfaceC3145d;
            }
            InterfaceC3146e interfaceC3146e2 = this.f10957b;
            if (interfaceC3146e2 == null) {
                AbstractC6232n.m31013o("delegateOpenHelper");
            } else {
                interfaceC3146e = interfaceC3146e2;
            }
            InterfaceC3145d interfaceC3145dMo12215o0 = interfaceC3146e.mo12215o0();
            this.f10964i = interfaceC3145dMo12215o0;
            return interfaceC3145dMo12215o0;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12210k(InterfaceC7001O interfaceC7001O) {
        AbstractC6232n.m31003e(interfaceC7001O, "coroutineScope");
        this.f10958c = interfaceC7001O;
    }

    /* JADX INFO: renamed from: l */
    public final void m12211l(InterfaceC3146e interfaceC3146e) {
        AbstractC6232n.m31003e(interfaceC3146e, "delegateOpenHelper");
        if (interfaceC3146e instanceof C2586g) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f10957b = interfaceC3146e;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m12212m() {
        return !this.f10965j;
    }

    /* JADX INFO: renamed from: n */
    public final void m12213n(InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6112a, "onAutoClose");
        this.f10959d = interfaceC6112a;
    }

    public /* synthetic */ C2581b(long j8, TimeUnit timeUnit, b bVar, int i8, AbstractC6226h abstractC6226h) {
        this(j8, timeUnit, (i8 & 4) != 0 ? new b() { // from class: V1.a
            @Override // p191V1.C2581b.b
            public final long getMillis() {
                return C2581b.m12201b();
            }
        } : bVar);
    }
}
