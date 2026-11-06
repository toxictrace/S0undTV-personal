package androidx.media3.p245ui;

import android.text.BidiFormatter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextDirectionHeuristics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p086J4.C1308h;
import p086J4.C1319s;

/* JADX INFO: renamed from: androidx.media3.ui.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3978a {

    /* JADX INFO: renamed from: a */
    private static final C1319s f18421a = C1319s.m5685f("\n");

    /* JADX INFO: renamed from: b */
    private static final C1319s f18422b = C1319s.m5685f("\r\n");

    /* JADX INFO: renamed from: c */
    private static final C1308h f18423c = C1308h.m5619h("\n");

    /* JADX INFO: renamed from: a */
    static boolean m20242a(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            byte directionality = Character.getDirectionality(iCodePointAt);
            if (directionality == 1 || directionality == 2 || directionality == 16 || directionality == 17) {
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m20243b(CharSequence charSequence) {
        Spanned spanned;
        Object[] spans;
        int[] iArr;
        int[] iArr2;
        List<String> listM5687g;
        int i8;
        BidiFormatter bidiFormatter = BidiFormatter.getInstance();
        int i9 = 0;
        if (charSequence instanceof Spanned) {
            spanned = (Spanned) charSequence;
            spans = spanned.getSpans(0, charSequence.length(), Object.class);
            iArr = new int[spans.length];
            iArr2 = new int[spans.length];
            Arrays.fill(iArr, -1);
            Arrays.fill(iArr2, -1);
        } else {
            spanned = null;
            spans = null;
            iArr = null;
            iArr2 = null;
        }
        if (charSequence.toString().contains("\r\n")) {
            listM5687g = f18422b.m5687g(charSequence);
            i8 = 2;
        } else {
            listM5687g = f18421a.m5687g(charSequence);
            i8 = 1;
        }
        ArrayList arrayList = new ArrayList(listM5687g.size());
        int i10 = 0;
        int length = 0;
        for (String str : listM5687g) {
            String strUnicodeWrap = bidiFormatter.unicodeWrap(str, TextDirectionHeuristics.LTR);
            if (spans != null) {
                AbstractC1315o.m5662p(spanned);
                AbstractC1315o.m5662p(iArr);
                AbstractC1315o.m5662p(iArr2);
                int length2 = strUnicodeWrap.length() - str.length();
                if (length2 > 0) {
                    i10++;
                }
                for (int i11 = i9; i11 < spans.length; i11++) {
                    if (iArr[i11] < 0 && spanned.getSpanStart(spans[i11]) >= length) {
                        if (spanned.getSpanStart(spans[i11]) < length + str.length()) {
                            iArr[i11] = i10;
                        }
                    }
                    if (iArr2[i11] < 0 && spanned.getSpanEnd(spans[i11]) - 1 >= length && spanned.getSpanEnd(spans[i11]) - 1 < str.length() + length) {
                        iArr2[i11] = i10;
                    }
                }
                length += str.length() + i8;
                if (length2 > 0) {
                    i10++;
                }
            }
            arrayList.add(strUnicodeWrap);
            i9 = 0;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f18423c.m5623e(arrayList));
        if (spans != null) {
            AbstractC1315o.m5662p(spanned);
            AbstractC1315o.m5662p(iArr);
            AbstractC1315o.m5662p(iArr2);
            for (int i12 = 0; i12 < spans.length; i12++) {
                int spanStart = spanned.getSpanStart(spans[i12]) + iArr[i12];
                int spanEnd = spanned.getSpanEnd(spans[i12]) + iArr2[i12];
                int spanFlags = spanned.getSpanFlags(spans[i12]);
                if (spanStart < 0 || spanStart >= spannableStringBuilder.length() || spanEnd < 0 || spanEnd > spannableStringBuilder.length()) {
                    AbstractC0172u.m613h("BidiUtils", "Span out of bounds: start=" + spanStart + ",end=" + spanEnd + ",len=" + spannableStringBuilder.length());
                } else {
                    spannableStringBuilder.setSpan(spans[i12], spanStart, spanEnd, spanFlags);
                }
            }
        }
        return spannableStringBuilder;
    }
}
