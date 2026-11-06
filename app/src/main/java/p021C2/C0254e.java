package p021C2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: C2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0254e {

    /* JADX INFO: renamed from: c */
    public static final C0254e f1005c = new C0254e("COMPOSITION");

    /* JADX INFO: renamed from: a */
    private final List f1006a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0255f f1007b;

    public C0254e(String... strArr) {
        this.f1006a = Arrays.asList(strArr);
    }

    /* JADX INFO: renamed from: b */
    private boolean m1079b() {
        List list = this.f1006a;
        return ((String) list.get(list.size() - 1)).equals("**");
    }

    /* JADX INFO: renamed from: f */
    private boolean m1080f(String str) {
        return "__container".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public C0254e m1081a(String str) {
        C0254e c0254e = new C0254e(this);
        c0254e.f1006a.add(str);
        return c0254e;
    }

    /* JADX INFO: renamed from: c */
    public boolean m1082c(String str, int i8) {
        if (i8 >= this.f1006a.size()) {
            return false;
        }
        boolean z8 = i8 == this.f1006a.size() - 1;
        String str2 = (String) this.f1006a.get(i8);
        if (!str2.equals("**")) {
            return (z8 || (i8 == this.f1006a.size() + (-2) && m1079b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z8 && ((String) this.f1006a.get(i8 + 1)).equals(str)) {
            return i8 == this.f1006a.size() + (-2) || (i8 == this.f1006a.size() + (-3) && m1079b());
        }
        if (z8) {
            return true;
        }
        int i9 = i8 + 1;
        if (i9 < this.f1006a.size() - 1) {
            return false;
        }
        return ((String) this.f1006a.get(i9)).equals(str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0255f m1083d() {
        return this.f1007b;
    }

    /* JADX INFO: renamed from: e */
    public int m1084e(String str, int i8) {
        if (m1080f(str)) {
            return 0;
        }
        if (((String) this.f1006a.get(i8)).equals("**")) {
            return (i8 != this.f1006a.size() - 1 && ((String) this.f1006a.get(i8 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C0254e c0254e = (C0254e) obj;
            if (!this.f1006a.equals(c0254e.f1006a)) {
                return false;
            }
            InterfaceC0255f interfaceC0255f = this.f1007b;
            InterfaceC0255f interfaceC0255f2 = c0254e.f1007b;
            if (interfaceC0255f != null) {
                return interfaceC0255f.equals(interfaceC0255f2);
            }
            if (interfaceC0255f2 == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public boolean m1085g(String str, int i8) {
        if (m1080f(str)) {
            return true;
        }
        if (i8 >= this.f1006a.size()) {
            return false;
        }
        return ((String) this.f1006a.get(i8)).equals(str) || ((String) this.f1006a.get(i8)).equals("**") || ((String) this.f1006a.get(i8)).equals("*");
    }

    /* JADX INFO: renamed from: h */
    public boolean m1086h(String str, int i8) {
        return "__container".equals(str) || i8 < this.f1006a.size() - 1 || ((String) this.f1006a.get(i8)).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f1006a.hashCode() * 31;
        InterfaceC0255f interfaceC0255f = this.f1007b;
        return iHashCode + (interfaceC0255f != null ? interfaceC0255f.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public C0254e m1087i(InterfaceC0255f interfaceC0255f) {
        C0254e c0254e = new C0254e(this);
        c0254e.f1007b = interfaceC0255f;
        return c0254e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f1006a);
        sb.append(",resolved=");
        sb.append(this.f1007b != null);
        sb.append('}');
        return sb.toString();
    }

    private C0254e(C0254e c0254e) {
        this.f1006a = new ArrayList(c0254e.f1006a);
        this.f1007b = c0254e.f1007b;
    }
}
