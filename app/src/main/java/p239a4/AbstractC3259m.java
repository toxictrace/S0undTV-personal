package p239a4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: a4.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3259m {

    /* JADX INFO: renamed from: a4.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List f13220a;

        /* JADX INFO: renamed from: b */
        private final Object f13221b;

        /* synthetic */ a(Object obj, AbstractC3228T abstractC3228T) {
            AbstractC3261n.m14643j(obj);
            this.f13221b = obj;
            this.f13220a = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public a m14633a(String str, Object obj) {
            AbstractC3261n.m14643j(str);
            this.f13220a.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f13221b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f13220a.size();
            for (int i8 = 0; i8 < size; i8++) {
                sb.append((String) this.f13220a.get(i8));
                if (i8 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m14630a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m14631b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static a m14632c(Object obj) {
        return new a(obj, null);
    }
}
