package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import p135P.AbstractC1883a0;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3357B {

    /* JADX INFO: renamed from: l */
    private static final RectF f13717l = new RectF();

    /* JADX INFO: renamed from: m */
    private static ConcurrentHashMap f13718m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private int f13719a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f13720b = false;

    /* JADX INFO: renamed from: c */
    private float f13721c = -1.0f;

    /* JADX INFO: renamed from: d */
    private float f13722d = -1.0f;

    /* JADX INFO: renamed from: e */
    private float f13723e = -1.0f;

    /* JADX INFO: renamed from: f */
    private int[] f13724f = new int[0];

    /* JADX INFO: renamed from: g */
    private boolean f13725g = false;

    /* JADX INFO: renamed from: h */
    private TextPaint f13726h;

    /* JADX INFO: renamed from: i */
    private final TextView f13727i;

    /* JADX INFO: renamed from: j */
    private final Context f13728j;

    /* JADX INFO: renamed from: k */
    private final c f13729k;

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static StaticLayout m15118a(CharSequence charSequence, Layout.Alignment alignment, int i8, int i9, TextView textView, TextPaint textPaint, c cVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i8);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i9 == -1) {
                i9 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i9);
            try {
                cVar.mo15119a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends c {
        b() {
        }

        @Override // androidx.appcompat.widget.C3357B.c
        /* JADX INFO: renamed from: a */
        void mo15119a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.C3357B.c
        /* JADX INFO: renamed from: b */
        boolean mo15120b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.B$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        void mo15119a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) C3357B.m15096m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }

        /* JADX INFO: renamed from: b */
        boolean mo15120b(TextView textView) {
            return ((Boolean) C3357B.m15096m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    C3357B(TextView textView) {
        this.f13727i = textView;
        this.f13728j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f13729k = new b();
        } else {
            this.f13729k = new c();
        }
    }

    /* JADX INFO: renamed from: b */
    private int[] m15092b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i8 : iArr) {
                if (i8 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i8)) < 0) {
                    arrayList.add(Integer.valueOf(i8));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i9 = 0; i9 < size; i9++) {
                    iArr2[i9] = ((Integer) arrayList.get(i9)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    private void m15093c() {
        this.f13719a = 0;
        this.f13722d = -1.0f;
        this.f13723e = -1.0f;
        this.f13721c = -1.0f;
        this.f13724f = new int[0];
        this.f13720b = false;
    }

    /* JADX INFO: renamed from: e */
    private int m15094e(RectF rectF) {
        int length = this.f13724f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i8 = 1;
        int i9 = length - 1;
        int i10 = 0;
        while (i8 <= i9) {
            int i11 = (i8 + i9) / 2;
            if (m15101x(this.f13724f[i11], rectF)) {
                int i12 = i11 + 1;
                i10 = i8;
                i8 = i12;
            } else {
                i10 = i11 - 1;
                i9 = i10;
            }
        }
        return this.f13724f[i10];
    }

    /* JADX INFO: renamed from: k */
    private static Method m15095k(String str) {
        try {
            Method declaredMethod = (Method) f13718m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f13718m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e9) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    static Object m15096m(Object obj, String str, Object obj2) {
        try {
            return m15095k(str).invoke(obj, null);
        } catch (Exception e9) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e9);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: s */
    private void m15097s(float f9) {
        if (f9 != this.f13727i.getPaint().getTextSize()) {
            this.f13727i.getPaint().setTextSize(f9);
            boolean zIsInLayout = this.f13727i.isInLayout();
            if (this.f13727i.getLayout() != null) {
                this.f13720b = false;
                try {
                    Method methodM15095k = m15095k("nullLayouts");
                    if (methodM15095k != null) {
                        methodM15095k.invoke(this.f13727i, null);
                    }
                } catch (Exception e9) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e9);
                }
                if (zIsInLayout) {
                    this.f13727i.forceLayout();
                } else {
                    this.f13727i.requestLayout();
                }
                this.f13727i.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m15098u() {
        if (m15102y() && this.f13719a == 1) {
            if (!this.f13725g || this.f13724f.length == 0) {
                int iFloor = ((int) Math.floor((this.f13723e - this.f13722d) / this.f13721c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i8 = 0; i8 < iFloor; i8++) {
                    iArr[i8] = Math.round(this.f13722d + (i8 * this.f13721c));
                }
                this.f13724f = m15092b(iArr);
            }
            this.f13720b = true;
        } else {
            this.f13720b = false;
        }
        return this.f13720b;
    }

    /* JADX INFO: renamed from: v */
    private void m15099v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = typedArray.getDimensionPixelSize(i8, -1);
            }
            this.f13724f = m15092b(iArr);
            m15100w();
        }
    }

    /* JADX INFO: renamed from: w */
    private boolean m15100w() {
        int[] iArr = this.f13724f;
        int length = iArr.length;
        boolean z8 = length > 0;
        this.f13725g = z8;
        if (z8) {
            this.f13719a = 1;
            this.f13722d = iArr[0];
            this.f13723e = iArr[length - 1];
            this.f13721c = -1.0f;
        }
        return z8;
    }

    /* JADX INFO: renamed from: x */
    private boolean m15101x(int i8, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f13727i.getText();
        TransformationMethod transformationMethod = this.f13727i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f13727i)) != null) {
            text = transformation;
        }
        int maxLines = this.f13727i.getMaxLines();
        m15111l(i8);
        StaticLayout staticLayoutM15105d = m15105d(text, (Layout.Alignment) m15096m(this.f13727i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutM15105d.getLineCount() <= maxLines && staticLayoutM15105d.getLineEnd(staticLayoutM15105d.getLineCount() - 1) == text.length())) && ((float) staticLayoutM15105d.getHeight()) <= rectF.bottom;
    }

    /* JADX INFO: renamed from: y */
    private boolean m15102y() {
        return !(this.f13727i instanceof AbstractC3415l);
    }

    /* JADX INFO: renamed from: z */
    private void m15103z(float f9, float f10, float f11) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f9 + "px) is less or equal to (0px)");
        }
        if (f10 <= f9) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f10 + "px) is less or equal to minimum auto-size text size (" + f9 + "px)");
        }
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f11 + "px) is less or equal to (0px)");
        }
        this.f13719a = 1;
        this.f13722d = f9;
        this.f13723e = f10;
        this.f13721c = f11;
        this.f13725g = false;
    }

    /* JADX INFO: renamed from: a */
    void m15104a() {
        if (m15112n()) {
            if (this.f13720b) {
                if (this.f13727i.getMeasuredHeight() <= 0 || this.f13727i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f13729k.mo15120b(this.f13727i) ? 1048576 : (this.f13727i.getMeasuredWidth() - this.f13727i.getTotalPaddingLeft()) - this.f13727i.getTotalPaddingRight();
                int height = (this.f13727i.getHeight() - this.f13727i.getCompoundPaddingBottom()) - this.f13727i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f13717l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fM15094e = m15094e(rectF);
                        if (fM15094e != this.f13727i.getTextSize()) {
                            m15117t(0, fM15094e);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f13720b = true;
        }
    }

    /* JADX INFO: renamed from: d */
    StaticLayout m15105d(CharSequence charSequence, Layout.Alignment alignment, int i8, int i9) {
        return a.m15118a(charSequence, alignment, i8, i9, this.f13727i, this.f13726h, this.f13729k);
    }

    /* JADX INFO: renamed from: f */
    int m15106f() {
        return Math.round(this.f13723e);
    }

    /* JADX INFO: renamed from: g */
    int m15107g() {
        return Math.round(this.f13722d);
    }

    /* JADX INFO: renamed from: h */
    int m15108h() {
        return Math.round(this.f13721c);
    }

    /* JADX INFO: renamed from: i */
    int[] m15109i() {
        return this.f13724f;
    }

    /* JADX INFO: renamed from: j */
    int m15110j() {
        return this.f13719a;
    }

    /* JADX INFO: renamed from: l */
    void m15111l(int i8) {
        TextPaint textPaint = this.f13726h;
        if (textPaint == null) {
            this.f13726h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f13726h.set(this.f13727i.getPaint());
        this.f13726h.setTextSize(i8);
    }

    /* JADX INFO: renamed from: n */
    boolean m15112n() {
        return m15102y() && this.f13719a != 0;
    }

    /* JADX INFO: renamed from: o */
    void m15113o(AttributeSet attributeSet, int i8) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f13728j.obtainStyledAttributes(attributeSet, AbstractC6160i.f27590W, i8, 0);
        TextView textView = this.f13727i;
        AbstractC1883a0.m8987b0(textView, textView.getContext(), AbstractC6160i.f27590W, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27610b0)) {
            this.f13719a = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27610b0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27606a0) ? typedArrayObtainStyledAttributes.getDimension(AbstractC6160i.f27606a0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27598Y) ? typedArrayObtainStyledAttributes.getDimension(AbstractC6160i.f27598Y, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27594X) ? typedArrayObtainStyledAttributes.getDimension(AbstractC6160i.f27594X, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27602Z) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC6160i.f27602Z, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            m15099v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!m15102y()) {
            this.f13719a = 0;
            return;
        }
        if (this.f13719a == 1) {
            if (!this.f13725g) {
                DisplayMetrics displayMetrics = this.f13728j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                m15103z(dimension2, dimension3, dimension);
            }
            m15098u();
        }
    }

    /* JADX INFO: renamed from: p */
    void m15114p(int i8, int i9, int i10, int i11) {
        if (m15102y()) {
            DisplayMetrics displayMetrics = this.f13728j.getResources().getDisplayMetrics();
            m15103z(TypedValue.applyDimension(i11, i8, displayMetrics), TypedValue.applyDimension(i11, i9, displayMetrics), TypedValue.applyDimension(i11, i10, displayMetrics));
            if (m15098u()) {
                m15104a();
            }
        }
    }

    /* JADX INFO: renamed from: q */
    void m15115q(int[] iArr, int i8) {
        if (m15102y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i8 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f13728j.getResources().getDisplayMetrics();
                    for (int i9 = 0; i9 < length; i9++) {
                        iArrCopyOf[i9] = Math.round(TypedValue.applyDimension(i8, iArr[i9], displayMetrics));
                    }
                }
                this.f13724f = m15092b(iArrCopyOf);
                if (!m15100w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f13725g = false;
            }
            if (m15098u()) {
                m15104a();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    void m15116r(int i8) {
        if (m15102y()) {
            if (i8 == 0) {
                m15093c();
                return;
            }
            if (i8 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i8);
            }
            DisplayMetrics displayMetrics = this.f13728j.getResources().getDisplayMetrics();
            m15103z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (m15098u()) {
                m15104a();
            }
        }
    }

    /* JADX INFO: renamed from: t */
    void m15117t(int i8, float f9) {
        Context context = this.f13728j;
        m15097s(TypedValue.applyDimension(i8, f9, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
