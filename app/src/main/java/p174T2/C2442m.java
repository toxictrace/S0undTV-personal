package p174T2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.C4422f;
import com.bumptech.glide.EnumC4429j;
import java.util.Map;
import java.util.concurrent.Executor;
import p126O.InterfaceC1767e;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;
import p192V2.C2595b;
import p192V2.InterfaceC2594a;
import p192V2.InterfaceC2601h;
import p201W2.ExecutorServiceC2680a;
import p330j3.InterfaceC6472i;
import p366n3.AbstractC6721g;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;
import p375o3.AbstractC6774a;

/* JADX INFO: renamed from: T2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2442m implements InterfaceC2444o, InterfaceC2601h.a, C2447r.a {

    /* JADX INFO: renamed from: i */
    private static final boolean f10270i = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a */
    private final C2450u f10271a;

    /* JADX INFO: renamed from: b */
    private final C2446q f10272b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2601h f10273c;

    /* JADX INFO: renamed from: d */
    private final b f10274d;

    /* JADX INFO: renamed from: e */
    private final C2428A f10275e;

    /* JADX INFO: renamed from: f */
    private final c f10276f;

    /* JADX INFO: renamed from: g */
    private final a f10277g;

    /* JADX INFO: renamed from: h */
    private final C2430a f10278h;

    /* JADX INFO: renamed from: T2.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        final RunnableC2439j.e f10279a;

        /* JADX INFO: renamed from: b */
        final InterfaceC1767e f10280b = AbstractC6774a.m32461d(150, new C8058a());

        /* JADX INFO: renamed from: c */
        private int f10281c;

        /* JADX INFO: renamed from: T2.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8058a implements AbstractC6774a.d {
            C8058a() {
            }

            @Override // p375o3.AbstractC6774a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public RunnableC2439j mo11494a() {
                a aVar = a.this;
                return new RunnableC2439j(aVar.f10279a, aVar.f10280b);
            }
        }

        a(RunnableC2439j.e eVar) {
            this.f10279a = eVar;
        }

        /* JADX INFO: renamed from: a */
        RunnableC2439j m11493a(C4422f c4422f, Object obj, C2445p c2445p, InterfaceC2253f interfaceC2253f, int i8, int i9, Class cls, Class cls2, EnumC4429j enumC4429j, AbstractC2441l abstractC2441l, Map map, boolean z8, boolean z9, boolean z10, C2256i c2256i, RunnableC2439j.b bVar) {
            RunnableC2439j runnableC2439j = (RunnableC2439j) AbstractC6725k.m32302e((RunnableC2439j) this.f10280b.mo8435b());
            int i10 = this.f10281c;
            this.f10281c = i10 + 1;
            return runnableC2439j.m11456t(c4422f, obj, c2445p, interfaceC2253f, i8, i9, cls, cls2, enumC4429j, abstractC2441l, map, z8, z9, z10, c2256i, bVar, i10);
        }
    }

    /* JADX INFO: renamed from: T2.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        final ExecutorServiceC2680a f10283a;

        /* JADX INFO: renamed from: b */
        final ExecutorServiceC2680a f10284b;

        /* JADX INFO: renamed from: c */
        final ExecutorServiceC2680a f10285c;

        /* JADX INFO: renamed from: d */
        final ExecutorServiceC2680a f10286d;

        /* JADX INFO: renamed from: e */
        final InterfaceC2444o f10287e;

        /* JADX INFO: renamed from: f */
        final C2447r.a f10288f;

        /* JADX INFO: renamed from: g */
        final InterfaceC1767e f10289g = AbstractC6774a.m32461d(150, new a());

        /* JADX INFO: renamed from: T2.m$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements AbstractC6774a.d {
            a() {
            }

            @Override // p375o3.AbstractC6774a.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C2443n mo11494a() {
                b bVar = b.this;
                return new C2443n(bVar.f10283a, bVar.f10284b, bVar.f10285c, bVar.f10286d, bVar.f10287e, bVar.f10288f, bVar.f10289g);
            }
        }

        b(ExecutorServiceC2680a executorServiceC2680a, ExecutorServiceC2680a executorServiceC2680a2, ExecutorServiceC2680a executorServiceC2680a3, ExecutorServiceC2680a executorServiceC2680a4, InterfaceC2444o interfaceC2444o, C2447r.a aVar) {
            this.f10283a = executorServiceC2680a;
            this.f10284b = executorServiceC2680a2;
            this.f10285c = executorServiceC2680a3;
            this.f10286d = executorServiceC2680a4;
            this.f10287e = interfaceC2444o;
            this.f10288f = aVar;
        }

        /* JADX INFO: renamed from: a */
        C2443n m11496a(InterfaceC2253f interfaceC2253f, boolean z8, boolean z9, boolean z10, boolean z11) {
            return ((C2443n) AbstractC6725k.m32302e((C2443n) this.f10289g.mo8435b())).m11508l(interfaceC2253f, z8, z9, z10, z11);
        }
    }

    /* JADX INFO: renamed from: T2.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements RunnableC2439j.e {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2594a.a f10291a;

        /* JADX INFO: renamed from: b */
        private volatile InterfaceC2594a f10292b;

        c(InterfaceC2594a.a aVar) {
            this.f10291a = aVar;
        }

        @Override // p174T2.RunnableC2439j.e
        /* JADX INFO: renamed from: a */
        public InterfaceC2594a mo11465a() {
            if (this.f10292b == null) {
                synchronized (this) {
                    try {
                        if (this.f10292b == null) {
                            this.f10292b = this.f10291a.build();
                        }
                        if (this.f10292b == null) {
                            this.f10292b = new C2595b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f10292b;
        }
    }

    /* JADX INFO: renamed from: T2.m$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class d {

        /* JADX INFO: renamed from: a */
        private final C2443n f10293a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC6472i f10294b;

        d(InterfaceC6472i interfaceC6472i, C2443n c2443n) {
            this.f10294b = interfaceC6472i;
            this.f10293a = c2443n;
        }

        /* JADX INFO: renamed from: a */
        public void m11498a() {
            synchronized (C2442m.this) {
                this.f10293a.m11512r(this.f10294b);
            }
        }
    }

    public C2442m(InterfaceC2601h interfaceC2601h, InterfaceC2594a.a aVar, ExecutorServiceC2680a executorServiceC2680a, ExecutorServiceC2680a executorServiceC2680a2, ExecutorServiceC2680a executorServiceC2680a3, ExecutorServiceC2680a executorServiceC2680a4, boolean z8) {
        this(interfaceC2601h, aVar, executorServiceC2680a, executorServiceC2680a2, executorServiceC2680a3, executorServiceC2680a4, null, null, null, null, null, null, z8);
    }

    /* JADX INFO: renamed from: e */
    private C2447r m11480e(InterfaceC2253f interfaceC2253f) {
        InterfaceC2453x interfaceC2453xMo12277f = this.f10273c.mo12277f(interfaceC2253f);
        if (interfaceC2453xMo12277f == null) {
            return null;
        }
        return interfaceC2453xMo12277f instanceof C2447r ? (C2447r) interfaceC2453xMo12277f : new C2447r(interfaceC2453xMo12277f, true, true, interfaceC2253f, this);
    }

    /* JADX INFO: renamed from: g */
    private C2447r m11481g(InterfaceC2253f interfaceC2253f) {
        C2447r c2447rM11398e = this.f10278h.m11398e(interfaceC2253f);
        if (c2447rM11398e != null) {
            c2447rM11398e.m11521a();
        }
        return c2447rM11398e;
    }

    /* JADX INFO: renamed from: h */
    private C2447r m11482h(InterfaceC2253f interfaceC2253f) {
        C2447r c2447rM11480e = m11480e(interfaceC2253f);
        if (c2447rM11480e != null) {
            c2447rM11480e.m11521a();
            this.f10278h.m11394a(interfaceC2253f, c2447rM11480e);
        }
        return c2447rM11480e;
    }

    /* JADX INFO: renamed from: i */
    private C2447r m11483i(C2445p c2445p, boolean z8, long j8) {
        if (!z8) {
            return null;
        }
        C2447r c2447rM11481g = m11481g(c2445p);
        if (c2447rM11481g != null) {
            if (f10270i) {
                m11485k("Loaded resource from active resources", j8, c2445p);
            }
            if (Log.isLoggable("GlideMemoryTracking", 3)) {
                m11484j("active", c2445p, c2447rM11481g);
            }
            return c2447rM11481g;
        }
        C2447r c2447rM11482h = m11482h(c2445p);
        if (c2447rM11482h == null) {
            return null;
        }
        if (f10270i) {
            m11485k("Loaded resource from cache", j8, c2445p);
        }
        if (Log.isLoggable("GlideMemoryTracking", 3)) {
            m11484j("cache", c2445p, c2447rM11482h);
        }
        return c2447rM11482h;
    }

    /* JADX INFO: renamed from: j */
    private static void m11484j(String str, C2445p c2445p, C2447r c2447r) {
        Bitmap bitmap;
        if (Log.isLoggable("GlideMemoryTracking", 3)) {
            Object obj = c2447r.get();
            if (obj instanceof Bitmap) {
                bitmap = (Bitmap) obj;
            } else {
                bitmap = obj instanceof BitmapDrawable ? ((BitmapDrawable) obj).getBitmap() : null;
            }
            if (bitmap == null) {
                return;
            }
            Log.d("GlideMemoryTracking", "Engine [Device: " + Build.DEVICE + "]: Loaded bitmap [ID: " + System.identityHashCode(bitmap) + "] from memory cache (" + str + "). Size: [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] (" + AbstractC6726l.m32312i(bitmap) + " bytes)");
        }
    }

    /* JADX INFO: renamed from: k */
    private static void m11485k(String str, long j8, InterfaceC2253f interfaceC2253f) {
        Log.v("Engine", str + " in " + AbstractC6721g.m32285a(j8) + "ms, key: " + interfaceC2253f);
    }

    /* JADX INFO: renamed from: m */
    private d m11486m(C4422f c4422f, Object obj, InterfaceC2253f interfaceC2253f, int i8, int i9, Class cls, Class cls2, EnumC4429j enumC4429j, AbstractC2441l abstractC2441l, Map map, boolean z8, boolean z9, C2256i c2256i, boolean z10, boolean z11, boolean z12, boolean z13, InterfaceC6472i interfaceC6472i, Executor executor, C2445p c2445p, long j8) {
        C2443n c2443nM11538a = this.f10271a.m11538a(c2445p, z13);
        if (c2443nM11538a != null) {
            c2443nM11538a.m11502a(interfaceC6472i, executor);
            if (f10270i) {
                m11485k("Added to existing load", j8, c2445p);
            }
            return new d(interfaceC6472i, c2443nM11538a);
        }
        C2443n c2443nM11496a = this.f10274d.m11496a(c2445p, z10, z11, z12, z13);
        RunnableC2439j runnableC2439jM11493a = this.f10277g.m11493a(c4422f, obj, c2445p, interfaceC2253f, i8, i9, cls, cls2, enumC4429j, abstractC2441l, map, z8, z9, z13, c2256i, c2443nM11496a);
        this.f10271a.m11539c(c2445p, c2443nM11496a);
        c2443nM11496a.m11502a(interfaceC6472i, executor);
        c2443nM11496a.m11513s(runnableC2439jM11493a);
        if (f10270i) {
            m11485k("Started new load", j8, c2445p);
        }
        return new d(interfaceC6472i, c2443nM11496a);
    }

    @Override // p174T2.C2447r.a
    /* JADX INFO: renamed from: a */
    public void mo11487a(InterfaceC2253f interfaceC2253f, C2447r c2447r) {
        this.f10278h.m11397d(interfaceC2253f);
        if (c2447r.m11523f()) {
            this.f10273c.mo12275d(interfaceC2253f, c2447r);
        } else {
            this.f10275e.m11381a(c2447r, false);
        }
    }

    @Override // p192V2.InterfaceC2601h.a
    /* JADX INFO: renamed from: b */
    public void mo11488b(InterfaceC2453x interfaceC2453x) {
        this.f10275e.m11381a(interfaceC2453x, true);
    }

    @Override // p174T2.InterfaceC2444o
    /* JADX INFO: renamed from: c */
    public synchronized void mo11489c(C2443n c2443n, InterfaceC2253f interfaceC2253f, C2447r c2447r) {
        if (c2447r != null) {
            try {
                if (c2447r.m11523f()) {
                    this.f10278h.m11394a(interfaceC2253f, c2447r);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f10271a.m11540d(interfaceC2253f, c2443n);
    }

    @Override // p174T2.InterfaceC2444o
    /* JADX INFO: renamed from: d */
    public synchronized void mo11490d(C2443n c2443n, InterfaceC2253f interfaceC2253f) {
        this.f10271a.m11540d(interfaceC2253f, c2443n);
    }

    /* JADX INFO: renamed from: f */
    public d m11491f(C4422f c4422f, Object obj, InterfaceC2253f interfaceC2253f, int i8, int i9, Class cls, Class cls2, EnumC4429j enumC4429j, AbstractC2441l abstractC2441l, Map map, boolean z8, boolean z9, C2256i c2256i, boolean z10, boolean z11, boolean z12, boolean z13, InterfaceC6472i interfaceC6472i, Executor executor) {
        long jM32286b = f10270i ? AbstractC6721g.m32286b() : 0L;
        C2445p c2445pM11520a = this.f10272b.m11520a(obj, interfaceC2253f, i8, i9, map, cls, cls2, c2256i);
        synchronized (this) {
            try {
                C2447r c2447rM11483i = m11483i(c2445pM11520a, z10, jM32286b);
                if (c2447rM11483i == null) {
                    return m11486m(c4422f, obj, interfaceC2253f, i8, i9, cls, cls2, enumC4429j, abstractC2441l, map, z8, z9, c2256i, z10, z11, z12, z13, interfaceC6472i, executor, c2445pM11520a, jM32286b);
                }
                interfaceC6472i.mo31738b(c2447rM11483i, EnumC2248a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m11492l(InterfaceC2453x interfaceC2453x) {
        if (!(interfaceC2453x instanceof C2447r)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C2447r) interfaceC2453x).m11524g();
    }

    C2442m(InterfaceC2601h interfaceC2601h, InterfaceC2594a.a aVar, ExecutorServiceC2680a executorServiceC2680a, ExecutorServiceC2680a executorServiceC2680a2, ExecutorServiceC2680a executorServiceC2680a3, ExecutorServiceC2680a executorServiceC2680a4, C2450u c2450u, C2446q c2446q, C2430a c2430a, b bVar, a aVar2, C2428A c2428a, boolean z8) {
        this.f10273c = interfaceC2601h;
        c cVar = new c(aVar);
        this.f10276f = cVar;
        C2430a c2430a2 = c2430a == null ? new C2430a(z8) : c2430a;
        this.f10278h = c2430a2;
        c2430a2.m11399f(this);
        this.f10272b = c2446q == null ? new C2446q() : c2446q;
        this.f10271a = c2450u == null ? new C2450u() : c2450u;
        this.f10274d = bVar == null ? new b(executorServiceC2680a, executorServiceC2680a2, executorServiceC2680a3, executorServiceC2680a4, this, this) : bVar;
        this.f10277g = aVar2 == null ? new a(cVar) : aVar2;
        this.f10275e = c2428a == null ? new C2428A() : c2428a;
        interfaceC2601h.mo12276e(this);
    }
}
