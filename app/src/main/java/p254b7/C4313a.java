package p254b7;

import p242a7.AbstractC3286a;
import p334j7.AbstractC6502c;
import p343k7.C6549a;

/* JADX INFO: renamed from: b7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C4313a extends AbstractC3286a {

    /* JADX INFO: renamed from: b7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f20130a = new a();

        /* JADX INFO: renamed from: b */
        public static final Integer f20131b;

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
            f20131b = num2;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m22614c(int i8) {
        Integer num = a.f20131b;
        return num == null || num.intValue() >= i8;
    }

    @Override // p232Z6.AbstractC3121a
    /* JADX INFO: renamed from: b */
    public AbstractC6502c mo14226b() {
        return m22614c(34) ? new C6549a() : super.mo14226b();
    }
}
