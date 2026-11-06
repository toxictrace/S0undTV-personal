package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.AbstractC4184a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC4184a abstractC4184a) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f15009a = abstractC4184a.m21974p(iconCompat.f15009a, 1);
        iconCompat.f15011c = abstractC4184a.m21968j(iconCompat.f15011c, 2);
        iconCompat.f15012d = abstractC4184a.m21976r(iconCompat.f15012d, 3);
        iconCompat.f15013e = abstractC4184a.m21974p(iconCompat.f15013e, 4);
        iconCompat.f15014f = abstractC4184a.m21974p(iconCompat.f15014f, 5);
        iconCompat.f15015g = (ColorStateList) abstractC4184a.m21976r(iconCompat.f15015g, 6);
        iconCompat.f15017i = abstractC4184a.m21978t(iconCompat.f15017i, 7);
        iconCompat.f15018j = abstractC4184a.m21978t(iconCompat.f15018j, 8);
        iconCompat.m15833h();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC4184a abstractC4184a) {
        abstractC4184a.m21982x(true, true);
        iconCompat.m15834i(abstractC4184a.m21964f());
        int i8 = iconCompat.f15009a;
        if (-1 != i8) {
            abstractC4184a.m21954F(i8, 1);
        }
        byte[] bArr = iconCompat.f15011c;
        if (bArr != null) {
            abstractC4184a.m21950B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f15012d;
        if (parcelable != null) {
            abstractC4184a.m21956H(parcelable, 3);
        }
        int i9 = iconCompat.f15013e;
        if (i9 != 0) {
            abstractC4184a.m21954F(i9, 4);
        }
        int i10 = iconCompat.f15014f;
        if (i10 != 0) {
            abstractC4184a.m21954F(i10, 5);
        }
        ColorStateList colorStateList = iconCompat.f15015g;
        if (colorStateList != null) {
            abstractC4184a.m21956H(colorStateList, 6);
        }
        String str = iconCompat.f15017i;
        if (str != null) {
            abstractC4184a.m21958J(str, 7);
        }
        String str2 = iconCompat.f15018j;
        if (str2 != null) {
            abstractC4184a.m21958J(str2, 8);
        }
    }
}
