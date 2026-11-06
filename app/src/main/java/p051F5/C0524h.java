package p051F5;

import android.util.Log;
import p058G3.AbstractC0703c;
import p058G3.C0702b;
import p058G3.InterfaceC0707g;
import p058G3.InterfaceC0709i;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.C6807d;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: F5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0524h implements InterfaceC0525i {

    /* JADX INFO: renamed from: b */
    public static final a f2319b = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC7433b f2320a;

    /* JADX INFO: renamed from: F5.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C0524h(InterfaceC7433b interfaceC7433b) {
        AbstractC6232n.m31003e(interfaceC7433b, "transportFactoryProvider");
        this.f2320a = interfaceC7433b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final byte[] m2595c(C0499J c0499j) {
        String strMo32481b = C0500K.f2163a.m2506c().mo32481b(c0499j);
        AbstractC6232n.m31002d(strMo32481b, "encode(...)");
        Log.d("FirebaseSessions", "Session Event Type: " + c0499j.m2501b().name());
        byte[] bytes = strMo32481b.getBytes(C6807d.f29674b);
        AbstractC6232n.m31002d(bytes, "getBytes(...)");
        return bytes;
    }

    @Override // p051F5.InterfaceC0525i
    /* JADX INFO: renamed from: a */
    public void mo2596a(C0499J c0499j) {
        AbstractC6232n.m31003e(c0499j, "sessionEvent");
        ((InterfaceC0709i) this.f2320a.get()).mo3176a("FIREBASE_APPQUALITY_SESSION", C0499J.class, C0702b.m3170b("json"), new InterfaceC0707g() { // from class: F5.g
            @Override // p058G3.InterfaceC0707g
            public final Object apply(Object obj) {
                return this.f2318a.m2595c((C0499J) obj);
            }
        }).mo3174a(AbstractC0703c.m3172f(c0499j));
    }
}
