package p371o;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: o.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6755c extends AbstractC6757e {

    /* JADX INFO: renamed from: c */
    private static volatile C6755c f29571c;

    /* JADX INFO: renamed from: d */
    private static final Executor f29572d = new Executor() { // from class: o.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C6755c.m32394g().mo32397c(runnable);
        }
    };

    /* JADX INFO: renamed from: e */
    private static final Executor f29573e = new Executor() { // from class: o.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C6755c.m32394g().mo32395a(runnable);
        }
    };

    /* JADX INFO: renamed from: a */
    private AbstractC6757e f29574a;

    /* JADX INFO: renamed from: b */
    private final AbstractC6757e f29575b;

    private C6755c() {
        C6756d c6756d = new C6756d();
        this.f29575b = c6756d;
        this.f29574a = c6756d;
    }

    /* JADX INFO: renamed from: f */
    public static Executor m32393f() {
        return f29573e;
    }

    /* JADX INFO: renamed from: g */
    public static C6755c m32394g() {
        if (f29571c != null) {
            return f29571c;
        }
        synchronized (C6755c.class) {
            try {
                if (f29571c == null) {
                    f29571c = new C6755c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f29571c;
    }

    @Override // p371o.AbstractC6757e
    /* JADX INFO: renamed from: a */
    public void mo32395a(Runnable runnable) {
        this.f29574a.mo32395a(runnable);
    }

    @Override // p371o.AbstractC6757e
    /* JADX INFO: renamed from: b */
    public boolean mo32396b() {
        return this.f29574a.mo32396b();
    }

    @Override // p371o.AbstractC6757e
    /* JADX INFO: renamed from: c */
    public void mo32397c(Runnable runnable) {
        this.f29574a.mo32397c(runnable);
    }
}
