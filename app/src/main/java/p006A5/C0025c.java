package p006A5;

import java.util.Iterator;
import java.util.Set;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;

/* JADX INFO: renamed from: A5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0025c implements InterfaceC0031i {

    /* JADX INFO: renamed from: a */
    private final String f143a;

    /* JADX INFO: renamed from: b */
    private final C0026d f144b;

    C0025c(Set set, C0026d c0026d) {
        this.f143a = m77d(set);
        this.f144b = c0026d;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC0031i m75b(InterfaceC2616e interfaceC2616e) {
        return new C0025c(interfaceC2616e.mo12320g(AbstractC0028f.class), C0026d.m79a());
    }

    /* JADX INFO: renamed from: c */
    public static C2614c m76c() {
        return C2614c.m12327e(InterfaceC0031i.class).m12345b(C2629r.m12399m(AbstractC0028f.class)).m12348e(new InterfaceC2619h() { // from class: A5.b
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return C0025c.m75b(interfaceC2616e);
            }
        }).m12346c();
    }

    /* JADX INFO: renamed from: d */
    private static String m77d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AbstractC0028f abstractC0028f = (AbstractC0028f) it.next();
            sb.append(abstractC0028f.mo72b());
            sb.append('/');
            sb.append(abstractC0028f.mo73c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // p006A5.InterfaceC0031i
    /* JADX INFO: renamed from: a */
    public String mo78a() {
        if (this.f144b.m80b().isEmpty()) {
            return this.f143a;
        }
        return this.f143a + ' ' + m77d(this.f144b.m80b());
    }
}
