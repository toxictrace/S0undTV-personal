package p181U0;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p028D0.InterfaceC0279A;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: U0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2509d {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2509d f10687a = new a();

    /* JADX INFO: renamed from: U0.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {

        /* JADX INFO: renamed from: U0.d$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private final CopyOnWriteArrayList f10688a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: U0.d$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8061a {

                /* JADX INFO: renamed from: a */
                private final Handler f10689a;

                /* JADX INFO: renamed from: b */
                private final b f10690b;

                /* JADX INFO: renamed from: c */
                private boolean f10691c;

                public C8061a(Handler handler, b bVar) {
                    this.f10689a = handler;
                    this.f10690b = bVar;
                }

                /* JADX INFO: renamed from: d */
                public void m11978d() {
                    this.f10691c = true;
                }
            }

            /* JADX INFO: renamed from: b */
            public void m11972b(Handler handler, b bVar) {
                AbstractC1315o.m5662p(handler);
                AbstractC1315o.m5662p(bVar);
                m11974d(bVar);
                this.f10688a.add(new C8061a(handler, bVar));
            }

            /* JADX INFO: renamed from: c */
            public void m11973c(int i8, long j8, long j9) {
                final int i9;
                final long j10;
                final long j11;
                for (final C8061a c8061a : this.f10688a) {
                    if (c8061a.f10691c) {
                        i9 = i8;
                        j10 = j8;
                        j11 = j9;
                    } else {
                        i9 = i8;
                        j10 = j8;
                        j11 = j9;
                        c8061a.f10689a.post(new Runnable() { // from class: U0.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                c8061a.f10690b.mo3873N(i9, j10, j11);
                            }
                        });
                    }
                    i8 = i9;
                    j8 = j10;
                    j9 = j11;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m11974d(b bVar) {
                for (C8061a c8061a : this.f10688a) {
                    if (c8061a.f10690b == bVar) {
                        c8061a.m11978d();
                        this.f10688a.remove(c8061a);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: N */
        void mo3873N(int i8, long j8, long j9);
    }

    /* JADX INFO: renamed from: a */
    void mo11966a(Handler handler, b bVar);

    /* JADX INFO: renamed from: c */
    long mo11967c();

    /* JADX INFO: renamed from: e */
    InterfaceC0279A mo11968e();

    /* JADX INFO: renamed from: h */
    long mo11969h();

    /* JADX INFO: renamed from: i */
    void mo11970i(b bVar);

    /* JADX INFO: renamed from: U0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC2509d {
        a() {
        }

        @Override // p181U0.InterfaceC2509d
        /* JADX INFO: renamed from: c */
        public /* synthetic */ long mo11967c() {
            return AbstractC2508c.m11965a(this);
        }

        @Override // p181U0.InterfaceC2509d
        /* JADX INFO: renamed from: e */
        public InterfaceC0279A mo11968e() {
            return null;
        }

        @Override // p181U0.InterfaceC2509d
        /* JADX INFO: renamed from: h */
        public long mo11969h() {
            return 0L;
        }

        @Override // p181U0.InterfaceC2509d
        /* JADX INFO: renamed from: i */
        public void mo11970i(b bVar) {
        }

        @Override // p181U0.InterfaceC2509d
        /* JADX INFO: renamed from: a */
        public void mo11966a(Handler handler, b bVar) {
        }
    }
}
