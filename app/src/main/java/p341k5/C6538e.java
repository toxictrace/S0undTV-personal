package p341k5;

import java.util.Stack;

/* JADX INFO: renamed from: k5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6538e {

    /* JADX INFO: renamed from: a */
    public final String f28803a;

    /* JADX INFO: renamed from: b */
    public final String f28804b;

    /* JADX INFO: renamed from: c */
    public final StackTraceElement[] f28805c;

    /* JADX INFO: renamed from: d */
    public final C6538e f28806d;

    private C6538e(String str, String str2, StackTraceElement[] stackTraceElementArr, C6538e c6538e) {
        this.f28803a = str;
        this.f28804b = str2;
        this.f28805c = stackTraceElementArr;
        this.f28806d = c6538e;
    }

    /* JADX INFO: renamed from: a */
    public static C6538e m31923a(Throwable th, InterfaceC6537d interfaceC6537d) {
        Stack stack = new Stack();
        while (th != null) {
            stack.push(th);
            th = th.getCause();
        }
        C6538e c6538e = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            c6538e = new C6538e(th2.getLocalizedMessage(), th2.getClass().getName(), interfaceC6537d.mo31920a(th2.getStackTrace()), c6538e);
        }
        return c6538e;
    }
}
