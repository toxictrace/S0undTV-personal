package p100L0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p463y0.C7855M;
import p463y0.C7889x;

/* JADX INFO: renamed from: L0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1522i extends AbstractC1523j {

    /* JADX INFO: renamed from: o */
    public static final C1522i f6312o;

    /* JADX INFO: renamed from: d */
    public final List f6313d;

    /* JADX INFO: renamed from: e */
    public final List f6314e;

    /* JADX INFO: renamed from: f */
    public final List f6315f;

    /* JADX INFO: renamed from: g */
    public final List f6316g;

    /* JADX INFO: renamed from: h */
    public final List f6317h;

    /* JADX INFO: renamed from: i */
    public final List f6318i;

    /* JADX INFO: renamed from: j */
    public final C7889x f6319j;

    /* JADX INFO: renamed from: k */
    public final List f6320k;

    /* JADX INFO: renamed from: l */
    public final Map f6321l;

    /* JADX INFO: renamed from: m */
    public final List f6322m;

    /* JADX INFO: renamed from: n */
    public final a f6323n;

    /* JADX INFO: renamed from: L0.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Uri f6324a;

        /* JADX INFO: renamed from: b */
        public final String f6325b;

        public a(Uri uri, String str) {
            this.f6324a = uri;
            this.f6325b = str;
        }
    }

    /* JADX INFO: renamed from: L0.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Uri f6326a;

        /* JADX INFO: renamed from: b */
        public final C7889x f6327b;

        /* JADX INFO: renamed from: c */
        public final String f6328c;

        /* JADX INFO: renamed from: d */
        public final String f6329d;

        /* JADX INFO: renamed from: e */
        public final String f6330e;

        public b(Uri uri, C7889x c7889x, String str, String str2, String str3) {
            this.f6326a = uri;
            this.f6327b = c7889x;
            this.f6328c = str;
            this.f6329d = str2;
            this.f6330e = str3;
        }
    }

    /* JADX INFO: renamed from: L0.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final Uri f6331a;

        /* JADX INFO: renamed from: b */
        public final C7889x f6332b;

        /* JADX INFO: renamed from: c */
        public final String f6333c;

        /* JADX INFO: renamed from: d */
        public final String f6334d;

        /* JADX INFO: renamed from: e */
        public final String f6335e;

        /* JADX INFO: renamed from: f */
        public final String f6336f;

        /* JADX INFO: renamed from: g */
        public final String f6337g;

        /* JADX INFO: renamed from: h */
        public final String f6338h;

        public c(Uri uri, C7889x c7889x, String str, String str2, String str3, String str4, String str5, String str6) {
            this.f6331a = uri;
            this.f6332b = c7889x;
            this.f6333c = str;
            this.f6334d = str2;
            this.f6335e = str3;
            this.f6336f = str4;
            this.f6337g = str5;
            this.f6338h = str6;
        }

        /* JADX INFO: renamed from: b */
        public static c m7165b(Uri uri) {
            return new c(uri, new C7889x.b().m37125p0("0").m37112c0("application/x-mpegURL").m37104U(), null, null, null, null, null, null);
        }

        /* JADX INFO: renamed from: a */
        public c m7166a(C7889x c7889x) {
            return new c(this.f6331a, c7889x, this.f6333c, this.f6334d, this.f6335e, this.f6336f, this.f6337g, this.f6338h);
        }
    }

    static {
        List list = Collections.EMPTY_LIST;
        f6312o = new C1522i("", list, list, list, list, list, list, null, list, false, Collections.EMPTY_MAP, list, null);
    }

    public C1522i(String str, List list, List list2, List list3, List list4, List list5, List list6, C7889x c7889x, List list7, boolean z8, Map map, List list8, a aVar) {
        super(str, list, z8);
        this.f6313d = Collections.unmodifiableList(m7163f(list2, list3, list4, list5, list6));
        this.f6314e = Collections.unmodifiableList(list2);
        this.f6315f = Collections.unmodifiableList(list3);
        this.f6316g = Collections.unmodifiableList(list4);
        this.f6317h = Collections.unmodifiableList(list5);
        this.f6318i = Collections.unmodifiableList(list6);
        this.f6319j = c7889x;
        this.f6320k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f6321l = Collections.unmodifiableMap(map);
        this.f6322m = Collections.unmodifiableList(list8);
        this.f6323n = aVar;
    }

    /* JADX INFO: renamed from: b */
    private static void m7160b(List list, List list2) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            Uri uri = ((b) list.get(i8)).f6326a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static List m7161d(List list, int i8, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i9 = 0; i9 < list.size(); i9++) {
            Object obj = list.get(i9);
            for (int i10 = 0; i10 < list2.size(); i10++) {
                C7855M c7855m = (C7855M) list2.get(i10);
                if (c7855m.f34486o == i8 && c7855m.f34487p == i9) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static C1522i m7162e(String str) {
        List listSingletonList = Collections.singletonList(c.m7165b(Uri.parse(str)));
        List list = Collections.EMPTY_LIST;
        return new C1522i("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list, null);
    }

    /* JADX INFO: renamed from: f */
    private static List m7163f(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            Uri uri = ((c) list.get(i8)).f6331a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m7160b(list2, arrayList);
        m7160b(list3, arrayList);
        m7160b(list4, arrayList);
        m7160b(list5, arrayList);
        return arrayList;
    }

    @Override // p136P0.InterfaceC1938a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C1522i mo7127a(List list) {
        String str = this.f6339a;
        List list2 = this.f6340b;
        List listM7161d = m7161d(this.f6314e, 0, list);
        List list3 = Collections.EMPTY_LIST;
        return new C1522i(str, list2, listM7161d, list3, m7161d(this.f6316g, 1, list), m7161d(this.f6317h, 2, list), list3, this.f6319j, this.f6320k, this.f6341c, this.f6321l, this.f6322m, this.f6323n);
    }
}
