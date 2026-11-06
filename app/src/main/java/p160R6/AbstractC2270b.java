package p160R6;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import p232Z6.AbstractC3122b;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: R6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2270b {
    /* JADX INFO: renamed from: a */
    public static void m10681a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        AbstractC6232n.m31003e(th, "<this>");
        AbstractC6232n.m31003e(th2, "exception");
        if (th != th2) {
            AbstractC3122b.f12858a.mo14225a(th, th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m10682b(Throwable th) {
        AbstractC6232n.m31003e(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }
}
