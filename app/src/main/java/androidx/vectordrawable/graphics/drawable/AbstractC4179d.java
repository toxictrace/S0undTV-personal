package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p045F.AbstractC0449n;
import p054G.AbstractC0580f;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4179d {

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements TypeEvaluator {

        /* JADX INFO: renamed from: a */
        private AbstractC0580f.b[] f19531a;

        a() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC0580f.b[] evaluate(float f9, AbstractC0580f.b[] bVarArr, AbstractC0580f.b[] bVarArr2) {
            if (!AbstractC0580f.m2729b(bVarArr, bVarArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!AbstractC0580f.m2729b(this.f19531a, bVarArr)) {
                this.f19531a = AbstractC0580f.m2733f(bVarArr);
            }
            for (int i8 = 0; i8 < bVarArr.length; i8++) {
                this.f19531a[i8].m2747h(bVarArr[i8], bVarArr2[i8], f9);
            }
            return this.f19531a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Animator m21882a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f9) {
        return m21883b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f9);
    }

    /* JADX INFO: renamed from: b */
    private static Animator m21883b(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i8, float f9) throws XmlPullParserException, IOException {
        int i9;
        int depth = xmlPullParser.getDepth();
        Animator animatorM21893l = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i9 = 0;
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    animatorM21893l = m21895n(context, resources, theme, attributeSet, f9, xmlPullParser);
                } else if (name.equals("animator")) {
                    animatorM21893l = m21893l(context, resources, theme, attributeSet, null, f9, xmlPullParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19513h);
                    m21883b(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, AbstractC0449n.m2089k(typedArrayM2097s, xmlPullParser, "ordering", 0, 0), f9);
                    typedArrayM2097s.recycle();
                    animatorM21893l = animatorSet2;
                } else {
                    if (!name.equals("propertyValuesHolder")) {
                        throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                    }
                    PropertyValuesHolder[] propertyValuesHolderArrM21897p = m21897p(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                    if (propertyValuesHolderArrM21897p != null && (animatorM21893l instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorM21893l).setValues(propertyValuesHolderArrM21897p);
                    }
                    i9 = 1;
                }
                if (animatorSet != null && i9 == 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorM21893l);
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                animatorArr[i9] = (Animator) obj;
                i9++;
            }
            if (i8 == 0) {
                animatorSet.playTogether(animatorArr);
                return animatorM21893l;
            }
            animatorSet.playSequentially(animatorArr);
        }
        return animatorM21893l;
    }

    /* JADX INFO: renamed from: c */
    private static Keyframe m21884c(Keyframe keyframe, float f9) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f9);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f9) : Keyframe.ofObject(f9);
    }

    /* JADX INFO: renamed from: d */
    private static void m21885d(Keyframe[] keyframeArr, float f9, int i8, int i9) {
        float f10 = f9 / ((i9 - i8) + 2);
        while (i8 <= i9) {
            keyframeArr[i8].setFraction(keyframeArr[i8 - 1].getFraction() + f10);
            i8++;
        }
    }

    /* JADX INFO: renamed from: e */
    private static PropertyValuesHolder m21886e(TypedArray typedArray, int i8, int i9, int i10, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        TypedValue typedValuePeekValue = typedArray.peekValue(i9);
        boolean z8 = typedValuePeekValue != null;
        int i11 = z8 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i10);
        boolean z9 = typedValuePeekValue2 != null;
        int i12 = z9 ? typedValuePeekValue2.type : 0;
        if (i8 == 4) {
            i8 = ((z8 && m21889h(i11)) || (z9 && m21889h(i12))) ? 3 : 0;
        }
        boolean z10 = i8 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i8 == 2) {
            String string = typedArray.getString(i9);
            String string2 = typedArray.getString(i10);
            AbstractC0580f.b[] bVarArrM2731d = AbstractC0580f.m2731d(string);
            AbstractC0580f.b[] bVarArrM2731d2 = AbstractC0580f.m2731d(string2);
            if (bVarArrM2731d != null || bVarArrM2731d2 != null) {
                if (bVarArrM2731d != null) {
                    a aVar = new a();
                    if (bVarArrM2731d2 == null) {
                        return PropertyValuesHolder.ofObject(str, aVar, bVarArrM2731d);
                    }
                    if (AbstractC0580f.m2729b(bVarArrM2731d, bVarArrM2731d2)) {
                        return PropertyValuesHolder.ofObject(str, aVar, bVarArrM2731d, bVarArrM2731d2);
                    }
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                if (bVarArrM2731d2 != null) {
                    return PropertyValuesHolder.ofObject(str, new a(), bVarArrM2731d2);
                }
            }
            return null;
        }
        C4180e c4180eM21902a = i8 == 3 ? C4180e.m21902a() : null;
        if (z10) {
            if (z8) {
                float dimension = i11 == 5 ? typedArray.getDimension(i9, 0.0f) : typedArray.getFloat(i9, 0.0f);
                if (z9) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i12 == 5 ? typedArray.getDimension(i10, 0.0f) : typedArray.getFloat(i10, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z8) {
            if (i11 == 5) {
                color2 = (int) typedArray.getDimension(i9, 0.0f);
            } else {
                color2 = m21889h(i11) ? typedArray.getColor(i9, 0) : typedArray.getInt(i9, 0);
            }
            if (z9) {
                if (i12 == 5) {
                    color3 = (int) typedArray.getDimension(i10, 0.0f);
                } else {
                    color3 = m21889h(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z9) {
            if (i12 == 5) {
                color = (int) typedArray.getDimension(i10, 0.0f);
            } else {
                color = m21889h(i12) ? typedArray.getColor(i10, 0) : typedArray.getInt(i10, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt != null && c4180eM21902a != null) {
            propertyValuesHolderOfInt.setEvaluator(c4180eM21902a);
        }
        return propertyValuesHolderOfInt;
    }

    /* JADX INFO: renamed from: f */
    private static int m21887f(TypedArray typedArray, int i8, int i9) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i8);
        boolean z8 = typedValuePeekValue != null;
        int i10 = z8 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i9);
        boolean z9 = typedValuePeekValue2 != null;
        int i11 = z9 ? typedValuePeekValue2.type : 0;
        if (z8 && m21889h(i10)) {
            return 3;
        }
        return (z9 && m21889h(i11)) ? 3 : 0;
    }

    /* JADX INFO: renamed from: g */
    private static int m21888g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19515j);
        int i8 = 0;
        TypedValue typedValueM2098t = AbstractC0449n.m2098t(typedArrayM2097s, xmlPullParser, "value", 0);
        if (typedValueM2098t != null && m21889h(typedValueM2098t.type)) {
            i8 = 3;
        }
        typedArrayM2097s.recycle();
        return i8;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m21889h(int i8) {
        return i8 >= 28 && i8 <= 31;
    }

    /* JADX INFO: renamed from: i */
    public static Animator m21890i(Context context, int i8) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i8) : m21891j(context, context.getResources(), context.getTheme(), i8);
    }

    /* JADX INFO: renamed from: j */
    public static Animator m21891j(Context context, Resources resources, Resources.Theme theme, int i8) {
        return m21892k(context, resources, theme, i8, 1.0f);
    }

    /* JADX INFO: renamed from: k */
    public static Animator m21892k(Context context, Resources resources, Resources.Theme theme, int i8, float f9) {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i8);
                    Animator animatorM21882a = m21882a(context, resources, theme, animation, f9);
                    if (animation != null) {
                        animation.close();
                    }
                    return animatorM21882a;
                } catch (IOException e9) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i8));
                    notFoundException.initCause(e9);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e10) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i8));
                notFoundException2.initCause(e10);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (animation != null) {
                animation.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private static ValueAnimator m21893l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f9, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19512g);
        TypedArray typedArrayM2097s2 = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19516k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m21898q(valueAnimator, typedArrayM2097s, typedArrayM2097s2, f9, xmlPullParser);
        int iM2090l = AbstractC0449n.m2090l(typedArrayM2097s, xmlPullParser, "interpolator", 0, 0);
        if (iM2090l > 0) {
            valueAnimator.setInterpolator(AbstractC4178c.m21881a(context, iM2090l));
        }
        typedArrayM2097s.recycle();
        if (typedArrayM2097s2 != null) {
            typedArrayM2097s2.recycle();
        }
        return valueAnimator;
    }

    /* JADX INFO: renamed from: m */
    private static Keyframe m21894m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i8, XmlPullParser xmlPullParser) {
        Keyframe keyframeOfFloat;
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19515j);
        float fM2088j = AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueM2098t = AbstractC0449n.m2098t(typedArrayM2097s, xmlPullParser, "value", 0);
        boolean z8 = typedValueM2098t != null;
        if (i8 == 4) {
            i8 = (z8 && m21889h(typedValueM2098t.type)) ? 3 : 0;
        }
        if (!z8) {
            keyframeOfFloat = i8 == 0 ? Keyframe.ofFloat(fM2088j) : Keyframe.ofInt(fM2088j);
        } else if (i8 != 0) {
            keyframeOfFloat = (i8 == 1 || i8 == 3) ? Keyframe.ofInt(fM2088j, AbstractC0449n.m2089k(typedArrayM2097s, xmlPullParser, "value", 0, 0)) : null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(fM2088j, AbstractC0449n.m2088j(typedArrayM2097s, xmlPullParser, "value", 0, 0.0f));
        }
        int iM2090l = AbstractC0449n.m2090l(typedArrayM2097s, xmlPullParser, "interpolator", 1, 0);
        if (iM2090l > 0) {
            keyframeOfFloat.setInterpolator(AbstractC4178c.m21881a(context, iM2090l));
        }
        typedArrayM2097s.recycle();
        return keyframeOfFloat;
    }

    /* JADX INFO: renamed from: n */
    private static ObjectAnimator m21895n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f9, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m21893l(context, resources, theme, attributeSet, objectAnimator, f9, xmlPullParser);
        return objectAnimator;
    }

    /* JADX INFO: renamed from: o */
    private static PropertyValuesHolder m21896o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i8) throws XmlPullParserException, IOException {
        int size;
        Context context2;
        Resources.Theme theme2;
        XmlPullParser xmlPullParser2;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i8 == 4) {
                    i8 = m21888g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                int i9 = i8;
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
                Keyframe keyframeM21894m = m21894m(context2, resources, theme2, Xml.asAttributeSet(xmlPullParser), i9, xmlPullParser2);
                if (keyframeM21894m != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeM21894m);
                }
                xmlPullParser2.next();
                i8 = i9;
            } else {
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
            context = context2;
            theme = theme2;
            xmlPullParser = xmlPullParser2;
        }
        if (arrayList == null || (size = arrayList.size()) <= 0) {
            return null;
        }
        Keyframe keyframe = (Keyframe) arrayList.get(0);
        Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
        float fraction = keyframe2.getFraction();
        if (fraction < 1.0f) {
            if (fraction < 0.0f) {
                keyframe2.setFraction(1.0f);
            } else {
                arrayList.add(arrayList.size(), m21884c(keyframe2, 1.0f));
                size++;
            }
        }
        float fraction2 = keyframe.getFraction();
        if (fraction2 != 0.0f) {
            if (fraction2 < 0.0f) {
                keyframe.setFraction(0.0f);
            } else {
                arrayList.add(0, m21884c(keyframe, 0.0f));
                size++;
            }
        }
        Keyframe[] keyframeArr = new Keyframe[size];
        arrayList.toArray(keyframeArr);
        for (int i10 = 0; i10 < size; i10++) {
            Keyframe keyframe3 = keyframeArr[i10];
            if (keyframe3.getFraction() < 0.0f) {
                if (i10 == 0) {
                    keyframe3.setFraction(0.0f);
                } else {
                    int i11 = size - 1;
                    if (i10 == i11) {
                        keyframe3.setFraction(1.0f);
                    } else {
                        int i12 = i10;
                        for (int i13 = i10 + 1; i13 < i11 && keyframeArr[i13].getFraction() < 0.0f; i13++) {
                            i12 = i13;
                        }
                        m21885d(keyframeArr, keyframeArr[i12 + 1].getFraction() - keyframeArr[i10 - 1].getFraction(), i10, i12);
                    }
                }
            }
        }
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
        if (i8 == 3) {
            propertyValuesHolderOfKeyframe.setEvaluator(C4180e.m21902a());
        }
        return propertyValuesHolderOfKeyframe;
    }

    /* JADX INFO: renamed from: p */
    private static PropertyValuesHolder[] m21897p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i8;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser2.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser2.next();
            } else {
                if (xmlPullParser2.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19514i);
                    String strM2091m = AbstractC0449n.m2091m(typedArrayM2097s, xmlPullParser2, "propertyName", 3);
                    int iM2089k = AbstractC0449n.m2089k(typedArrayM2097s, xmlPullParser2, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderM21896o = m21896o(context, resources, theme, xmlPullParser2, strM2091m, iM2089k);
                    if (propertyValuesHolderM21896o == null) {
                        propertyValuesHolderM21896o = m21886e(typedArrayM2097s, iM2089k, 0, 1, strM2091m);
                    }
                    if (propertyValuesHolderM21896o != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderM21896o);
                    }
                    typedArrayM2097s.recycle();
                }
                xmlPullParser.next();
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[size];
        for (i8 = 0; i8 < size; i8++) {
            propertyValuesHolderArr[i8] = (PropertyValuesHolder) arrayList.get(i8);
        }
        return propertyValuesHolderArr;
    }

    /* JADX INFO: renamed from: q */
    private static void m21898q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f9, XmlPullParser xmlPullParser) {
        long jM2089k = AbstractC0449n.m2089k(typedArray, xmlPullParser, "duration", 1, 300);
        long jM2089k2 = AbstractC0449n.m2089k(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iM2089k = AbstractC0449n.m2089k(typedArray, xmlPullParser, "valueType", 7, 4);
        if (AbstractC0449n.m2096r(xmlPullParser, "valueFrom") && AbstractC0449n.m2096r(xmlPullParser, "valueTo")) {
            if (iM2089k == 4) {
                iM2089k = m21887f(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderM21886e = m21886e(typedArray, iM2089k, 5, 6, "");
            if (propertyValuesHolderM21886e != null) {
                valueAnimator.setValues(propertyValuesHolderM21886e);
            }
        }
        valueAnimator.setDuration(jM2089k);
        valueAnimator.setStartDelay(jM2089k2);
        valueAnimator.setRepeatCount(AbstractC0449n.m2089k(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(AbstractC0449n.m2089k(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m21899r(valueAnimator, typedArray2, iM2089k, f9, xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m21899r(ValueAnimator valueAnimator, TypedArray typedArray, int i8, float f9, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strM2091m = AbstractC0449n.m2091m(typedArray, xmlPullParser, "pathData", 1);
        if (strM2091m == null) {
            objectAnimator.setPropertyName(AbstractC0449n.m2091m(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strM2091m2 = AbstractC0449n.m2091m(typedArray, xmlPullParser, "propertyXName", 2);
        String strM2091m3 = AbstractC0449n.m2091m(typedArray, xmlPullParser, "propertyYName", 3);
        if (i8 != 2) {
        }
        if (strM2091m2 != null || strM2091m3 != null) {
            m21900s(AbstractC0580f.m2732e(strM2091m), objectAnimator, f9 * 0.5f, strM2091m2, strM2091m3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* JADX INFO: renamed from: s */
    private static void m21900s(Path path, ObjectAnimator objectAnimator, float f9, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f10 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f9)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f11 = length / (iMin - 1);
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i8 >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f10 - ((Float) arrayList.get(i9)).floatValue(), fArr3, null);
            fArr[i8] = fArr3[0];
            fArr2[i8] = fArr3[1];
            f10 += f11;
            int i10 = i9 + 1;
            if (i10 < arrayList.size() && f10 > ((Float) arrayList.get(i10)).floatValue()) {
                pathMeasure2.nextContour();
                i9 = i10;
            }
            i8++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat2);
        } else if (propertyValuesHolderOfFloat2 == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat);
        } else {
            objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        }
    }
}
