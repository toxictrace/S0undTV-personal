package androidx.media3.p245ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.p245ui.DefaultTimeBar;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p010B0.AbstractC0144e0;
import p083J1.AbstractC1234D;
import p086J4.AbstractC1315o;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class DefaultTimeBar extends View implements InterfaceC3953F {

    /* JADX INFO: renamed from: A */
    private final int f18199A;

    /* JADX INFO: renamed from: B */
    private final int f18200B;

    /* JADX INFO: renamed from: C */
    private final int f18201C;

    /* JADX INFO: renamed from: D */
    private final int f18202D;

    /* JADX INFO: renamed from: E */
    private final int f18203E;

    /* JADX INFO: renamed from: F */
    private final int f18204F;

    /* JADX INFO: renamed from: G */
    private final int f18205G;

    /* JADX INFO: renamed from: H */
    private final StringBuilder f18206H;

    /* JADX INFO: renamed from: I */
    private final Formatter f18207I;

    /* JADX INFO: renamed from: J */
    private final Runnable f18208J;

    /* JADX INFO: renamed from: K */
    private final CopyOnWriteArraySet f18209K;

    /* JADX INFO: renamed from: L */
    private final Point f18210L;

    /* JADX INFO: renamed from: M */
    private final float f18211M;

    /* JADX INFO: renamed from: N */
    private int f18212N;

    /* JADX INFO: renamed from: O */
    private long f18213O;

    /* JADX INFO: renamed from: P */
    private int f18214P;

    /* JADX INFO: renamed from: Q */
    private Rect f18215Q;

    /* JADX INFO: renamed from: R */
    private ValueAnimator f18216R;

    /* JADX INFO: renamed from: S */
    private float f18217S;

    /* JADX INFO: renamed from: T */
    private boolean f18218T;

    /* JADX INFO: renamed from: U */
    private boolean f18219U;

    /* JADX INFO: renamed from: V */
    private long f18220V;

    /* JADX INFO: renamed from: W */
    private long f18221W;

    /* JADX INFO: renamed from: a0 */
    private long f18222a0;

    /* JADX INFO: renamed from: b0 */
    private long f18223b0;

    /* JADX INFO: renamed from: c0 */
    private int f18224c0;

    /* JADX INFO: renamed from: d0 */
    private long[] f18225d0;

    /* JADX INFO: renamed from: e0 */
    private boolean[] f18226e0;

    /* JADX INFO: renamed from: n */
    private final Rect f18227n;

    /* JADX INFO: renamed from: o */
    private final Rect f18228o;

    /* JADX INFO: renamed from: p */
    private final Rect f18229p;

    /* JADX INFO: renamed from: q */
    private final Rect f18230q;

    /* JADX INFO: renamed from: r */
    private final Paint f18231r;

    /* JADX INFO: renamed from: s */
    private final Paint f18232s;

    /* JADX INFO: renamed from: t */
    private final Paint f18233t;

    /* JADX INFO: renamed from: u */
    private final Paint f18234u;

    /* JADX INFO: renamed from: v */
    private final Paint f18235v;

    /* JADX INFO: renamed from: w */
    private final Paint f18236w;

    /* JADX INFO: renamed from: x */
    private final Drawable f18237x;

    /* JADX INFO: renamed from: y */
    private final int f18238y;

    /* JADX INFO: renamed from: z */
    private final int f18239z;

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m20002c(DefaultTimeBar defaultTimeBar, ValueAnimator valueAnimator) {
        defaultTimeBar.getClass();
        defaultTimeBar.f18217S = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        defaultTimeBar.invalidate(defaultTimeBar.f18227n);
    }

    /* JADX INFO: renamed from: e */
    private static int m20004e(float f9, int i8) {
        return (int) ((i8 * f9) + 0.5f);
    }

    /* JADX INFO: renamed from: f */
    private void m20005f(Canvas canvas) {
        int i8;
        if (this.f18221W <= 0) {
            return;
        }
        Rect rect = this.f18230q;
        int iM417p = AbstractC0144e0.m417p(rect.right, rect.left, this.f18228o.right);
        int iCenterY = this.f18230q.centerY();
        Drawable drawable = this.f18237x;
        if (drawable == null) {
            if (this.f18219U || isFocused()) {
                i8 = this.f18203E;
            } else {
                i8 = isEnabled() ? this.f18201C : this.f18202D;
            }
            canvas.drawCircle(iM417p, iCenterY, (int) ((i8 * this.f18217S) / 2.0f), this.f18236w);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f18217S)) / 2;
        int intrinsicHeight = ((int) (this.f18237x.getIntrinsicHeight() * this.f18217S)) / 2;
        this.f18237x.setBounds(iM417p - intrinsicWidth, iCenterY - intrinsicHeight, iM417p + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f18237x.draw(canvas);
    }

    /* JADX INFO: renamed from: g */
    private void m20006g(Canvas canvas) {
        int iHeight = this.f18228o.height();
        int iCenterY = this.f18228o.centerY() - (iHeight / 2);
        int i8 = iHeight + iCenterY;
        if (this.f18221W <= 0) {
            Rect rect = this.f18228o;
            canvas.drawRect(rect.left, iCenterY, rect.right, i8, this.f18233t);
            return;
        }
        Rect rect2 = this.f18229p;
        int i9 = rect2.left;
        int i10 = rect2.right;
        int iMax = Math.max(Math.max(this.f18228o.left, i10), this.f18230q.right);
        int i11 = this.f18228o.right;
        if (iMax < i11) {
            canvas.drawRect(iMax, iCenterY, i11, i8, this.f18233t);
        }
        int iMax2 = Math.max(i9, this.f18230q.right);
        if (i10 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i10, i8, this.f18232s);
        }
        if (this.f18230q.width() > 0) {
            Rect rect3 = this.f18230q;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i8, this.f18231r);
        }
        if (this.f18224c0 == 0) {
            return;
        }
        long[] jArr = (long[]) AbstractC1315o.m5662p(this.f18225d0);
        boolean[] zArr = (boolean[]) AbstractC1315o.m5662p(this.f18226e0);
        int i12 = this.f18200B / 2;
        for (int i13 = 0; i13 < this.f18224c0; i13++) {
            int iWidth = ((int) ((((long) this.f18228o.width()) * AbstractC0144e0.m420q(jArr[i13], 0L, this.f18221W)) / this.f18221W)) - i12;
            Rect rect4 = this.f18228o;
            int iMin = rect4.left + Math.min(rect4.width() - this.f18200B, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f18200B, i8, zArr[i13] ? this.f18235v : this.f18234u);
        }
    }

    private long getPositionIncrement() {
        long j8 = this.f18213O;
        if (j8 != -9223372036854775807L) {
            return j8;
        }
        long j9 = this.f18221W;
        if (j9 == -9223372036854775807L) {
            return 0L;
        }
        return j9 / ((long) this.f18212N);
    }

    private String getProgressText() {
        return AbstractC0144e0.m433u0(this.f18206H, this.f18207I, this.f18222a0);
    }

    private long getScrubberPosition() {
        if (this.f18228o.width() <= 0 || this.f18221W == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f18230q.width()) * this.f18221W) / ((long) this.f18228o.width());
    }

    /* JADX INFO: renamed from: j */
    private boolean m20007j(float f9, float f10) {
        return this.f18227n.contains((int) f9, (int) f10);
    }

    /* JADX INFO: renamed from: k */
    private void m20008k(float f9) {
        Rect rect = this.f18230q;
        Rect rect2 = this.f18228o;
        rect.right = AbstractC0144e0.m417p((int) f9, rect2.left, rect2.right);
    }

    /* JADX INFO: renamed from: l */
    private static int m20009l(float f9, int i8) {
        return (int) (i8 / f9);
    }

    /* JADX INFO: renamed from: m */
    private Point m20010m(MotionEvent motionEvent) {
        this.f18210L.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f18210L;
    }

    /* JADX INFO: renamed from: n */
    private boolean m20011n(long j8) {
        long j9 = this.f18221W;
        if (j9 <= 0) {
            return false;
        }
        long j10 = this.f18219U ? this.f18220V : this.f18222a0;
        long jM420q = AbstractC0144e0.m420q(j10 + j8, 0L, j9);
        if (jM420q == j10) {
            return false;
        }
        if (this.f18219U) {
            m20017v(jM420q);
        } else {
            m20013r(jM420q);
        }
        m20015t();
        return true;
    }

    /* JADX INFO: renamed from: o */
    private void m20012o(int i8, int i9) {
        Rect rect = this.f18215Q;
        if (rect != null && rect.width() == i8 && this.f18215Q.height() == i9) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i8, i9);
        this.f18215Q = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* JADX INFO: renamed from: r */
    private void m20013r(long j8) {
        this.f18220V = j8;
        this.f18219U = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f18209K.iterator();
        while (it.hasNext()) {
            ((InterfaceC3953F.a) it.next()).mo20030G(this, j8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m20014s(boolean z8) {
        removeCallbacks(this.f18208J);
        this.f18219U = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.f18209K.iterator();
        while (it.hasNext()) {
            ((InterfaceC3953F.a) it.next()).mo20032R(this, this.f18220V, z8);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m20015t() {
        this.f18229p.set(this.f18228o);
        this.f18230q.set(this.f18228o);
        long j8 = this.f18219U ? this.f18220V : this.f18222a0;
        if (this.f18221W > 0) {
            int iWidth = (int) ((((long) this.f18228o.width()) * this.f18223b0) / this.f18221W);
            Rect rect = this.f18229p;
            Rect rect2 = this.f18228o;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f18228o.width()) * j8) / this.f18221W);
            Rect rect3 = this.f18230q;
            Rect rect4 = this.f18228o;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f18229p;
            int i8 = this.f18228o.left;
            rect5.right = i8;
            this.f18230q.right = i8;
        }
        invalidate(this.f18227n);
    }

    /* JADX INFO: renamed from: u */
    private void m20016u() {
        Drawable drawable = this.f18237x;
        if (drawable != null && drawable.isStateful() && this.f18237x.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m20017v(long j8) {
        if (this.f18220V == j8) {
            return;
        }
        this.f18220V = j8;
        Iterator it = this.f18209K.iterator();
        while (it.hasNext()) {
            ((InterfaceC3953F.a) it.next()).mo20031N(this, j8);
        }
    }

    @Override // androidx.media3.p245ui.InterfaceC3953F
    /* JADX INFO: renamed from: a */
    public void mo20018a(InterfaceC3953F.a aVar) {
        AbstractC1315o.m5662p(aVar);
        this.f18209K.add(aVar);
    }

    @Override // androidx.media3.p245ui.InterfaceC3953F
    /* JADX INFO: renamed from: b */
    public void mo20019b(long[] jArr, boolean[] zArr, int i8) {
        AbstractC1315o.m5650d(i8 == 0 || !(jArr == null || zArr == null));
        this.f18224c0 = i8;
        this.f18225d0 = jArr;
        this.f18226e0 = zArr;
        m20015t();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m20016u();
    }

    @Override // androidx.media3.p245ui.InterfaceC3953F
    public long getPreferredUpdateDelay() {
        int iM20009l = m20009l(this.f18211M, this.f18228o.width());
        if (iM20009l == 0) {
            return Long.MAX_VALUE;
        }
        long j8 = this.f18221W;
        if (j8 == 0 || j8 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j8 / ((long) iM20009l);
    }

    /* JADX INFO: renamed from: h */
    public void m20020h(long j8) {
        if (this.f18216R.isStarted()) {
            this.f18216R.cancel();
        }
        this.f18216R.setFloatValues(this.f18217S, 0.0f);
        this.f18216R.setDuration(j8);
        this.f18216R.start();
    }

    /* JADX INFO: renamed from: i */
    public void m20021i(boolean z8) {
        if (this.f18216R.isStarted()) {
            this.f18216R.cancel();
        }
        this.f18218T = z8;
        this.f18217S = 0.0f;
        invalidate(this.f18227n);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f18237x;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m20006g(canvas);
        m20005f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        if (!this.f18219U || z8) {
            return;
        }
        m20014s(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f18221W <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i8 != 66) {
                switch (i8) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (m20011n(positionIncrement)) {
                            removeCallbacks(this.f18208J);
                            postDelayed(this.f18208J, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m20011n(positionIncrement)) {
                            removeCallbacks(this.f18208J);
                            postDelayed(this.f18208J, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f18219U) {
                            m20014s(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f18219U) {
                m20014s(false);
                return true;
            }
        }
        return super.onKeyDown(i8, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int paddingBottom;
        int iMax;
        int i12 = i10 - i8;
        int i13 = i11 - i9;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i12 - getPaddingRight();
        int i14 = this.f18218T ? 0 : this.f18204F;
        if (this.f18199A == 1) {
            paddingBottom = (i13 - getPaddingBottom()) - this.f18239z;
            int paddingBottom2 = i13 - getPaddingBottom();
            int i15 = this.f18238y;
            iMax = (paddingBottom2 - i15) - Math.max(i14 - (i15 / 2), 0);
        } else {
            paddingBottom = (i13 - this.f18239z) / 2;
            iMax = (i13 - this.f18238y) / 2;
        }
        this.f18227n.set(paddingLeft, paddingBottom, paddingRight, this.f18239z + paddingBottom);
        Rect rect = this.f18228o;
        Rect rect2 = this.f18227n;
        rect.set(rect2.left + i14, iMax, rect2.right - i14, this.f18238y + iMax);
        if (Build.VERSION.SDK_INT >= 29) {
            m20012o(i12, i13);
        }
        m20015t();
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        if (mode == 0) {
            size = this.f18239z;
        } else if (mode != 1073741824) {
            size = Math.min(this.f18239z, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i8), size);
        m20016u();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
        Drawable drawable = this.f18237x;
        if (drawable == null || !drawable.setLayoutDirection(i8)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f18221W > 0) {
            Point pointM20010m = m20010m(motionEvent);
            int i8 = pointM20010m.x;
            int i9 = pointM20010m.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f9 = i8;
                if (m20007j(f9, i9)) {
                    m20008k(f9);
                    m20013r(getScrubberPosition());
                    m20015t();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f18219U) {
                    m20014s(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f18219U) {
                        m20014s(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f18219U) {
                if (i9 < this.f18205G) {
                    int i10 = this.f18214P;
                    m20008k(i10 + ((i8 - i10) / 3));
                } else {
                    this.f18214P = i8;
                    m20008k(i8);
                }
                m20017v(getScrubberPosition());
                m20015t();
                invalidate();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public void m20022p() {
        if (this.f18216R.isStarted()) {
            this.f18216R.cancel();
        }
        this.f18218T = false;
        this.f18217S = 1.0f;
        invalidate(this.f18227n);
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i8, Bundle bundle) {
        if (super.performAccessibilityAction(i8, bundle)) {
            return true;
        }
        if (this.f18221W <= 0) {
            return false;
        }
        if (i8 == 8192) {
            if (m20011n(-getPositionIncrement())) {
                m20014s(false);
            }
        } else {
            if (i8 != 4096) {
                return false;
            }
            if (m20011n(getPositionIncrement())) {
                m20014s(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void m20023q(long j8) {
        if (this.f18216R.isStarted()) {
            this.f18216R.cancel();
        }
        this.f18218T = false;
        this.f18216R.setFloatValues(this.f18217S, 1.0f);
        this.f18216R.setDuration(j8);
        this.f18216R.start();
    }

    public void setAdMarkerColor(int i8) {
        this.f18234u.setColor(i8);
        invalidate(this.f18227n);
    }

    public void setBufferedColor(int i8) {
        this.f18232s.setColor(i8);
        invalidate(this.f18227n);
    }

    @Override // androidx.media3.p245ui.InterfaceC3953F
    public void setBufferedPosition(long j8) {
        if (this.f18223b0 == j8) {
            return;
        }
        this.f18223b0 = j8;
        m20015t();
    }

    @Override // androidx.media3.p245ui.InterfaceC3953F
    public void setDuration(long j8) {
        if (this.f18221W == j8) {
            return;
        }
        this.f18221W = j8;
        if (this.f18219U && j8 == -9223372036854775807L) {
            m20014s(true);
        }
        m20015t();
    }

    @Override // android.view.View, androidx.media3.p245ui.InterfaceC3953F
    public void setEnabled(boolean z8) {
        super.setEnabled(z8);
        if (!this.f18219U || z8) {
            return;
        }
        m20014s(true);
    }

    public void setKeyCountIncrement(int i8) {
        AbstractC1315o.m5650d(i8 > 0);
        this.f18212N = i8;
        this.f18213O = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j8) {
        AbstractC1315o.m5650d(j8 > 0);
        this.f18212N = -1;
        this.f18213O = j8;
    }

    public void setPlayedAdMarkerColor(int i8) {
        this.f18235v.setColor(i8);
        invalidate(this.f18227n);
    }

    public void setPlayedColor(int i8) {
        this.f18231r.setColor(i8);
        invalidate(this.f18227n);
    }

    @Override // androidx.media3.p245ui.InterfaceC3953F
    public void setPosition(long j8) {
        if (this.f18222a0 == j8) {
            return;
        }
        this.f18222a0 = j8;
        setContentDescription(getProgressText());
        m20015t();
    }

    public void setScrubberColor(int i8) {
        this.f18236w.setColor(i8);
        invalidate(this.f18227n);
    }

    public void setUnplayedColor(int i8) {
        this.f18233t.setColor(i8);
        invalidate(this.f18227n);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i8, AttributeSet attributeSet2) {
        this(context, attributeSet, i8, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i8, AttributeSet attributeSet2, int i9) {
        super(context, attributeSet, i8);
        this.f18227n = new Rect();
        this.f18228o = new Rect();
        this.f18229p = new Rect();
        this.f18230q = new Rect();
        Paint paint = new Paint();
        this.f18231r = paint;
        Paint paint2 = new Paint();
        this.f18232s = paint2;
        Paint paint3 = new Paint();
        this.f18233t = paint3;
        Paint paint4 = new Paint();
        this.f18234u = paint4;
        Paint paint5 = new Paint();
        this.f18235v = paint5;
        Paint paint6 = new Paint();
        this.f18236w = paint6;
        paint6.setAntiAlias(true);
        this.f18209K = new CopyOnWriteArraySet();
        this.f18210L = new Point();
        float f9 = context.getResources().getDisplayMetrics().density;
        this.f18211M = f9;
        this.f18205G = m20004e(f9, -50);
        int iM20004e = m20004e(f9, 4);
        int iM20004e2 = m20004e(f9, 26);
        int iM20004e3 = m20004e(f9, 4);
        int iM20004e4 = m20004e(f9, 12);
        int iM20004e5 = m20004e(f9, 0);
        int iM20004e6 = m20004e(f9, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, AbstractC1234D.f4917c, i8, i9);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC1234D.f4938n);
                this.f18237x = drawable;
                if (drawable != null) {
                    drawable.setLayoutDirection(getLayoutDirection());
                    iM20004e2 = Math.max(drawable.getMinimumHeight(), iM20004e2);
                }
                this.f18238y = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1234D.f4925g, iM20004e);
                this.f18239z = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1234D.f4940p, iM20004e2);
                this.f18199A = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4923f, 0);
                this.f18200B = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1234D.f4921e, iM20004e3);
                this.f18201C = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1234D.f4939o, iM20004e4);
                this.f18202D = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1234D.f4935l, iM20004e5);
                this.f18203E = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1234D.f4937m, iM20004e6);
                int i10 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4931j, -1);
                int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4933k, -1);
                int i12 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4927h, -855638017);
                int i13 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4941q, 872415231);
                int i14 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4919d, -1291845888);
                int i15 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4929i, 872414976);
                paint.setColor(i10);
                paint6.setColor(i11);
                paint2.setColor(i12);
                paint3.setColor(i13);
                paint4.setColor(i14);
                paint5.setColor(i15);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            this.f18238y = iM20004e;
            this.f18239z = iM20004e2;
            this.f18199A = 0;
            this.f18200B = iM20004e3;
            this.f18201C = iM20004e4;
            this.f18202D = iM20004e5;
            this.f18203E = iM20004e6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f18237x = null;
        }
        StringBuilder sb = new StringBuilder();
        this.f18206H = sb;
        this.f18207I = new Formatter(sb, Locale.getDefault());
        this.f18208J = new Runnable() { // from class: J1.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f4958n.m20014s(false);
            }
        };
        Drawable drawable2 = this.f18237x;
        if (drawable2 != null) {
            this.f18204F = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f18204F = (Math.max(this.f18202D, Math.max(this.f18201C, this.f18203E)) + 1) / 2;
        }
        this.f18217S = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f18216R = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: J1.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.m20002c(this.f4959a, valueAnimator2);
            }
        });
        this.f18221W = -9223372036854775807L;
        this.f18213O = -9223372036854775807L;
        this.f18212N = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
