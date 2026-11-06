package androidx.leanback.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.ReplacementSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import androidx.core.widget.AbstractC3486g;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p354m0.AbstractC6594e;

/* JADX INFO: renamed from: androidx.leanback.widget.B0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3656B0 extends EditText {

    /* JADX INFO: renamed from: s */
    private static final Pattern f16387s = Pattern.compile("\\S+");

    /* JADX INFO: renamed from: t */
    private static final Property f16388t = new a(Integer.class, "streamPosition");

    /* JADX INFO: renamed from: n */
    final Random f16389n;

    /* JADX INFO: renamed from: o */
    Bitmap f16390o;

    /* JADX INFO: renamed from: p */
    Bitmap f16391p;

    /* JADX INFO: renamed from: q */
    int f16392q;

    /* JADX INFO: renamed from: r */
    private ObjectAnimator f16393r;

    /* JADX INFO: renamed from: androidx.leanback.widget.B0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(AbstractC3656B0 abstractC3656B0) {
            return Integer.valueOf(abstractC3656B0.getStreamPosition());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(AbstractC3656B0 abstractC3656B0, Integer num) {
            abstractC3656B0.setStreamPosition(num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.B0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b extends ReplacementSpan {

        /* JADX INFO: renamed from: n */
        private final int f16394n;

        /* JADX INFO: renamed from: o */
        private final int f16395o;

        public b(int i8, int i9) {
            this.f16394n = i8;
            this.f16395o = i9;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(Canvas canvas, CharSequence charSequence, int i8, int i9, float f9, int i10, int i11, int i12, Paint paint) {
            int iMeasureText = (int) paint.measureText(charSequence, i8, i9);
            int width = AbstractC3656B0.this.f16390o.getWidth();
            int i13 = width * 2;
            int i14 = iMeasureText / i13;
            int i15 = (iMeasureText % i13) / 2;
            boolean zM17958d = AbstractC3656B0.m17958d(AbstractC3656B0.this);
            AbstractC3656B0.this.f16389n.setSeed(this.f16394n);
            int alpha = paint.getAlpha();
            for (int i16 = 0; i16 < i14; i16++) {
                int i17 = this.f16395o + i16;
                AbstractC3656B0 abstractC3656B0 = AbstractC3656B0.this;
                if (i17 >= abstractC3656B0.f16392q) {
                    break;
                }
                float f10 = (i16 * i13) + i15 + (width / 2);
                float f11 = zM17958d ? ((iMeasureText + f9) - f10) - width : f9 + f10;
                paint.setAlpha((abstractC3656B0.f16389n.nextInt(4) + 1) * 63);
                if (AbstractC3656B0.this.f16389n.nextBoolean()) {
                    Bitmap bitmap = AbstractC3656B0.this.f16391p;
                    canvas.drawBitmap(bitmap, f11, i11 - bitmap.getHeight(), paint);
                } else {
                    Bitmap bitmap2 = AbstractC3656B0.this.f16390o;
                    canvas.drawBitmap(bitmap2, f11, i11 - bitmap2.getHeight(), paint);
                }
            }
            paint.setAlpha(alpha);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(Paint paint, CharSequence charSequence, int i8, int i9, Paint.FontMetricsInt fontMetricsInt) {
            return (int) paint.measureText(charSequence, i8, i9);
        }
    }

    public AbstractC3656B0(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16389n = new Random();
    }

    /* JADX INFO: renamed from: a */
    private void m17955a(SpannableStringBuilder spannableStringBuilder, String str, int i8) {
        Matcher matcher = f16387s.matcher(str);
        while (matcher.find()) {
            int iStart = matcher.start() + i8;
            spannableStringBuilder.setSpan(new b(str.charAt(matcher.start()), iStart), iStart, matcher.end() + i8, 33);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m17956b() {
        ObjectAnimator objectAnimator = this.f16393r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    private Bitmap m17957c(int i8, float f9) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), i8);
        return Bitmap.createScaledBitmap(bitmapDecodeResource, (int) (bitmapDecodeResource.getWidth() * f9), (int) (bitmapDecodeResource.getHeight() * f9), false);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m17958d(View view) {
        return 1 == view.getLayoutDirection();
    }

    /* JADX INFO: renamed from: f */
    private void m17959f() {
        m17956b();
        int streamPosition = getStreamPosition();
        int length = length();
        int i8 = length - streamPosition;
        if (i8 > 0) {
            if (this.f16393r == null) {
                ObjectAnimator objectAnimator = new ObjectAnimator();
                this.f16393r = objectAnimator;
                objectAnimator.setTarget(this);
                this.f16393r.setProperty(f16388t);
            }
            this.f16393r.setIntValues(streamPosition, length);
            this.f16393r.setDuration(((long) i8) * 50);
            this.f16393r.start();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m17960h(CharSequence charSequence) {
        setText(charSequence);
        bringPointIntoView(length());
    }

    /* JADX INFO: renamed from: e */
    public void mo17961e() {
        this.f16392q = -1;
        m17956b();
        setText("");
    }

    /* JADX INFO: renamed from: g */
    public void mo17962g(String str, String str2) {
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (str2 != null) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str2);
            m17955a(spannableStringBuilder, str2, length);
        }
        this.f16392q = Math.max(str.length(), this.f16392q);
        m17960h(new SpannedString(spannableStringBuilder));
        m17959f();
    }

    int getStreamPosition() {
        return this.f16392q;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f16390o = m17957c(AbstractC6594e.f29060f, 1.3f);
        this.f16391p = m17957c(AbstractC6594e.f29061g, 1.3f);
        mo17961e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.leanback.widget.StreamingTextView");
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    public void setFinalRecognizedText(CharSequence charSequence) {
        m17960h(charSequence);
    }

    void setStreamPosition(int i8) {
        this.f16392q = i8;
        invalidate();
    }
}
