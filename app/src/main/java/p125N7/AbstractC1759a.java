package p125N7;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: N7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1759a {

    /* JADX INFO: renamed from: a */
    private final String f7781a;

    /* JADX INFO: renamed from: b */
    private final boolean f7782b;

    /* JADX INFO: renamed from: c */
    private C1761c f7783c;

    /* JADX INFO: renamed from: d */
    private long f7784d;

    public AbstractC1759a(String str, boolean z8) {
        AbstractC6232n.m31003e(str, "name");
        this.f7781a = str;
        this.f7782b = z8;
        this.f7784d = -1L;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m8386c() {
        return this.f7782b;
    }

    /* JADX INFO: renamed from: d */
    public final String m8387d() {
        return this.f7781a;
    }

    /* JADX INFO: renamed from: e */
    public final long m8388e() {
        return this.f7784d;
    }

    /* JADX INFO: renamed from: f */
    public final C1761c m8389f() {
        return this.f7783c;
    }

    /* JADX INFO: renamed from: g */
    public final void m8390g(C1761c c1761c) {
        AbstractC6232n.m31003e(c1761c, "queue");
        C1761c c1761c2 = this.f7783c;
        if (c1761c2 == c1761c) {
            return;
        }
        if (c1761c2 != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f7783c = c1761c;
    }

    /* JADX INFO: renamed from: h */
    public abstract long mo7941h();

    /* JADX INFO: renamed from: i */
    public final void m8391i(long j8) {
        this.f7784d = j8;
    }

    public String toString() {
        return this.f7781a;
    }

    public /* synthetic */ AbstractC1759a(String str, boolean z8, int i8, AbstractC6226h abstractC6226h) {
        this(str, (i8 & 2) != 0 ? true : z8);
    }
}
