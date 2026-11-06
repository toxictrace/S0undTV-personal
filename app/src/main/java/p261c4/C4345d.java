package p261c4;

import android.content.Context;
import p220Y3.AbstractC2958e;
import p220Y3.C2954a;
import p229Z3.AbstractC3100n;
import p229Z3.InterfaceC3098l;
import p239a4.C3269r;
import p239a4.C3272u;
import p239a4.InterfaceC3271t;
import p322i4.AbstractC6354d;
import p386p4.AbstractC6895l;
import p386p4.C6896m;

/* JADX INFO: renamed from: c4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4345d extends AbstractC2958e implements InterfaceC3271t {

    /* JADX INFO: renamed from: k */
    private static final C2954a.g f20236k;

    /* JADX INFO: renamed from: l */
    private static final C2954a.a f20237l;

    /* JADX INFO: renamed from: m */
    private static final C2954a f20238m;

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ int f20239n = 0;

    static {
        C2954a.g gVar = new C2954a.g();
        f20236k = gVar;
        C4344c c4344c = new C4344c();
        f20237l = c4344c;
        f20238m = new C2954a("ClientTelemetry.API", c4344c, gVar);
    }

    public C4345d(Context context, C3272u c3272u) {
        super(context, f20238m, c3272u, AbstractC2958e.a.f12421c);
    }

    @Override // p239a4.InterfaceC3271t
    /* JADX INFO: renamed from: a */
    public final AbstractC6895l mo14666a(final C3269r c3269r) {
        AbstractC3100n.a aVarM14164a = AbstractC3100n.m14164a();
        aVarM14164a.m14172d(AbstractC6354d.f28207a);
        aVarM14164a.m14171c(false);
        aVarM14164a.m14170b(new InterfaceC3098l() { // from class: c4.b
            @Override // p229Z3.InterfaceC3098l
            public final void accept(Object obj, Object obj2) {
                int i8 = C4345d.f20239n;
                ((C4342a) ((C4346e) obj).m14542D()).m22771c0(c3269r);
                ((C6896m) obj2).m32784b(null);
            }
        });
        return m13723c(aVarM14164a.m14169a());
    }
}
