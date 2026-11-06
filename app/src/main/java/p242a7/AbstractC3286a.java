package p242a7;

import java.lang.reflect.InvocationTargetException;
import p232Z6.AbstractC3121a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: a7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3286a extends AbstractC3121a {

    /* JADX INFO: renamed from: a7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f13280a = new a();

        /* JADX INFO: renamed from: b */
        public static final Integer f13281b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f13281b = num2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m14719c(int i8) {
        Integer num = a.f13281b;
        return num == null || num.intValue() >= i8;
    }

    @Override // p232Z6.AbstractC3121a
    /* JADX INFO: renamed from: a */
    public void mo14225a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        AbstractC6232n.m31003e(th, "cause");
        AbstractC6232n.m31003e(th2, "exception");
        if (m14719c(19)) {
            th.addSuppressed(th2);
        } else {
            super.mo14225a(th, th2);
        }
    }
}
