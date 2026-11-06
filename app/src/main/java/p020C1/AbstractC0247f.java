package p020C1;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;
import p001A0.AbstractC0010h;
import p001A0.C0007e;
import p001A0.C0009g;
import p001A0.C0011i;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: C1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0247f {
    /* JADX INFO: renamed from: a */
    public static void m1010a(Spannable spannable, int i8, int i9, C0248g c0248g, C0244c c0244c, Map map, int i10) {
        C0244c c0244cM1014e;
        C0248g c0248gM1015f;
        int i11;
        if (c0248g.m1048o() != -1) {
            spannable.setSpan(new StyleSpan(c0248g.m1048o()), i8, i9, 33);
        }
        if (c0248g.m1054v()) {
            spannable.setSpan(new StrikethroughSpan(), i8, i9, 33);
        }
        if (c0248g.m1055w()) {
            spannable.setSpan(new UnderlineSpan(), i8, i9, 33);
        }
        if (c0248g.m1053t()) {
            AbstractC0010h.m31b(spannable, new ForegroundColorSpan(c0248g.m1038e()), i8, i9, 33);
        }
        if (c0248g.m1052s()) {
            AbstractC0010h.m31b(spannable, new BackgroundColorSpan(c0248g.m1035b()), i8, i9, 33);
        }
        if (c0248g.m1039f() != null) {
            AbstractC0010h.m31b(spannable, new TypefaceSpan(c0248g.m1039f()), i8, i9, 33);
        }
        if (c0248g.m1051r() != null) {
            C0243b c0243b = (C0243b) AbstractC1315o.m5662p(c0248g.m1051r());
            int i12 = c0243b.f907a;
            if (i12 == -1) {
                i12 = (i10 == 2 || i10 == 1) ? 3 : 1;
                i11 = 1;
            } else {
                i11 = c0243b.f908b;
            }
            int i13 = c0243b.f909c;
            if (i13 == -2) {
                i13 = 1;
            }
            AbstractC0010h.m31b(spannable, new C0011i(i12, i11, i13), i8, i9, 33);
        }
        int iM1046m = c0248g.m1046m();
        if (iM1046m == 2) {
            C0244c c0244cM1013d = m1013d(c0244c, map);
            if (c0244cM1013d != null && (c0244cM1014e = m1014e(c0244cM1013d, map)) != null) {
                if (c0244cM1014e.m990g() != 1 || c0244cM1014e.m989f(0).f911b == null) {
                    AbstractC0172u.m611f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) AbstractC0144e0.m396i(c0244cM1014e.m989f(0).f911b);
                    C0248g c0248gM1015f2 = m1015f(c0244cM1014e.f915f, c0244cM1014e.m993l(), map);
                    int iM1045l = c0248gM1015f2 != null ? c0248gM1015f2.m1045l() : -1;
                    if (iM1045l == -1 && (c0248gM1015f = m1015f(c0244cM1013d.f915f, c0244cM1013d.m993l(), map)) != null) {
                        iM1045l = c0248gM1015f.m1045l();
                    }
                    spannable.setSpan(new C0009g(str, iM1045l), i8, i9, 33);
                }
            }
        } else if (iM1046m == 3 || iM1046m == 4) {
            spannable.setSpan(new C0242a(), i8, i9, 33);
        }
        if (c0248g.m1050q()) {
            AbstractC0010h.m31b(spannable, new C0007e(), i8, i9, 33);
        }
        int iM1041h = c0248g.m1041h();
        if (iM1041h == 1) {
            AbstractC0010h.m31b(spannable, new AbsoluteSizeSpan((int) c0248g.m1040g(), true), i8, i9, 33);
        } else if (iM1041h == 2) {
            AbstractC0010h.m31b(spannable, new RelativeSizeSpan(c0248g.m1040g()), i8, i9, 33);
        } else {
            if (iM1041h != 3) {
                return;
            }
            AbstractC0010h.m30a(spannable, c0248g.m1040g() / 100.0f, i8, i9, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    static String m1011b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: c */
    static void m1012c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* JADX INFO: renamed from: d */
    private static C0244c m1013d(C0244c c0244c, Map map) {
        while (c0244c != null) {
            C0248g c0248gM1015f = m1015f(c0244c.f915f, c0244c.m993l(), map);
            if (c0248gM1015f != null && c0248gM1015f.m1046m() == 1) {
                return c0244c;
            }
            c0244c = c0244c.f919j;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static C0244c m1014e(C0244c c0244c, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c0244c);
        while (!arrayDeque.isEmpty()) {
            C0244c c0244c2 = (C0244c) arrayDeque.pop();
            C0248g c0248gM1015f = m1015f(c0244c2.f915f, c0244c2.m993l(), map);
            if (c0248gM1015f != null && c0248gM1015f.m1046m() == 3) {
                return c0244c2;
            }
            for (int iM990g = c0244c2.m990g() - 1; iM990g >= 0; iM990g--) {
                arrayDeque.push(c0244c2.m989f(iM990g));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static C0248g m1015f(C0248g c0248g, String[] strArr, Map map) {
        int i8 = 0;
        if (c0248g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (C0248g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C0248g c0248g2 = new C0248g();
                int length = strArr.length;
                while (i8 < length) {
                    c0248g2.m1034a((C0248g) map.get(strArr[i8]));
                    i8++;
                }
                return c0248g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return c0248g.m1034a((C0248g) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i8 < length2) {
                    c0248g.m1034a((C0248g) map.get(strArr[i8]));
                    i8++;
                }
            }
        }
        return c0248g;
    }
}
