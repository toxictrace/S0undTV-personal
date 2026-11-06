package p296f8;

/* JADX INFO: renamed from: f8.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6145k {

    /* JADX INFO: renamed from: a */
    private C6144j f27347a;

    /* JADX INFO: renamed from: b */
    private C6144j f27348b;

    C6145k() {
    }

    /* JADX INFO: renamed from: a */
    synchronized void m30745a(C6144j c6144j) {
        try {
            if (c6144j == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            C6144j c6144j2 = this.f27348b;
            if (c6144j2 != null) {
                c6144j2.f27346c = c6144j;
                this.f27348b = c6144j;
            } else {
                if (this.f27347a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f27348b = c6144j;
                this.f27347a = c6144j;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    synchronized C6144j m30746b() {
        C6144j c6144j;
        c6144j = this.f27347a;
        if (c6144j != null) {
            C6144j c6144j2 = c6144j.f27346c;
            this.f27347a = c6144j2;
            if (c6144j2 == null) {
                this.f27348b = null;
            }
        }
        return c6144j;
    }

    /* JADX INFO: renamed from: c */
    synchronized C6144j m30747c(int i8) {
        try {
            if (this.f27347a == null) {
                wait(i8);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m30746b();
    }
}
