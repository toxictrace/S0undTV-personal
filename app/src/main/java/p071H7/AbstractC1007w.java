package p071H7;

import java.lang.annotation.Annotation;
import p035D7.InterfaceC0368d;
import p062G7.AbstractC0739b;
import p062G7.EnumC0738a;
import p062G7.InterfaceC0740c;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1007w {

    /* JADX INFO: renamed from: H7.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3944a;

        static {
            int[] iArr = new int[EnumC0738a.values().length];
            try {
                iArr[EnumC0738a.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0738a.POLYMORPHIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0738a.ALL_JSON_OBJECTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f3944a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m4379a(InterfaceC0368d interfaceC0368d, AbstractC0739b abstractC0739b) {
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        AbstractC6232n.m31003e(abstractC0739b, "json");
        for (Annotation annotation : interfaceC0368d.getAnnotations()) {
            if (annotation instanceof InterfaceC0740c) {
                return ((InterfaceC0740c) annotation).discriminator();
            }
        }
        return abstractC0739b.m3487c().m3494e();
    }
}
