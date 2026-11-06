package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.Arrays;
import p032D4.AbstractC0342c;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p317i.AbstractC6285a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6952b;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends AbstractC5560d implements ClockHandView.InterfaceC5551b {

    /* JADX INFO: renamed from: P */
    private final ClockHandView f24058P;

    /* JADX INFO: renamed from: Q */
    private final Rect f24059Q;

    /* JADX INFO: renamed from: R */
    private final RectF f24060R;

    /* JADX INFO: renamed from: S */
    private final Rect f24061S;

    /* JADX INFO: renamed from: T */
    private final SparseArray f24062T;

    /* JADX INFO: renamed from: U */
    private final C1882a f24063U;

    /* JADX INFO: renamed from: V */
    private final int[] f24064V;

    /* JADX INFO: renamed from: W */
    private final float[] f24065W;

    /* JADX INFO: renamed from: a0 */
    private final int f24066a0;

    /* JADX INFO: renamed from: b0 */
    private final int f24067b0;

    /* JADX INFO: renamed from: c0 */
    private final int f24068c0;

    /* JADX INFO: renamed from: d0 */
    private final int f24069d0;

    /* JADX INFO: renamed from: e0 */
    private String[] f24070e0;

    /* JADX INFO: renamed from: f0 */
    private float f24071f0;

    /* JADX INFO: renamed from: g0 */
    private final ColorStateList f24072g0;

    /* JADX INFO: renamed from: h0 */
    private InterfaceC5549c f24073h0;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5547a extends ViewOutlineProvider {
        C5547a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5548b extends C1882a {
        C5548b() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            int iIntValue = ((Integer) view.getTag(AbstractC6955e.f30191n)).intValue();
            if (iIntValue > 0) {
                c2031y.m9540P0((View) ClockFaceView.this.f24062T.get(iIntValue - 1));
            }
            c2031y.m9580t0(C2031y.h.m9611f(0, 1, iIntValue, 1, false, view.isSelected()));
            c2031y.m9577r0(true);
            c2031y.m9555b(C2031y.a.f8561i);
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: j */
        public boolean mo7234j(View view, int i8, Bundle bundle) {
            if (i8 != 16) {
                return super.mo7234j(view, i8, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f24059Q);
            float fCenterX = ClockFaceView.this.f24059Q.centerX();
            float fCenterY = ClockFaceView.this.f24059Q.centerY();
            ClockFaceView.this.f24058P.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.f24058P.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockFaceView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC5549c {
        /* JADX INFO: renamed from: a */
        void mo27690a();
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30086q);
    }

    /* JADX INFO: renamed from: O */
    private void m27676O() {
        RectF rectFM27702f = this.f24058P.m27702f();
        TextView textViewM27679S = m27679S(rectFM27702f);
        for (int i8 = 0; i8 < this.f24062T.size(); i8++) {
            TextView textView = (TextView) this.f24062T.get(i8);
            if (textView != null) {
                textView.setSelected(textView == textViewM27679S);
                textView.getPaint().setShader(m27677Q(rectFM27702f, textView));
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    private RadialGradient m27677Q(RectF rectF, TextView textView) {
        textView.getHitRect(this.f24059Q);
        this.f24060R.set(this.f24059Q);
        textView.getLineBounds(0, this.f24061S);
        RectF rectF2 = this.f24060R;
        Rect rect = this.f24061S;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f24060R)) {
            return new RadialGradient(rectF.centerX() - this.f24060R.left, rectF.centerY() - this.f24060R.top, rectF.width() * 0.5f, this.f24064V, this.f24065W, Shader.TileMode.CLAMP);
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    private int m27678R() {
        for (int i8 = 0; i8 < this.f24062T.size(); i8++) {
            TextView textView = (TextView) this.f24062T.valueAt(i8);
            if (textView.isSelected()) {
                return ((Integer) textView.getTag(AbstractC6955e.f30191n)).intValue();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: S */
    private TextView m27679S(RectF rectF) {
        float f9 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i8 = 0; i8 < this.f24062T.size(); i8++) {
            TextView textView2 = (TextView) this.f24062T.get(i8);
            if (textView2 != null) {
                textView2.getHitRect(this.f24059Q);
                this.f24060R.set(this.f24059Q);
                this.f24060R.union(rectF);
                float fWidth = this.f24060R.width() * this.f24060R.height();
                if (fWidth < f9) {
                    textView = textView2;
                    f9 = fWidth;
                }
            }
        }
        return textView;
    }

    /* JADX INFO: renamed from: T */
    private static float m27680T(float f9, float f10, float f11) {
        return Math.max(Math.max(f9, f10), f11);
    }

    /* JADX INFO: renamed from: Y */
    private void m27681Y(int i8) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f24062T.size();
        boolean z8 = false;
        for (int i9 = 0; i9 < Math.max(this.f24070e0.length, size); i9++) {
            TextView textView = (TextView) this.f24062T.get(i9);
            if (i9 >= this.f24070e0.length) {
                removeView(textView);
                this.f24062T.remove(i9);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(AbstractC6957g.f30209e, (ViewGroup) this, false);
                    this.f24062T.put(i9, textView);
                    addView(textView);
                }
                textView.setText(this.f24070e0[i9]);
                textView.setTag(AbstractC6955e.f30191n, Integer.valueOf(i9));
                int i10 = (i9 / 12) + 1;
                textView.setTag(AbstractC6955e.f30186i, Integer.valueOf(i10));
                if (i10 > 1) {
                    z8 = true;
                }
                AbstractC1883a0.m8991d0(textView, this.f24063U);
                textView.setTextColor(this.f24072g0);
                if (i8 != 0) {
                    textView.setContentDescription(getResources().getString(i8, this.f24070e0[i9]));
                }
            }
        }
        this.f24058P.m27709s(z8);
    }

    @Override // com.google.android.material.timepicker.AbstractC5560d
    /* JADX INFO: renamed from: H */
    public void mo27682H(int i8) {
        if (i8 != m27722G()) {
            super.mo27682H(i8);
            this.f24058P.m27705n(m27722G());
        }
    }

    @Override // com.google.android.material.timepicker.AbstractC5560d
    /* JADX INFO: renamed from: J */
    protected void mo27683J() {
        super.mo27683J();
        for (int i8 = 0; i8 < this.f24062T.size(); i8++) {
            ((TextView) this.f24062T.get(i8)).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: P */
    int m27684P() {
        return this.f24058P.m27701e();
    }

    /* JADX INFO: renamed from: U */
    void m27685U(int i8) {
        this.f24058P.m27706o(i8);
    }

    /* JADX INFO: renamed from: V */
    public void m27686V(float f9) {
        this.f24058P.m27707p(f9);
        m27676O();
    }

    /* JADX INFO: renamed from: W */
    public void m27687W(InterfaceC5549c interfaceC5549c) {
        this.f24073h0 = interfaceC5549c;
    }

    /* JADX INFO: renamed from: X */
    public void m27688X(String[] strArr, int i8) {
        this.f24070e0 = strArr;
        m27681Y(i8);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.InterfaceC5551b
    /* JADX INFO: renamed from: a */
    public void mo27689a(float f9, boolean z8) {
        if (Math.abs(this.f24071f0 - f9) > 0.001f) {
            this.f24071f0 = f9;
            m27676O();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2031y.m9499S0(accessibilityNodeInfo).m9578s0(C2031y.g.m9610a(1, this.f24070e0.length, false, 1));
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        int length;
        int iM27678R = m27678R();
        if (!isShown() || iM27678R == -1) {
            return super.onKeyDown(i8, keyEvent);
        }
        if (i8 != 66) {
            switch (i8) {
                case 19:
                case 22:
                    length = (iM27678R + 1) % this.f24070e0.length;
                    break;
                case 20:
                case 21:
                    String[] strArr = this.f24070e0;
                    length = ((iM27678R - 1) + strArr.length) % strArr.length;
                    break;
                case 23:
                    break;
                default:
                    return super.onKeyDown(i8, keyEvent);
            }
            if (length == iM27678R) {
                return super.onKeyDown(i8, keyEvent);
            }
            int i9 = (length / 12) + 1;
            if (i9 != m27684P()) {
                m27685U(i9);
            }
            m27686V((length % 12) * 30.0f);
            return true;
        }
        InterfaceC5549c interfaceC5549c = this.f24073h0;
        if (interfaceC5549c != null) {
            interfaceC5549c.mo27690a();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        m27676O();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iM27680T = (int) (this.f24069d0 / m27680T(this.f24067b0 / displayMetrics.heightPixels, this.f24068c0 / displayMetrics.widthPixels, 1.0f));
        if (View.MeasureSpec.getMode(i8) != 0) {
            iM27680T = Math.min(iM27680T, View.MeasureSpec.getSize(i8));
        }
        if (View.MeasureSpec.getMode(i9) != 0) {
            iM27680T = Math.min(iM27680T, View.MeasureSpec.getSize(i9));
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iM27680T, 1073741824);
        int iM27704j = ((iM27680T / 2) - this.f24058P.m27704j()) - this.f24066a0;
        if (iM27704j != m27722G()) {
            mo27682H(iM27704j);
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f24059Q = new Rect();
        this.f24060R = new RectF();
        this.f24061S = new Rect();
        this.f24062T = new SparseArray();
        this.f24065W = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30289D0, i8, AbstractC6959i.f30265m);
        Resources resources = getResources();
        ColorStateList colorStateListM1399a = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30303F0);
        this.f24072g0 = colorStateListM1399a;
        LayoutInflater.from(context).inflate(AbstractC6957g.f30210f, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(AbstractC6955e.f30185h);
        this.f24058P = clockHandView;
        this.f24066a0 = resources.getDimensionPixelSize(AbstractC6953c.f30150s);
        int colorForState = colorStateListM1399a.getColorForState(new int[]{R.attr.state_selected}, colorStateListM1399a.getDefaultColor());
        this.f24064V = new int[]{colorForState, colorForState, colorStateListM1399a.getDefaultColor()};
        clockHandView.m27700b(this);
        int defaultColor = AbstractC6285a.m31209a(context, AbstractC6952b.f30097b).getDefaultColor();
        ColorStateList colorStateListM1399a2 = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30296E0);
        setBackgroundColor(colorStateListM1399a2 != null ? colorStateListM1399a2.getDefaultColor() : defaultColor);
        typedArrayObtainStyledAttributes.recycle();
        setOutlineProvider(new C5547a());
        setFocusable(true);
        setClipToOutline(true);
        this.f24063U = new C5548b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        m27688X(strArr, 0);
        this.f24067b0 = resources.getDimensionPixelSize(AbstractC6953c.f30108G);
        this.f24068c0 = resources.getDimensionPixelSize(AbstractC6953c.f30109H);
        this.f24069d0 = resources.getDimensionPixelSize(AbstractC6953c.f30152u);
    }
}
