package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.room.C4132c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p155R1.AbstractC2246y;
import p155R1.AbstractC2247z;
import p155R1.C2221U;
import p155R1.C2232k;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p173T1.AbstractC2427r;
import p191V1.C2581b;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p227Z1.InterfaceC3041b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7001O;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: androidx.room.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4132c {

    /* JADX INFO: renamed from: p */
    public static final a f19283p = new a(null);

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f19284a;

    /* JADX INFO: renamed from: b */
    private final Map f19285b;

    /* JADX INFO: renamed from: c */
    private final Map f19286c;

    /* JADX INFO: renamed from: d */
    private final String[] f19287d;

    /* JADX INFO: renamed from: e */
    private final C2221U f19288e;

    /* JADX INFO: renamed from: f */
    private final Map f19289f;

    /* JADX INFO: renamed from: g */
    private final ReentrantLock f19290g;

    /* JADX INFO: renamed from: h */
    private final AtomicInteger f19291h;

    /* JADX INFO: renamed from: i */
    private C2581b f19292i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC6112a f19293j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC6112a f19294k;

    /* JADX INFO: renamed from: l */
    private final C2232k f19295l;

    /* JADX INFO: renamed from: m */
    private Intent f19296m;

    /* JADX INFO: renamed from: n */
    private C4133d f19297n;

    /* JADX INFO: renamed from: o */
    private final Object f19298o;

    /* JADX INFO: renamed from: androidx.room.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private final String[] f19299a;

        public b(String[] strArr) {
            AbstractC6232n.m31003e(strArr, "tables");
            this.f19299a = strArr;
        }

        /* JADX INFO: renamed from: a */
        public final String[] m21682a() {
            return this.f19299a;
        }

        /* JADX INFO: renamed from: b */
        public abstract boolean mo21683b();

        /* JADX INFO: renamed from: c */
        public abstract void mo21684c(Set set);
    }

    /* JADX INFO: renamed from: androidx.room.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f19300n;

        c(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C4132c.this.new c(interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            return ((c) create(interfaceC7385f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f19300n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            C4132c.this.f19291h.incrementAndGet();
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6562m implements InterfaceC6128q {

        /* JADX INFO: renamed from: n */
        int f19302n;

        d(InterfaceC2717e interfaceC2717e) {
            super(3, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6128q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo2553e(InterfaceC7385f interfaceC7385f, Throwable th, InterfaceC2717e interfaceC2717e) {
            return C4132c.this.new d(interfaceC2717e).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f19302n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            C4132c.this.f19291h.decrementAndGet();
            return C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final /* synthetic */ class e extends AbstractC6230l implements InterfaceC6123l {
        e(Object obj) {
            super(1, obj, C4132c.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo103a(Object obj) {
            m21687n((Set) obj);
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m21687n(Set set) {
            AbstractC6232n.m31003e(set, "p0");
            ((C4132c) this.f27864o).m21663q(set);
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f19304n;

        f(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C4132c.this.new f(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f19304n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                C2221U c2221u = C4132c.this.f19288e;
                this.f19304n = 1;
                if (c2221u.m10452x(this) == objE) {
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
            return ((f) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final /* synthetic */ class g extends AbstractC6230l implements InterfaceC6112a {
        g(Object obj) {
            super(0, obj, C4132c.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m21688n();
            return C2267A.f9604a;
        }

        /* JADX INFO: renamed from: n */
        public final void m21688n() {
            ((C4132c) this.f27864o).m21664s();
        }
    }

    /* JADX INFO: renamed from: androidx.room.c$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class h extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f19306n;

        h(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C4132c.this.new h(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f19306n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                C4132c c4132c = C4132c.this;
                this.f19306n = 1;
                if (c4132c.m21669B(this) == objE) {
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
            return ((h) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C4132c(AbstractC2246y abstractC2246y, Map map, Map map2, String... strArr) {
        AbstractC6232n.m31003e(abstractC2246y, "database");
        AbstractC6232n.m31003e(map, "shadowTablesMap");
        AbstractC6232n.m31003e(map2, "viewTables");
        AbstractC6232n.m31003e(strArr, "tableNames");
        this.f19284a = abstractC2246y;
        this.f19285b = map;
        this.f19286c = map2;
        this.f19287d = strArr;
        C2221U c2221u = new C2221U(abstractC2246y, map, map2, strArr, abstractC2246y.m10565F(), new e(this));
        this.f19288e = c2221u;
        this.f19289f = new LinkedHashMap();
        this.f19290g = new ReentrantLock();
        this.f19291h = new AtomicInteger(0);
        this.f19293j = new InterfaceC6112a() { // from class: R1.l
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C4132c.m21666u(this.f9469n);
            }
        };
        this.f19294k = new InterfaceC6112a() { // from class: R1.m
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C4132c.m21665t(this.f9470n);
            }
        };
        this.f19295l = new C2232k(abstractC2246y);
        this.f19298o = new Object();
        c2221u.m10451u(new InterfaceC6112a() { // from class: R1.n
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return Boolean.valueOf(C4132c.m21656d(this.f9471n));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m21656d(C4132c c4132c) {
        return !c4132c.f19284a.m10566G() || c4132c.f19284a.m10572O();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m21661i(b bVar) {
        C2282n c2282nM10453y = this.f19288e.m10453y(bVar.m21682a());
        String[] strArr = (String[]) c2282nM10453y.m10689a();
        int[] iArr = (int[]) c2282nM10453y.m10690b();
        C4134e c4134e = new C4134e(bVar, iArr, strArr);
        ReentrantLock reentrantLock = this.f19290g;
        reentrantLock.lock();
        try {
            C4134e c4134e2 = this.f19289f.containsKey(bVar) ? (C4134e) AbstractC2345G.m10925j(this.f19289f, bVar) : (C4134e) this.f19289f.put(bVar, c4134e);
            reentrantLock.unlock();
            return c4134e2 == null && this.f19288e.m10447p(iArr);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private final List m21662l() {
        ReentrantLock reentrantLock = this.f19290g;
        reentrantLock.lock();
        try {
            return AbstractC2370p.m11089k0(this.f19289f.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m21663q(Set set) {
        ReentrantLock reentrantLock = this.f19290g;
        reentrantLock.lock();
        try {
            List listK0 = AbstractC2370p.m11089k0(this.f19289f.values());
            reentrantLock.unlock();
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                ((C4134e) it.next()).m21703c(set);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m21664s() {
        synchronized (this.f19298o) {
            try {
                C4133d c4133d = this.f19297n;
                if (c4133d != null) {
                    List listM21662l = m21662l();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listM21662l) {
                        if (!((b) obj).mo21683b()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty() && this.f19291h.get() == 0) {
                        c4133d.m21700l();
                    }
                }
                this.f19288e.m10450s();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final C2267A m21665t(C4132c c4132c) {
        C2581b c2581b = c4132c.f19292i;
        if (c2581b != null) {
            c2581b.m12206g();
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final C2267A m21666u(C4132c c4132c) {
        C2581b c2581b = c4132c.f19292i;
        if (c2581b != null) {
            c2581b.m12209j();
        }
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: y */
    private final boolean m21667y(b bVar) {
        ReentrantLock reentrantLock = this.f19290g;
        reentrantLock.lock();
        try {
            C4134e c4134e = (C4134e) this.f19289f.remove(bVar);
            reentrantLock.unlock();
            return c4134e != null && this.f19288e.m10448q(c4134e.m21702b());
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m21668A() {
        C4133d c4133d = this.f19297n;
        if (c4133d != null) {
            c4133d.m21700l();
        }
    }

    /* JADX INFO: renamed from: B */
    public final Object m21669B(InterfaceC2717e interfaceC2717e) throws Throwable {
        AbstractC2247z.m10623b(this.f19284a);
        Object objM10452x = this.f19288e.m10452x(interfaceC2717e);
        return objM10452x == AbstractC2870b.m13422e() ? objM10452x : C2267A.f9604a;
    }

    /* JADX INFO: renamed from: C */
    public final void m21670C() {
        AbstractC2427r.m11380a(new h(null));
    }

    /* JADX INFO: renamed from: j */
    public final void m21671j(b bVar) {
        AbstractC6232n.m31003e(bVar, "observer");
        if (!bVar.mo21683b()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        m21661i(bVar);
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC7384e m21672k(String[] strArr, boolean z8) {
        AbstractC6232n.m31003e(strArr, "tables");
        AbstractC2247z.m10623b(this.f19284a);
        C2282n c2282nM10453y = this.f19288e.m10453y(strArr);
        String[] strArr2 = (String[]) c2282nM10453y.m10689a();
        InterfaceC7384e interfaceC7384eM10446m = this.f19288e.m10446m(strArr2, (int[]) c2282nM10453y.m10690b(), z8);
        C4133d c4133d = this.f19297n;
        InterfaceC7384e interfaceC7384eM21697h = c4133d != null ? c4133d.m21697h(strArr2) : null;
        if (interfaceC7384eM21697h != null) {
            interfaceC7384eM10446m = AbstractC7386g.m34750s(interfaceC7384eM10446m, interfaceC7384eM21697h);
        }
        return AbstractC7386g.m34751t(AbstractC7386g.m34753v(interfaceC7384eM10446m, new c(null)), new d(null));
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC2246y m21673m() {
        return this.f19284a;
    }

    /* JADX INFO: renamed from: n */
    public final String[] m21674n() {
        return this.f19287d;
    }

    /* JADX INFO: renamed from: o */
    public final void m21675o(Context context, String str, Intent intent) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(intent, "serviceIntent");
        this.f19296m = intent;
        this.f19297n = new C4133d(context, str, this);
    }

    /* JADX INFO: renamed from: p */
    public final void m21676p(InterfaceC3041b interfaceC3041b) {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        this.f19288e.m10445l(interfaceC3041b);
        synchronized (this.f19298o) {
            try {
                C4133d c4133d = this.f19297n;
                if (c4133d != null) {
                    Intent intent = this.f19296m;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    c4133d.m21699k(intent);
                    C2267A c2267a = C2267A.f9604a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m21677r(Set set) {
        AbstractC6232n.m31003e(set, "tables");
        ReentrantLock reentrantLock = this.f19290g;
        reentrantLock.lock();
        try {
            List<C4134e> listK0 = AbstractC2370p.m11089k0(this.f19289f.values());
            reentrantLock.unlock();
            for (C4134e c4134e : listK0) {
                if (!c4134e.m21701a().mo21683b()) {
                    c4134e.m21704d(set);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m21678v() {
        if (this.f19284a.m10590s().m10827b()) {
            return;
        }
        this.f19288e.m10449r(this.f19293j, this.f19294k);
    }

    /* JADX INFO: renamed from: w */
    public void m21679w() {
        this.f19288e.m10449r(this.f19293j, this.f19294k);
    }

    /* JADX INFO: renamed from: x */
    public void m21680x(b bVar) {
        AbstractC6232n.m31003e(bVar, "observer");
        if (m21667y(bVar)) {
            AbstractC2427r.m11380a(new f(null));
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m21681z(C2581b c2581b) {
        AbstractC6232n.m31003e(c2581b, "autoCloser");
        this.f19292i = c2581b;
        c2581b.m12213n(new g(this));
    }
}
