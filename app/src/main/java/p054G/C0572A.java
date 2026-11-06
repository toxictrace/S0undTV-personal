package p054G;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import p108M.AbstractC1592j;

/* JADX INFO: renamed from: G.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0572A extends C0600z {
    /* JADX INFO: renamed from: o */
    private static Typeface m2677o(String str) {
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @Override // p054G.C0600z
    /* JADX INFO: renamed from: m */
    protected Font mo2678m(AbstractC1592j.b bVar) {
        Typeface typefaceM2677o;
        Font fontM2771j;
        String strM7458b = bVar.m7458b();
        if (strM7458b == null || (typefaceM2677o = m2677o(strM7458b)) == null || (fontM2771j = AbstractC0595u.m2771j(typefaceM2677o)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(bVar.m7461e())) {
            return fontM2771j;
        }
        try {
            return new Font.Builder(fontM2771j).setFontVariationSettings(bVar.m7461e()).build();
        } catch (IOException unused) {
            Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
            return null;
        }
    }
}
