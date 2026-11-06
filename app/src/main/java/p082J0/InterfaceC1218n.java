package p082J0;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import p046F0.InterfaceC0452b;

/* JADX INFO: renamed from: J0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1218n {

    /* JADX INFO: renamed from: J0.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends IOException {

        /* JADX INFO: renamed from: n */
        public final int f4830n;

        public a(Throwable th, int i8) {
            super(th);
            this.f4830n = i8;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo5250a(InterfaceC1226v.a aVar);

    /* JADX INFO: renamed from: b */
    UUID mo5251b();

    /* JADX INFO: renamed from: c */
    boolean mo5252c();

    /* JADX INFO: renamed from: d */
    Map mo5253d();

    /* JADX INFO: renamed from: e */
    void mo5254e(InterfaceC1226v.a aVar);

    /* JADX INFO: renamed from: f */
    boolean mo5255f(String str);

    /* JADX INFO: renamed from: g */
    a mo5256g();

    int getState();

    /* JADX INFO: renamed from: h */
    InterfaceC0452b mo5257h();
}
