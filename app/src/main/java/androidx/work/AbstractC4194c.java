package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p320i2.AbstractC6313S;

/* JADX INFO: renamed from: androidx.work.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4194c {

    /* JADX INFO: renamed from: a */
    private Context f19686a;

    /* JADX INFO: renamed from: b */
    private WorkerParameters f19687b;

    /* JADX INFO: renamed from: c */
    private final AtomicInteger f19688c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d */
    private boolean f19689d;

    /* JADX INFO: renamed from: androidx.work.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8106a extends a {

            /* JADX INFO: renamed from: a */
            private final C4193b f19690a;

            public C8106a() {
                this(C4193b.f19682c);
            }

            /* JADX INFO: renamed from: d */
            public C4193b m22081d() {
                return this.f19690a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C8106a.class != obj.getClass()) {
                    return false;
                }
                return this.f19690a.equals(((C8106a) obj).f19690a);
            }

            public int hashCode() {
                return (C8106a.class.getName().hashCode() * 31) + this.f19690a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f19690a + '}';
            }

            public C8106a(C4193b c4193b) {
                this.f19690a = c4193b;
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            private final C4193b f19691a;

            public c() {
                this(C4193b.f19682c);
            }

            /* JADX INFO: renamed from: d */
            public C4193b m22082d() {
                return this.f19691a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f19691a.equals(((c) obj).f19691a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f19691a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f19691a + '}';
            }

            public c(C4193b c4193b) {
                this.f19691a = c4193b;
            }
        }

        a() {
        }

        /* JADX INFO: renamed from: a */
        public static a m22078a() {
            return new C8106a();
        }

        /* JADX INFO: renamed from: b */
        public static a m22079b() {
            return new b();
        }

        /* JADX INFO: renamed from: c */
        public static a m22080c() {
            return new c();
        }
    }

    public AbstractC4194c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f19686a = context;
        this.f19687b = workerParameters;
    }

    /* JADX INFO: renamed from: a */
    public final Context m22068a() {
        return this.f19686a;
    }

    /* JADX INFO: renamed from: b */
    public Executor m22069b() {
        return this.f19687b.m22000a();
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceFutureC5571h mo21986c();

    /* JADX INFO: renamed from: d */
    public final UUID m22070d() {
        return this.f19687b.m22002c();
    }

    /* JADX INFO: renamed from: e */
    public final C4193b m22071e() {
        return this.f19687b.m22003d();
    }

    /* JADX INFO: renamed from: f */
    public final int m22072f() {
        return this.f19688c.get();
    }

    /* JADX INFO: renamed from: g */
    public AbstractC6313S m22073g() {
        return this.f19687b.m22006g();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22074h() {
        return this.f19688c.get() != -256;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m22075i() {
        return this.f19689d;
    }

    /* JADX INFO: renamed from: k */
    public final void m22076k() {
        this.f19689d = true;
    }

    /* JADX INFO: renamed from: l */
    public abstract InterfaceFutureC5571h mo21988l();

    /* JADX INFO: renamed from: m */
    public final void m22077m(int i8) {
        if (this.f19688c.compareAndSet(-256, i8)) {
            mo21987j();
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo21987j() {
    }
}
