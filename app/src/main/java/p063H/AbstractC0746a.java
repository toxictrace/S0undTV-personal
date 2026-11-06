package p063H;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: H.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0746a {
    /* JADX INFO: renamed from: a */
    public static void m3509a(Drawable drawable, Resources.Theme theme) {
        drawable.applyTheme(theme);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3510b(Drawable drawable) {
        return drawable.canApplyTheme();
    }

    /* JADX INFO: renamed from: c */
    public static void m3511c(Drawable drawable) {
        drawable.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public static int m3512d(Drawable drawable) {
        return drawable.getAlpha();
    }

    /* JADX INFO: renamed from: e */
    public static ColorFilter m3513e(Drawable drawable) {
        return drawable.getColorFilter();
    }

    /* JADX INFO: renamed from: f */
    public static int m3514f(Drawable drawable) {
        return drawable.getLayoutDirection();
    }

    /* JADX INFO: renamed from: g */
    public static void m3515g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        drawable.inflate(resources, xmlPullParser, attributeSet, theme);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m3516h(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    /* JADX INFO: renamed from: i */
    public static void m3517i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* JADX INFO: renamed from: j */
    public static void m3518j(Drawable drawable, boolean z8) {
        drawable.setAutoMirrored(z8);
    }

    /* JADX INFO: renamed from: k */
    public static void m3519k(Drawable drawable, float f9, float f10) {
        drawable.setHotspot(f9, f10);
    }

    /* JADX INFO: renamed from: l */
    public static void m3520l(Drawable drawable, int i8, int i9, int i10, int i11) {
        drawable.setHotspotBounds(i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m3521m(Drawable drawable, int i8) {
        return drawable.setLayoutDirection(i8);
    }

    /* JADX INFO: renamed from: n */
    public static void m3522n(Drawable drawable, int i8) {
        drawable.setTint(i8);
    }

    /* JADX INFO: renamed from: o */
    public static void m3523o(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    /* JADX INFO: renamed from: p */
    public static void m3524p(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }

    /* JADX INFO: renamed from: q */
    public static Drawable m3525q(Drawable drawable) {
        return drawable;
    }

    /* JADX INFO: renamed from: r */
    public static Drawable m3526r(Drawable drawable) {
        return drawable;
    }
}
