package p076I3;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p058G3.C0702b;
import p058G3.InterfaceC0709i;
import p058G3.InterfaceC0710j;
import p130O3.InterfaceC1786e;
import p139P3.C1965r;
import p139P3.C1969v;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: I3.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1134u implements InterfaceC1133t {

    /* JADX INFO: renamed from: e */
    private static volatile AbstractC1135v f4511e;

    /* JADX INFO: renamed from: a */
    private final InterfaceC2331a f4512a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2331a f4513b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1786e f4514c;

    /* JADX INFO: renamed from: d */
    private final C1965r f4515d;

    C1134u(InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, InterfaceC1786e interfaceC1786e, C1965r c1965r, C1969v c1969v) {
        this.f4512a = interfaceC2331a;
        this.f4513b = interfaceC2331a2;
        this.f4514c = interfaceC1786e;
        this.f4515d = c1965r;
        c1969v.m9398c();
    }

    /* JADX INFO: renamed from: b */
    private AbstractC1122i m5071b(AbstractC1128o abstractC1128o) {
        AbstractC1122i.a aVarMo5011g = AbstractC1122i.m5047a().mo5013i(this.f4512a.mo10864a()).mo5019o(this.f4513b.mo10864a()).mo5018n(abstractC1128o.mo5024g()).mo5012h(new C1121h(abstractC1128o.mo5020b(), abstractC1128o.m5064d())).mo5011g(abstractC1128o.mo5021c().mo3165a());
        abstractC1128o.mo5021c().mo3169e();
        abstractC1128o.mo5021c().mo3166b();
        return aVarMo5011g.mo5008d();
    }

    /* JADX INFO: renamed from: c */
    public static C1134u m5072c() {
        AbstractC1135v abstractC1135v = f4511e;
        if (abstractC1135v != null) {
            return abstractC1135v.mo5043b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX INFO: renamed from: d */
    private static Set m5073d(InterfaceC1119f interfaceC1119f) {
        return interfaceC1119f instanceof InterfaceC1120g ? Collections.unmodifiableSet(((InterfaceC1120g) interfaceC1119f).mo5044a()) : Collections.singleton(C0702b.m3170b("proto"));
    }

    /* JADX INFO: renamed from: f */
    public static void m5074f(Context context) {
        if (f4511e == null) {
            synchronized (C1134u.class) {
                try {
                    if (f4511e == null) {
                        f4511e = AbstractC1118e.m5038a().mo5039a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p076I3.InterfaceC1133t
    /* JADX INFO: renamed from: a */
    public void mo5070a(AbstractC1128o abstractC1128o, InterfaceC0710j interfaceC0710j) {
        this.f4514c.mo8515a(abstractC1128o.mo5023f().m5067f(abstractC1128o.mo5021c().mo3168d()), m5071b(abstractC1128o), interfaceC0710j);
    }

    /* JADX INFO: renamed from: e */
    public C1965r m5075e() {
        return this.f4515d;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC0709i m5076g(InterfaceC1119f interfaceC1119f) {
        return new C1130q(m5073d(interfaceC1119f), AbstractC1129p.m5065a().mo5035b(interfaceC1119f.getName()).mo5036c(interfaceC1119f.getExtras()).mo5034a(), this);
    }
}
