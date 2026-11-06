package p420t2;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7073u0;
import p411s2.C7195C;

/* JADX INFO: renamed from: t2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7331d implements InterfaceC7330c {

    /* JADX INFO: renamed from: a */
    private final C7195C f31785a;

    /* JADX INFO: renamed from: b */
    private final AbstractC6993K f31786b;

    /* JADX INFO: renamed from: c */
    final Handler f31787c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    private final Executor f31788d = new a();

    /* JADX INFO: renamed from: t2.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C7331d.this.f31787c.post(runnable);
        }
    }

    public C7331d(Executor executor) {
        C7195C c7195c = new C7195C(executor);
        this.f31785a = c7195c;
        this.f31786b = AbstractC7073u0.m33390b(c7195c);
    }

    @Override // p420t2.InterfaceC7330c
    /* JADX INFO: renamed from: a */
    public AbstractC6993K mo34561a() {
        return this.f31786b;
    }

    @Override // p420t2.InterfaceC7330c
    /* JADX INFO: renamed from: b */
    public Executor mo34562b() {
        return this.f31788d;
    }

    @Override // p420t2.InterfaceC7330c
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void mo34564d(Runnable runnable) {
        AbstractC7329b.m34560a(this, runnable);
    }

    @Override // p420t2.InterfaceC7330c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C7195C mo34563c() {
        return this.f31785a;
    }
}
