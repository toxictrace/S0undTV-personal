package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3500L {

    /* JADX INFO: renamed from: a */
    private static final char[] f15131a;

    static {
        char[] cArr = new char[80];
        f15131a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    private static void m16057a(int i8, StringBuilder sb) {
        while (i8 > 0) {
            char[] cArr = f15131a;
            int length = i8 > cArr.length ? cArr.length : i8;
            sb.append(cArr, 0, length);
            i8 -= length;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m16058b(Object obj) {
        if (obj instanceof Boolean) {
            return !((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() == 0;
        }
        if (obj instanceof Float) {
            return Float.floatToRawIntBits(((Float) obj).floatValue()) == 0;
        }
        if (obj instanceof Double) {
            return Double.doubleToRawLongBits(((Double) obj).doubleValue()) == 0;
        }
        if (obj instanceof String) {
            return obj.equals("");
        }
        if (obj instanceof AbstractC3524f) {
            return obj.equals(AbstractC3524f.f15200o);
        }
        if (obj instanceof InterfaceC3498J) {
            return obj == ((InterfaceC3498J) obj).mo16056a();
        }
        return (obj instanceof Enum) && ((Enum) obj).ordinal() == 0;
    }

    /* JADX INFO: renamed from: c */
    private static String m16059c(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toLowerCase(str.charAt(0)));
        for (int i8 = 1; i8 < str.length(); i8++) {
            char cCharAt = str.charAt(i8);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(cCharAt));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    static void m16060d(StringBuilder sb, int i8, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m16060d(sb, i8, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m16060d(sb, i8, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m16057a(i8, sb);
        sb.append(m16059c(str));
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(AbstractC3521d0.m16289c((String) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC3524f) {
            sb.append(": \"");
            sb.append(AbstractC3521d0.m16287a((AbstractC3524f) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC3545t) {
            sb.append(" {");
            m16061e((AbstractC3545t) obj, sb, i8 + 2);
            sb.append("\n");
            m16057a(i8, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i9 = i8 + 2;
        m16060d(sb, i9, "key", entry.getKey());
        m16060d(sb, i9, "value", entry.getValue());
        sb.append("\n");
        m16057a(i8, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0174  */
    /* JADX WARN: Code duplicated, block: B:66:0x0191  */
    /* JADX WARN: Code duplicated, block: B:68:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x0174, please report this as an issue */
    /* JADX INFO: renamed from: e */
    private static void m16061e(InterfaceC3498J interfaceC3498J, StringBuilder sb, int i8) {
        int i9;
        int i10;
        Method method;
        Method method2;
        Object objM16765z;
        boolean zBooleanValue;
        Method method3;
        Method method4;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC3498J.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i11 = 0;
        while (true) {
            i9 = 3;
            if (i11 >= length) {
                break;
            }
            Method method5 = declaredMethods[i11];
            if (!Modifier.isStatic(method5.getModifiers()) && method5.getName().length() >= 3) {
                if (method5.getName().startsWith("set")) {
                    hashSet.add(method5.getName());
                } else if (Modifier.isPublic(method5.getModifiers()) && method5.getParameterTypes().length == 0) {
                    if (method5.getName().startsWith("has")) {
                        map.put(method5.getName(), method5);
                    } else if (method5.getName().startsWith("get")) {
                        treeMap.put(method5.getName(), method5);
                    }
                }
            }
            i11++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i9);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method4 = (Method) entry.getValue()) == null) {
                i10 = i9;
            } else {
                i10 = i9;
                if (method4.getReturnType().equals(List.class)) {
                    m16060d(sb, i8, strSubstring.substring(0, strSubstring.length() - 4), AbstractC3545t.m16765z(method4, interfaceC3498J, new Object[0]));
                }
                i9 = i10;
            }
            if (!strSubstring.endsWith("Map") || strSubstring.equals("Map") || (method3 = (Method) entry.getValue()) == null || !method3.getReturnType().equals(Map.class) || method3.isAnnotationPresent(Deprecated.class) || !Modifier.isPublic(method3.getModifiers())) {
                if (hashSet.contains("set" + strSubstring)) {
                    if (strSubstring.endsWith("Bytes")) {
                        if (!treeMap.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                            method = (Method) entry.getValue();
                            method2 = (Method) map.get("has" + strSubstring);
                            if (method != null) {
                                objM16765z = AbstractC3545t.m16765z(method, interfaceC3498J, new Object[0]);
                                if (method2 == null) {
                                    zBooleanValue = ((Boolean) AbstractC3545t.m16765z(method2, interfaceC3498J, new Object[0])).booleanValue();
                                } else if (m16058b(objM16765z)) {
                                    zBooleanValue = false;
                                } else {
                                    zBooleanValue = true;
                                }
                                if (zBooleanValue) {
                                    m16060d(sb, i8, strSubstring, objM16765z);
                                }
                            }
                        }
                    } else {
                        method = (Method) entry.getValue();
                        method2 = (Method) map.get("has" + strSubstring);
                        if (method != null) {
                            objM16765z = AbstractC3545t.m16765z(method, interfaceC3498J, new Object[0]);
                            if (method2 == null) {
                                zBooleanValue = ((Boolean) AbstractC3545t.m16765z(method2, interfaceC3498J, new Object[0])).booleanValue();
                            } else if (m16058b(objM16765z)) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                            if (zBooleanValue) {
                                m16060d(sb, i8, strSubstring, objM16765z);
                            }
                        }
                    }
                }
            } else {
                m16060d(sb, i8, strSubstring.substring(0, strSubstring.length() - 3), AbstractC3545t.m16765z(method3, interfaceC3498J, new Object[0]));
            }
            i9 = i10;
        }
        C3527g0 c3527g0 = ((AbstractC3545t) interfaceC3498J).unknownFields;
        if (c3527g0 != null) {
            c3527g0.m16418m(sb, i8);
        }
    }

    /* JADX INFO: renamed from: f */
    static String m16062f(InterfaceC3498J interfaceC3498J, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m16061e(interfaceC3498J, sb, 0);
        return sb.toString();
    }
}
