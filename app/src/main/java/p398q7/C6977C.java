package p398q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: q7.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6977C {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f30663b = AtomicIntegerFieldUpdater.newUpdater(C6977C.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f30664a;

    public C6977C(Throwable th, boolean z8) {
        this.f30664a = th;
        this._handled$volatile = z8 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33058a() {
        return f30663b.get(this) == 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33059c() {
        return f30663b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return AbstractC7010T.m33204a(this) + '[' + this.f30664a + ']';
    }

    public /* synthetic */ C6977C(Throwable th, boolean z8, int i8, AbstractC6226h abstractC6226h) {
        this(th, (i8 & 2) != 0 ? false : z8);
    }
}
