package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.D5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4537D5 {

    /* JADX INFO: renamed from: a */
    private static final char[] f20932a;

    static {
        char[] cArr = new char[80];
        f20932a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    static String m23578a(InterfaceC4519B5 interfaceC4519B5, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m23580c(interfaceC4519B5, sb, 0);
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    static void m23579b(StringBuilder sb, int i8, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m23579b(sb, i8, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m23579b(sb, i8, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m23581d(i8, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i9 = 1; i9 < str.length(); i9++) {
                char cCharAt = str.charAt(i9);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            AbstractC4563G4 abstractC4563G4 = AbstractC4563G4.f20962o;
            sb.append(AbstractC4696V5.m24046a(new C4554F4(((String) obj).getBytes(AbstractC4808i5.f21380a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC4563G4) {
            sb.append(": \"");
            sb.append(AbstractC4696V5.m24046a((AbstractC4563G4) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC4745b5) {
            sb.append(" {");
            m23580c((AbstractC4745b5) obj, sb, i8 + 2);
            sb.append("\n");
            m23581d(i8, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        int i10 = i8 + 2;
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m23579b(sb, i10, "key", entry.getKey());
        m23579b(sb, i10, "value", entry.getValue());
        sb.append("\n");
        m23581d(i8, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX INFO: renamed from: c */
    private static void m23580c(InterfaceC4519B5 interfaceC4519B5, StringBuilder sb, int i8) {
        int i9;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC4519B5.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i10 = 0;
        while (true) {
            i9 = 3;
            if (i10 >= length) {
                break;
            }
            Method method3 = declaredMethods[i10];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i10++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i9);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m23579b(sb, i8, strSubstring.substring(0, strSubstring.length() - 4), AbstractC4745b5.m24400x(method2, interfaceC4519B5, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m23579b(sb, i8, strSubstring.substring(0, strSubstring.length() - 3), AbstractC4745b5.m24400x(method, interfaceC4519B5, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM24400x = AbstractC4745b5.m24400x(method4, interfaceC4519B5, new Object[0]);
                    if (method5 == null) {
                        if (objM24400x instanceof Boolean) {
                            if (((Boolean) objM24400x).booleanValue()) {
                                m23579b(sb, i8, strSubstring, objM24400x);
                            }
                        } else if (objM24400x instanceof Integer) {
                            if (((Integer) objM24400x).intValue() != 0) {
                                m23579b(sb, i8, strSubstring, objM24400x);
                            }
                        } else if (objM24400x instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM24400x).floatValue()) != 0) {
                                m23579b(sb, i8, strSubstring, objM24400x);
                            }
                        } else if (!(objM24400x instanceof Double)) {
                            if (objM24400x instanceof String) {
                                zEquals = objM24400x.equals("");
                            } else if (objM24400x instanceof AbstractC4563G4) {
                                zEquals = objM24400x.equals(AbstractC4563G4.f20962o);
                            } else if (objM24400x instanceof InterfaceC4519B5) {
                                if (objM24400x != ((InterfaceC4519B5) objM24400x).mo23569d()) {
                                    m23579b(sb, i8, strSubstring, objM24400x);
                                }
                            } else if (!(objM24400x instanceof Enum) || ((Enum) objM24400x).ordinal() != 0) {
                                m23579b(sb, i8, strSubstring, objM24400x);
                            }
                            if (!zEquals) {
                                m23579b(sb, i8, strSubstring, objM24400x);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM24400x).doubleValue()) != 0) {
                            m23579b(sb, i8, strSubstring, objM24400x);
                        }
                    } else if (((Boolean) AbstractC4745b5.m24400x(method5, interfaceC4519B5, new Object[0])).booleanValue()) {
                        m23579b(sb, i8, strSubstring, objM24400x);
                    }
                }
            }
            i9 = 3;
        }
        C4720Y5 c4720y5 = ((AbstractC4745b5) interfaceC4519B5).zzc;
        if (c4720y5 != null) {
            c4720y5.m24190i(sb, i8);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m23581d(int i8, StringBuilder sb) {
        while (i8 > 0) {
            int i9 = 80;
            if (i8 <= 80) {
                i9 = i8;
            }
            sb.append(f20932a, 0, i9);
            i8 -= i9;
        }
    }
}
