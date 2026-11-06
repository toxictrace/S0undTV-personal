package p082J0;

import android.os.Looper;
import p064H0.C0767G1;
import p463y0.C7889x;

/* JADX INFO: renamed from: J0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1228x {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1228x f4851a = new a();

    /* JADX INFO: renamed from: J0.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f4852a = new b() { // from class: J0.y
            @Override // p082J0.InterfaceC1228x.b
            /* JADX INFO: renamed from: b */
            public final void mo5386b() {
                AbstractC1230z.m5411a();
            }
        };

        /* JADX INFO: renamed from: b */
        void mo5386b();
    }

    /* JADX INFO: renamed from: a */
    void mo5372a();

    /* JADX INFO: renamed from: b */
    void mo5373b();

    /* JADX INFO: renamed from: c */
    InterfaceC1218n mo5374c(InterfaceC1226v.a aVar, C7889x c7889x);

    /* JADX INFO: renamed from: d */
    int mo5375d(C7889x c7889x);

    /* JADX INFO: renamed from: e */
    void mo5376e(Looper looper, C0767G1 c0767g1);

    /* JADX INFO: renamed from: f */
    b mo5377f(InterfaceC1226v.a aVar, C7889x c7889x);

    /* JADX INFO: renamed from: J0.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC1228x {
        a() {
        }

        @Override // p082J0.InterfaceC1228x
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo5372a() {
            AbstractC1227w.m5409b(this);
        }

        @Override // p082J0.InterfaceC1228x
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo5373b() {
            AbstractC1227w.m5410c(this);
        }

        @Override // p082J0.InterfaceC1228x
        /* JADX INFO: renamed from: c */
        public InterfaceC1218n mo5374c(InterfaceC1226v.a aVar, C7889x c7889x) {
            if (c7889x.f34897u == null) {
                return null;
            }
            return new C1186D(new InterfaceC1218n.a(new C1203V(1), 6001));
        }

        @Override // p082J0.InterfaceC1228x
        /* JADX INFO: renamed from: d */
        public int mo5375d(C7889x c7889x) {
            return c7889x.f34897u != null ? 1 : 0;
        }

        @Override // p082J0.InterfaceC1228x
        /* JADX INFO: renamed from: f */
        public /* synthetic */ b mo5377f(InterfaceC1226v.a aVar, C7889x c7889x) {
            return AbstractC1227w.m5408a(this, aVar, c7889x);
        }

        @Override // p082J0.InterfaceC1228x
        /* JADX INFO: renamed from: e */
        public void mo5376e(Looper looper, C0767G1 c0767g1) {
        }
    }
}
