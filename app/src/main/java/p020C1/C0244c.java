package p020C1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p001A0.C0003a;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: C1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0244c {

    /* JADX INFO: renamed from: a */
    public final String f910a;

    /* JADX INFO: renamed from: b */
    public final String f911b;

    /* JADX INFO: renamed from: c */
    public final boolean f912c;

    /* JADX INFO: renamed from: d */
    public final long f913d;

    /* JADX INFO: renamed from: e */
    public final long f914e;

    /* JADX INFO: renamed from: f */
    public final C0248g f915f;

    /* JADX INFO: renamed from: g */
    private final String[] f916g;

    /* JADX INFO: renamed from: h */
    public final String f917h;

    /* JADX INFO: renamed from: i */
    public final String f918i;

    /* JADX INFO: renamed from: j */
    public final C0244c f919j;

    /* JADX INFO: renamed from: k */
    private final HashMap f920k;

    /* JADX INFO: renamed from: l */
    private final HashMap f921l;

    /* JADX INFO: renamed from: m */
    private List f922m;

    private C0244c(String str, String str2, long j8, long j9, C0248g c0248g, String[] strArr, String str3, String str4, C0244c c0244c) {
        this.f910a = str;
        this.f911b = str2;
        this.f918i = str4;
        this.f915f = c0248g;
        this.f916g = strArr;
        this.f912c = str2 != null;
        this.f913d = j8;
        this.f914e = j9;
        this.f917h = (String) AbstractC1315o.m5662p(str3);
        this.f919j = c0244c;
        this.f920k = new HashMap();
        this.f921l = new HashMap();
    }

    /* JADX INFO: renamed from: b */
    private void m979b(Map map, C0003a.b bVar, int i8, int i9, int i10) {
        C0248g c0248gM1015f = AbstractC0247f.m1015f(this.f915f, this.f916g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.m8e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.m18o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (c0248gM1015f != null) {
            AbstractC0247f.m1010a(spannableStringBuilder2, i8, i9, c0248gM1015f, this.f919j, map, i10);
            if ("p".equals(this.f910a)) {
                if (c0248gM1015f.m1047n() != Float.MAX_VALUE) {
                    bVar.m16m((c0248gM1015f.m1047n() * (-90.0f)) / 100.0f);
                }
                if (c0248gM1015f.m1049p() != null) {
                    bVar.m19p(c0248gM1015f.m1049p());
                }
                if (c0248gM1015f.m1043j() != null) {
                    bVar.m13j(c0248gM1015f.m1043j());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static C0244c m980c(String str, long j8, long j9, C0248g c0248g, String[] strArr, String str2, String str3, C0244c c0244c) {
        return new C0244c(str, null, j8, j9, c0248g, strArr, str2, str3, c0244c);
    }

    /* JADX INFO: renamed from: d */
    public static C0244c m981d(String str) {
        return new C0244c(null, AbstractC0247f.m1011b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: e */
    private static void m982e(SpannableStringBuilder spannableStringBuilder) {
        for (C0242a c0242a : (C0242a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C0242a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c0242a), spannableStringBuilder.getSpanEnd(c0242a), "");
        }
        for (int i8 = 0; i8 < spannableStringBuilder.length(); i8++) {
            if (spannableStringBuilder.charAt(i8) == ' ') {
                int i9 = i8 + 1;
                int i10 = i9;
                while (i10 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i10) == ' ') {
                    i10++;
                }
                int i11 = i10 - i9;
                if (i11 > 0) {
                    spannableStringBuilder.delete(i8, i11 + i8);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i12 = 0; i12 < spannableStringBuilder.length() - 1; i12++) {
            if (spannableStringBuilder.charAt(i12) == '\n') {
                int i13 = i12 + 1;
                if (spannableStringBuilder.charAt(i13) == ' ') {
                    spannableStringBuilder.delete(i13, i12 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i14 = 0; i14 < spannableStringBuilder.length() - 1; i14++) {
            if (spannableStringBuilder.charAt(i14) == ' ') {
                int i15 = i14 + 1;
                if (spannableStringBuilder.charAt(i15) == '\n') {
                    spannableStringBuilder.delete(i14, i15);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* JADX INFO: renamed from: i */
    private void m983i(TreeSet treeSet, boolean z8) {
        boolean zEquals = "p".equals(this.f910a);
        boolean zEquals2 = "div".equals(this.f910a);
        if (z8 || zEquals || (zEquals2 && this.f918i != null)) {
            long j8 = this.f913d;
            if (j8 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j8));
            }
            long j9 = this.f914e;
            if (j9 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j9));
            }
        }
        if (this.f922m == null) {
            return;
        }
        for (int i8 = 0; i8 < this.f922m.size(); i8++) {
            ((C0244c) this.f922m.get(i8)).m983i(treeSet, z8 || zEquals);
        }
    }

    /* JADX INFO: renamed from: k */
    private static SpannableStringBuilder m984k(String str, Map map) {
        if (!map.containsKey(str)) {
            C0003a.b bVar = new C0003a.b();
            bVar.m18o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) AbstractC1315o.m5662p(((C0003a.b) map.get(str)).m8e());
    }

    /* JADX INFO: renamed from: n */
    private void m985n(long j8, String str, List list) {
        if (!"".equals(this.f917h)) {
            str = this.f917h;
        }
        if (m994m(j8) && "div".equals(this.f910a) && this.f918i != null) {
            list.add(new Pair(str, this.f918i));
            return;
        }
        for (int i8 = 0; i8 < m990g(); i8++) {
            m989f(i8).m985n(j8, str, list);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m986o(long j8, Map map, Map map2, String str, Map map3) {
        if (m994m(j8)) {
            String str2 = "".equals(this.f917h) ? str : this.f917h;
            Iterator it = this.f921l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f920k.containsKey(str3) ? ((Integer) this.f920k.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m979b(map, (C0003a.b) AbstractC1315o.m5662p((C0003a.b) map3.get(str3)), iIntValue, iIntValue2, ((C0246e) AbstractC1315o.m5662p((C0246e) map2.get(str2))).f946j);
                }
            }
            for (int i8 = 0; i8 < m990g(); i8++) {
                m989f(i8).m986o(j8, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m987p(long j8, boolean z8, String str, Map map) {
        this.f920k.clear();
        this.f921l.clear();
        if ("metadata".equals(this.f910a)) {
            return;
        }
        if (!"".equals(this.f917h)) {
            str = this.f917h;
        }
        String str2 = str;
        if (this.f912c && z8) {
            m984k(str2, map).append((CharSequence) AbstractC1315o.m5662p(this.f911b));
            return;
        }
        if ("br".equals(this.f910a) && z8) {
            m984k(str2, map).append('\n');
            return;
        }
        if (m994m(j8)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f920k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) AbstractC1315o.m5662p(((C0003a.b) entry.getValue()).m8e())).length()));
            }
            boolean zEquals = "p".equals(this.f910a);
            int i8 = 0;
            while (i8 < m990g()) {
                m989f(i8).m987p(j8, z8 || zEquals, str2, map);
                i8++;
                j8 = j8;
                map = map;
            }
            Map map2 = map;
            if (zEquals) {
                AbstractC0247f.m1012c(m984k(str2, map2));
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                this.f921l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) AbstractC1315o.m5662p(((C0003a.b) entry2.getValue()).m8e())).length()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m988a(C0244c c0244c) {
        if (this.f922m == null) {
            this.f922m = new ArrayList();
        }
        this.f922m.add(c0244c);
    }

    /* JADX INFO: renamed from: f */
    public C0244c m989f(int i8) {
        List list = this.f922m;
        if (list != null) {
            return (C0244c) list.get(i8);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: g */
    public int m990g() {
        List list = this.f922m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: renamed from: h */
    public List m991h(long j8, Map map, Map map2, Map map3) {
        ArrayList arrayList = new ArrayList();
        m985n(j8, this.f917h, arrayList);
        TreeMap treeMap = new TreeMap();
        m987p(j8, false, this.f917h, treeMap);
        m986o(j8, map, map2, this.f917h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                C0246e c0246e = (C0246e) AbstractC1315o.m5662p((C0246e) map2.get(pair.first));
                arrayList2.add(new C0003a.b().m9f(bitmapDecodeByteArray).m14k(c0246e.f938b).m15l(0).m11h(c0246e.f939c, 0).m12i(c0246e.f941e).m17n(c0246e.f942f).m10g(c0246e.f943g).m21r(c0246e.f946j).m4a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C0246e c0246e2 = (C0246e) AbstractC1315o.m5662p((C0246e) map2.get(entry.getKey()));
            C0003a.b bVar = (C0003a.b) entry.getValue();
            m982e((SpannableStringBuilder) AbstractC1315o.m5662p(bVar.m8e()));
            bVar.m11h(c0246e2.f939c, c0246e2.f940d);
            bVar.m12i(c0246e2.f941e);
            bVar.m14k(c0246e2.f938b);
            bVar.m17n(c0246e2.f942f);
            bVar.m20q(c0246e2.f945i, c0246e2.f944h);
            bVar.m21r(c0246e2.f946j);
            arrayList2.add(bVar.m4a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    public long[] m992j() {
        TreeSet treeSet = new TreeSet();
        int i8 = 0;
        m983i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i8] = ((Long) it.next()).longValue();
            i8++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: l */
    public String[] m993l() {
        return this.f916g;
    }

    /* JADX INFO: renamed from: m */
    public boolean m994m(long j8) {
        long j9 = this.f913d;
        if (j9 == -9223372036854775807L && this.f914e == -9223372036854775807L) {
            return true;
        }
        if (j9 <= j8 && this.f914e == -9223372036854775807L) {
            return true;
        }
        if (j9 != -9223372036854775807L || j8 >= this.f914e) {
            return j9 <= j8 && j8 < this.f914e;
        }
        return true;
    }
}
