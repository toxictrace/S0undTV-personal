package p173T1;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2272d;
import p169S6.AbstractC2370p;
import p169S6.C2363i;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p227Z1.AbstractC3040a;
import p227Z1.InterfaceC3041b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p305g7.C6214B;
import p398q7.InterfaceC7001O;
import p479z7.AbstractC8023l;
import p479z7.InterfaceC8019h;

/* JADX INFO: renamed from: T1.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2424o {

    /* JADX INFO: renamed from: a */
    private final int f10083a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6112a f10084b;

    /* JADX INFO: renamed from: c */
    private final int f10085c;

    /* JADX INFO: renamed from: d */
    private final ReentrantLock f10086d;

    /* JADX INFO: renamed from: e */
    private int f10087e;

    /* JADX INFO: renamed from: f */
    private boolean f10088f;

    /* JADX INFO: renamed from: g */
    private final C2419j[] f10089g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC8019h f10090h;

    /* JADX INFO: renamed from: i */
    private final C2363i f10091i;

    /* JADX INFO: renamed from: T1.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f10092n;

        /* JADX INFO: renamed from: p */
        int f10094p;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10092n = obj;
            this.f10094p |= Integer.MIN_VALUE;
            return C2424o.this.m11362a(this);
        }
    }

    /* JADX INFO: renamed from: T1.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        long f10095n;

        /* JADX INFO: renamed from: o */
        Object f10096o;

        /* JADX INFO: renamed from: p */
        Object f10097p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f10098q;

        /* JADX INFO: renamed from: s */
        int f10100s;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f10098q = obj;
            this.f10100s |= Integer.MIN_VALUE;
            return C2424o.this.m11363b(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: T1.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f10101n;

        /* JADX INFO: renamed from: o */
        int f10102o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C6214B f10103p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ C2424o f10104q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C6214B c6214b, C2424o c2424o, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f10103p = c6214b;
            this.f10104q = c2424o;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new c(this.f10103p, this.f10104q, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            C6214B c6214b;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f10102o;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                C6214B c6214b2 = this.f10103p;
                C2424o c2424o = this.f10104q;
                this.f10101n = c6214b2;
                this.f10102o = 1;
                Object objM11362a = c2424o.m11362a(this);
                if (objM11362a == objE) {
                    return objE;
                }
                c6214b = c6214b2;
                obj = objM11362a;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6214b = (C6214B) this.f10101n;
                AbstractC2284p.m10703b(obj);
            }
            c6214b.f27849n = obj;
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((c) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C2424o(int i8, InterfaceC6112a interfaceC6112a, int i9) {
        AbstractC6232n.m31003e(interfaceC6112a, "connectionFactory");
        this.f10083a = i8;
        this.f10084b = interfaceC6112a;
        this.f10085c = i9;
        this.f10086d = new ReentrantLock();
        this.f10089g = new C2419j[i8];
        this.f10090h = AbstractC8023l.m37613b(i8, 0, 2, null);
        this.f10091i = new C2363i(i8);
    }

    /* JADX INFO: renamed from: f */
    private final void m11361f() {
        if (this.f10087e >= this.f10083a) {
            return;
        }
        C2419j c2419j = new C2419j((InterfaceC3041b) this.f10084b.mo1354c(), null, this.f10085c, 2, null);
        C2419j[] c2419jArr = this.f10089g;
        int i8 = this.f10087e;
        this.f10087e = i8 + 1;
        c2419jArr[i8] = c2419j;
        this.f10091i.addLast(c2419j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m11362a(InterfaceC2717e interfaceC2717e) {
        a aVar;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f10094p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f10094p = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f10092n;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f10094p;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            InterfaceC8019h interfaceC8019h = this.f10090h;
            aVar.f10094p = 1;
            if (interfaceC8019h.m37590d(aVar) == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f10086d;
            reentrantLock.lock();
            try {
                if (this.f10088f) {
                    AbstractC3040a.m14028b(21, "Connection pool is closed");
                    throw new C2272d();
                }
                if (this.f10091i.isEmpty()) {
                    m11361f();
                }
                C2419j c2419j = (C2419j) this.f10091i.removeLast();
                reentrantLock.unlock();
                return c2419j;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            this.f10090h.m37589b();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0073, TryCatch #1 {all -> 0x0073, blocks: (B:28:0x006b, B:30:0x006f, B:34:0x0077, B:38:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[Catch: all -> 0x0073, TryCatch #1 {all -> 0x0073, blocks: (B:28:0x006b, B:30:0x006f, B:34:0x0077, B:38:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x007e A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #1 {all -> 0x0073, blocks: (B:28:0x006b, B:30:0x006f, B:34:0x0077, B:38:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x005a -> B:24:0x005c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m11363b(long r8, p295f7.InterfaceC6112a r10, p205W6.InterfaceC2717e r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p173T1.C2424o.b
            if (r0 == 0) goto L13
            r0 = r11
            T1.o$b r0 = (p173T1.C2424o.b) r0
            int r1 = r0.f10100s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10100s = r1
            goto L18
        L13:
            T1.o$b r0 = new T1.o$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f10098q
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f10100s
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            long r8 = r0.f10095n
            java.lang.Object r10 = r0.f10097p
            g7.B r10 = (p305g7.C6214B) r10
            java.lang.Object r2 = r0.f10096o
            f7.a r2 = (p295f7.InterfaceC6112a) r2
            p160R6.AbstractC2284p.m10703b(r11)     // Catch: java.lang.Throwable -> L34
            goto L5c
        L34:
            r11 = move-exception
            goto L66
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            p160R6.AbstractC2284p.m10703b(r11)
        L41:
            g7.B r11 = new g7.B
            r11.<init>()
            T1.o$c r2 = new T1.o$c     // Catch: java.lang.Throwable -> L61
            r2.<init>(r11, r7, r4)     // Catch: java.lang.Throwable -> L61
            r0.f10096o = r10     // Catch: java.lang.Throwable -> L61
            r0.f10097p = r11     // Catch: java.lang.Throwable -> L61
            r0.f10095n = r8     // Catch: java.lang.Throwable -> L61
            r0.f10100s = r3     // Catch: java.lang.Throwable -> L61
            java.lang.Object r2 = p398q7.AbstractC7029b1.m33248d(r8, r2, r0)     // Catch: java.lang.Throwable -> L61
            if (r2 != r1) goto L5a
            return r1
        L5a:
            r2 = r10
            r10 = r11
        L5c:
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r4
            goto L6b
        L61:
            r2 = move-exception
            r6 = r2
            r2 = r10
            r10 = r11
            r11 = r6
        L66:
            r6 = r11
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r6
        L6b:
            boolean r5 = r0 instanceof p398q7.C7023Z0     // Catch: java.lang.Throwable -> L73
            if (r5 == 0) goto L75
            r10.mo1354c()     // Catch: java.lang.Throwable -> L73
            goto L7c
        L73:
            r8 = move-exception
            goto L7f
        L75:
            if (r0 != 0) goto L7e
            java.lang.Object r11 = r11.f27849n     // Catch: java.lang.Throwable -> L73
            if (r11 == 0) goto L7c
            return r11
        L7c:
            r0 = r2
            goto L41
        L7e:
            throw r0     // Catch: java.lang.Throwable -> L73
        L7f:
            java.lang.Object r9 = r11.f27849n
            T1.j r9 = (p173T1.C2419j) r9
            if (r9 == 0) goto L88
            r7.m11366e(r9)
        L88:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p173T1.C2424o.m11363b(long, f7.a, W6.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m11364c() {
        ReentrantLock reentrantLock = this.f10086d;
        reentrantLock.lock();
        try {
            this.f10088f = true;
            for (C2419j c2419j : this.f10089g) {
                if (c2419j != null) {
                    c2419j.close();
                }
            }
            C2267A c2267a = C2267A.f9604a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11365d(StringBuilder sb) {
        AbstractC6232n.m31003e(sb, "builder");
        ReentrantLock reentrantLock = this.f10086d;
        reentrantLock.lock();
        try {
            List listC = AbstractC2370p.m11029c();
            int size = this.f10091i.size();
            for (int i8 = 0; i8 < size; i8++) {
                listC.add(this.f10091i.get(i8));
            }
            List listA = AbstractC2370p.m11027a(listC);
            sb.append('\t' + super.toString() + " (");
            sb.append("capacity=" + this.f10083a + ", ");
            sb.append("permits=" + this.f10090h.m37588a() + ", ");
            sb.append("queue=(size=" + listA.size() + ")[" + AbstractC2370p.m11073U(listA, null, null, null, 0, null, null, 63, null) + ']');
            sb.append(")");
            sb.append('\n');
            C2419j[] c2419jArr = this.f10089g;
            int length = c2419jArr.length;
            int i9 = 0;
            for (int i10 = 0; i10 < length; i10++) {
                C2419j c2419j = c2419jArr[i10];
                i9++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i9);
                sb2.append("] - ");
                sb2.append(c2419j != null ? c2419j.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (c2419j != null) {
                    c2419j.m11330b(sb);
                }
            }
            C2267A c2267a = C2267A.f9604a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m11366e(C2419j c2419j) {
        AbstractC6232n.m31003e(c2419j, "connection");
        ReentrantLock reentrantLock = this.f10086d;
        reentrantLock.lock();
        try {
            this.f10091i.addLast(c2419j);
            C2267A c2267a = C2267A.f9604a;
            reentrantLock.unlock();
            this.f10090h.m37589b();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
