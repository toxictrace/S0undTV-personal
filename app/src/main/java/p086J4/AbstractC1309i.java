package p086J4;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: J4.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1309i {

    /* JADX INFO: renamed from: J4.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final String f5178a;

        /* JADX INFO: renamed from: b */
        private final a f5179b;

        /* JADX INFO: renamed from: c */
        private a f5180c;

        /* JADX INFO: renamed from: d */
        private boolean f5181d;

        /* JADX INFO: renamed from: e */
        private boolean f5182e;

        /* JADX INFO: renamed from: J4.i$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a {

            /* JADX INFO: renamed from: a */
            String f5183a;

            /* JADX INFO: renamed from: b */
            Object f5184b;

            /* JADX INFO: renamed from: c */
            a f5185c;

            a() {
            }
        }

        /* JADX INFO: renamed from: a */
        private a m5632a() {
            a aVar = new a();
            this.f5180c.f5185c = aVar;
            this.f5180c = aVar;
            return aVar;
        }

        /* JADX INFO: renamed from: b */
        private b m5633b(Object obj) {
            m5632a().f5184b = obj;
            return this;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m5634d(Object obj) {
            if (obj instanceof CharSequence) {
                return ((CharSequence) obj).length() == 0;
            }
            if (obj instanceof Collection) {
                return ((Collection) obj).isEmpty();
            }
            if (obj instanceof Map) {
                return ((Map) obj).isEmpty();
            }
            if (obj instanceof AbstractC1312l) {
                return !((AbstractC1312l) obj).mo5586c();
            }
            return obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* JADX INFO: renamed from: c */
        public b m5635c(Object obj) {
            return m5633b(obj);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002c  */
        /* JADX WARN: Code duplicated, block: B:13:0x0033  */
        /* JADX WARN: Code duplicated, block: B:18:0x005a  */
        public String toString() {
            String str;
            boolean z8 = this.f5181d;
            boolean z9 = this.f5182e;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f5178a);
            sb.append('{');
            String str2 = "";
            for (a aVar = this.f5179b.f5185c; aVar != null; aVar = aVar.f5185c) {
                Object obj = aVar.f5184b;
                if (obj == null) {
                    if (!z8) {
                        sb.append(str2);
                        str = aVar.f5183a;
                        if (str != null) {
                            sb.append(str);
                            sb.append('=');
                        }
                        if (obj == null && obj.getClass().isArray()) {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str2 = ", ";
                    }
                } else if (!z9 || !m5634d(obj)) {
                    sb.append(str2);
                    str = aVar.f5183a;
                    if (str != null) {
                        sb.append(str);
                        sb.append('=');
                    }
                    if (obj == null) {
                        sb.append(obj);
                    } else {
                        sb.append(obj);
                    }
                    str2 = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private b(String str) {
            a aVar = new a();
            this.f5179b = aVar;
            this.f5180c = aVar;
            this.f5181d = false;
            this.f5182e = false;
            this.f5178a = (String) AbstractC1315o.m5662p(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m5630a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* JADX INFO: renamed from: b */
    public static b m5631b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
