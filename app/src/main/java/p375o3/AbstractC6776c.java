package p375o3;

/* JADX INFO: renamed from: o3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6776c {

    /* JADX INFO: renamed from: o3.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends AbstractC6776c {

        /* JADX INFO: renamed from: a */
        private volatile boolean f29646a;

        b() {
            super();
        }

        @Override // p375o3.AbstractC6776c
        /* JADX INFO: renamed from: b */
        public void mo32474b(boolean z8) {
            this.f29646a = z8;
        }

        @Override // p375o3.AbstractC6776c
        /* JADX INFO: renamed from: c */
        public void mo32475c() {
            if (this.f29646a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC6776c m32473a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    abstract void mo32474b(boolean z8);

    /* JADX INFO: renamed from: c */
    public abstract void mo32475c();

    private AbstractC6776c() {
    }
}
