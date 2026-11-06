package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import p045F.AbstractC0446k;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3393Y {

    /* JADX INFO: renamed from: a */
    private final Context f13990a;

    /* JADX INFO: renamed from: b */
    private final TypedArray f13991b;

    /* JADX INFO: renamed from: c */
    private TypedValue f13992c;

    private C3393Y(Context context, TypedArray typedArray) {
        this.f13990a = context;
        this.f13991b = typedArray;
    }

    /* JADX INFO: renamed from: s */
    public static C3393Y m15338s(Context context, int i8, int[] iArr) {
        return new C3393Y(context, context.obtainStyledAttributes(i8, iArr));
    }

    /* JADX INFO: renamed from: t */
    public static C3393Y m15339t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new C3393Y(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    /* JADX INFO: renamed from: u */
    public static C3393Y m15340u(Context context, AttributeSet attributeSet, int[] iArr, int i8, int i9) {
        return new C3393Y(context, context.obtainStyledAttributes(attributeSet, iArr, i8, i9));
    }

    /* JADX INFO: renamed from: a */
    public boolean m15341a(int i8, boolean z8) {
        return this.f13991b.getBoolean(i8, z8);
    }

    /* JADX INFO: renamed from: b */
    public int m15342b(int i8, int i9) {
        return this.f13991b.getColor(i8, i9);
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m15343c(int i8) {
        int resourceId;
        ColorStateList colorStateListM31209a;
        return (!this.f13991b.hasValue(i8) || (resourceId = this.f13991b.getResourceId(i8, 0)) == 0 || (colorStateListM31209a = AbstractC6285a.m31209a(this.f13990a, resourceId)) == null) ? this.f13991b.getColorStateList(i8) : colorStateListM31209a;
    }

    /* JADX INFO: renamed from: d */
    public float m15344d(int i8, float f9) {
        return this.f13991b.getDimension(i8, f9);
    }

    /* JADX INFO: renamed from: e */
    public int m15345e(int i8, int i9) {
        return this.f13991b.getDimensionPixelOffset(i8, i9);
    }

    /* JADX INFO: renamed from: f */
    public int m15346f(int i8, int i9) {
        return this.f13991b.getDimensionPixelSize(i8, i9);
    }

    /* JADX INFO: renamed from: g */
    public Drawable m15347g(int i8) {
        int resourceId;
        return (!this.f13991b.hasValue(i8) || (resourceId = this.f13991b.getResourceId(i8, 0)) == 0) ? this.f13991b.getDrawable(i8) : AbstractC6285a.m31210b(this.f13990a, resourceId);
    }

    /* JADX INFO: renamed from: h */
    public Drawable m15348h(int i8) {
        int resourceId;
        if (!this.f13991b.hasValue(i8) || (resourceId = this.f13991b.getResourceId(i8, 0)) == 0) {
            return null;
        }
        return C3413j.m15437b().m15442d(this.f13990a, resourceId, true);
    }

    /* JADX INFO: renamed from: i */
    public float m15349i(int i8, float f9) {
        return this.f13991b.getFloat(i8, f9);
    }

    /* JADX INFO: renamed from: j */
    public Typeface m15350j(int i8, int i9, AbstractC0446k.c cVar) {
        int resourceId = this.f13991b.getResourceId(i8, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f13992c == null) {
            this.f13992c = new TypedValue();
        }
        return AbstractC0446k.m2067g(this.f13990a, resourceId, this.f13992c, i9, cVar);
    }

    /* JADX INFO: renamed from: k */
    public int m15351k(int i8, int i9) {
        return this.f13991b.getInt(i8, i9);
    }

    /* JADX INFO: renamed from: l */
    public int m15352l(int i8, int i9) {
        return this.f13991b.getInteger(i8, i9);
    }

    /* JADX INFO: renamed from: m */
    public int m15353m(int i8, int i9) {
        return this.f13991b.getLayoutDimension(i8, i9);
    }

    /* JADX INFO: renamed from: n */
    public int m15354n(int i8, int i9) {
        return this.f13991b.getResourceId(i8, i9);
    }

    /* JADX INFO: renamed from: o */
    public String m15355o(int i8) {
        return this.f13991b.getString(i8);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m15356p(int i8) {
        return this.f13991b.getText(i8);
    }

    /* JADX INFO: renamed from: q */
    public TypedArray m15357q() {
        return this.f13991b;
    }

    /* JADX INFO: renamed from: r */
    public boolean m15358r(int i8) {
        return this.f13991b.hasValue(i8);
    }

    /* JADX INFO: renamed from: v */
    public TypedValue m15359v(int i8) {
        return this.f13991b.peekValue(i8);
    }

    /* JADX INFO: renamed from: w */
    public void m15360w() {
        this.f13991b.recycle();
    }
}
