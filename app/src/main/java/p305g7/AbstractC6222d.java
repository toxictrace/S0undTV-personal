package p305g7;

import java.io.Serializable;
import p285e7.C6024b;
import p361m7.InterfaceC6676a;
import p361m7.InterfaceC6678c;

/* JADX INFO: renamed from: g7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6222d implements InterfaceC6676a, Serializable {

    /* JADX INFO: renamed from: t */
    public static final Object f27862t = a.f27869n;

    /* JADX INFO: renamed from: n */
    private transient InterfaceC6676a f27863n;

    /* JADX INFO: renamed from: o */
    protected final Object f27864o;

    /* JADX INFO: renamed from: p */
    private final Class f27865p;

    /* JADX INFO: renamed from: q */
    private final String f27866q;

    /* JADX INFO: renamed from: r */
    private final String f27867r;

    /* JADX INFO: renamed from: s */
    private final boolean f27868s;

    /* JADX INFO: renamed from: g7.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements Serializable {

        /* JADX INFO: renamed from: n */
        private static final a f27869n = new a();

        private a() {
        }
    }

    protected AbstractC6222d(Object obj, Class cls, String str, String str2, boolean z8) {
        this.f27864o = obj;
        this.f27865p = cls;
        this.f27866q = str;
        this.f27867r = str2;
        this.f27868s = z8;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC6676a mo30976b() {
        InterfaceC6676a interfaceC6676a = this.f27863n;
        if (interfaceC6676a != null) {
            return interfaceC6676a;
        }
        InterfaceC6676a interfaceC6676aMo30977d = mo30977d();
        this.f27863n = interfaceC6676aMo30977d;
        return interfaceC6676aMo30977d;
    }

    /* JADX INFO: renamed from: d */
    protected abstract InterfaceC6676a mo30977d();

    /* JADX INFO: renamed from: g */
    public Object m30978g() {
        return this.f27864o;
    }

    /* JADX INFO: renamed from: h */
    public String m30979h() {
        return this.f27866q;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC6678c m30980j() {
        Class cls = this.f27865p;
        if (cls == null) {
            return null;
        }
        return this.f27868s ? AbstractC6215C.m30954c(cls) : AbstractC6215C.m30953b(cls);
    }

    /* JADX INFO: renamed from: k */
    protected InterfaceC6676a m30981k() {
        InterfaceC6676a interfaceC6676aMo30976b = mo30976b();
        if (interfaceC6676aMo30976b != this) {
            return interfaceC6676aMo30976b;
        }
        throw new C6024b();
    }

    /* JADX INFO: renamed from: l */
    public String m30982l() {
        return this.f27867r;
    }
}
