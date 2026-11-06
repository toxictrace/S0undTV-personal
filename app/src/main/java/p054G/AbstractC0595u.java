package p054G;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import p045F.AbstractC0443h;
import p045F.AbstractC0446k;
import p108M.AbstractC1592j;
import p108M.C1588f;
import p290f2.AbstractC6061a;
import p408s.C7171k;

/* JADX INFO: renamed from: G.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0595u {

    /* JADX INFO: renamed from: a */
    private static final AbstractC0573B f2454a;

    /* JADX INFO: renamed from: b */
    private static final C7171k f2455b;

    /* JADX INFO: renamed from: c */
    private static Paint f2456c;

    /* JADX INFO: renamed from: G.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends AbstractC1592j.c {

        /* JADX INFO: renamed from: a */
        private AbstractC0446k.c f2457a;

        public a(AbstractC0446k.c cVar) {
            this.f2457a = cVar;
        }

        @Override // p108M.AbstractC1592j.c
        /* JADX INFO: renamed from: a */
        public void mo2772a(int i8) {
            AbstractC0446k.c cVar = this.f2457a;
            if (cVar != null) {
                cVar.mo1427f(i8);
            }
        }

        @Override // p108M.AbstractC1592j.c
        /* JADX INFO: renamed from: b */
        public void mo2773b(Typeface typeface) {
            AbstractC0446k.c cVar = this.f2457a;
            if (cVar != null) {
                cVar.mo1428g(typeface);
            }
        }
    }

    static {
        AbstractC6061a.m30567c("TypefaceCompat static init");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31) {
            f2454a = new C0572A();
        } else if (i8 >= 29) {
            f2454a = new C0600z();
        } else if (i8 >= 28) {
            f2454a = new C0599y();
        } else if (i8 >= 26) {
            f2454a = new C0598x();
        } else if (i8 < 24 || !C0597w.m2781k()) {
            f2454a = new C0596v();
        } else {
            f2454a = new C0597w();
        }
        f2455b = new C7171k(16);
        f2456c = null;
        AbstractC6061a.m30570f();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m2762a(Context context, Typeface typeface, int i8) {
        if (context != null) {
            return Typeface.create(typeface, i8);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m2763b(Context context, CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, int i8) {
        AbstractC6061a.m30567c("TypefaceCompat.createFromFontInfo");
        try {
            return f2454a.mo2682b(context, cancellationSignal, bVarArr, i8);
        } finally {
            AbstractC6061a.m30570f();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m2764c(Context context, CancellationSignal cancellationSignal, List list, int i8) {
        AbstractC6061a.m30567c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f2454a.mo2683c(context, cancellationSignal, list, i8);
        } finally {
            AbstractC6061a.m30570f();
        }
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m2765d(Context context, AbstractC0443h.a aVar, Resources resources, int i8, String str, int i9, int i10, AbstractC0446k.c cVar, Handler handler, boolean z8) {
        Typeface typefaceMo2681a;
        if (aVar instanceof AbstractC0443h.d) {
            AbstractC0443h.d dVar = (AbstractC0443h.d) aVar;
            Typeface typefaceM2770i = m2770i(dVar);
            if (typefaceM2770i != null) {
                if (cVar != null) {
                    cVar.m2078d(typefaceM2770i, handler);
                }
                f2455b.m33845f(m2767f(resources, i8, str, i9, i10), typefaceM2770i);
                return typefaceM2770i;
            }
            typefaceMo2681a = AbstractC1592j.m7450c(context, dVar.m2051b(), i10, !z8 ? cVar != null : dVar.m2050a() != 0, z8 ? dVar.m2053d() : -1, AbstractC0446k.c.m2076e(handler), new a(cVar));
        } else {
            typefaceMo2681a = f2454a.mo2681a(context, (AbstractC0443h.b) aVar, resources, i10);
            if (cVar != null) {
                if (typefaceMo2681a != null) {
                    cVar.m2078d(typefaceMo2681a, handler);
                } else {
                    cVar.m2077c(-3, handler);
                }
            }
        }
        if (typefaceMo2681a != null) {
            f2455b.m33845f(m2767f(resources, i8, str, i9, i10), typefaceMo2681a);
        }
        return typefaceMo2681a;
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m2766e(Context context, Resources resources, int i8, String str, int i9, int i10) {
        Typeface typefaceMo2685e = f2454a.mo2685e(context, resources, i8, str, i10);
        if (typefaceMo2685e != null) {
            f2455b.m33845f(m2767f(resources, i8, str, i9, i10), typefaceMo2685e);
        }
        return typefaceMo2685e;
    }

    /* JADX INFO: renamed from: f */
    private static String m2767f(Resources resources, int i8, String str, int i9, int i10) {
        return resources.getResourcePackageName(i8) + '-' + str + '-' + i9 + '-' + i8 + '-' + i10;
    }

    /* JADX INFO: renamed from: g */
    public static Typeface m2768g(Resources resources, int i8, String str, int i9, int i10) {
        return (Typeface) f2455b.m33843d(m2767f(resources, i8, str, i9, i10));
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m2769h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static Typeface m2770i(AbstractC0443h.d dVar) {
        FontFamily fontFamilyBuild;
        Typeface typefaceM2769h;
        String strM2052c = dVar.m2052c();
        if (!TextUtils.isEmpty(strM2052c) && (typefaceM2769h = m2769h(strM2052c)) != null) {
            return typefaceM2769h;
        }
        List listM2051b = dVar.m2051b();
        if (listM2051b.size() == 1) {
            return m2769h(((C1588f) listM2051b.get(0)).m7434h());
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int i8 = 0; i8 < listM2051b.size(); i8++) {
            if (m2769h(((C1588f) listM2051b.get(i8)).m7434h()) == null) {
                return null;
            }
        }
        Typeface.CustomFallbackBuilder customFallbackBuilderM2750a = null;
        for (int i9 = 0; i9 < listM2051b.size(); i9++) {
            C1588f c1588f = (C1588f) listM2051b.get(i9);
            if (i9 == listM2051b.size() - 1 && TextUtils.isEmpty(c1588f.m7435i())) {
                customFallbackBuilderM2750a.setSystemFallback(c1588f.m7434h());
                break;
            }
            Font fontM2771j = m2771j(m2769h(c1588f.m7434h()));
            if (fontM2771j == null) {
                Log.w("TypefaceCompat", "Unable identify the primary font for " + c1588f.m7434h() + ". Falling back to provider font.");
                return null;
            }
            if (TextUtils.isEmpty(c1588f.m7435i())) {
                fontFamilyBuild = AbstractC0582h.m2749a(fontM2771j).build();
            } else {
                try {
                    AbstractC0584j.m2751a();
                    AbstractC0585k.m2752a();
                    fontFamilyBuild = AbstractC0582h.m2749a(AbstractC0594t.m2761a(fontM2771j).setFontVariationSettings(c1588f.m7435i()).build()).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            }
            if (customFallbackBuilderM2750a == null) {
                customFallbackBuilderM2750a = AbstractC0583i.m2750a(fontFamilyBuild);
            } else {
                customFallbackBuilderM2750a.addCustomFallback(fontFamilyBuild);
            }
        }
        return customFallbackBuilderM2750a.build();
    }

    /* JADX INFO: renamed from: j */
    public static Font m2771j(Typeface typeface) {
        if (f2456c == null) {
            f2456c = new Paint();
        }
        f2456c.setTextSize(10.0f);
        f2456c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f2456c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
