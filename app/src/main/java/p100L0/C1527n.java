package p100L0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1320t;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1451w;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: L0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1527n {

    /* JADX INFO: renamed from: a */
    public final b f6431a;

    /* JADX INFO: renamed from: b */
    private final HashMap f6432b;

    /* JADX INFO: renamed from: c */
    private final List f6433c;

    /* JADX INFO: renamed from: d */
    private String f6434d;

    /* JADX INFO: renamed from: L0.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final C1522i f6435a;

        /* JADX INFO: renamed from: b */
        private final boolean f6436b;

        /* JADX INFO: renamed from: c */
        private final Map f6437c;

        /* JADX INFO: renamed from: d */
        private final Map f6438d;

        /* JADX INFO: renamed from: e */
        private final Map f6439e;

        /* JADX INFO: renamed from: f */
        private AbstractC1451w f6440f;

        /* JADX INFO: renamed from: g */
        private AbstractC1451w f6441g;

        /* JADX INFO: renamed from: h */
        private AbstractC1451w f6442h;

        /* JADX INFO: renamed from: i */
        private AbstractC1451w f6443i;

        public a(C1522i c1522i) {
            this.f6435a = c1522i;
            this.f6436b = c1522i.f6323n != null;
            this.f6437c = new HashMap();
            this.f6438d = new HashMap();
            this.f6439e = new HashMap();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0021  */
        /* JADX INFO: renamed from: a */
        private AbstractC1451w m7213a(List list, Map map) throws C7849G {
            String str;
            ArrayList arrayList = new ArrayList();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            for (int i8 = 0; i8 < list.size(); i8++) {
                C1522i.b bVar = (C1522i.b) list.get(i8);
                if (bVar.f6326a != null) {
                    b bVar2 = new b(bVar.f6327b, bVar.f6330e, bVar.f6329d);
                    if (this.f6436b) {
                        str = (String) map.get(bVar.f6328c);
                        if (str == null) {
                        }
                    } else {
                        str = null;
                    }
                    m7215e(bVar.f6326a, str, i8, arrayList, bVar2, map2, map3);
                }
            }
            m7217g(arrayList);
            return AbstractC1451w.m6729x(arrayList);
        }

        /* JADX INFO: renamed from: d */
        private void m7214d() throws C7849G {
            if (this.f6440f == null) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (int i8 = 0; i8 < this.f6435a.f6314e.size(); i8++) {
                    C1522i.c cVar = (C1522i.c) this.f6435a.f6314e.get(i8);
                    String strM7215e = m7215e(cVar.f6331a, cVar.f6337g, i8, arrayList, new b(cVar.f6332b, cVar.f6338h), map, map2);
                    if (this.f6436b) {
                        String str = cVar.f6333c;
                        if (str != null) {
                            m7216f(this.f6437c, str, strM7215e);
                        }
                        String str2 = cVar.f6334d;
                        if (str2 != null) {
                            m7216f(this.f6438d, str2, strM7215e);
                        }
                        String str3 = cVar.f6335e;
                        if (str3 != null) {
                            m7216f(this.f6439e, str3, strM7215e);
                        }
                    }
                }
                this.f6440f = AbstractC1451w.m6729x(arrayList);
                m7218h();
            }
        }

        /* JADX INFO: renamed from: e */
        private String m7215e(Uri uri, String str, int i8, List list, b bVar, Map map, Map map2) throws C7849G {
            Integer num = (Integer) map.get(bVar);
            if (num == null) {
                if (str == null) {
                    map2.put(bVar, 1);
                    str = ".";
                } else {
                    map2.put(bVar, 0);
                }
                C1527n c1527n = new C1527n(bVar, str, uri, i8);
                map.put(bVar, Integer.valueOf(list.size()));
                list.add(c1527n);
                return str;
            }
            if (str == null) {
                int iIntValue = ((Integer) AbstractC1315o.m5662p((Integer) map2.get(bVar))).intValue();
                if (this.f6436b && iIntValue >= 1) {
                    throw C7849G.m36772c("At most one playlist URL within an HlsRedundantGroup can have an undefined pathway when Content Steering is enabled", null);
                }
                int i9 = iIntValue + 1;
                String strM5698e = AbstractC1320t.m5698e(".", i9);
                map2.put(bVar, Integer.valueOf(i9));
                str = strM5698e;
            }
            C1527n c1527n2 = (C1527n) list.get(num.intValue());
            Uri uriM7208e = c1527n2.m7208e(str);
            if (uriM7208e != null && !uri.equals(uriM7208e)) {
                throw C7849G.m36772c(String.format("Different playlist URLs are found for pathway ID %s within the HlsRedundantGroup", str), null);
            }
            c1527n2.m7210g(str, uri, i8);
            return str;
        }

        /* JADX INFO: renamed from: f */
        private static void m7216f(Map map, String str, String str2) throws C7849G {
            if (map.containsKey(str) && !str2.equals(map.get(str))) {
                throw C7849G.m36772c(String.format("The group ID %s is associated with more than one pathway from variants", str), null);
            }
            map.put(str, str2);
        }

        /* JADX INFO: renamed from: g */
        private void m7217g(List list) throws C7849G {
            if (this.f6436b) {
                AbstractC1397C abstractC1397CM7204a = ((C1527n) AbstractC1315o.m5662p((C1527n) this.f6440f.get(0))).m7204a();
                for (int i8 = 0; i8 < list.size(); i8++) {
                    if (!((C1527n) list.get(i8)).m7204a().equals(abstractC1397CM7204a)) {
                        throw C7849G.m36772c("The set of available pathway IDs of a rendition redundant group is inconsistent with variant redundant groups", null);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: h */
        private void m7218h() throws C7849G {
            if (this.f6436b) {
                AbstractC1397C abstractC1397CM7204a = ((C1527n) AbstractC1315o.m5662p((C1527n) this.f6440f.get(0))).m7204a();
                for (int i8 = 1; i8 < this.f6440f.size(); i8++) {
                    if (!((C1527n) this.f6440f.get(i8)).m7204a().equals(abstractC1397CM7204a)) {
                        throw C7849G.m36772c("The set of available pathway IDs is inconsistent among variant redundant groups", null);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public AbstractC1451w m7219b(int i8) throws C7849G {
            m7214d();
            if (i8 == 1) {
                if (this.f6441g == null) {
                    this.f6441g = m7213a(this.f6435a.f6315f, this.f6437c);
                }
                return this.f6441g;
            }
            if (i8 == 2) {
                if (this.f6442h == null) {
                    this.f6442h = m7213a(this.f6435a.f6316g, this.f6438d);
                }
                return this.f6442h;
            }
            if (i8 != 3) {
                throw new IllegalArgumentException("Invalid type for creating rendition redundant group list");
            }
            if (this.f6443i == null) {
                this.f6443i = m7213a(this.f6435a.f6317h, this.f6439e);
            }
            return this.f6443i;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC1451w m7220c() throws C7849G {
            m7214d();
            return this.f6440f;
        }
    }

    /* JADX INFO: renamed from: L0.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C7889x f6444a;

        /* JADX INFO: renamed from: b */
        public final String f6445b;

        /* JADX INFO: renamed from: c */
        public final String f6446c;

        public b(C7889x c7889x, String str) {
            this(c7889x, str, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f6444a, bVar.f6444a) && Objects.equals(this.f6445b, bVar.f6445b) && Objects.equals(this.f6446c, bVar.f6446c);
        }

        public int hashCode() {
            return Objects.hash(this.f6444a, this.f6445b, this.f6446c);
        }

        public b(C7889x c7889x, String str, String str2) {
            this.f6444a = c7889x.m37038b().m37125p0(null).m37133x0(null).m37104U();
            this.f6445b = str;
            this.f6446c = str2;
        }
    }

    public C1527n(b bVar, String str, Uri uri, int i8) {
        this.f6431a = bVar;
        HashMap map = new HashMap();
        this.f6432b = map;
        map.put(str, uri);
        this.f6434d = str;
        ArrayList arrayList = new ArrayList();
        this.f6433c = arrayList;
        if (i8 != -1) {
            arrayList.add(Integer.valueOf(i8));
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1397C m7204a() {
        return AbstractC1397C.m6374x(this.f6432b.keySet());
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1397C m7205b() {
        return AbstractC1397C.m6374x(this.f6432b.values());
    }

    /* JADX INFO: renamed from: c */
    public String m7206c() {
        return this.f6434d;
    }

    /* JADX INFO: renamed from: d */
    public Uri m7207d() {
        return (Uri) AbstractC1315o.m5662p((Uri) this.f6432b.get(this.f6434d));
    }

    /* JADX INFO: renamed from: e */
    public Uri m7208e(String str) {
        return (Uri) this.f6432b.get(str);
    }

    /* JADX INFO: renamed from: f */
    public void m7209f(String str, Uri uri) {
        m7210g(str, uri, -1);
    }

    /* JADX INFO: renamed from: g */
    public void m7210g(String str, Uri uri, int i8) {
        this.f6432b.put(str, uri);
        if (i8 != -1) {
            this.f6433c.add(Integer.valueOf(i8));
        }
    }

    /* JADX INFO: renamed from: h */
    public void m7211h(String str) {
        AbstractC1315o.m5667u(this.f6432b.containsKey(str));
        this.f6434d = str;
    }

    /* JADX INFO: renamed from: i */
    public int m7212i() {
        return this.f6432b.size();
    }
}
