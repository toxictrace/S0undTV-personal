package p001A0;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;

/* JADX INFO: renamed from: A0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0010h {
    /* JADX INFO: renamed from: a */
    public static void m30a(Spannable spannable, float f9, int i8, int i9, int i10) {
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannable.getSpans(i8, i9, RelativeSizeSpan.class)) {
            if (spannable.getSpanStart(relativeSizeSpan) <= i8 && spannable.getSpanEnd(relativeSizeSpan) >= i9) {
                f9 *= relativeSizeSpan.getSizeChange();
            }
            m32c(spannable, relativeSizeSpan, i8, i9, i10);
        }
        spannable.setSpan(new RelativeSizeSpan(f9), i8, i9, i10);
    }

    /* JADX INFO: renamed from: b */
    public static void m31b(Spannable spannable, Object obj, int i8, int i9, int i10) {
        for (Object obj2 : spannable.getSpans(i8, i9, obj.getClass())) {
            m32c(spannable, obj2, i8, i9, i10);
        }
        spannable.setSpan(obj, i8, i9, i10);
    }

    /* JADX INFO: renamed from: c */
    private static void m32c(Spannable spannable, Object obj, int i8, int i9, int i10) {
        if (spannable.getSpanStart(obj) == i8 && spannable.getSpanEnd(obj) == i9 && spannable.getSpanFlags(obj) == i10) {
            spannable.removeSpan(obj);
        }
    }
}
