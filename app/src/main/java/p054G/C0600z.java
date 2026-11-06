package p054G;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import p045F.AbstractC0443h;
import p108M.AbstractC1592j;

/* JADX INFO: renamed from: G.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0600z extends AbstractC0573B {
    /* JADX INFO: renamed from: i */
    private Font m2797i(FontFamily fontFamily, int i8) {
        FontStyle fontStyle = new FontStyle((i8 & 1) != 0 ? 700 : 400, (i8 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM2800n = m2800n(fontStyle, font.getStyle());
        for (int i9 = 1; i9 < fontFamily.getSize(); i9++) {
            Font font2 = fontFamily.getFont(i9);
            int iM2800n2 = m2800n(fontStyle, font2.getStyle());
            if (iM2800n2 < iM2800n) {
                font = font2;
                iM2800n = iM2800n2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: j */
    private Font m2798j(CancellationSignal cancellationSignal, AbstractC1592j.b bVar, ContentResolver contentResolver) {
        return bVar.m7464h() ? mo2678m(bVar) : m2799l(cancellationSignal, bVar, contentResolver);
    }

    /* JADX INFO: renamed from: l */
    private Font m2799l(CancellationSignal cancellationSignal, AbstractC1592j.b bVar, ContentResolver contentResolver) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.m7460d(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            try {
                Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.m7462f()).setSlant(bVar.m7463g() ? 1 : 0).setTtcIndex(bVar.m7459c());
                if (!TextUtils.isEmpty(bVar.m7461e())) {
                    ttcIndex.setFontVariationSettings(bVar.m7461e());
                }
                Font fontBuild = ttcIndex.build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return fontBuild;
            } catch (Throwable th) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private static int m2800n(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: a */
    public Typeface mo2681a(Context context, AbstractC0443h.b bVar, Resources resources, int i8) {
        try {
            FontFamily.Builder builder = null;
            for (AbstractC0443h.c cVar : bVar.m2043a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, cVar.m2045b()).setWeight(cVar.m2048e()).setSlant(cVar.m2049f() ? 1 : 0).setTtcIndex(cVar.m2046c()).setFontVariationSettings(cVar.m2047d()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m2797i(fontFamilyBuild, i8).getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: b */
    public Typeface mo2682b(Context context, CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, int i8) {
        try {
            FontFamily fontFamilyM2801k = m2801k(cancellationSignal, bVarArr, context.getContentResolver());
            if (fontFamilyM2801k == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM2801k).setStyle(m2797i(fontFamilyM2801k, i8).getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: c */
    public Typeface mo2683c(Context context, CancellationSignal cancellationSignal, List list, int i8) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM2801k = m2801k(cancellationSignal, (AbstractC1592j.b[]) list.get(0), contentResolver);
            if (fontFamilyM2801k == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM2801k);
            for (int i9 = 1; i9 < list.size(); i9++) {
                FontFamily fontFamilyM2801k2 = m2801k(cancellationSignal, (AbstractC1592j.b[]) list.get(i9), contentResolver);
                if (fontFamilyM2801k2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM2801k2);
                }
            }
            return customFallbackBuilder.setStyle(m2797i(fontFamilyM2801k, i8).getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    @Override // p054G.AbstractC0573B
    /* JADX INFO: renamed from: e */
    public Typeface mo2685e(Context context, Resources resources, int i8, String str, int i9) {
        try {
            Font fontBuild = new Font.Builder(resources, i8).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e9) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    protected FontFamily m2801k(CancellationSignal cancellationSignal, AbstractC1592j.b[] bVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (AbstractC1592j.b bVar : bVarArr) {
            Font fontM2798j = m2798j(cancellationSignal, bVar, contentResolver);
            if (fontM2798j != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontM2798j);
                } else {
                    builder.addFont(fontM2798j);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: m */
    protected Font mo2678m(AbstractC1592j.b bVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
