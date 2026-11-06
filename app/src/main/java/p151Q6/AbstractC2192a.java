package p151Q6;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: Q6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2192a {
    /* JADX INFO: renamed from: a */
    public static Bitmap m10334a(Bitmap bitmap, int i8, boolean z8) {
        int i9;
        int i10 = i8;
        Bitmap bitmapCopy = z8 ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        if (i10 < 1) {
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i12 = width - 1;
        int i13 = height - 1;
        int i14 = i10 + i10;
        int i15 = i14 + 1;
        int[] iArr2 = new int[i11];
        int[] iArr3 = new int[i11];
        int[] iArr4 = new int[i11];
        int[] iArr5 = new int[Math.max(width, height)];
        int i16 = (i14 + 2) >> 1;
        int i17 = i16 * i16;
        int i18 = i17 * 256;
        int[] iArr6 = new int[i18];
        int i19 = 0;
        for (int i20 = 0; i20 < i18; i20++) {
            iArr6[i20] = i20 / i17;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i15, 3);
        int i21 = i10 + 1;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        while (i22 < height) {
            int[] iArr8 = iArr6;
            int i25 = -i10;
            int i26 = i19;
            int i27 = i26;
            int i28 = i27;
            int i29 = i28;
            int i30 = i29;
            int i31 = i30;
            int i32 = i31;
            int i33 = i32;
            int i34 = i33;
            while (i25 <= i10) {
                int[] iArr9 = iArr4;
                Bitmap bitmap2 = bitmapCopy;
                int i35 = i19;
                int i36 = iArr[i23 + Math.min(i12, Math.max(i25, i35))];
                int[] iArr10 = iArr7[i25 + i10];
                iArr10[i35] = (i36 & 16711680) >> 16;
                iArr10[1] = (i36 & 65280) >> 8;
                iArr10[2] = i36 & 255;
                int iAbs = i21 - Math.abs(i25);
                int i37 = iArr10[i35];
                i34 += i37 * iAbs;
                int i38 = iArr10[1];
                i26 += i38 * iAbs;
                int i39 = iArr10[2];
                i27 += iAbs * i39;
                if (i25 > 0) {
                    i31 += i37;
                    i32 += i38;
                    i33 += i39;
                } else {
                    i28 += i37;
                    i29 += i38;
                    i30 += i39;
                }
                i25++;
                iArr4 = iArr9;
                bitmapCopy = bitmap2;
                i19 = 0;
            }
            int[] iArr11 = iArr4;
            Bitmap bitmap3 = bitmapCopy;
            int i40 = i10;
            int i41 = 0;
            while (i41 < width) {
                iArr2[i23] = iArr8[i34];
                iArr3[i23] = iArr8[i26];
                iArr11[i23] = iArr8[i27];
                int i42 = i34 - i28;
                int i43 = i26 - i29;
                int i44 = i27 - i30;
                int[] iArr12 = iArr7[((i40 - i10) + i15) % i15];
                int i45 = i28 - iArr12[0];
                int i46 = i29 - iArr12[1];
                int i47 = i30 - iArr12[2];
                if (i22 == 0) {
                    i9 = i41;
                    iArr5[i9] = Math.min(i41 + i10 + 1, i12);
                } else {
                    i9 = i41;
                }
                int i48 = iArr[i24 + iArr5[i9]];
                int i49 = (i48 & 16711680) >> 16;
                iArr12[0] = i49;
                int i50 = (i48 & 65280) >> 8;
                iArr12[1] = i50;
                int i51 = i48 & 255;
                iArr12[2] = i51;
                int i52 = i31 + i49;
                int i53 = i32 + i50;
                int i54 = i33 + i51;
                i34 = i42 + i52;
                i26 = i43 + i53;
                i27 = i44 + i54;
                i40 = (i40 + 1) % i15;
                int[] iArr13 = iArr7[i40 % i15];
                int i55 = iArr13[0];
                i28 = i45 + i55;
                int i56 = iArr13[1];
                i29 = i46 + i56;
                int i57 = iArr13[2];
                i30 = i47 + i57;
                i31 = i52 - i55;
                i32 = i53 - i56;
                i33 = i54 - i57;
                i23++;
                i41 = i9 + 1;
            }
            i24 += width;
            i22++;
            iArr6 = iArr8;
            iArr4 = iArr11;
            bitmapCopy = bitmap3;
            i19 = 0;
        }
        int[] iArr14 = iArr6;
        int[] iArr15 = iArr4;
        Bitmap bitmap4 = bitmapCopy;
        int i58 = 0;
        while (i58 < width) {
            int i59 = -i10;
            int i60 = i58;
            int i61 = i59 * width;
            int i62 = 0;
            int i63 = 0;
            int i64 = 0;
            int i65 = 0;
            int i66 = 0;
            int i67 = 0;
            int i68 = 0;
            int i69 = 0;
            int i70 = 0;
            while (i59 <= i10) {
                int iMax = Math.max(0, i61) + i60;
                int[] iArr16 = iArr7[i59 + i8];
                iArr16[0] = iArr2[iMax];
                iArr16[1] = iArr3[iMax];
                iArr16[2] = iArr15[iMax];
                int iAbs2 = i21 - Math.abs(i59);
                i70 += iArr2[iMax] * iAbs2;
                i62 += iArr3[iMax] * iAbs2;
                i63 += iArr15[iMax] * iAbs2;
                if (i59 > 0) {
                    i67 += iArr16[0];
                    i68 += iArr16[1];
                    i69 += iArr16[2];
                } else {
                    i64 += iArr16[0];
                    i65 += iArr16[1];
                    i66 += iArr16[2];
                }
                if (i59 < i13) {
                    i61 += width;
                }
                i59++;
                i10 = i8;
            }
            int i71 = i70;
            int i72 = i60;
            int i73 = i8;
            for (int i74 = 0; i74 < height; i74++) {
                iArr[i72] = (iArr[i72] & (-16777216)) | (iArr14[i71] << 16) | (iArr14[i62] << 8) | iArr14[i63];
                int i75 = i71 - i64;
                int i76 = i62 - i65;
                int i77 = i63 - i66;
                int[] iArr17 = iArr7[((i73 - i8) + i15) % i15];
                int i78 = i64 - iArr17[0];
                int i79 = i65 - iArr17[1];
                int i80 = i66 - iArr17[2];
                int i81 = i72;
                if (i60 == 0) {
                    iArr5[i74] = Math.min(i74 + i21, i13) * width;
                }
                int i82 = i60 + iArr5[i74];
                int i83 = iArr2[i82];
                iArr17[0] = i83;
                int i84 = iArr3[i82];
                iArr17[1] = i84;
                int i85 = iArr15[i82];
                iArr17[2] = i85;
                int i86 = i67 + i83;
                int i87 = i68 + i84;
                int i88 = i69 + i85;
                i71 = i75 + i86;
                i62 = i76 + i87;
                i63 = i77 + i88;
                i73 = (i73 + 1) % i15;
                int[] iArr18 = iArr7[i73];
                int i89 = iArr18[0];
                i64 = i78 + i89;
                int i90 = iArr18[1];
                i65 = i79 + i90;
                int i91 = iArr18[2];
                i66 = i80 + i91;
                i67 = i86 - i89;
                i68 = i87 - i90;
                i69 = i88 - i91;
                i72 = i81 + width;
            }
            i58 = i60 + 1;
            i10 = i8;
        }
        bitmap4.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmap4;
    }
}
