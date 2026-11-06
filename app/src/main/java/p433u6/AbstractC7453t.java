package p433u6;

import android.content.Context;
import com.google.gson.AbstractC5655g;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.google.gson.C5678m;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p016B6.AbstractC0203a;
import p016B6.AbstractC0205c;
import p034D6.C0362l;
import p160R6.C2282n;
import p169S6.AbstractC2370p;
import p196V6.AbstractC2639a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.C6815l;

/* JADX INFO: renamed from: u6.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7453t {

    /* JADX INFO: renamed from: a */
    public static final a f32456a = new a(null);

    /* JADX INFO: renamed from: u6.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: u6.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8169a implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC2639a.m12416a(((C0362l) obj2).m1612a(), ((C0362l) obj).m1612a());
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ArrayList m35108a(Context context, String str, C5654f c5654f) {
            String str2;
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "id");
            AbstractC6232n.m31003e(c5654f, "videoQualities");
            ArrayList arrayList = new ArrayList();
            C5675j c5675jM745a = AbstractC0203a.m745a(context, "{\"query\":\"query { video(id: \\\"" + str + "\\\") { animatedPreviewURL broadcastType } }\",\"variables\":{}}");
            AbstractC0205c.a aVar = AbstractC0205c.f654a;
            AbstractC6232n.m31000b(c5675jM745a);
            C2282n c2282nM754a = aVar.m754a(c5675jM745a);
            String str3 = (String) c2282nM754a.m10689a();
            String str4 = (String) c2282nM754a.m10690b();
            if (str3.length() == 0 || str4.length() == 0) {
                return arrayList;
            }
            String strM32593c = new C6815l("/storyboards.*").m32593c(str4, "");
            Iterator it = c5654f.iterator();
            AbstractC6232n.m31002d(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC6232n.m31002d(next, "next(...)");
                C5678m c5678m = (C5678m) ((AbstractC5655g) next);
                if (AbstractC6232n.m30999a(str3, "HIGHLIGHT")) {
                    str2 = strM32593c + "/" + c5678m.mo28179r() + "/highlight-" + str + ".m3u8";
                } else {
                    str2 = strM32593c + "/" + c5678m.mo28179r() + "/index-dvr.m3u8";
                }
                arrayList.add(new C0362l(c5678m.mo28179r(), str2));
            }
            return m35109b(arrayList);
        }

        /* JADX INFO: renamed from: b */
        public final ArrayList m35109b(List list) {
            AbstractC6232n.m31003e(list, "list");
            List listM0 = AbstractC2370p.m11091m0(AbstractC2370p.m11085g0(list, new C8169a()));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM0) {
                if (AbstractC6232n.m30999a(((C0362l) obj).m1612a(), "audio_only")) {
                    arrayList.add(obj);
                }
            }
            List listK0 = AbstractC2370p.m11089k0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listM0) {
                if (AbstractC6232n.m30999a(((C0362l) obj2).m1612a(), "chunked")) {
                    arrayList2.add(obj2);
                }
            }
            List listK1 = AbstractC2370p.m11089k0(arrayList2);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listM0) {
                if (AbstractC6232n.m30999a(((C0362l) obj3).m1612a(), "1080p60")) {
                    arrayList3.add(obj3);
                }
            }
            List listK2 = AbstractC2370p.m11089k0(arrayList3);
            if (listK0.size() == 1) {
                listM0.remove(listK0.get(0));
                listM0.add(listK0.get(0));
            }
            if (listK1.size() == 1 && listK2.size() == 1) {
                listM0.remove(listK1.get(0));
            }
            if (listK1.size() == 1 && listK2.isEmpty()) {
                listM0.remove(listK1.get(0));
                listM0.add(0, listK1.get(0));
            }
            if (listK2.size() == 1) {
                listM0.remove(listK2.get(0));
                listM0.add(0, listK2.get(0));
            }
            return new ArrayList(listM0);
        }

        private a() {
        }
    }
}
