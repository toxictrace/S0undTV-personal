package p305g7;

import p160R6.InterfaceC2271c;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p295f7.InterfaceC6129r;
import p295f7.InterfaceC6131t;

/* JADX INFO: renamed from: g7.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6218F {
    /* JADX INFO: renamed from: a */
    public static Object m30968a(Object obj, int i8) {
        if (obj != null && !m30970c(obj, i8)) {
            m30973f(obj, "kotlin.jvm.functions.Function" + i8);
        }
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static int m30969b(Object obj) {
        if (obj instanceof InterfaceC6228j) {
            return ((InterfaceC6228j) obj).getArity();
        }
        if (obj instanceof InterfaceC6112a) {
            return 0;
        }
        if (obj instanceof InterfaceC6123l) {
            return 1;
        }
        if (obj instanceof InterfaceC6127p) {
            return 2;
        }
        if (obj instanceof InterfaceC6128q) {
            return 3;
        }
        if (obj instanceof InterfaceC6129r) {
            return 4;
        }
        return obj instanceof InterfaceC6131t ? 6 : -1;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m30970c(Object obj, int i8) {
        return (obj instanceof InterfaceC2271c) && m30969b(obj) == i8;
    }

    /* JADX INFO: renamed from: d */
    private static Throwable m30971d(Throwable th) {
        return AbstractC6232n.m31008j(th, AbstractC6218F.class.getName());
    }

    /* JADX INFO: renamed from: e */
    public static ClassCastException m30972e(ClassCastException classCastException) {
        throw ((ClassCastException) m30971d(classCastException));
    }

    /* JADX INFO: renamed from: f */
    public static void m30973f(Object obj, String str) {
        m30974g((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: g */
    public static void m30974g(String str) {
        throw m30972e(new ClassCastException(str));
    }
}
