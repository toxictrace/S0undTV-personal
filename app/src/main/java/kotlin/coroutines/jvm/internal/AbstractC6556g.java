package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6556g {
    /* JADX INFO: renamed from: a */
    private static final InterfaceC6555f m32025a(AbstractC6550a abstractC6550a) {
        return (InterfaceC6555f) abstractC6550a.getClass().getAnnotation(InterfaceC6555f.class);
    }

    /* JADX INFO: renamed from: b */
    private static final int m32026b(AbstractC6550a abstractC6550a) {
        try {
            Field declaredField = abstractC6550a.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(abstractC6550a);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final StackTraceElement m32027c(AbstractC6550a abstractC6550a) {
        String strM32020c;
        AbstractC6232n.m31003e(abstractC6550a, "<this>");
        InterfaceC6555f interfaceC6555fM32025a = m32025a(abstractC6550a);
        if (interfaceC6555fM32025a == null || interfaceC6555fM32025a.m32024v() < 1) {
            return null;
        }
        int iM32026b = m32026b(abstractC6550a);
        int i8 = iM32026b < 0 ? -1 : interfaceC6555fM32025a.m32022l()[iM32026b];
        String strM32032b = C6558i.f28847a.m32032b(abstractC6550a);
        if (strM32032b == null) {
            strM32020c = interfaceC6555fM32025a.m32020c();
        } else {
            strM32020c = strM32032b + '/' + interfaceC6555fM32025a.m32020c();
        }
        return new StackTraceElement(strM32020c, interfaceC6555fM32025a.m32023m(), interfaceC6555fM32025a.m32021f(), i8);
    }
}
