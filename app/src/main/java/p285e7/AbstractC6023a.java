package p285e7;

import p305g7.AbstractC6215C;
import p305g7.AbstractC6232n;
import p305g7.InterfaceC6223e;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: e7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6023a {
    /* JADX INFO: renamed from: a */
    public static final Class m30409a(InterfaceC6677b interfaceC6677b) {
        AbstractC6232n.m31003e(interfaceC6677b, "<this>");
        Class clsMo30984d = ((InterfaceC6223e) interfaceC6677b).mo30984d();
        AbstractC6232n.m31001c(clsMo30984d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsMo30984d;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    public static final Class m30410b(InterfaceC6677b interfaceC6677b) {
        AbstractC6232n.m31003e(interfaceC6677b, "<this>");
        Class clsMo30984d = ((InterfaceC6223e) interfaceC6677b).mo30984d();
        if (!clsMo30984d.isPrimitive()) {
            AbstractC6232n.m31001c(clsMo30984d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
            return clsMo30984d;
        }
        String name = clsMo30984d.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    clsMo30984d = Double.class;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    clsMo30984d = Integer.class;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    clsMo30984d = Byte.class;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    clsMo30984d = Character.class;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    clsMo30984d = Long.class;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    clsMo30984d = Void.class;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    clsMo30984d = Boolean.class;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    clsMo30984d = Float.class;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    clsMo30984d = Short.class;
                }
                break;
        }
        AbstractC6232n.m31001c(clsMo30984d, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-javaObjectType>>");
        return clsMo30984d;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC6677b m30411c(Class cls) {
        AbstractC6232n.m31003e(cls, "<this>");
        return AbstractC6215C.m30953b(cls);
    }
}
