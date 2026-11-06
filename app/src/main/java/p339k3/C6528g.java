package p339k3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: k3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6528g {
    /* JADX INFO: renamed from: a */
    public AbstractC6532k m31902a(ImageView imageView, Class cls) {
        if (Bitmap.class.equals(cls)) {
            return new C6523b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C6526e(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
