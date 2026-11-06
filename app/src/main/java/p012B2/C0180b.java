package p012B2;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import java.io.IOException;
import java.util.Map;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1287z;
import p447w2.C7711v;
import p447w2.InterfaceC7692c;

/* JADX INFO: renamed from: B2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0180b {

    /* JADX INFO: renamed from: d */
    private static final Object f624d = new Object();

    /* JADX INFO: renamed from: a */
    private final Context f625a;

    /* JADX INFO: renamed from: b */
    private final String f626b;

    /* JADX INFO: renamed from: c */
    private final Map f627c;

    public C0180b(Drawable.Callback callback, String str, InterfaceC7692c interfaceC7692c, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f626b = str;
        } else {
            this.f626b = str + '/';
        }
        this.f627c = map;
        m666d(interfaceC7692c);
        if (callback instanceof View) {
            this.f625a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f625a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private Bitmap m663c(String str, Bitmap bitmap) {
        synchronized (f624d) {
            ((C7711v) this.f627c.get(str)).m35445g(bitmap);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m664a(String str) {
        C7711v c7711v = (C7711v) this.f627c.get(str);
        if (c7711v == null) {
            return null;
        }
        Bitmap bitmapM35440b = c7711v.m35440b();
        if (bitmapM35440b != null) {
            return bitmapM35440b;
        }
        Context context = this.f625a;
        if (context == null) {
            return null;
        }
        String strM35441c = c7711v.m35441c();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (strM35441c.startsWith("data:") && strM35441c.indexOf("base64,") > 0) {
            try {
                byte[] bArrDecode = Base64.decode(strM35441c.substring(strM35441c.indexOf(44) + 1), 0);
                try {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                    if (bitmapDecodeByteArray != null) {
                        return m663c(str, AbstractC1287z.m5546m(bitmapDecodeByteArray, c7711v.m35444f(), c7711v.m35442d()));
                    }
                    AbstractC1268g.m5461c("Decoded image `" + str + "` is null.");
                    return null;
                } catch (IllegalArgumentException e9) {
                    AbstractC1268g.m5462d("Unable to decode image `" + str + "`.", e9);
                    return null;
                }
            } catch (IllegalArgumentException e10) {
                AbstractC1268g.m5462d("data URL did not have correct base64 format.", e10);
                return null;
            }
        }
        try {
            if (TextUtils.isEmpty(this.f626b)) {
                throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
            }
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(this.f626b + strM35441c), null, options);
                if (bitmapDecodeStream != null) {
                    return m663c(str, AbstractC1287z.m5546m(bitmapDecodeStream, c7711v.m35444f(), c7711v.m35442d()));
                }
                AbstractC1268g.m5461c("Decoded image `" + str + "` is null.");
                return null;
            } catch (IllegalArgumentException e11) {
                AbstractC1268g.m5462d("Unable to decode image `" + str + "`.", e11);
                return null;
            }
        } catch (IOException e12) {
            AbstractC1268g.m5462d("Unable to open asset.", e12);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m665b(Context context) {
        if (context == null) {
            return this.f625a == null;
        }
        if (this.f625a instanceof Application) {
            context = context.getApplicationContext();
        }
        return context == this.f625a;
    }

    /* JADX INFO: renamed from: d */
    public void m666d(InterfaceC7692c interfaceC7692c) {
    }
}
