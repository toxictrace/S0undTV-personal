package p276d8;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5923f0 {

    /* JADX INFO: renamed from: d */
    public static final b f26431d = new b(null);

    /* JADX INFO: renamed from: e */
    public static final C5923f0 f26432e = new a();

    /* JADX INFO: renamed from: a */
    private boolean f26433a;

    /* JADX INFO: renamed from: b */
    private long f26434b;

    /* JADX INFO: renamed from: c */
    private long f26435c;

    /* JADX INFO: renamed from: d8.f0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public C5923f0 mo29764a() {
        this.f26433a = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C5923f0 mo29765b() {
        this.f26435c = 0L;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public long mo29766c() {
        if (this.f26433a) {
            return this.f26434b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* JADX INFO: renamed from: d */
    public C5923f0 mo29767d(long j8) {
        this.f26433a = true;
        this.f26434b = j8;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo29768e() {
        return this.f26433a;
    }

    /* JADX INFO: renamed from: f */
    public void mo29769f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f26433a && this.f26434b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: g */
    public C5923f0 mo29770g(long j8, TimeUnit timeUnit) {
        AbstractC6232n.m31003e(timeUnit, "unit");
        if (j8 >= 0) {
            this.f26435c = timeUnit.toNanos(j8);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j8).toString());
    }

    /* JADX INFO: renamed from: h */
    public long mo29771h() {
        return this.f26435c;
    }

    /* JADX INFO: renamed from: d8.f0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends C5923f0 {
        a() {
        }

        @Override // p276d8.C5923f0
        /* JADX INFO: renamed from: g */
        public C5923f0 mo29770g(long j8, TimeUnit timeUnit) {
            AbstractC6232n.m31003e(timeUnit, "unit");
            return this;
        }

        @Override // p276d8.C5923f0
        /* JADX INFO: renamed from: f */
        public void mo29769f() {
        }

        @Override // p276d8.C5923f0
        /* JADX INFO: renamed from: d */
        public C5923f0 mo29767d(long j8) {
            return this;
        }
    }
}
