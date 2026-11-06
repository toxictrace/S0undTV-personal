package androidx.media3.p245ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import p001A0.C0003a;
import p001A0.InterfaceC0008f;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1316p;

/* JADX INFO: renamed from: androidx.media3.ui.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3952E {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m20024a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m20025b(Object obj) {
        return !(obj instanceof InterfaceC0008f);
    }

    /* JADX INFO: renamed from: c */
    public static void m20026c(C0003a.b bVar) {
        bVar.m5b();
        if (bVar.m8e() instanceof Spanned) {
            if (!(bVar.m8e() instanceof Spannable)) {
                bVar.m18o(SpannableString.valueOf(bVar.m8e()));
            }
            m20028e((Spannable) AbstractC1315o.m5662p(bVar.m8e()), new InterfaceC1316p() { // from class: androidx.media3.ui.C
                @Override // p086J4.InterfaceC1316p
                public final boolean apply(Object obj) {
                    return AbstractC3952E.m20025b(obj);
                }
            });
        }
        m20027d(bVar);
    }

    /* JADX INFO: renamed from: d */
    public static void m20027d(C0003a.b bVar) {
        bVar.m20q(-3.4028235E38f, Integer.MIN_VALUE);
        if (bVar.m8e() instanceof Spanned) {
            if (!(bVar.m8e() instanceof Spannable)) {
                bVar.m18o(SpannableString.valueOf(bVar.m8e()));
            }
            m20028e((Spannable) AbstractC1315o.m5662p(bVar.m8e()), new InterfaceC1316p() { // from class: androidx.media3.ui.D
                @Override // p086J4.InterfaceC1316p
                public final boolean apply(Object obj) {
                    return AbstractC3952E.m20024a(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m20028e(Spannable spannable, InterfaceC1316p interfaceC1316p) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (interfaceC1316p.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static float m20029f(int i8, float f9, int i9, int i10) {
        float f10;
        if (f9 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i8 == 0) {
            f10 = i10;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    return -3.4028235E38f;
                }
                return f9;
            }
            f10 = i9;
        }
        return f9 * f10;
    }
}
