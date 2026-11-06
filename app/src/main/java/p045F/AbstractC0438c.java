package p045F;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p009B.AbstractC0107a;
import p009B.AbstractC0109c;
import p081J.AbstractC1182a;

/* JADX INFO: renamed from: F.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0438c {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f1786a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m2011a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m2012b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m2012b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m2015e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* JADX INFO: renamed from: c */
    private static TypedValue m2013c() {
        ThreadLocal threadLocal = f1786a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m2014d(Resources resources, int i8, Resources.Theme theme) {
        try {
            return m2011a(resources, resources.getXml(i8), theme);
        } catch (Exception e9) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static ColorStateList m2015e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i8 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM2058a = new int[20];
        int i9 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i8 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM2018h = m2018h(resources, theme, attributeSet, AbstractC0109c.f353b);
                int resourceId = typedArrayM2018h.getResourceId(AbstractC0109c.f354c, -1);
                if (resourceId == -1 || m2016f(resources, resourceId)) {
                    color = typedArrayM2018h.getColor(AbstractC0109c.f354c, -65281);
                } else {
                    try {
                        color = m2011a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM2018h.getColor(AbstractC0109c.f354c, -65281);
                    }
                }
                float f9 = 1.0f;
                if (typedArrayM2018h.hasValue(AbstractC0109c.f355d)) {
                    f9 = typedArrayM2018h.getFloat(AbstractC0109c.f355d, 1.0f);
                } else if (typedArrayM2018h.hasValue(AbstractC0109c.f357f)) {
                    f9 = typedArrayM2018h.getFloat(AbstractC0109c.f357f, 1.0f);
                }
                float f10 = (Build.VERSION.SDK_INT < 31 || !typedArrayM2018h.hasValue(AbstractC0109c.f356e)) ? typedArrayM2018h.getFloat(AbstractC0109c.f358g, -1.0f) : typedArrayM2018h.getFloat(AbstractC0109c.f356e, -1.0f);
                typedArrayM2018h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != AbstractC0107a.f281a && attributeNameResource != AbstractC0107a.f282b) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i10);
                iArrM2058a = AbstractC0445j.m2058a(iArrM2058a, i9, m2017g(color, f9, f10));
                iArr = (int[][]) AbstractC0445j.m2059b(iArr, i9, iArrTrimStateSet);
                i9++;
            }
            i8 = 1;
        }
        int[] iArr3 = new int[i9];
        int[][] iArr4 = new int[i9][];
        System.arraycopy(iArrM2058a, 0, iArr3, 0, i9);
        System.arraycopy(iArr, 0, iArr4, 0, i9);
        return new ColorStateList(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m2016f(Resources resources, int i8) {
        TypedValue typedValueM2013c = m2013c();
        resources.getValue(i8, typedValueM2013c, true);
        int i9 = typedValueM2013c.type;
        return i9 >= 28 && i9 <= 31;
    }

    /* JADX INFO: renamed from: g */
    private static int m2017g(int i8, float f9, float f10) {
        boolean z8 = f10 >= 0.0f && f10 <= 100.0f;
        if (f9 == 1.0f && !z8) {
            return i8;
        }
        int iM5229b = AbstractC1182a.m5229b((int) ((Color.alpha(i8) * f9) + 0.5f), 0, 255);
        if (z8) {
            C0436a c0436aM1988c = C0436a.m1988c(i8);
            i8 = C0436a.m1992m(c0436aM1988c.m1998j(), c0436aM1988c.m1997i(), f10);
        }
        return (i8 & 16777215) | (iM5229b << 24);
    }

    /* JADX INFO: renamed from: h */
    private static TypedArray m2018h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
