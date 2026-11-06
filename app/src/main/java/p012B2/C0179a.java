package p012B2;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p021C2.C0252c;
import p021C2.C0258i;
import p084J2.AbstractC1268g;
import p447w2.AbstractC7691b;

/* JADX INFO: renamed from: B2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0179a {

    /* JADX INFO: renamed from: d */
    private final AssetManager f622d;

    /* JADX INFO: renamed from: a */
    private final C0258i f619a = new C0258i();

    /* JADX INFO: renamed from: b */
    private final Map f620b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f621c = new HashMap();

    /* JADX INFO: renamed from: e */
    private String f623e = ".ttf";

    public C0179a(Drawable.Callback callback, AbstractC7691b abstractC7691b) {
        if (callback instanceof View) {
            this.f622d = ((View) callback).getContext().getAssets();
        } else {
            AbstractC1268g.m5461c("LottieDrawable must be inside of a view for images to work.");
            this.f622d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Typeface m658a(C0252c c0252c) {
        String strM1071a = c0252c.m1071a();
        Typeface typeface = (Typeface) this.f621c.get(strM1071a);
        if (typeface != null) {
            return typeface;
        }
        c0252c.m1073c();
        c0252c.m1072b();
        if (c0252c.m1074d() != null) {
            return c0252c.m1074d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f622d, "fonts/" + strM1071a + this.f623e);
        this.f621c.put(strM1071a, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* JADX INFO: renamed from: e */
    private Typeface m659e(Typeface typeface, String str) {
        int i8;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i8 = 3;
        } else if (zContains) {
            i8 = 2;
        } else {
            i8 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i8 ? typeface : Typeface.create(typeface, i8);
    }

    /* JADX INFO: renamed from: b */
    public Typeface m660b(C0252c c0252c) {
        this.f619a.m1094a(c0252c.m1071a(), c0252c.m1073c());
        Typeface typeface = (Typeface) this.f620b.get(this.f619a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM659e = m659e(m658a(c0252c), c0252c.m1073c());
        this.f620b.put(this.f619a, typefaceM659e);
        return typefaceM659e;
    }

    /* JADX INFO: renamed from: c */
    public void m661c(String str) {
        this.f623e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m662d(AbstractC7691b abstractC7691b) {
    }
}
