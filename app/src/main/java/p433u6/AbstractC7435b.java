package p433u6;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import com.google.gson.C5675j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p034D6.C0358h;
import p115M6.AbstractC1642e;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: u6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7435b {

    /* JADX INFO: renamed from: a */
    public static final a f32308a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final LruCache f32309b = new LruCache(3000);

    /* JADX INFO: renamed from: u6.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m35042a(List list) {
            AbstractC6232n.m31003e(list, "list");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C0358h c0358h = (C0358h) obj;
                String str = (String) AbstractC7435b.f32309b.get(Integer.valueOf(c0358h.m1561y()));
                if (str != null) {
                    c0358h.m1511Y(str);
                }
                if (str == null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public final void m35043b(Context context, List list) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(list, "list");
            try {
                if (list.isEmpty()) {
                    return;
                }
                List<C0358h> listM35042a = m35042a(list);
                if (listM35042a.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(listM35042a, 10));
                Iterator it = listM35042a.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C0358h) it.next()).m1561y()));
                }
                String strU = AbstractC2370p.m11073U(AbstractC2370p.m11060H(arrayList), "&id=", "?id=", null, 0, null, null, 60, null);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C5675j c5675jM1129A = AbstractC0270a.m1129A(context, strU);
                Log.d("ChannelBadge", listM35042a.size() + " of " + list.size() + " logos not cached, loaded in " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms" + (c5675jM1129A == null ? ", failed" : ""));
                if (c5675jM1129A == null) {
                    return;
                }
                List listM1169k = AbstractC0271b.m1169k(c5675jM1129A);
                if (listM1169k.isEmpty()) {
                    return;
                }
                for (C0358h c0358h : listM35042a) {
                    AbstractC6232n.m31000b(listM1169k);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listM1169k) {
                        if (((C0358h) obj).m1561y() == c0358h.m1561y()) {
                            arrayList2.add(obj);
                        }
                    }
                    C0358h c0358h2 = (C0358h) AbstractC2370p.m11068P(arrayList2);
                    if (c0358h2 != null) {
                        c0358h.m1511Y(c0358h2.m1517c());
                        String strM1517c = c0358h2.m1517c();
                        if (strM1517c != null) {
                        }
                    }
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final List m35040b(List list) {
        return f32308a.m35042a(list);
    }

    /* JADX INFO: renamed from: c */
    public static final void m35041c(Context context, List list) {
        f32308a.m35043b(context, list);
    }
}
