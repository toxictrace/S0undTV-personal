package androidx.media3.p245ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p001A0.C0007e;
import p001A0.C0009g;
import p001A0.C0011i;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1453y;

/* JADX INFO: renamed from: androidx.media3.ui.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4002y {

    /* JADX INFO: renamed from: a */
    private static final Pattern f18497a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: renamed from: androidx.media3.ui.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f18498a;

        /* JADX INFO: renamed from: b */
        public final Map f18499b;

        private b(String str, Map map) {
            this.f18498a = str;
            this.f18499b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.y$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: e */
        private static final Comparator f18500e = new Comparator() { // from class: androidx.media3.ui.z
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC4002y.c.m20310b((AbstractC4002y.c) obj, (AbstractC4002y.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f */
        private static final Comparator f18501f = new Comparator() { // from class: androidx.media3.ui.A
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC4002y.c.m20309a((AbstractC4002y.c) obj, (AbstractC4002y.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final int f18502a;

        /* JADX INFO: renamed from: b */
        public final int f18503b;

        /* JADX INFO: renamed from: c */
        public final String f18504c;

        /* JADX INFO: renamed from: d */
        public final String f18505d;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m20309a(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f18502a, cVar.f18502a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f18504c.compareTo(cVar.f18504c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f18505d.compareTo(cVar.f18505d);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m20310b(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f18503b, cVar.f18503b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f18504c.compareTo(cVar2.f18504c);
            return iCompareTo != 0 ? iCompareTo : cVar.f18505d.compareTo(cVar2.f18505d);
        }

        private c(int i8, int i9, String str, String str2) {
            this.f18502a = i8;
            this.f18503b = i9;
            this.f18504c = str;
            this.f18505d = str2;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.y$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        private final List f18506a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final List f18507b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static b m20301a(CharSequence charSequence, float f9) {
        if (charSequence == null) {
            return new b("", AbstractC1453y.m6750j());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(m20302b(charSequence), AbstractC1453y.m6750j());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        int i8 = 0;
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(AbstractC3980c.m20245a("bg_" + iIntValue), AbstractC0144e0.m332G("background-color:%s;", AbstractC3980c.m20246b(iIntValue)));
        }
        SparseArray sparseArrayM20303c = m20303c(spanned, f9);
        StringBuilder sb = new StringBuilder(spanned.length());
        int i9 = 0;
        while (i8 < sparseArrayM20303c.size()) {
            int iKeyAt = sparseArrayM20303c.keyAt(i8);
            sb.append(m20302b(spanned.subSequence(i9, iKeyAt)));
            d dVar = (d) sparseArrayM20303c.get(iKeyAt);
            Collections.sort(dVar.f18507b, c.f18501f);
            Iterator it2 = dVar.f18507b.iterator();
            while (it2.hasNext()) {
                sb.append(((c) it2.next()).f18505d);
            }
            Collections.sort(dVar.f18506a, c.f18500e);
            Iterator it3 = dVar.f18506a.iterator();
            while (it3.hasNext()) {
                sb.append(((c) it3.next()).f18504c);
            }
            i8++;
            i9 = iKeyAt;
        }
        sb.append(m20302b(spanned.subSequence(i9, spanned.length())));
        return new b(sb.toString(), map);
    }

    /* JADX INFO: renamed from: b */
    private static String m20302b(CharSequence charSequence) {
        return f18497a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* JADX INFO: renamed from: c */
    private static SparseArray m20303c(Spanned spanned, float f9) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strM20305e = m20305e(obj, f9);
            String strM20304d = m20304d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strM20305e != null) {
                AbstractC1315o.m5662p(strM20304d);
                c cVar = new c(spanStart, spanEnd, strM20305e, strM20304d);
                m20306f(sparseArray, spanStart).f18506a.add(cVar);
                m20306f(sparseArray, spanEnd).f18507b.add(cVar);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: d */
    private static String m20304d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C0007e) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof C0011i)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof C0009g) {
                return "<rt>" + m20302b(((C0009g) obj).f88a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static String m20305e(Object obj, float f9) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return AbstractC0144e0.m332G("<span style='color:%s;'>", AbstractC3980c.m20246b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return AbstractC0144e0.m332G("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C0007e) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return AbstractC0144e0.m332G("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f9));
        }
        if (obj instanceof RelativeSizeSpan) {
            return AbstractC0144e0.m332G("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return AbstractC0144e0.m332G("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof C0009g)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof C0011i)) {
                return null;
            }
            C0011i c0011i = (C0011i) obj;
            return AbstractC0144e0.m332G("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m20308h(c0011i.f93a, c0011i.f94b), m20307g(c0011i.f95c));
        }
        int i8 = ((C0009g) obj).f89b;
        if (i8 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i8 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i8 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    /* JADX INFO: renamed from: f */
    private static d m20306f(SparseArray sparseArray, int i8) {
        d dVar = (d) sparseArray.get(i8);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i8, dVar2);
        return dVar2;
    }

    /* JADX INFO: renamed from: g */
    private static String m20307g(int i8) {
        return i8 != 2 ? "over right" : "under left";
    }

    /* JADX INFO: renamed from: h */
    private static String m20308h(int i8, int i9) {
        StringBuilder sb = new StringBuilder();
        if (i9 == 1) {
            sb.append("filled ");
        } else if (i9 == 2) {
            sb.append("open ");
        }
        if (i8 == 0) {
            sb.append("none");
        } else if (i8 == 1) {
            sb.append("circle");
        } else if (i8 == 2) {
            sb.append("dot");
        } else if (i8 != 3) {
            sb.append("unset");
        } else {
            sb.append("sesame");
        }
        return sb.toString();
    }
}
