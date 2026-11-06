package p278e0;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p408s.C7176p;

/* JADX INFO: renamed from: e0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5955c {

    /* JADX INFO: renamed from: j */
    private static final ThreadLocal f26524j = new ThreadLocal();

    /* JADX INFO: renamed from: e */
    private InterfaceC5962j f26529e;

    /* JADX INFO: renamed from: i */
    public e f26533i;

    /* JADX INFO: renamed from: a */
    private final C7176p f26525a = new C7176p();

    /* JADX INFO: renamed from: b */
    final ArrayList f26526b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final b f26527c = new b();

    /* JADX INFO: renamed from: d */
    private final Runnable f26528d = new Runnable() { // from class: e0.b
        @Override // java.lang.Runnable
        public final void run() {
            this.f26523n.f26527c.m29905a();
        }
    };

    /* JADX INFO: renamed from: f */
    long f26530f = 0;

    /* JADX INFO: renamed from: g */
    private boolean f26531g = false;

    /* JADX INFO: renamed from: h */
    public float f26532h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: renamed from: a */
        public void m29905a() {
            C5955c.this.f26530f = SystemClock.uptimeMillis();
            C5955c c5955c = C5955c.this;
            c5955c.m29901f(c5955c.f26530f);
            if (C5955c.this.f26526b.size() > 0) {
                C5955c.this.f26529e.mo29911a(C5955c.this.f26528d);
            }
        }
    }

    /* JADX INFO: renamed from: e0.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface c {
        /* JADX INFO: renamed from: a */
        boolean mo29906a(long j8);
    }

    /* JADX INFO: renamed from: e0.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class d implements e {

        /* JADX INFO: renamed from: a */
        ValueAnimator.DurationScaleChangeListener f26535a;

        public d() {
        }

        @Override // p278e0.C5955c.e
        /* JADX INFO: renamed from: a */
        public boolean mo29908a() {
            if (this.f26535a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: e0.f
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f9) {
                    C5955c.this.f26532h = f9;
                }
            };
            this.f26535a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }

        @Override // p278e0.C5955c.e
        /* JADX INFO: renamed from: b */
        public boolean mo29909b() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f26535a);
            this.f26535a = null;
            return zUnregisterDurationScaleChangeListener;
        }
    }

    /* JADX INFO: renamed from: e0.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo29908a();

        /* JADX INFO: renamed from: b */
        boolean mo29909b();
    }

    /* JADX INFO: renamed from: e0.c$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f implements InterfaceC5962j {

        /* JADX INFO: renamed from: a */
        private final Choreographer f26537a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b */
        private final Looper f26538b = Looper.myLooper();

        f() {
        }

        @Override // p278e0.InterfaceC5962j
        /* JADX INFO: renamed from: a */
        public void mo29911a(final Runnable runnable) {
            this.f26537a.postFrameCallback(new Choreographer.FrameCallback() { // from class: e0.g
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j8) {
                    runnable.run();
                }
            });
        }

        @Override // p278e0.InterfaceC5962j
        /* JADX INFO: renamed from: b */
        public boolean mo29912b() {
            return Thread.currentThread() == this.f26538b.getThread();
        }
    }

    public C5955c(InterfaceC5962j interfaceC5962j) {
        this.f26529e = interfaceC5962j;
    }

    /* JADX INFO: renamed from: e */
    private void m29897e() {
        if (this.f26531g) {
            for (int size = this.f26526b.size() - 1; size >= 0; size--) {
                if (this.f26526b.get(size) == null) {
                    this.f26526b.remove(size);
                }
            }
            if (this.f26526b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f26533i.mo29909b();
            }
            this.f26531g = false;
        }
    }

    /* JADX INFO: renamed from: h */
    static C5955c m29898h() {
        ThreadLocal threadLocal = f26524j;
        if (threadLocal.get() == null) {
            threadLocal.set(new C5955c(new f()));
        }
        return (C5955c) threadLocal.get();
    }

    /* JADX INFO: renamed from: i */
    private boolean m29899i(c cVar, long j8) {
        Long l8 = (Long) this.f26525a.get(cVar);
        if (l8 == null) {
            return true;
        }
        if (l8.longValue() >= j8) {
            return false;
        }
        this.f26525a.remove(cVar);
        return true;
    }

    /* JADX INFO: renamed from: d */
    void m29900d(c cVar, long j8) {
        if (this.f26526b.size() == 0) {
            this.f26529e.mo29911a(this.f26528d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f26532h = ValueAnimator.getDurationScale();
                if (this.f26533i == null) {
                    this.f26533i = new d();
                }
                this.f26533i.mo29908a();
            }
        }
        if (!this.f26526b.contains(cVar)) {
            this.f26526b.add(cVar);
        }
        if (j8 > 0) {
            this.f26525a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j8));
        }
    }

    /* JADX INFO: renamed from: f */
    void m29901f(long j8) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i8 = 0; i8 < this.f26526b.size(); i8++) {
            c cVar = (c) this.f26526b.get(i8);
            if (cVar != null && m29899i(cVar, jUptimeMillis)) {
                cVar.mo29906a(j8);
            }
        }
        m29897e();
    }

    /* JADX INFO: renamed from: g */
    public float m29902g() {
        return this.f26532h;
    }

    /* JADX INFO: renamed from: j */
    boolean m29903j() {
        return this.f26529e.mo29912b();
    }

    /* JADX INFO: renamed from: k */
    void m29904k(c cVar) {
        this.f26525a.remove(cVar);
        int iIndexOf = this.f26526b.indexOf(cVar);
        if (iIndexOf >= 0) {
            this.f26526b.set(iIndexOf, null);
            this.f26531g = true;
        }
    }
}
