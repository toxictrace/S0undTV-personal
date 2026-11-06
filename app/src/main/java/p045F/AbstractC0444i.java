package p045F;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p009B.AbstractC0109c;

/* JADX INFO: renamed from: F.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0444i {
    /* JADX INFO: renamed from: a */
    private static a m2054a(a aVar, int i8, int i9, boolean z8, int i10) {
        if (aVar != null) {
            return aVar;
        }
        return z8 ? new a(i8, i10, i9) : new a(i8, i9);
    }

    /* JADX INFO: renamed from: b */
    static Shader m2055b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC0109c.f336F);
        float fM2088j = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "startX", AbstractC0109c.f345O, 0.0f);
        float fM2088j2 = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "startY", AbstractC0109c.f346P, 0.0f);
        float fM2088j3 = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "endX", AbstractC0109c.f347Q, 0.0f);
        float fM2088j4 = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "endY", AbstractC0109c.f348R, 0.0f);
        float fM2088j5 = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "centerX", AbstractC0109c.f340J, 0.0f);
        float fM2088j6 = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "centerY", AbstractC0109c.f341K, 0.0f);
        int iM2089k = AbstractC0449n.m2089k(typedArrayM2097s, xmlPullParser, "type", AbstractC0109c.f339I, 0);
        int iM2084f = AbstractC0449n.m2084f(typedArrayM2097s, xmlPullParser, "startColor", AbstractC0109c.f337G, 0);
        boolean zM2096r = AbstractC0449n.m2096r(xmlPullParser, "centerColor");
        int iM2084f2 = AbstractC0449n.m2084f(typedArrayM2097s, xmlPullParser, "centerColor", AbstractC0109c.f344N, 0);
        int iM2084f3 = AbstractC0449n.m2084f(typedArrayM2097s, xmlPullParser, "endColor", AbstractC0109c.f338H, 0);
        int iM2089k2 = AbstractC0449n.m2089k(typedArrayM2097s, xmlPullParser, "tileMode", AbstractC0109c.f343M, 0);
        float fM2088j7 = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "gradientRadius", AbstractC0109c.f342L, 0.0f);
        typedArrayM2097s.recycle();
        a aVarM2054a = m2054a(m2056c(resources, xmlPullParser, attributeSet, theme), iM2084f, iM2084f3, zM2096r, iM2084f2);
        if (iM2089k != 1) {
            return iM2089k != 2 ? new LinearGradient(fM2088j, fM2088j2, fM2088j3, fM2088j4, aVarM2054a.f1801a, aVarM2054a.f1802b, m2057d(iM2089k2)) : new SweepGradient(fM2088j5, fM2088j6, aVarM2054a.f1801a, aVarM2054a.f1802b);
        }
        if (fM2088j7 > 0.0f) {
            return new RadialGradient(fM2088j5, fM2088j6, fM2088j7, aVarM2054a.f1801a, aVarM2054a.f1802b, m2057d(iM2089k2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX INFO: renamed from: c */
    private static a m2056c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC0109c.f349S);
                boolean zHasValue = typedArrayM2097s.hasValue(AbstractC0109c.f350T);
                boolean zHasValue2 = typedArrayM2097s.hasValue(AbstractC0109c.f351U);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayM2097s.getColor(AbstractC0109c.f350T, 0);
                float f9 = typedArrayM2097s.getFloat(AbstractC0109c.f351U, 0.0f);
                typedArrayM2097s.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f9));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static Shader.TileMode m2057d(int i8) {
        if (i8 != 1) {
            return i8 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: renamed from: F.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        final int[] f1801a;

        /* JADX INFO: renamed from: b */
        final float[] f1802b;

        a(List list, List list2) {
            int size = list.size();
            this.f1801a = new int[size];
            this.f1802b = new float[size];
            for (int i8 = 0; i8 < size; i8++) {
                this.f1801a[i8] = ((Integer) list.get(i8)).intValue();
                this.f1802b[i8] = ((Float) list2.get(i8)).floatValue();
            }
        }

        a(int i8, int i9) {
            this.f1801a = new int[]{i8, i9};
            this.f1802b = new float[]{0.0f, 1.0f};
        }

        a(int i8, int i9, int i10) {
            this.f1801a = new int[]{i8, i9, i10};
            this.f1802b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
