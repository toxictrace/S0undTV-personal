package p296f8;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p306g8.AbstractC6245a;

/* JADX INFO: renamed from: f8.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6138d {

    /* JADX INFO: renamed from: m */
    private static final ExecutorService f27324m = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e */
    boolean f27329e;

    /* JADX INFO: renamed from: g */
    boolean f27331g;

    /* JADX INFO: renamed from: h */
    boolean f27332h;

    /* JADX INFO: renamed from: j */
    List f27334j;

    /* JADX INFO: renamed from: k */
    InterfaceC6141g f27335k;

    /* JADX INFO: renamed from: l */
    InterfaceC6142h f27336l;

    /* JADX INFO: renamed from: a */
    boolean f27325a = true;

    /* JADX INFO: renamed from: b */
    boolean f27326b = true;

    /* JADX INFO: renamed from: c */
    boolean f27327c = true;

    /* JADX INFO: renamed from: d */
    boolean f27328d = true;

    /* JADX INFO: renamed from: f */
    boolean f27330f = true;

    /* JADX INFO: renamed from: i */
    ExecutorService f27333i = f27324m;

    C6138d() {
    }

    /* JADX INFO: renamed from: a */
    InterfaceC6141g m30736a() {
        InterfaceC6141g interfaceC6141g = this.f27335k;
        return interfaceC6141g != null ? interfaceC6141g : InterfaceC6141g.a.m30740a();
    }

    /* JADX INFO: renamed from: b */
    InterfaceC6142h m30737b() {
        InterfaceC6142h interfaceC6142h = this.f27336l;
        if (interfaceC6142h != null) {
            return interfaceC6142h;
        }
        if (AbstractC6245a.m31017a()) {
            return AbstractC6245a.m31018b().f27885b;
        }
        return null;
    }
}
