package p366n3;

/* JADX INFO: renamed from: n3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6720f {

    /* JADX INFO: renamed from: n3.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {

        /* JADX INFO: renamed from: a */
        private volatile Object f29492a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ b f29493b;

        a(b bVar) {
            this.f29493b = bVar;
        }

        @Override // p366n3.AbstractC6720f.b
        public Object get() {
            if (this.f29492a == null) {
                synchronized (this) {
                    try {
                        if (this.f29492a == null) {
                            this.f29492a = AbstractC6725k.m32302e(this.f29493b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f29492a;
        }
    }

    /* JADX INFO: renamed from: n3.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        Object get();
    }

    /* JADX INFO: renamed from: a */
    public static b m32284a(b bVar) {
        return new a(bVar);
    }
}
