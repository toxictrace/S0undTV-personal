package p001A0;

import java.util.List;
import p010B0.AbstractC0144e0;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1415V;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: A0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0005c {

    /* JADX INFO: renamed from: c */
    private static final AbstractC1415V f75c = AbstractC1415V.m6526d().m6530f(new InterfaceC1306f() { // from class: A0.b
        @Override // p086J4.InterfaceC1306f
        public final Object apply(Object obj) {
            return Integer.valueOf(((C0003a) obj).f56r);
        }
    });

    /* JADX INFO: renamed from: d */
    public static final C0005c f76d = new C0005c(AbstractC1451w.m6715B(), 0);

    /* JADX INFO: renamed from: e */
    private static final String f77e = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: f */
    private static final String f78f = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    public final AbstractC1451w f79a;

    /* JADX INFO: renamed from: b */
    public final long f80b;

    public C0005c(List list, long j8) {
        this.f79a = AbstractC1451w.m6723J(f75c, list);
        this.f80b = j8;
    }
}
