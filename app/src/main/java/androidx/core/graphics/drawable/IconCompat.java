package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.s0und.s0undtv.model.AppRelease;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import p126O.AbstractC1765c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k */
    static final PorterDuff.Mode f15008k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a */
    public int f15009a;

    /* JADX INFO: renamed from: b */
    Object f15010b;

    /* JADX INFO: renamed from: c */
    public byte[] f15011c;

    /* JADX INFO: renamed from: d */
    public Parcelable f15012d;

    /* JADX INFO: renamed from: e */
    public int f15013e;

    /* JADX INFO: renamed from: f */
    public int f15014f;

    /* JADX INFO: renamed from: g */
    public ColorStateList f15015g;

    /* JADX INFO: renamed from: h */
    PorterDuff.Mode f15016h;

    /* JADX INFO: renamed from: i */
    public String f15017i;

    /* JADX INFO: renamed from: j */
    public String f15018j;

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3467a {
        /* JADX INFO: renamed from: a */
        static int m15837a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C3469c.m15843a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e9) {
                Log.e("IconCompat", "Unable to get icon resource", e9);
                return 0;
            } catch (NoSuchMethodException e10) {
                Log.e("IconCompat", "Unable to get icon resource", e10);
                return 0;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            }
        }

        /* JADX INFO: renamed from: b */
        static String m15838b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C3469c.m15844b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e9) {
                Log.e("IconCompat", "Unable to get icon package", e9);
                return null;
            } catch (NoSuchMethodException e10) {
                Log.e("IconCompat", "Unable to get icon package", e10);
                return null;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        static int m15839c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C3469c.m15845c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e9) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e9);
                return -1;
            } catch (NoSuchMethodException e10) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e10);
                return -1;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            }
        }

        /* JADX INFO: renamed from: d */
        static Uri m15840d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C3469c.m15846d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e9) {
                Log.e("IconCompat", "Unable to get icon uri", e9);
                return null;
            } catch (NoSuchMethodException e10) {
                Log.e("IconCompat", "Unable to get icon uri", e10);
                return null;
            } catch (InvocationTargetException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        static Icon m15841e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f15009a) {
                case AppRelease.NO_UPDATE /* -1 */:
                    return (Icon) iconCompat.f15010b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f15010b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m15829d(), iconCompat.f15013e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f15010b, iconCompat.f15013e, iconCompat.f15014f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f15010b);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.m15825a((Bitmap) iconCompat.f15010b, false)) : C3468b.m15842a((Bitmap) iconCompat.f15010b);
                    break;
                case 6:
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 30) {
                        iconCreateWithBitmap = C3470d.m15847a(iconCompat.m15831f());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m15831f());
                        }
                        InputStream inputStreamM15832g = iconCompat.m15832g(context);
                        if (inputStreamM15832g == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m15831f());
                        }
                        if (i8 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.m15825a(BitmapFactory.decodeStream(inputStreamM15832g), false));
                        } else {
                            iconCreateWithBitmap = C3468b.m15842a(BitmapFactory.decodeStream(inputStreamM15832g));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f15015g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f15016h;
            if (mode != IconCompat.f15008k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3468b {
        /* JADX INFO: renamed from: a */
        static Icon m15842a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3469c {
        /* JADX INFO: renamed from: a */
        static int m15843a(Object obj) {
            return ((Icon) obj).getResId();
        }

        /* JADX INFO: renamed from: b */
        static String m15844b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* JADX INFO: renamed from: c */
        static int m15845c(Object obj) {
            return ((Icon) obj).getType();
        }

        /* JADX INFO: renamed from: d */
        static Uri m15846d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.IconCompat$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3470d {
        /* JADX INFO: renamed from: a */
        static Icon m15847a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f15009a = -1;
        this.f15011c = null;
        this.f15012d = null;
        this.f15013e = 0;
        this.f15014f = 0;
        this.f15015g = null;
        this.f15016h = f15008k;
        this.f15017i = null;
    }

    /* JADX INFO: renamed from: a */
    static Bitmap m15825a(Bitmap bitmap, boolean z8) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f9 = iMin;
        float f10 = 0.5f * f9;
        float f11 = 0.9166667f * f10;
        if (z8) {
            float f12 = 0.010416667f * f9;
            paint.setColor(0);
            paint.setShadowLayer(f12, 0.0f, f9 * 0.020833334f, 1023410176);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.setShadowLayer(f12, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f10, f10, f11, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f10, f10, f11, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public static IconCompat m15826b(Resources resources, String str, int i8) {
        AbstractC1765c.m8432c(str);
        if (i8 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f15013e = i8;
        if (resources != null) {
            try {
                iconCompat.f15010b = resources.getResourceName(i8);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f15010b = str;
        }
        iconCompat.f15018j = str;
        return iconCompat;
    }

    /* JADX INFO: renamed from: l */
    private static String m15827l(int i8) {
        switch (i8) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* JADX INFO: renamed from: c */
    public int m15828c() {
        int i8 = this.f15009a;
        if (i8 == -1) {
            return C3467a.m15837a(this.f15010b);
        }
        if (i8 == 2) {
            return this.f15013e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* JADX INFO: renamed from: d */
    public String m15829d() {
        int i8 = this.f15009a;
        if (i8 == -1) {
            return C3467a.m15838b(this.f15010b);
        }
        if (i8 == 2) {
            String str = this.f15018j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f15010b).split(":", -1)[0] : this.f15018j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* JADX INFO: renamed from: e */
    public int m15830e() {
        int i8 = this.f15009a;
        return i8 == -1 ? C3467a.m15839c(this.f15010b) : i8;
    }

    /* JADX INFO: renamed from: f */
    public Uri m15831f() {
        int i8 = this.f15009a;
        if (i8 == -1) {
            return C3467a.m15840d(this.f15010b);
        }
        if (i8 == 4 || i8 == 6) {
            return Uri.parse((String) this.f15010b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* JADX INFO: renamed from: g */
    public InputStream m15832g(Context context) {
        Uri uriM15831f = m15831f();
        String scheme = uriM15831f.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM15831f);
            } catch (Exception e9) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriM15831f, e9);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f15010b));
        } catch (FileNotFoundException e10) {
            Log.w("IconCompat", "Unable to load image from path: " + uriM15831f, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public void m15833h() {
        this.f15016h = PorterDuff.Mode.valueOf(this.f15017i);
        switch (this.f15009a) {
            case AppRelease.NO_UPDATE /* -1 */:
                Parcelable parcelable = this.f15012d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f15010b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f15012d;
                if (parcelable2 != null) {
                    this.f15010b = parcelable2;
                    return;
                }
                byte[] bArr = this.f15011c;
                this.f15010b = bArr;
                this.f15009a = 3;
                this.f15013e = 0;
                this.f15014f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f15011c, Charset.forName("UTF-16"));
                this.f15010b = str;
                if (this.f15009a == 2 && this.f15018j == null) {
                    this.f15018j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f15010b = this.f15011c;
                return;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m15834i(boolean z8) {
        this.f15017i = this.f15016h.name();
        switch (this.f15009a) {
            case AppRelease.NO_UPDATE /* -1 */:
                if (z8) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f15012d = (Parcelable) this.f15010b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z8) {
                    this.f15012d = (Parcelable) this.f15010b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f15010b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f15011c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f15011c = ((String) this.f15010b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f15011c = (byte[]) this.f15010b;
                return;
            case 4:
            case 6:
                this.f15011c = this.f15010b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    /* JADX INFO: renamed from: j */
    public Icon m15835j() {
        return m15836k(null);
    }

    /* JADX INFO: renamed from: k */
    public Icon m15836k(Context context) {
        return C3467a.m15841e(this, context);
    }

    public String toString() {
        if (this.f15009a == -1) {
            return String.valueOf(this.f15010b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(m15827l(this.f15009a));
        switch (this.f15009a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f15010b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f15010b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f15018j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(m15828c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f15013e);
                if (this.f15014f != 0) {
                    sb.append(" off=");
                    sb.append(this.f15014f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f15010b);
                break;
        }
        if (this.f15015g != null) {
            sb.append(" tint=");
            sb.append(this.f15015g);
        }
        if (this.f15016h != f15008k) {
            sb.append(" mode=");
            sb.append(this.f15016h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i8) {
        this.f15011c = null;
        this.f15012d = null;
        this.f15013e = 0;
        this.f15014f = 0;
        this.f15015g = null;
        this.f15016h = f15008k;
        this.f15017i = null;
        this.f15009a = i8;
    }
}
