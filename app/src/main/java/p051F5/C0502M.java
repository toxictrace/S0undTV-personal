package p051F5;

import android.util.Log;
import androidx.activity.AbstractC3325r;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p060G5.C0731b;
import p060G5.InterfaceC0732c;
import p078I5.C1147j;
import p149Q4.C2178f;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC7001O;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: F5.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0502M implements InterfaceC0501L {

    /* JADX INFO: renamed from: f */
    public static final a f2165f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final double f2166g = Math.random();

    /* JADX INFO: renamed from: a */
    private final C2178f f2167a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7497e f2168b;

    /* JADX INFO: renamed from: c */
    private final C1147j f2169c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0525i f2170d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2721i f2171e;

    /* JADX INFO: renamed from: F5.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: F5.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        Object f2172n;

        /* JADX INFO: renamed from: o */
        Object f2173o;

        /* JADX INFO: renamed from: p */
        Object f2174p;

        /* JADX INFO: renamed from: q */
        Object f2175q;

        /* JADX INFO: renamed from: r */
        Object f2176r;

        /* JADX INFO: renamed from: s */
        Object f2177s;

        /* JADX INFO: renamed from: t */
        int f2178t;

        /* JADX INFO: renamed from: v */
        final /* synthetic */ C0498I f2180v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C0498I c0498i, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f2180v = c0498i;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C0502M.this.new b(this.f2180v, interfaceC2717e);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            C0537u c0537u;
            C0502M c0502m;
            C0500K c0500k;
            C2178f c2178f;
            C0498I c0498i;
            C1147j c1147j;
            Object objM3447c;
            C2178f c2178f2;
            C0498I c0498i2;
            C0500K c0500k2;
            C1147j c1147j2;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f2178t;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                C0502M c0502m2 = C0502M.this;
                this.f2178t = 1;
                obj = c0502m2.m2515i(this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i8 == 1) {
                AbstractC2284p.m10703b(obj);
            } else {
                if (i8 == 2) {
                    AbstractC2284p.m10703b(obj);
                    c0537u = (C0537u) obj;
                    c0502m = C0502M.this;
                    c0500k = C0500K.f2163a;
                    c2178f = c0502m.f2167a;
                    c0498i = this.f2180v;
                    c1147j = C0502M.this.f2169c;
                    C0731b c0731b = C0731b.f3173a;
                    this.f2172n = c0537u;
                    this.f2173o = c0502m;
                    this.f2174p = c0500k;
                    this.f2175q = c2178f;
                    this.f2176r = c0498i;
                    this.f2177s = c1147j;
                    this.f2178t = 3;
                    objM3447c = c0731b.m3447c(this);
                    if (objM3447c != objE) {
                        c2178f2 = c2178f;
                        obj = objM3447c;
                        c0498i2 = c0498i;
                        c0500k2 = c0500k;
                        c1147j2 = c1147j;
                    }
                    return objE;
                }
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C1147j c1147j3 = (C1147j) this.f2177s;
                C0498I c0498i3 = (C0498I) this.f2176r;
                C2178f c2178f3 = (C2178f) this.f2175q;
                C0500K c0500k3 = (C0500K) this.f2174p;
                c0502m = (C0502M) this.f2173o;
                c0537u = (C0537u) this.f2172n;
                AbstractC2284p.m10703b(obj);
                c1147j2 = c1147j3;
                c0500k2 = c0500k3;
                c0498i2 = c0498i3;
                c2178f2 = c2178f3;
            }
            C0502M c0502m3 = c0502m;
            Map map = (Map) obj;
            C0537u c0537u2 = c0537u;
            c0502m3.m2513g(c0500k2.m2504a(c2178f2, c0498i2, c1147j2, map, c0537u2.m2607b(), c0537u2.m2606a()));
            return C2267A.f9604a;
            if (((Boolean) obj).booleanValue()) {
                C0537u.a aVar = C0537u.f2341c;
                InterfaceC7497e interfaceC7497e = C0502M.this.f2168b;
                this.f2178t = 2;
                obj = aVar.m2608a(interfaceC7497e, this);
                if (obj != objE) {
                    c0537u = (C0537u) obj;
                    c0502m = C0502M.this;
                    c0500k = C0500K.f2163a;
                    c2178f = c0502m.f2167a;
                    c0498i = this.f2180v;
                    c1147j = C0502M.this.f2169c;
                    C0731b c0731b2 = C0731b.f3173a;
                    this.f2172n = c0537u;
                    this.f2173o = c0502m;
                    this.f2174p = c0500k;
                    this.f2175q = c2178f;
                    this.f2176r = c0498i;
                    this.f2177s = c1147j;
                    this.f2178t = 3;
                    objM3447c = c0731b2.m3447c(this);
                    if (objM3447c != objE) {
                        c2178f2 = c2178f;
                        obj = objM3447c;
                        c0498i2 = c0498i;
                        c0500k2 = c0500k;
                        c1147j2 = c1147j;
                        C0502M c0502m4 = c0502m;
                        Map map2 = (Map) obj;
                        C0537u c0537u3 = c0537u;
                        c0502m4.m2513g(c0500k2.m2504a(c2178f2, c0498i2, c1147j2, map2, c0537u3.m2607b(), c0537u3.m2606a()));
                    }
                }
                return objE;
            }
            return C2267A.f9604a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: F5.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f2181n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f2182o;

        /* JADX INFO: renamed from: q */
        int f2184q;

        c(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f2182o = obj;
            this.f2184q |= Integer.MIN_VALUE;
            return C0502M.this.m2515i(this);
        }
    }

    public C0502M(C2178f c2178f, InterfaceC7497e interfaceC7497e, C1147j c1147j, InterfaceC0525i interfaceC0525i, InterfaceC2721i interfaceC2721i) {
        AbstractC6232n.m31003e(c2178f, "firebaseApp");
        AbstractC6232n.m31003e(interfaceC7497e, "firebaseInstallations");
        AbstractC6232n.m31003e(c1147j, "sessionSettings");
        AbstractC6232n.m31003e(interfaceC0525i, "eventGDTLogger");
        AbstractC6232n.m31003e(interfaceC2721i, "backgroundDispatcher");
        this.f2167a = c2178f;
        this.f2168b = interfaceC7497e;
        this.f2169c = c1147j;
        this.f2170d = interfaceC0525i;
        this.f2171e = interfaceC2721i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m2513g(C0499J c0499j) {
        try {
            this.f2170d.mo2596a(c0499j);
            Log.d("FirebaseSessions", "Successfully logged Session Start event.");
        } catch (RuntimeException e9) {
            Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e9);
        }
    }

    /* JADX INFO: renamed from: h */
    private final boolean m2514h() {
        return f2166g <= this.f2169c.m5121a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m2515i(InterfaceC2717e interfaceC2717e) {
        c cVar;
        C0502M c0502m;
        C0502M c0502m2;
        if (interfaceC2717e instanceof c) {
            cVar = (c) interfaceC2717e;
            int i8 = cVar.f2184q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                cVar.f2184q = i8 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2717e);
            }
        } else {
            cVar = new c(interfaceC2717e);
        }
        Object objM3447c = cVar.f2182o;
        Object objE = AbstractC2870b.m13422e();
        int i9 = cVar.f2184q;
        if (i9 == 0) {
            AbstractC2284p.m10703b(objM3447c);
            C0731b c0731b = C0731b.f3173a;
            cVar.f2181n = this;
            cVar.f2184q = 1;
            objM3447c = c0731b.m3447c(cVar);
            if (objM3447c != objE) {
                c0502m = this;
            }
            return objE;
        }
        if (i9 == 1) {
            c0502m = (C0502M) cVar.f2181n;
            AbstractC2284p.m10703b(objM3447c);
        } else {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0502m2 = (C0502M) cVar.f2181n;
            AbstractC2284p.m10703b(objM3447c);
        }
        if (!c0502m2.f2169c.m5123c()) {
            Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
            return AbstractC6551b.m32017a(false);
        }
        if (!c0502m2.m2514h()) {
            return AbstractC6551b.m32017a(true);
        }
        Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
        return AbstractC6551b.m32017a(false);
        Collection collectionValues = ((Map) objM3447c).values();
        if (!AbstractC3325r.m14835a(collectionValues) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!((InterfaceC0732c) it.next()).mo3452a());
            C1147j c1147j = c0502m.f2169c;
            cVar.f2181n = c0502m;
            cVar.f2184q = 2;
            if (c1147j.m5124f(cVar) != objE) {
                c0502m2 = c0502m;
                if (!c0502m2.f2169c.m5123c()) {
                    Log.d("FirebaseSessions", "Sessions SDK disabled through settings API. Events will not be sent.");
                    return AbstractC6551b.m32017a(false);
                }
                if (!c0502m2.m2514h()) {
                    return AbstractC6551b.m32017a(true);
                }
                Log.d("FirebaseSessions", "Sessions SDK has dropped this session due to sampling.");
                return AbstractC6551b.m32017a(false);
            }
            return objE;
        }
        Log.d("FirebaseSessions", "Sessions SDK disabled through data collection. Events will not be sent.");
        return AbstractC6551b.m32017a(false);
    }

    @Override // p051F5.InterfaceC0501L
    /* JADX INFO: renamed from: a */
    public void mo2507a(C0498I c0498i) {
        AbstractC6232n.m31003e(c0498i, "sessionDetails");
        AbstractC7052k.m33295d(AbstractC7003P.m33195a(this.f2171e), null, null, new b(c0498i, null), 3, null);
    }
}
