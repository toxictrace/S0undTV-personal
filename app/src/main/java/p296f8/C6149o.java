package p296f8;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: renamed from: f8.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6149o {

    /* JADX INFO: renamed from: a */
    final Method f27353a;

    /* JADX INFO: renamed from: b */
    final ThreadMode f27354b;

    /* JADX INFO: renamed from: c */
    final Class f27355c;

    /* JADX INFO: renamed from: d */
    final int f27356d;

    /* JADX INFO: renamed from: e */
    final boolean f27357e;

    /* JADX INFO: renamed from: f */
    String f27358f;

    public C6149o(Method method, Class cls, ThreadMode threadMode, int i8, boolean z8) {
        this.f27353a = method;
        this.f27354b = threadMode;
        this.f27355c = cls;
        this.f27356d = i8;
        this.f27357e = z8;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m30748a() {
        if (this.f27358f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f27353a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f27353a.getName());
            sb.append('(');
            sb.append(this.f27355c.getName());
            this.f27358f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6149o)) {
            return false;
        }
        m30748a();
        C6149o c6149o = (C6149o) obj;
        c6149o.m30748a();
        return this.f27358f.equals(c6149o.f27358f);
    }

    public int hashCode() {
        return this.f27353a.hashCode();
    }
}
