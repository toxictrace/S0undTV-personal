package p386p4;

/* JADX INFO: renamed from: p4.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC6906w implements Runnable {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AbstractC6895l f29890n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ C6907x f29891o;

    RunnableC6906w(C6907x c6907x, AbstractC6895l abstractC6895l) {
        this.f29891o = c6907x;
        this.f29890n = abstractC6895l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f29890n.mo32768k()) {
            this.f29891o.f29894c.m32775r();
            return;
        }
        try {
            this.f29891o.f29894c.m32774q(this.f29891o.f29893b.mo736a(this.f29890n));
        } catch (C6893j e9) {
            if (e9.getCause() instanceof Exception) {
                this.f29891o.f29894c.m32773p((Exception) e9.getCause());
            } else {
                this.f29891o.f29894c.m32773p(e9);
            }
        } catch (Exception e10) {
            this.f29891o.f29894c.m32773p(e10);
        }
    }
}
