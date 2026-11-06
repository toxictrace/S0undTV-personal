package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import p141P5.C1992s;
import p186U5.AbstractC2559j;
import p186U5.AbstractC2564o;
import p415s6.C7266q;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ViewfinderView extends View {

    /* JADX INFO: renamed from: A */
    protected static final int[] f24744A = {0, 64, 128, 192, 255, 192, 128, 64};

    /* JADX INFO: renamed from: n */
    protected final Paint f24745n;

    /* JADX INFO: renamed from: o */
    protected Bitmap f24746o;

    /* JADX INFO: renamed from: p */
    protected int f24747p;

    /* JADX INFO: renamed from: q */
    protected final int f24748q;

    /* JADX INFO: renamed from: r */
    protected final int f24749r;

    /* JADX INFO: renamed from: s */
    protected final int f24750s;

    /* JADX INFO: renamed from: t */
    protected boolean f24751t;

    /* JADX INFO: renamed from: u */
    protected int f24752u;

    /* JADX INFO: renamed from: v */
    protected List f24753v;

    /* JADX INFO: renamed from: w */
    protected List f24754w;

    /* JADX INFO: renamed from: x */
    protected AbstractC5692a f24755x;

    /* JADX INFO: renamed from: y */
    protected Rect f24756y;

    /* JADX INFO: renamed from: z */
    protected C7266q f24757z;

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24745n = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2564o.f10910n);
        this.f24747p = typedArrayObtainStyledAttributes.getColor(AbstractC2564o.f10915s, resources.getColor(AbstractC2559j.f10878d));
        this.f24748q = typedArrayObtainStyledAttributes.getColor(AbstractC2564o.f10912p, resources.getColor(AbstractC2559j.f10876b));
        this.f24749r = typedArrayObtainStyledAttributes.getColor(AbstractC2564o.f10913q, resources.getColor(AbstractC2559j.f10877c));
        this.f24750s = typedArrayObtainStyledAttributes.getColor(AbstractC2564o.f10911o, resources.getColor(AbstractC2559j.f10875a));
        this.f24751t = typedArrayObtainStyledAttributes.getBoolean(AbstractC2564o.f10914r, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f24752u = 0;
        this.f24753v = new ArrayList(20);
        this.f24754w = new ArrayList(20);
    }

    /* JADX INFO: renamed from: a */
    public void m28365a(C1992s c1992s) {
        if (this.f24753v.size() < 20) {
            this.f24753v.add(c1992s);
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m28366b() {
        AbstractC5692a abstractC5692a = this.f24755x;
        if (abstractC5692a == null) {
            return;
        }
        Rect framingRect = abstractC5692a.getFramingRect();
        C7266q previewSize = this.f24755x.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.f24756y = framingRect;
        this.f24757z = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C7266q c7266q;
        m28366b();
        Rect rect = this.f24756y;
        if (rect == null || (c7266q = this.f24757z) == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        this.f24745n.setColor(this.f24746o != null ? this.f24748q : this.f24747p);
        float f9 = width;
        canvas.drawRect(0.0f, 0.0f, f9, rect.top, this.f24745n);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f24745n);
        canvas.drawRect(rect.right + 1, rect.top, f9, rect.bottom + 1, this.f24745n);
        canvas.drawRect(0.0f, rect.bottom + 1, f9, height, this.f24745n);
        if (this.f24746o != null) {
            this.f24745n.setAlpha(160);
            canvas.drawBitmap(this.f24746o, (Rect) null, rect, this.f24745n);
            return;
        }
        if (this.f24751t) {
            this.f24745n.setColor(this.f24749r);
            Paint paint = this.f24745n;
            int[] iArr = f24744A;
            paint.setAlpha(iArr[this.f24752u]);
            this.f24752u = (this.f24752u + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.f24745n);
        }
        float width2 = getWidth() / c7266q.f31439n;
        float height2 = getHeight() / c7266q.f31440o;
        if (!this.f24754w.isEmpty()) {
            this.f24745n.setAlpha(80);
            this.f24745n.setColor(this.f24750s);
            for (C1992s c1992s : this.f24754w) {
                canvas.drawCircle((int) (c1992s.m9450c() * width2), (int) (c1992s.m9451d() * height2), 3.0f, this.f24745n);
            }
            this.f24754w.clear();
        }
        if (!this.f24753v.isEmpty()) {
            this.f24745n.setAlpha(160);
            this.f24745n.setColor(this.f24750s);
            for (C1992s c1992s2 : this.f24753v) {
                canvas.drawCircle((int) (c1992s2.m9450c() * width2), (int) (c1992s2.m9451d() * height2), 6.0f, this.f24745n);
            }
            List list = this.f24753v;
            List list2 = this.f24754w;
            this.f24753v = list2;
            this.f24754w = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(AbstractC5692a abstractC5692a) {
        this.f24755x = abstractC5692a;
        abstractC5692a.m28390i(new C5691a());
    }

    public void setLaserVisibility(boolean z8) {
        this.f24751t = z8;
    }

    public void setMaskColor(int i8) {
        this.f24747p = i8;
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.ViewfinderView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5691a implements AbstractC5692a.f {
        C5691a() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: a */
        public void mo28367a() {
            ViewfinderView.this.m28366b();
            ViewfinderView.this.invalidate();
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: c */
        public void mo28369c() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: d */
        public void mo28370d() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: e */
        public void mo28371e() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: b */
        public void mo28368b(Exception exc) {
        }
    }
}
