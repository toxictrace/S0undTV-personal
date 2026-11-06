package p305g7;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p160R6.AbstractC2287s;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p285e7.AbstractC6023a;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6113b;
import p295f7.InterfaceC6114c;
import p295f7.InterfaceC6115d;
import p295f7.InterfaceC6116e;
import p295f7.InterfaceC6117f;
import p295f7.InterfaceC6118g;
import p295f7.InterfaceC6119h;
import p295f7.InterfaceC6120i;
import p295f7.InterfaceC6121j;
import p295f7.InterfaceC6122k;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6124m;
import p295f7.InterfaceC6125n;
import p295f7.InterfaceC6126o;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p295f7.InterfaceC6129r;
import p295f7.InterfaceC6130s;
import p295f7.InterfaceC6131t;
import p295f7.InterfaceC6132u;
import p295f7.InterfaceC6133v;
import p295f7.InterfaceC6134w;
import p361m7.InterfaceC6677b;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: g7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6224f implements InterfaceC6677b, InterfaceC6223e {

    /* JADX INFO: renamed from: b */
    public static final a f27870b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final Map f27871c;

    /* JADX INFO: renamed from: a */
    private final Class f27872a;

    /* JADX INFO: renamed from: g7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX WARN: Failed to clean up code after switch over string restore
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
          (r0v0 int) from 0x0017: SWITCH (r0v0 int)
         case -1811142716: goto B:118:0x0140
         case -1811142715: goto B:113:0x0133
         case -1811142714: goto B:108:0x0126
         case -1811142713: goto B:103:0x0119
         case -1811142712: goto B:98:0x010c
         case -1811142711: goto B:93:0x00ff
         case -1811142710: goto B:88:0x00f2
         case -1811142709: goto B:83:0x00e5
         case -1811142708: goto B:78:0x00d8
         case -1811142707: goto B:73:0x00cb
         default: goto B:5:0x001a A[RegionRef:SW:4] (LINE:24)
          (r0v0 int) from 0x001a: SWITCH (r0v0 int)
         case -1811142685: goto B:68:0x00be
         case -1811142684: goto B:63:0x00b1
         case -1811142683: goto B:58:0x00a4
         default: goto B:6:0x001d A[RegionRef:SW:5] (LINE:27)
          (r0v0 int) from 0x001d: SWITCH (r0v0 int)
         case 80123371: goto B:53:0x0097
         case 80123372: goto B:48:0x008a
         case 80123373: goto B:43:0x007d
         case 80123374: goto B:38:0x0070
         case 80123375: goto B:33:0x0063
         case 80123376: goto B:28:0x0056
         case 80123377: goto B:23:0x0049
         case 80123378: goto B:18:0x003c
         case 80123379: goto B:13:0x002f
         case 80123380: goto B:8:0x0022
         default: goto B:323:? A[RegionRef:SW:6] (LINE:30)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: a */
        private final String m30989a(String str) {
            switch (str) {
                case "kotlin.jvm.internal.DoubleCompanionObject":
                    return "kotlin.Double.Companion";
                case "java.lang.Integer":
                    return "kotlin.Int";
                case "java.lang.Cloneable":
                    return "kotlin.Cloneable";
                case "java.lang.annotation.Annotation":
                    return "kotlin.Annotation";
                case "java.lang.Comparable":
                    return "kotlin.Comparable";
                case "java.util.Map":
                    return "kotlin.collections.Map";
                case "java.util.Set":
                    return "kotlin.collections.Set";
                case "double":
                    return "kotlin.Double";
                case "kotlin.jvm.internal.ByteCompanionObject":
                    return "kotlin.Byte.Companion";
                case "java.lang.CharSequence":
                    return "kotlin.CharSequence";
                case "java.util.Collection":
                    return "kotlin.collections.Collection";
                case "java.lang.Float":
                    return "kotlin.Float";
                case "java.lang.Short":
                    return "kotlin.Short";
                case "kotlin.jvm.internal.CharCompanionObject":
                    return "kotlin.Char.Companion";
                case "kotlin.jvm.internal.LongCompanionObject":
                    return "kotlin.Long.Companion";
                case "java.util.Map$Entry":
                    return "kotlin.collections.Map.Entry";
                case "int":
                    return "kotlin.Int";
                case "byte":
                    return "kotlin.Byte";
                case "char":
                    return "kotlin.Char";
                case "long":
                    return "kotlin.Long";
                case "boolean":
                    return "kotlin.Boolean";
                case "java.util.List":
                    return "kotlin.collections.List";
                case "kotlin.jvm.internal.ShortCompanionObject":
                    return "kotlin.Short.Companion";
                case "float":
                    return "kotlin.Float";
                case "short":
                    return "kotlin.Short";
                case "java.lang.Character":
                    return "kotlin.Char";
                case "kotlin.jvm.internal.EnumCompanionObject":
                    return "kotlin.Enum.Companion";
                case "java.lang.Boolean":
                    return "kotlin.Boolean";
                case "java.lang.Byte":
                    return "kotlin.Byte";
                case "java.lang.Enum":
                    return "kotlin.Enum";
                case "java.lang.Long":
                    return "kotlin.Long";
                case "kotlin.jvm.internal.FloatCompanionObject":
                    return "kotlin.Float.Companion";
                case "java.util.Iterator":
                    return "kotlin.collections.Iterator";
                case "java.util.ListIterator":
                    return "kotlin.collections.ListIterator";
                case "kotlin.jvm.internal.StringCompanionObject":
                    return "kotlin.String.Companion";
                case "java.lang.Double":
                    return "kotlin.Double";
                case "java.lang.Number":
                    return "kotlin.Number";
                case "java.lang.Object":
                    return "kotlin.Any";
                case "java.lang.String":
                    return "kotlin.String";
                case "java.lang.Iterable":
                    return "kotlin.collections.Iterable";
                case "kotlin.jvm.internal.BooleanCompanionObject":
                    return "kotlin.Boolean.Companion";
                case "java.lang.Throwable":
                    return "kotlin.Throwable";
                case "kotlin.jvm.internal.IntCompanionObject":
                    return "kotlin.Int.Companion";
                default:
                    switch (str) {
                        case -1811142716:
                            if (str.equals("kotlin.jvm.functions.Function10")) {
                                return "kotlin.Function10";
                            }
                            return null;
                        case -1811142715:
                            if (str.equals("kotlin.jvm.functions.Function11")) {
                                return "kotlin.Function11";
                            }
                            return null;
                        case -1811142714:
                            if (str.equals("kotlin.jvm.functions.Function12")) {
                                return "kotlin.Function12";
                            }
                            return null;
                        case -1811142713:
                            if (str.equals("kotlin.jvm.functions.Function13")) {
                                return "kotlin.Function13";
                            }
                            return null;
                        case -1811142712:
                            if (str.equals("kotlin.jvm.functions.Function14")) {
                                return "kotlin.Function14";
                            }
                            return null;
                        case -1811142711:
                            if (str.equals("kotlin.jvm.functions.Function15")) {
                                return "kotlin.Function15";
                            }
                            return null;
                        case -1811142710:
                            if (str.equals("kotlin.jvm.functions.Function16")) {
                                return "kotlin.Function16";
                            }
                            return null;
                        case -1811142709:
                            if (str.equals("kotlin.jvm.functions.Function17")) {
                                return "kotlin.Function17";
                            }
                            return null;
                        case -1811142708:
                            if (str.equals("kotlin.jvm.functions.Function18")) {
                                return "kotlin.Function18";
                            }
                            return null;
                        case -1811142707:
                            if (str.equals("kotlin.jvm.functions.Function19")) {
                                return "kotlin.Function19";
                            }
                            return null;
                        default:
                            switch (str) {
                                case -1811142685:
                                    if (str.equals("kotlin.jvm.functions.Function20")) {
                                        return "kotlin.Function20";
                                    }
                                    return null;
                                case -1811142684:
                                    if (str.equals("kotlin.jvm.functions.Function21")) {
                                        return "kotlin.Function21";
                                    }
                                    return null;
                                case -1811142683:
                                    if (str.equals("kotlin.jvm.functions.Function22")) {
                                        return "kotlin.Function22";
                                    }
                                    return null;
                                default:
                                    switch (str) {
                                        case 80123371:
                                            if (str.equals("kotlin.jvm.functions.Function0")) {
                                                return "kotlin.Function0";
                                            }
                                            return null;
                                        case 80123372:
                                            if (str.equals("kotlin.jvm.functions.Function1")) {
                                                return "kotlin.Function1";
                                            }
                                            return null;
                                        case 80123373:
                                            if (str.equals("kotlin.jvm.functions.Function2")) {
                                                return "kotlin.Function2";
                                            }
                                            return null;
                                        case 80123374:
                                            if (str.equals("kotlin.jvm.functions.Function3")) {
                                                return "kotlin.Function3";
                                            }
                                            return null;
                                        case 80123375:
                                            if (str.equals("kotlin.jvm.functions.Function4")) {
                                                return "kotlin.Function4";
                                            }
                                            return null;
                                        case 80123376:
                                            if (str.equals("kotlin.jvm.functions.Function5")) {
                                                return "kotlin.Function5";
                                            }
                                            return null;
                                        case 80123377:
                                            if (str.equals("kotlin.jvm.functions.Function6")) {
                                                return "kotlin.Function6";
                                            }
                                            return null;
                                        case 80123378:
                                            if (str.equals("kotlin.jvm.functions.Function7")) {
                                                return "kotlin.Function7";
                                            }
                                            return null;
                                        case 80123379:
                                            if (str.equals("kotlin.jvm.functions.Function8")) {
                                                return "kotlin.Function8";
                                            }
                                            return null;
                                        case 80123380:
                                            if (str.equals("kotlin.jvm.functions.Function9")) {
                                                return "kotlin.Function9";
                                            }
                                            return null;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }

        /* JADX WARN: Failed to clean up code after switch over string restore
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
          (r0v0 int) from 0x0019: SWITCH (r0v0 int)
         case -1811142716: goto B:118:0x0142
         case -1811142715: goto B:113:0x0135
         case -1811142714: goto B:108:0x0128
         case -1811142713: goto B:103:0x011b
         case -1811142712: goto B:98:0x010e
         case -1811142711: goto B:93:0x0101
         case -1811142710: goto B:88:0x00f4
         case -1811142709: goto B:83:0x00e7
         case -1811142708: goto B:78:0x00da
         case -1811142707: goto B:73:0x00cd
         default: goto B:5:0x001c A[RegionRef:SW:4] (LINE:26)
          (r0v0 int) from 0x001c: SWITCH (r0v0 int)
         case -1811142685: goto B:68:0x00c0
         case -1811142684: goto B:63:0x00b3
         case -1811142683: goto B:58:0x00a6
         default: goto B:6:0x001f A[RegionRef:SW:5] (LINE:29)
          (r0v0 int) from 0x001f: SWITCH (r0v0 int)
         case 80123371: goto B:53:0x0099
         case 80123372: goto B:48:0x008c
         case 80123373: goto B:43:0x007f
         case 80123374: goto B:38:0x0072
         case 80123375: goto B:33:0x0065
         case 80123376: goto B:28:0x0058
         case 80123377: goto B:23:0x004b
         case 80123378: goto B:18:0x003e
         case 80123379: goto B:13:0x0031
         case 80123380: goto B:8:0x0024
         default: goto B:313:? A[RegionRef:SW:6] (LINE:32)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
        	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: e */
        private final String m30990e(String str) {
            switch (str) {
                case "kotlin.jvm.internal.DoubleCompanionObject":
                    return "Companion";
                case "java.lang.Integer":
                    return "Int";
                case "java.lang.Cloneable":
                    return "Cloneable";
                case "java.lang.annotation.Annotation":
                    return "Annotation";
                case "java.lang.Comparable":
                    return "Comparable";
                case "java.util.Map":
                    return "Map";
                case "java.util.Set":
                    return "Set";
                case "double":
                    return "Double";
                case "kotlin.jvm.internal.ByteCompanionObject":
                    return "Companion";
                case "java.lang.CharSequence":
                    return "CharSequence";
                case "java.util.Collection":
                    return "Collection";
                case "java.lang.Float":
                    return "Float";
                case "java.lang.Short":
                    return "Short";
                case "kotlin.jvm.internal.CharCompanionObject":
                    return "Companion";
                case "kotlin.jvm.internal.LongCompanionObject":
                    return "Companion";
                case "java.util.Map$Entry":
                    return "Entry";
                case "int":
                    return "Int";
                case "byte":
                    return "Byte";
                case "char":
                    return "Char";
                case "long":
                    return "Long";
                case "boolean":
                    return "Boolean";
                case "java.util.List":
                    return "List";
                case "kotlin.jvm.internal.ShortCompanionObject":
                    return "Companion";
                case "float":
                    return "Float";
                case "short":
                    return "Short";
                case "java.lang.Character":
                    return "Char";
                case "kotlin.jvm.internal.EnumCompanionObject":
                    return "Companion";
                case "java.lang.Boolean":
                    return "Boolean";
                case "java.lang.Byte":
                    return "Byte";
                case "java.lang.Enum":
                    return "Enum";
                case "java.lang.Long":
                    return "Long";
                case "kotlin.jvm.internal.FloatCompanionObject":
                    return "Companion";
                case "java.util.Iterator":
                    return "Iterator";
                case "java.util.ListIterator":
                    return "ListIterator";
                case "kotlin.jvm.internal.StringCompanionObject":
                    return "Companion";
                case "java.lang.Double":
                    return "Double";
                case "java.lang.Number":
                    return "Number";
                case "java.lang.Object":
                    return "Any";
                case "java.lang.String":
                    return "String";
                case "java.lang.Iterable":
                    return "Iterable";
                case "kotlin.jvm.internal.BooleanCompanionObject":
                    return "Companion";
                case "java.lang.Throwable":
                    return "Throwable";
                case "kotlin.jvm.internal.IntCompanionObject":
                    return "Companion";
                default:
                    switch (str) {
                        case -1811142716:
                            if (str.equals("kotlin.jvm.functions.Function10")) {
                                return "Function10";
                            }
                            return null;
                        case -1811142715:
                            if (str.equals("kotlin.jvm.functions.Function11")) {
                                return "Function11";
                            }
                            return null;
                        case -1811142714:
                            if (str.equals("kotlin.jvm.functions.Function12")) {
                                return "Function12";
                            }
                            return null;
                        case -1811142713:
                            if (str.equals("kotlin.jvm.functions.Function13")) {
                                return "Function13";
                            }
                            return null;
                        case -1811142712:
                            if (str.equals("kotlin.jvm.functions.Function14")) {
                                return "Function14";
                            }
                            return null;
                        case -1811142711:
                            if (str.equals("kotlin.jvm.functions.Function15")) {
                                return "Function15";
                            }
                            return null;
                        case -1811142710:
                            if (str.equals("kotlin.jvm.functions.Function16")) {
                                return "Function16";
                            }
                            return null;
                        case -1811142709:
                            if (str.equals("kotlin.jvm.functions.Function17")) {
                                return "Function17";
                            }
                            return null;
                        case -1811142708:
                            if (str.equals("kotlin.jvm.functions.Function18")) {
                                return "Function18";
                            }
                            return null;
                        case -1811142707:
                            if (str.equals("kotlin.jvm.functions.Function19")) {
                                return "Function19";
                            }
                            return null;
                        default:
                            switch (str) {
                                case -1811142685:
                                    if (str.equals("kotlin.jvm.functions.Function20")) {
                                        return "Function20";
                                    }
                                    return null;
                                case -1811142684:
                                    if (str.equals("kotlin.jvm.functions.Function21")) {
                                        return "Function21";
                                    }
                                    return null;
                                case -1811142683:
                                    if (str.equals("kotlin.jvm.functions.Function22")) {
                                        return "Function22";
                                    }
                                    return null;
                                default:
                                    switch (str) {
                                        case 80123371:
                                            if (str.equals("kotlin.jvm.functions.Function0")) {
                                                return "Function0";
                                            }
                                            return null;
                                        case 80123372:
                                            if (str.equals("kotlin.jvm.functions.Function1")) {
                                                return "Function1";
                                            }
                                            return null;
                                        case 80123373:
                                            if (str.equals("kotlin.jvm.functions.Function2")) {
                                                return "Function2";
                                            }
                                            return null;
                                        case 80123374:
                                            if (str.equals("kotlin.jvm.functions.Function3")) {
                                                return "Function3";
                                            }
                                            return null;
                                        case 80123375:
                                            if (str.equals("kotlin.jvm.functions.Function4")) {
                                                return "Function4";
                                            }
                                            return null;
                                        case 80123376:
                                            if (str.equals("kotlin.jvm.functions.Function5")) {
                                                return "Function5";
                                            }
                                            return null;
                                        case 80123377:
                                            if (str.equals("kotlin.jvm.functions.Function6")) {
                                                return "Function6";
                                            }
                                            return null;
                                        case 80123378:
                                            if (str.equals("kotlin.jvm.functions.Function7")) {
                                                return "Function7";
                                            }
                                            return null;
                                        case 80123379:
                                            if (str.equals("kotlin.jvm.functions.Function8")) {
                                                return "Function8";
                                            }
                                            return null;
                                        case 80123380:
                                            if (str.equals("kotlin.jvm.functions.Function9")) {
                                                return "Function9";
                                            }
                                            return null;
                                        default:
                                            return null;
                                    }
                            }
                    }
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m30991b(Class cls) {
            AbstractC6232n.m31003e(cls, "jClass");
            String str = null;
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return null;
            }
            if (!cls.isArray()) {
                String name = cls.getName();
                AbstractC6232n.m31002d(name, "getName(...)");
                String strM30989a = m30989a(name);
                return strM30989a == null ? cls.getCanonicalName() : strM30989a;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive()) {
                String name2 = componentType.getName();
                AbstractC6232n.m31002d(name2, "getName(...)");
                String strM30989a2 = m30989a(name2);
                if (strM30989a2 != null) {
                    str = strM30989a2 + "Array";
                }
            }
            return str == null ? "kotlin.Array" : str;
        }

        /* JADX INFO: renamed from: c */
        public final String m30992c(Class cls) {
            AbstractC6232n.m31003e(cls, "jClass");
            String str = null;
            if (cls.isAnonymousClass()) {
                return null;
            }
            if (!cls.isLocalClass()) {
                if (!cls.isArray()) {
                    String name = cls.getName();
                    AbstractC6232n.m31002d(name, "getName(...)");
                    String strM30990e = m30990e(name);
                    return strM30990e == null ? cls.getSimpleName() : strM30990e;
                }
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive()) {
                    String name2 = componentType.getName();
                    AbstractC6232n.m31002d(name2, "getName(...)");
                    String strM30990e2 = m30990e(name2);
                    if (strM30990e2 != null) {
                        str = strM30990e2 + "Array";
                    }
                }
                return str == null ? "Array" : str;
            }
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                AbstractC6232n.m31000b(simpleName);
                String strQ0 = AbstractC6817n.m32518Q0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strQ0 != null) {
                    return strQ0;
                }
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                AbstractC6232n.m31000b(simpleName);
                return AbstractC6817n.m32516P0(simpleName, '$', null, 2, null);
            }
            AbstractC6232n.m31000b(simpleName);
            return AbstractC6817n.m32518Q0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m30993d(Object obj, Class cls) {
            AbstractC6232n.m31003e(cls, "jClass");
            Map map = C6224f.f27871c;
            AbstractC6232n.m31001c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(cls);
            if (num != null) {
                return AbstractC6218F.m30970c(obj, num.intValue());
            }
            if (cls.isPrimitive()) {
                cls = AbstractC6023a.m30410b(AbstractC6023a.m30411c(cls));
            }
            return cls.isInstance(obj);
        }

        private a() {
        }
    }

    static {
        int i8 = 0;
        List listM = AbstractC2370p.m11039m(InterfaceC6112a.class, InterfaceC6123l.class, InterfaceC6127p.class, InterfaceC6128q.class, InterfaceC6129r.class, InterfaceC6130s.class, InterfaceC6131t.class, InterfaceC6132u.class, InterfaceC6133v.class, InterfaceC6134w.class, InterfaceC6113b.class, InterfaceC6114c.class, InterfaceC6115d.class, InterfaceC6116e.class, InterfaceC6117f.class, InterfaceC6118g.class, InterfaceC6119h.class, InterfaceC6120i.class, InterfaceC6121j.class, InterfaceC6122k.class, InterfaceC6124m.class, InterfaceC6125n.class, InterfaceC6126o.class);
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(listM, 10));
        for (Object obj : listM) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC2370p.m11046t();
            }
            arrayList.add(AbstractC2287s.m10704a((Class) obj, Integer.valueOf(i8)));
            i8 = i9;
        }
        f27871c = AbstractC2345G.m10932q(arrayList);
    }

    public C6224f(Class cls) {
        AbstractC6232n.m31003e(cls, "jClass");
        this.f27872a = cls;
    }

    @Override // p361m7.InterfaceC6677b
    /* JADX INFO: renamed from: a */
    public String mo30986a() {
        return f27870b.m30991b(mo30984d());
    }

    @Override // p361m7.InterfaceC6677b
    /* JADX INFO: renamed from: b */
    public String mo30987b() {
        return f27870b.m30992c(mo30984d());
    }

    @Override // p361m7.InterfaceC6677b
    /* JADX INFO: renamed from: c */
    public boolean mo30988c(Object obj) {
        return f27870b.m30993d(obj, mo30984d());
    }

    @Override // p305g7.InterfaceC6223e
    /* JADX INFO: renamed from: d */
    public Class mo30984d() {
        return this.f27872a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C6224f) && AbstractC6232n.m30999a(AbstractC6023a.m30410b(this), AbstractC6023a.m30410b((InterfaceC6677b) obj));
    }

    public int hashCode() {
        return AbstractC6023a.m30410b(this).hashCode();
    }

    public String toString() {
        return mo30984d().toString() + " (Kotlin reflection is not available)";
    }
}
