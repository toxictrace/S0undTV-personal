package p155R1;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.room.C4132c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p160R6.AbstractC2287s;
import p160R6.C2267A;
import p160R6.C2281m;
import p160R6.C2282n;
import p164S1.C2321a;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2351M;
import p169S6.AbstractC2370p;
import p182U1.AbstractC2527b;
import p191V1.C2581b;
import p191V1.C2586g;
import p191V1.C2591l;
import p191V1.C2592m;
import p191V1.C2593n;
import p200W1.AbstractC2666b;
import p200W1.AbstractC2671g;
import p200W1.AbstractC2672h;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2718f;
import p205W6.InterfaceC2721i;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3042c;
import p237a2.InterfaceC3145d;
import p237a2.InterfaceC3146e;
import p237a2.InterfaceC3148g;
import p237a2.InterfaceC3149h;
import p249b2.C4247j;
import p259c2.C4326a;
import p285e7.AbstractC6023a;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p361m7.InterfaceC6677b;
import p371o.C6755c;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7015V0;
import p398q7.AbstractC7073u0;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: R1.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2246y {

    /* JADX INFO: renamed from: p */
    public static final c f9501p = new c(null);

    /* JADX INFO: renamed from: a */
    protected volatile InterfaceC3145d f9502a;

    /* JADX INFO: renamed from: b */
    private C2226e f9503b;

    /* JADX INFO: renamed from: c */
    private InterfaceC7001O f9504c;

    /* JADX INFO: renamed from: d */
    private InterfaceC2721i f9505d;

    /* JADX INFO: renamed from: e */
    private Executor f9506e;

    /* JADX INFO: renamed from: f */
    private Executor f9507f;

    /* JADX INFO: renamed from: g */
    private C2241t f9508g;

    /* JADX INFO: renamed from: h */
    private C4132c f9509h;

    /* JADX INFO: renamed from: j */
    private boolean f9511j;

    /* JADX INFO: renamed from: k */
    protected List f9512k;

    /* JADX INFO: renamed from: l */
    private C2581b f9513l;

    /* JADX INFO: renamed from: i */
    private final C2321a f9510i = new C2321a(new g(this));

    /* JADX INFO: renamed from: m */
    private final ThreadLocal f9514m = new ThreadLocal();

    /* JADX INFO: renamed from: n */
    private final Map f9515n = new LinkedHashMap();

    /* JADX INFO: renamed from: o */
    private boolean f9516o = true;

    /* JADX INFO: renamed from: R1.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: A */
        private boolean f9517A;

        /* JADX INFO: renamed from: a */
        private final InterfaceC6677b f9518a;

        /* JADX INFO: renamed from: b */
        private final Context f9519b;

        /* JADX INFO: renamed from: c */
        private final String f9520c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC6112a f9521d;

        /* JADX INFO: renamed from: e */
        private final List f9522e;

        /* JADX INFO: renamed from: f */
        private final List f9523f;

        /* JADX INFO: renamed from: g */
        private Executor f9524g;

        /* JADX INFO: renamed from: h */
        private Executor f9525h;

        /* JADX INFO: renamed from: i */
        private InterfaceC3146e.c f9526i;

        /* JADX INFO: renamed from: j */
        private boolean f9527j;

        /* JADX INFO: renamed from: k */
        private d f9528k;

        /* JADX INFO: renamed from: l */
        private Intent f9529l;

        /* JADX INFO: renamed from: m */
        private long f9530m;

        /* JADX INFO: renamed from: n */
        private TimeUnit f9531n;

        /* JADX INFO: renamed from: o */
        private final e f9532o;

        /* JADX INFO: renamed from: p */
        private Set f9533p;

        /* JADX INFO: renamed from: q */
        private final Set f9534q;

        /* JADX INFO: renamed from: r */
        private final List f9535r;

        /* JADX INFO: renamed from: s */
        private boolean f9536s;

        /* JADX INFO: renamed from: t */
        private boolean f9537t;

        /* JADX INFO: renamed from: u */
        private boolean f9538u;

        /* JADX INFO: renamed from: v */
        private String f9539v;

        /* JADX INFO: renamed from: w */
        private File f9540w;

        /* JADX INFO: renamed from: x */
        private Callable f9541x;

        /* JADX INFO: renamed from: y */
        private InterfaceC3042c f9542y;

        /* JADX INFO: renamed from: z */
        private InterfaceC2721i f9543z;

        public a(Context context, Class cls, String str) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(cls, "klass");
            this.f9522e = new ArrayList();
            this.f9523f = new ArrayList();
            this.f9528k = d.AUTOMATIC;
            this.f9530m = -1L;
            this.f9532o = new e();
            this.f9533p = new LinkedHashSet();
            this.f9534q = new LinkedHashSet();
            this.f9535r = new ArrayList();
            this.f9536s = true;
            this.f9517A = true;
            this.f9518a = AbstractC6023a.m30411c(cls);
            this.f9519b = context;
            this.f9520c = str;
            this.f9521d = null;
        }

        /* JADX INFO: renamed from: a */
        public a m10598a(b bVar) {
            AbstractC6232n.m31003e(bVar, "callback");
            this.f9522e.add(bVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m10599b(AbstractC2527b... abstractC2527bArr) {
            AbstractC6232n.m31003e(abstractC2527bArr, "migrations");
            for (AbstractC2527b abstractC2527b : abstractC2527bArr) {
                this.f9534q.add(Integer.valueOf(abstractC2527b.f10789a));
                this.f9534q.add(Integer.valueOf(abstractC2527b.f10790b));
            }
            this.f9532o.m10613b((AbstractC2527b[]) Arrays.copyOf(abstractC2527bArr, abstractC2527bArr.length));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m10600c() {
            this.f9527j = true;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public AbstractC2246y m10601d() {
            InterfaceC3146e.c c2593n;
            InterfaceC3146e.c cVar;
            AbstractC2246y abstractC2246y;
            Executor executor = this.f9524g;
            if (executor == null && this.f9525h == null) {
                Executor executorM32393f = C6755c.m32393f();
                this.f9525h = executorM32393f;
                this.f9524g = executorM32393f;
            } else if (executor != null && this.f9525h == null) {
                this.f9525h = executor;
            } else if (executor == null) {
                this.f9524g = this.f9525h;
            }
            AbstractC2247z.m10625d(this.f9534q, this.f9533p);
            InterfaceC3042c interfaceC3042c = this.f9542y;
            if (interfaceC3042c == null && this.f9526i == null) {
                c2593n = new C4247j();
            } else if (interfaceC3042c == null) {
                c2593n = this.f9526i;
            } else {
                if (this.f9526i != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                c2593n = null;
            }
            boolean z8 = this.f9530m > 0;
            boolean z9 = (this.f9539v == null && this.f9540w == null && this.f9541x == null) ? false : true;
            if (c2593n != null) {
                if (z8) {
                    if (this.f9520c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j8 = this.f9530m;
                    TimeUnit timeUnit = this.f9531n;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    c2593n = new C2591l(c2593n, new C2581b(j8, timeUnit, null, 4, null));
                }
                if (z9) {
                    if (this.f9520c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.f9539v;
                    int i8 = str == null ? 0 : 1;
                    File file = this.f9540w;
                    int i9 = file == null ? 0 : 1;
                    Callable callable = this.f9541x;
                    if (i8 + i9 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    c2593n = new C2593n(str, file, callable, c2593n);
                }
                cVar = c2593n;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z8) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z9) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.f9519b;
            String str2 = this.f9520c;
            e eVar = this.f9532o;
            List list = this.f9522e;
            boolean z10 = this.f9527j;
            d dVarM10611f = this.f9528k.m10611f(context);
            Executor executor2 = this.f9524g;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.f9525h;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2226e c2226e = new C2226e(context, str2, cVar, eVar, list, z10, dVarM10611f, executor2, executor3, this.f9529l, this.f9536s, this.f9537t, this.f9533p, this.f9539v, this.f9540w, this.f9541x, null, this.f9523f, this.f9535r, this.f9538u, this.f9542y, this.f9543z);
            c2226e.m10506g(this.f9517A);
            InterfaceC6112a interfaceC6112a = this.f9521d;
            if (interfaceC6112a == null || (abstractC2246y = (AbstractC2246y) interfaceC6112a.mo1354c()) == null) {
                abstractC2246y = (AbstractC2246y) AbstractC2671g.m12607b(AbstractC6023a.m30409a(this.f9518a), null, 2, null);
            }
            abstractC2246y.m10568I(c2226e);
            return abstractC2246y;
        }

        /* JADX INFO: renamed from: e */
        public a m10602e() {
            this.f9536s = false;
            this.f9537t = true;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m10603f(InterfaceC3146e.c cVar) {
            this.f9526i = cVar;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m10604g(Executor executor) {
            AbstractC6232n.m31003e(executor, "executor");
            if (this.f9543z != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.f9524g = executor;
            return this;
        }
    }

    /* JADX INFO: renamed from: R1.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public void m10605a(InterfaceC3041b interfaceC3041b) {
            AbstractC6232n.m31003e(interfaceC3041b, "connection");
            if (interfaceC3041b instanceof C4326a) {
                m10606b(((C4326a) interfaceC3041b).m22716a());
            }
        }

        /* JADX INFO: renamed from: b */
        public void m10606b(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
        }

        /* JADX INFO: renamed from: c */
        public void m10607c(InterfaceC3041b interfaceC3041b) {
            AbstractC6232n.m31003e(interfaceC3041b, "connection");
            if (interfaceC3041b instanceof C4326a) {
                m10608d(((C4326a) interfaceC3041b).m22716a());
            }
        }

        /* JADX INFO: renamed from: d */
        public void m10608d(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
        }

        /* JADX INFO: renamed from: e */
        public void m10609e(InterfaceC3041b interfaceC3041b) {
            AbstractC6232n.m31003e(interfaceC3041b, "connection");
            if (interfaceC3041b instanceof C4326a) {
                mo10545f(((C4326a) interfaceC3041b).m22716a());
            }
        }

        /* JADX INFO: renamed from: f */
        public void mo10545f(InterfaceC3145d interfaceC3145d) {
            AbstractC6232n.m31003e(interfaceC3145d, "db");
        }
    }

    /* JADX INFO: renamed from: R1.y$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {
        public /* synthetic */ c(AbstractC6226h abstractC6226h) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: R1.y$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;


        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ InterfaceC2980a f9548r = AbstractC2981b.m13799a(m10610b());

        /* JADX INFO: renamed from: f */
        public final d m10611f(Context context) {
            AbstractC6232n.m31003e(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: renamed from: R1.y$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e {

        /* JADX INFO: renamed from: a */
        private final Map f9549a = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        public final void m10612a(AbstractC2527b abstractC2527b) {
            AbstractC6232n.m31003e(abstractC2527b, "migration");
            int i8 = abstractC2527b.f10789a;
            int i9 = abstractC2527b.f10790b;
            Map map = this.f9549a;
            Integer numValueOf = Integer.valueOf(i8);
            Object treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i9))) {
                Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(i9)) + " with " + abstractC2527b);
            }
            treeMap2.put(Integer.valueOf(i9), abstractC2527b);
        }

        /* JADX INFO: renamed from: b */
        public void m10613b(AbstractC2527b... abstractC2527bArr) {
            AbstractC6232n.m31003e(abstractC2527bArr, "migrations");
            for (AbstractC2527b abstractC2527b : abstractC2527bArr) {
                m10612a(abstractC2527b);
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m10614c(int i8, int i9) {
            return AbstractC2672h.m12608a(this, i8, i9);
        }

        /* JADX INFO: renamed from: d */
        public List m10615d(int i8, int i9) {
            return AbstractC2672h.m12609b(this, i8, i9);
        }

        /* JADX INFO: renamed from: e */
        public Map m10616e() {
            return this.f9549a;
        }

        /* JADX INFO: renamed from: f */
        public final C2282n m10617f(int i8) {
            TreeMap treeMap = (TreeMap) this.f9549a.get(Integer.valueOf(i8));
            if (treeMap == null) {
                return null;
            }
            return AbstractC2287s.m10704a(treeMap, treeMap.descendingKeySet());
        }

        /* JADX INFO: renamed from: g */
        public final C2282n m10618g(int i8) {
            TreeMap treeMap = (TreeMap) this.f9549a.get(Integer.valueOf(i8));
            if (treeMap == null) {
                return null;
            }
            return AbstractC2287s.m10704a(treeMap, treeMap.keySet());
        }
    }

    /* JADX INFO: renamed from: R1.y$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class f {
    }

    /* JADX INFO: renamed from: R1.y$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final /* synthetic */ class g extends AbstractC6230l implements InterfaceC6112a {
        g(Object obj) {
            super(0, obj, AbstractC2246y.class, "onClosed", "onClosed()V", 0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m10619n();
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m10619n() {
            ((AbstractC2246y) this.f27864o).m10549Q();
        }
    }

    /* JADX INFO: renamed from: R1.y$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final /* synthetic */ class h extends AbstractC6230l implements InterfaceC6127p {
        h(Object obj) {
            super(2, obj, AbstractC2203B.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            return AbstractC2247z.m10622a((AbstractC2246y) this.f27864o, interfaceC6123l, interfaceC2717e);
        }
    }

    /* JADX INFO: renamed from: R1.y$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final /* synthetic */ class i extends AbstractC6230l implements InterfaceC6127p {
        i(Object obj) {
            super(2, obj, AbstractC2203B.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            return AbstractC2247z.m10622a((AbstractC2246y) this.f27864o, interfaceC6123l, interfaceC2717e);
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m10546J() {
        m10579g();
        InterfaceC3145d interfaceC3145dMo12215o0 = m10593v().mo12215o0();
        if (!interfaceC3145dMo12215o0.mo12236j()) {
            m10592u().m21670C();
        }
        if (interfaceC3145dMo12215o0.mo12229Q0()) {
            interfaceC3145dMo12215o0.mo12233h0();
        } else {
            interfaceC3145dMo12215o0.mo12237o();
        }
    }

    /* JADX INFO: renamed from: K */
    private final void m10547K() {
        m10593v().mo12215o0().mo12240t0();
        if (m10567H()) {
            return;
        }
        m10592u().m21679w();
    }

    /* JADX INFO: renamed from: P */
    private final boolean m10548P() {
        InterfaceC2721i interfaceC2721i = (InterfaceC2721i) this.f9514m.get();
        return (interfaceC2721i != null ? (C2212K) interfaceC2721i.mo10367c(C2212K.f9335o) : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final void m10549Q() {
        InterfaceC7001O interfaceC7001O = this.f9504c;
        C2241t c2241t = null;
        if (interfaceC7001O == null) {
            AbstractC6232n.m31013o("coroutineScope");
            interfaceC7001O = null;
        }
        AbstractC7003P.m33197c(interfaceC7001O, null, 1, null);
        m10592u().m21668A();
        C2241t c2241t2 = this.f9508g;
        if (c2241t2 == null) {
            AbstractC6232n.m31013o("connectionManager");
        } else {
            c2241t = c2241t2;
        }
        c2241t.m10541F();
    }

    /* JADX INFO: renamed from: S */
    private final Object m10550S(final InterfaceC6112a interfaceC6112a) {
        if (!m10566G()) {
            return AbstractC2666b.m12586d(this, false, true, new InterfaceC6123l() { // from class: R1.x
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return AbstractC2246y.m10553X(interfaceC6112a, (InterfaceC3041b) obj);
                }
            });
        }
        m10581i();
        try {
            Object objMo1354c = interfaceC6112a.mo1354c();
            m10576Y();
            return objMo1354c;
        } finally {
            m10588q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final C2267A m10551V(Runnable runnable) {
        runnable.run();
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final Object m10552W(Callable callable) {
        return callable.call();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Object m10553X(InterfaceC6112a interfaceC6112a, InterfaceC3041b interfaceC3041b) {
        AbstractC6232n.m31003e(interfaceC3041b, "it");
        return interfaceC6112a.mo1354c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final InterfaceC3146e m10559l(AbstractC2246y abstractC2246y, C2226e c2226e) {
        AbstractC6232n.m31003e(c2226e, "config");
        return abstractC2246y.mo10587p(c2226e);
    }

    /* JADX INFO: renamed from: A */
    public final Map m10560A() {
        return m10597z();
    }

    /* JADX INFO: renamed from: B */
    protected Map mo10561B() {
        return AbstractC2345G.m10924i();
    }

    /* JADX INFO: renamed from: C */
    public final ThreadLocal m10562C() {
        return this.f9514m;
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC2721i m10563D() {
        InterfaceC2721i interfaceC2721i = this.f9505d;
        if (interfaceC2721i != null) {
            return interfaceC2721i;
        }
        AbstractC6232n.m31013o("transactionContext");
        return null;
    }

    /* JADX INFO: renamed from: E */
    public Executor m10564E() {
        Executor executor = this.f9507f;
        if (executor != null) {
            return executor;
        }
        AbstractC6232n.m31013o("internalTransactionExecutor");
        return null;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m10565F() {
        return this.f9516o;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m10566G() {
        C2241t c2241t = this.f9508g;
        if (c2241t == null) {
            AbstractC6232n.m31013o("connectionManager");
            c2241t = null;
        }
        return c2241t.m10542G() != null;
    }

    /* JADX INFO: renamed from: H */
    public boolean m10567H() {
        return m10572O() && m10593v().mo12215o0().mo12236j();
    }

    /* JADX INFO: renamed from: I */
    public void m10568I(C2226e c2226e) {
        InterfaceC2721i interfaceC2721iMo33193h;
        AbstractC6232n.m31003e(c2226e, "configuration");
        this.f9503b = c2226e;
        this.f9516o = c2226e.m10504e();
        this.f9508g = m10584m(c2226e);
        this.f9509h = mo10585n();
        AbstractC2247z.m10624c(this, c2226e);
        AbstractC2247z.m10626e(this, c2226e);
        InterfaceC2721i interfaceC2721i = c2226e.f9463u;
        InterfaceC7001O interfaceC7001O = null;
        if (interfaceC2721i != null) {
            InterfaceC2721i.b bVarMo10367c = interfaceC2721i.mo10367c(InterfaceC2718f.f11419a);
            AbstractC6232n.m31001c(bVarMo10367c, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            AbstractC6993K abstractC6993K = (AbstractC6993K) bVarMo10367c;
            Executor executorM33389a = AbstractC7073u0.m33389a(abstractC6993K);
            this.f9506e = executorM33389a;
            if (executorM33389a == null) {
                AbstractC6232n.m31013o("internalQueryExecutor");
                executorM33389a = null;
            }
            this.f9507f = new ExecutorC2214M(executorM33389a);
            this.f9504c = AbstractC7003P.m33195a(c2226e.f9463u.mo10364W0(AbstractC7015V0.m33219a((InterfaceC6976B0) c2226e.f9463u.mo10367c(InterfaceC6976B0.f30661l))));
            if (m10566G()) {
                InterfaceC7001O interfaceC7001O2 = this.f9504c;
                if (interfaceC7001O2 == null) {
                    AbstractC6232n.m31013o("coroutineScope");
                    interfaceC7001O2 = null;
                }
                interfaceC2721iMo33193h = interfaceC7001O2.mo33193h().mo10364W0(abstractC6993K.m33184g1(1));
            } else {
                InterfaceC7001O interfaceC7001O3 = this.f9504c;
                if (interfaceC7001O3 == null) {
                    AbstractC6232n.m31013o("coroutineScope");
                    interfaceC7001O3 = null;
                }
                interfaceC2721iMo33193h = interfaceC7001O3.mo33193h();
            }
            this.f9505d = interfaceC2721iMo33193h;
        } else {
            this.f9506e = c2226e.f9450h;
            this.f9507f = new ExecutorC2214M(c2226e.f9451i);
            Executor executor = this.f9506e;
            if (executor == null) {
                AbstractC6232n.m31013o("internalQueryExecutor");
                executor = null;
            }
            InterfaceC7001O interfaceC7001OM33195a = AbstractC7003P.m33195a(AbstractC7073u0.m33390b(executor).mo10364W0(AbstractC7015V0.m33220b(null, 1, null)));
            this.f9504c = interfaceC7001OM33195a;
            if (interfaceC7001OM33195a == null) {
                AbstractC6232n.m31013o("coroutineScope");
                interfaceC7001OM33195a = null;
            }
            InterfaceC2721i interfaceC2721iMo33193h2 = interfaceC7001OM33195a.mo33193h();
            Executor executor2 = this.f9507f;
            if (executor2 == null) {
                AbstractC6232n.m31013o("internalTransactionExecutor");
                executor2 = null;
            }
            this.f9505d = interfaceC2721iMo33193h2.mo10364W0(AbstractC7073u0.m33390b(executor2));
        }
        this.f9511j = c2226e.f9448f;
        C2241t c2241t = this.f9508g;
        if (c2241t == null) {
            AbstractC6232n.m31013o("connectionManager");
            c2241t = null;
        }
        InterfaceC3146e interfaceC3146eM10542G = c2241t.m10542G();
        if (interfaceC3146eM10542G != null) {
            while (!(interfaceC3146eM10542G instanceof C2592m)) {
                if (!(interfaceC3146eM10542G instanceof InterfaceC2227f)) {
                    interfaceC3146eM10542G = null;
                    break;
                }
                interfaceC3146eM10542G = ((InterfaceC2227f) interfaceC3146eM10542G).mo10507a();
            }
        } else {
            interfaceC3146eM10542G = null;
            break;
        }
        C2592m c2592m = (C2592m) interfaceC3146eM10542G;
        if (c2592m != null) {
            c2592m.m12264k(c2226e);
        }
        C2241t c2241t2 = this.f9508g;
        if (c2241t2 == null) {
            AbstractC6232n.m31013o("connectionManager");
            c2241t2 = null;
        }
        InterfaceC3146e interfaceC3146eM10542G2 = c2241t2.m10542G();
        if (interfaceC3146eM10542G2 != null) {
            while (!(interfaceC3146eM10542G2 instanceof C2586g)) {
                if (!(interfaceC3146eM10542G2 instanceof InterfaceC2227f)) {
                    interfaceC3146eM10542G2 = null;
                    break;
                }
                interfaceC3146eM10542G2 = ((InterfaceC2227f) interfaceC3146eM10542G2).mo10507a();
            }
        } else {
            interfaceC3146eM10542G2 = null;
            break;
        }
        C2586g c2586g = (C2586g) interfaceC3146eM10542G2;
        if (c2586g != null) {
            this.f9513l = c2586g.m12214b();
            C2581b c2581bM12214b = c2586g.m12214b();
            InterfaceC7001O interfaceC7001O4 = this.f9504c;
            if (interfaceC7001O4 == null) {
                AbstractC6232n.m31013o("coroutineScope");
            } else {
                interfaceC7001O = interfaceC7001O4;
            }
            c2581bM12214b.m12210k(interfaceC7001O);
            m10592u().m21681z(c2586g.m12214b());
        }
        if (c2226e.f9452j != null) {
            if (c2226e.f9444b == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            m10592u().m21675o(c2226e.f9443a, c2226e.f9444b, c2226e.f9452j);
        }
    }

    /* JADX INFO: renamed from: L */
    protected final void m10569L(InterfaceC3041b interfaceC3041b) {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        m10592u().m21676p(interfaceC3041b);
    }

    /* JADX INFO: renamed from: M */
    protected void m10570M(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        m10569L(new C4326a(interfaceC3145d));
    }

    /* JADX INFO: renamed from: N */
    public final boolean m10571N() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m10572O() {
        C2581b c2581b = this.f9513l;
        if (c2581b != null) {
            InterfaceC3145d interfaceC3145dM12208i = c2581b.m12208i();
            if (interfaceC3145dM12208i != null) {
                return interfaceC3145dM12208i.isOpen();
            }
            return false;
        }
        C2241t c2241t = this.f9508g;
        if (c2241t == null) {
            AbstractC6232n.m31013o("connectionManager");
            c2241t = null;
        }
        return c2241t.m10543J();
    }

    /* JADX INFO: renamed from: R */
    public Cursor m10573R(InterfaceC3148g interfaceC3148g, CancellationSignal cancellationSignal) {
        AbstractC6232n.m31003e(interfaceC3148g, "query");
        m10579g();
        m10580h();
        return cancellationSignal != null ? m10593v().mo12215o0().mo12226E(interfaceC3148g, cancellationSignal) : m10593v().mo12215o0().mo12242z0(interfaceC3148g);
    }

    /* JADX INFO: renamed from: T */
    public Object m10574T(final Callable callable) {
        AbstractC6232n.m31003e(callable, "body");
        return m10550S(new InterfaceC6112a() { // from class: R1.w
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return AbstractC2246y.m10552W(callable);
            }
        });
    }

    /* JADX INFO: renamed from: U */
    public void m10575U(final Runnable runnable) {
        AbstractC6232n.m31003e(runnable, "body");
        m10550S(new InterfaceC6112a() { // from class: R1.u
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return AbstractC2246y.m10551V(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public void m10576Y() {
        m10593v().mo12215o0().mo12231e0();
    }

    /* JADX INFO: renamed from: Z */
    public final Object m10577Z(boolean z8, InterfaceC6127p interfaceC6127p, InterfaceC2717e interfaceC2717e) {
        AbstractC2247z.m10623b(this);
        C2241t c2241t = this.f9508g;
        if (c2241t == null) {
            AbstractC6232n.m31013o("connectionManager");
            c2241t = null;
        }
        return c2241t.m10544K(z8, interfaceC6127p, interfaceC2717e);
    }

    /* JADX INFO: renamed from: f */
    public final void m10578f(InterfaceC6677b interfaceC6677b, Object obj) {
        AbstractC6232n.m31003e(interfaceC6677b, "kclass");
        AbstractC6232n.m31003e(obj, "converter");
        this.f9515n.put(interfaceC6677b, obj);
    }

    /* JADX INFO: renamed from: g */
    public void m10579g() {
        if (!this.f9511j && m10571N()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* JADX INFO: renamed from: h */
    public void m10580h() {
        if (m10566G() && !m10567H() && m10548P()) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    /* JADX INFO: renamed from: i */
    public void m10581i() {
        m10579g();
        m10546J();
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC3149h m10582j(String str) {
        AbstractC6232n.m31003e(str, "sql");
        m10579g();
        m10580h();
        return m10593v().mo12215o0().mo12227H(str);
    }

    /* JADX INFO: renamed from: k */
    public List m10583k(Map map) {
        AbstractC6232n.m31003e(map, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC2345G.m10920e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(AbstractC6023a.m30409a((InterfaceC6677b) entry.getKey()), entry.getValue());
        }
        return mo10589r(linkedHashMap);
    }

    /* JADX INFO: renamed from: m */
    public final C2241t m10584m(C2226e c2226e) {
        AbstractC2206E abstractC2206E;
        AbstractC6232n.m31003e(c2226e, "configuration");
        try {
            InterfaceC2207F interfaceC2207FMo10586o = mo10586o();
            AbstractC6232n.m31001c(interfaceC2207FMo10586o, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            abstractC2206E = (AbstractC2206E) interfaceC2207FMo10586o;
        } catch (C2281m unused) {
            abstractC2206E = null;
        }
        return abstractC2206E == null ? new C2241t(c2226e, new InterfaceC6123l() { // from class: R1.v
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return AbstractC2246y.m10559l(this.f9498n, (C2226e) obj);
            }
        }, new h(this)) : new C2241t(c2226e, abstractC2206E, new i(this));
    }

    /* JADX INFO: renamed from: n */
    protected abstract C4132c mo10585n();

    /* JADX INFO: renamed from: o */
    protected InterfaceC2207F mo10586o() {
        throw new C2281m(null, 1, null);
    }

    /* JADX INFO: renamed from: p */
    protected InterfaceC3146e mo10587p(C2226e c2226e) {
        AbstractC6232n.m31003e(c2226e, "config");
        throw new C2281m(null, 1, null);
    }

    /* JADX INFO: renamed from: q */
    public void m10588q() {
        m10547K();
    }

    /* JADX INFO: renamed from: r */
    public List mo10589r(Map map) {
        AbstractC6232n.m31003e(map, "autoMigrationSpecs");
        return AbstractC2370p.m11036j();
    }

    /* JADX INFO: renamed from: s */
    public final C2321a m10590s() {
        return this.f9510i;
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC7001O m10591t() {
        InterfaceC7001O interfaceC7001O = this.f9504c;
        if (interfaceC7001O != null) {
            return interfaceC7001O;
        }
        AbstractC6232n.m31013o("coroutineScope");
        return null;
    }

    /* JADX INFO: renamed from: u */
    public C4132c m10592u() {
        C4132c c4132c = this.f9509h;
        if (c4132c != null) {
            return c4132c;
        }
        AbstractC6232n.m31013o("internalTracker");
        return null;
    }

    /* JADX INFO: renamed from: v */
    public InterfaceC3146e m10593v() {
        C2241t c2241t = this.f9508g;
        if (c2241t == null) {
            AbstractC6232n.m31013o("connectionManager");
            c2241t = null;
        }
        InterfaceC3146e interfaceC3146eM10542G = c2241t.m10542G();
        if (interfaceC3146eM10542G != null) {
            return interfaceC3146eM10542G;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC2721i m10594w() {
        InterfaceC7001O interfaceC7001O = this.f9504c;
        if (interfaceC7001O == null) {
            AbstractC6232n.m31013o("coroutineScope");
            interfaceC7001O = null;
        }
        return interfaceC7001O.mo33193h();
    }

    /* JADX INFO: renamed from: x */
    public Set m10595x() {
        Set setMo10596y = mo10596y();
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(setMo10596y, 10));
        Iterator it = setMo10596y.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC6023a.m30411c((Class) it.next()));
        }
        return AbstractC2370p.m11093o0(arrayList);
    }

    /* JADX INFO: renamed from: y */
    public Set mo10596y() {
        return AbstractC2351M.m10940d();
    }

    /* JADX INFO: renamed from: z */
    protected Map m10597z() {
        Set<Map.Entry> setEntrySet = mo10561B().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC6584d.m32088b(AbstractC2345G.m10920e(AbstractC2370p.m11047u(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            InterfaceC6677b interfaceC6677bM30411c = AbstractC6023a.m30411c(cls);
            ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC6023a.m30411c((Class) it.next()));
            }
            C2282n c2282nM10704a = AbstractC2287s.m10704a(interfaceC6677bM30411c, arrayList);
            linkedHashMap.put(c2282nM10704a.m10691c(), c2282nM10704a.m10692d());
        }
        return linkedHashMap;
    }
}
