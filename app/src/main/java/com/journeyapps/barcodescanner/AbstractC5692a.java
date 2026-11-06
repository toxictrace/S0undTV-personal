package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p186U5.AbstractC2560k;
import p186U5.AbstractC2564o;
import p415s6.AbstractC7268s;
import p415s6.C7265p;
import p415s6.C7266q;
import p415s6.InterfaceC7264o;
import p424t6.AbstractC7373q;
import p424t6.C7363g;
import p424t6.C7365i;
import p424t6.C7366j;
import p424t6.C7368l;
import p424t6.C7369m;
import p424t6.C7370n;
import p424t6.C7371o;

/* JADX INFO: renamed from: com.journeyapps.barcodescanner.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5692a extends ViewGroup {

    /* JADX INFO: renamed from: N */
    private static final String f24759N = "a";

    /* JADX INFO: renamed from: A */
    private C7266q f24760A;

    /* JADX INFO: renamed from: B */
    private Rect f24761B;

    /* JADX INFO: renamed from: C */
    private C7266q f24762C;

    /* JADX INFO: renamed from: D */
    private Rect f24763D;

    /* JADX INFO: renamed from: E */
    private Rect f24764E;

    /* JADX INFO: renamed from: F */
    private C7266q f24765F;

    /* JADX INFO: renamed from: G */
    private double f24766G;

    /* JADX INFO: renamed from: H */
    private AbstractC7373q f24767H;

    /* JADX INFO: renamed from: I */
    private boolean f24768I;

    /* JADX INFO: renamed from: J */
    private final SurfaceHolder.Callback f24769J;

    /* JADX INFO: renamed from: K */
    private final Handler.Callback f24770K;

    /* JADX INFO: renamed from: L */
    private InterfaceC7264o f24771L;

    /* JADX INFO: renamed from: M */
    private final f f24772M;

    /* JADX INFO: renamed from: n */
    private C7363g f24773n;

    /* JADX INFO: renamed from: o */
    private WindowManager f24774o;

    /* JADX INFO: renamed from: p */
    private Handler f24775p;

    /* JADX INFO: renamed from: q */
    private boolean f24776q;

    /* JADX INFO: renamed from: r */
    private SurfaceView f24777r;

    /* JADX INFO: renamed from: s */
    private TextureView f24778s;

    /* JADX INFO: renamed from: t */
    private boolean f24779t;

    /* JADX INFO: renamed from: u */
    private C7265p f24780u;

    /* JADX INFO: renamed from: v */
    private int f24781v;

    /* JADX INFO: renamed from: w */
    private List f24782w;

    /* JADX INFO: renamed from: x */
    private C7369m f24783x;

    /* JADX INFO: renamed from: y */
    private C7365i f24784y;

    /* JADX INFO: renamed from: z */
    private C7266q f24785z;

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == AbstractC2560k.f10888j) {
                AbstractC5692a.this.m28388w((C7266q) message.obj);
                return true;
            }
            if (i8 != AbstractC2560k.f10882d) {
                if (i8 != AbstractC2560k.f10881c) {
                    return false;
                }
                AbstractC5692a.this.f24772M.mo28370d();
                return false;
            }
            Exception exc = (Exception) message.obj;
            if (!AbstractC5692a.this.m28395r()) {
                return false;
            }
            AbstractC5692a.this.mo28350u();
            AbstractC5692a.this.f24772M.mo28368b(exc);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC7264o {
        d() {
        }

        @Override // p415s6.InterfaceC7264o
        /* JADX INFO: renamed from: a */
        public void mo28401a(int i8) {
            AbstractC5692a.this.f24775p.postDelayed(new Runnable() { // from class: com.journeyapps.barcodescanner.b
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC5692a.this.m28389z();
                }
            }, 250L);
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e implements f {
        e() {
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: a */
        public void mo28367a() {
            Iterator it = AbstractC5692a.this.f24782w.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo28367a();
            }
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: b */
        public void mo28368b(Exception exc) {
            Iterator it = AbstractC5692a.this.f24782w.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo28368b(exc);
            }
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: c */
        public void mo28369c() {
            Iterator it = AbstractC5692a.this.f24782w.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo28369c();
            }
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: d */
        public void mo28370d() {
            Iterator it = AbstractC5692a.this.f24782w.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo28370d();
            }
        }

        @Override // com.journeyapps.barcodescanner.AbstractC5692a.f
        /* JADX INFO: renamed from: e */
        public void mo28371e() {
            Iterator it = AbstractC5692a.this.f24782w.iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo28371e();
            }
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo28367a();

        /* JADX INFO: renamed from: b */
        void mo28368b(Exception exc);

        /* JADX INFO: renamed from: c */
        void mo28369c();

        /* JADX INFO: renamed from: d */
        void mo28370d();

        /* JADX INFO: renamed from: e */
        void mo28371e();
    }

    public AbstractC5692a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24776q = false;
        this.f24779t = false;
        this.f24781v = -1;
        this.f24782w = new ArrayList();
        this.f24784y = new C7365i();
        this.f24763D = null;
        this.f24764E = null;
        this.f24765F = null;
        this.f24766G = 0.1d;
        this.f24767H = null;
        this.f24768I = false;
        this.f24769J = new b();
        this.f24770K = new c();
        this.f24771L = new d();
        this.f24772M = new e();
        m28387p(context, attributeSet, 0, 0);
    }

    /* JADX INFO: renamed from: A */
    private void m28372A() {
        if (this.f24776q) {
            TextureView textureView = new TextureView(getContext());
            this.f24778s = textureView;
            textureView.setSurfaceTextureListener(m28375D());
            addView(this.f24778s);
            return;
        }
        SurfaceView surfaceView = new SurfaceView(getContext());
        this.f24777r = surfaceView;
        surfaceView.getHolder().addCallback(this.f24769J);
        addView(this.f24777r);
    }

    /* JADX INFO: renamed from: B */
    private void m28373B(C7366j c7366j) {
        if (this.f24779t || this.f24773n == null) {
            return;
        }
        Log.i(f24759N, "Starting preview");
        this.f24773n.m34651w(c7366j);
        this.f24773n.m34653y();
        this.f24779t = true;
        mo28351x();
        this.f24772M.mo28371e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m28374C() {
        Rect rect;
        C7266q c7266q = this.f24762C;
        if (c7266q == null || this.f24760A == null || (rect = this.f24761B) == null) {
            return;
        }
        if (this.f24777r != null && c7266q.equals(new C7266q(rect.width(), this.f24761B.height()))) {
            m28373B(new C7366j(this.f24777r.getHolder()));
            return;
        }
        TextureView textureView = this.f24778s;
        if (textureView == null || textureView.getSurfaceTexture() == null) {
            return;
        }
        if (this.f24760A != null) {
            this.f24778s.setTransform(m28392l(new C7266q(this.f24778s.getWidth(), this.f24778s.getHeight()), this.f24760A));
        }
        m28373B(new C7366j(this.f24778s.getSurfaceTexture()));
    }

    /* JADX INFO: renamed from: D */
    private TextureView.SurfaceTextureListener m28375D() {
        return new a();
    }

    private int getDisplayRotation() {
        return this.f24774o.getDefaultDisplay().getRotation();
    }

    /* JADX INFO: renamed from: j */
    private void m28384j() {
        C7266q c7266q;
        C7369m c7369m;
        C7266q c7266q2 = this.f24785z;
        if (c7266q2 == null || (c7266q = this.f24760A) == null || (c7369m = this.f24783x) == null) {
            this.f24764E = null;
            this.f24763D = null;
            this.f24761B = null;
            throw new IllegalStateException("containerSize or previewSize is not set yet");
        }
        int i8 = c7266q.f31439n;
        int i9 = c7266q.f31440o;
        int i10 = c7266q2.f31439n;
        int i11 = c7266q2.f31440o;
        Rect rectM34700d = c7369m.m34700d(c7266q);
        if (rectM34700d.width() <= 0 || rectM34700d.height() <= 0) {
            return;
        }
        this.f24761B = rectM34700d;
        this.f24763D = m28391k(new Rect(0, 0, i10, i11), this.f24761B);
        Rect rect = new Rect(this.f24763D);
        Rect rect2 = this.f24761B;
        rect.offset(-rect2.left, -rect2.top);
        Rect rect3 = new Rect((rect.left * i8) / this.f24761B.width(), (rect.top * i9) / this.f24761B.height(), (rect.right * i8) / this.f24761B.width(), (rect.bottom * i9) / this.f24761B.height());
        this.f24764E = rect3;
        if (rect3.width() > 0 && this.f24764E.height() > 0) {
            this.f24772M.mo28367a();
            return;
        }
        this.f24764E = null;
        this.f24763D = null;
        Log.w(f24759N, "Preview frame is too small");
    }

    /* JADX INFO: renamed from: m */
    private void m28385m(C7266q c7266q) {
        this.f24785z = c7266q;
        C7363g c7363g = this.f24773n;
        if (c7363g == null || c7363g.m34644n() != null) {
            return;
        }
        C7369m c7369m = new C7369m(getDisplayRotation(), c7266q);
        this.f24783x = c7369m;
        c7369m.m34701e(getPreviewScalingStrategy());
        this.f24773n.m34649u(this.f24783x);
        this.f24773n.m34643m();
        boolean z8 = this.f24768I;
        if (z8) {
            this.f24773n.m34652x(z8);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m28386o() {
        if (this.f24773n != null) {
            Log.w(f24759N, "initCamera called twice");
            return;
        }
        C7363g c7363gM28393n = m28393n();
        this.f24773n = c7363gM28393n;
        c7363gM28393n.m34650v(this.f24775p);
        this.f24773n.m34646r();
        this.f24781v = getDisplayRotation();
    }

    /* JADX INFO: renamed from: p */
    private void m28387p(Context context, AttributeSet attributeSet, int i8, int i9) {
        if (getBackground() == null) {
            setBackgroundColor(-16777216);
        }
        m28394q(attributeSet);
        this.f24774o = (WindowManager) context.getSystemService("window");
        this.f24775p = new Handler(this.f24770K);
        this.f24780u = new C7265p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m28388w(C7266q c7266q) {
        this.f24760A = c7266q;
        if (this.f24785z != null) {
            m28384j();
            requestLayout();
            m28374C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m28389z() {
        if (!m28395r() || getDisplayRotation() == this.f24781v) {
            return;
        }
        mo28350u();
        m28399y();
    }

    public C7363g getCameraInstance() {
        return this.f24773n;
    }

    public C7365i getCameraSettings() {
        return this.f24784y;
    }

    public Rect getFramingRect() {
        return this.f24763D;
    }

    public C7266q getFramingRectSize() {
        return this.f24765F;
    }

    public double getMarginFraction() {
        return this.f24766G;
    }

    public Rect getPreviewFramingRect() {
        return this.f24764E;
    }

    public AbstractC7373q getPreviewScalingStrategy() {
        AbstractC7373q abstractC7373q = this.f24767H;
        if (abstractC7373q != null) {
            return abstractC7373q;
        }
        return this.f24778s != null ? new C7368l() : new C7370n();
    }

    public C7266q getPreviewSize() {
        return this.f24760A;
    }

    /* JADX INFO: renamed from: i */
    public void m28390i(f fVar) {
        this.f24782w.add(fVar);
    }

    /* JADX INFO: renamed from: k */
    protected Rect m28391k(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        if (this.f24765F != null) {
            rect3.inset(Math.max(0, (rect3.width() - this.f24765F.f31439n) / 2), Math.max(0, (rect3.height() - this.f24765F.f31440o) / 2));
            return rect3;
        }
        int iMin = (int) Math.min(((double) rect3.width()) * this.f24766G, ((double) rect3.height()) * this.f24766G);
        rect3.inset(iMin, iMin);
        if (rect3.height() > rect3.width()) {
            rect3.inset(0, (rect3.height() - rect3.width()) / 2);
        }
        return rect3;
    }

    /* JADX INFO: renamed from: l */
    protected Matrix m28392l(C7266q c7266q, C7266q c7266q2) {
        float f9;
        float f10 = c7266q.f31439n / c7266q.f31440o;
        float f11 = c7266q2.f31439n / c7266q2.f31440o;
        float f12 = 1.0f;
        if (f10 < f11) {
            float f13 = f11 / f10;
            f9 = 1.0f;
            f12 = f13;
        } else {
            f9 = f10 / f11;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(f12, f9);
        int i8 = c7266q.f31439n;
        int i9 = c7266q.f31440o;
        matrix.postTranslate((i8 - (i8 * f12)) / 2.0f, (i9 - (i9 * f9)) / 2.0f);
        return matrix;
    }

    /* JADX INFO: renamed from: n */
    protected C7363g m28393n() {
        C7363g c7363g = new C7363g(getContext());
        c7363g.m34648t(this.f24784y);
        return c7363g;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m28372A();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        m28385m(new C7266q(i10 - i8, i11 - i9));
        SurfaceView surfaceView = this.f24777r;
        if (surfaceView == null) {
            TextureView textureView = this.f24778s;
            if (textureView != null) {
                textureView.layout(0, 0, getWidth(), getHeight());
                return;
            }
            return;
        }
        Rect rect = this.f24761B;
        if (rect == null) {
            surfaceView.layout(0, 0, getWidth(), getHeight());
        } else {
            surfaceView.layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("super"));
        setTorch(bundle.getBoolean("torch"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", parcelableOnSaveInstanceState);
        bundle.putBoolean("torch", this.f24768I);
        return bundle;
    }

    /* JADX INFO: renamed from: q */
    protected void m28394q(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2564o.f10905i);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC2564o.f10907k, -1.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC2564o.f10906j, -1.0f);
        if (dimension > 0 && dimension2 > 0) {
            this.f24765F = new C7266q(dimension, dimension2);
        }
        this.f24776q = typedArrayObtainStyledAttributes.getBoolean(AbstractC2564o.f10909m, true);
        int integer = typedArrayObtainStyledAttributes.getInteger(AbstractC2564o.f10908l, -1);
        if (integer == 1) {
            this.f24767H = new C7368l();
        } else if (integer == 2) {
            this.f24767H = new C7370n();
        } else if (integer == 3) {
            this.f24767H = new C7371o();
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: r */
    protected boolean m28395r() {
        return this.f24773n != null;
    }

    /* JADX INFO: renamed from: s */
    public boolean m28396s() {
        C7363g c7363g = this.f24773n;
        return c7363g == null || c7363g.m34645p();
    }

    public void setCameraSettings(C7365i c7365i) {
        this.f24784y = c7365i;
    }

    public void setFramingRectSize(C7266q c7266q) {
        this.f24765F = c7266q;
    }

    public void setMarginFraction(double d9) {
        if (d9 >= 0.5d) {
            throw new IllegalArgumentException("The margin fraction must be less than 0.5");
        }
        this.f24766G = d9;
    }

    public void setPreviewScalingStrategy(AbstractC7373q abstractC7373q) {
        this.f24767H = abstractC7373q;
    }

    public void setTorch(boolean z8) {
        this.f24768I = z8;
        C7363g c7363g = this.f24773n;
        if (c7363g != null) {
            c7363g.m34652x(z8);
        }
    }

    public void setUseTextureView(boolean z8) {
        this.f24776q = z8;
    }

    /* JADX INFO: renamed from: t */
    public boolean m28397t() {
        return this.f24779t;
    }

    /* JADX INFO: renamed from: u */
    public void mo28350u() {
        TextureView textureView;
        SurfaceView surfaceView;
        AbstractC7268s.m34090a();
        Log.d(f24759N, "pause()");
        this.f24781v = -1;
        C7363g c7363g = this.f24773n;
        if (c7363g != null) {
            c7363g.m34642l();
            this.f24773n = null;
            this.f24779t = false;
        } else {
            this.f24775p.sendEmptyMessage(AbstractC2560k.f10881c);
        }
        if (this.f24762C == null && (surfaceView = this.f24777r) != null) {
            surfaceView.getHolder().removeCallback(this.f24769J);
        }
        if (this.f24762C == null && (textureView = this.f24778s) != null) {
            textureView.setSurfaceTextureListener(null);
        }
        this.f24785z = null;
        this.f24760A = null;
        this.f24764E = null;
        this.f24780u.m34079f();
        this.f24772M.mo28369c();
    }

    /* JADX INFO: renamed from: v */
    public void m28398v() {
        C7363g cameraInstance = getCameraInstance();
        mo28350u();
        long jNanoTime = System.nanoTime();
        while (cameraInstance != null && !cameraInstance.m34645p() && System.nanoTime() - jNanoTime <= 2000000000) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m28399y() {
        AbstractC7268s.m34090a();
        Log.d(f24759N, "resume()");
        m28386o();
        if (this.f24762C != null) {
            m28374C();
        } else {
            SurfaceView surfaceView = this.f24777r;
            if (surfaceView != null) {
                surfaceView.getHolder().addCallback(this.f24769J);
            } else {
                TextureView textureView = this.f24778s;
                if (textureView != null) {
                    if (textureView.isAvailable()) {
                        m28375D().onSurfaceTextureAvailable(this.f24778s.getSurfaceTexture(), this.f24778s.getWidth(), this.f24778s.getHeight());
                    } else {
                        this.f24778s.setSurfaceTextureListener(m28375D());
                    }
                }
            }
        }
        requestLayout();
        this.f24780u.m34078e(getContext(), this.f24771L);
    }

    /* JADX INFO: renamed from: x */
    protected void mo28351x() {
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements TextureView.SurfaceTextureListener {
        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i8, int i9) {
            onSurfaceTextureSizeChanged(surfaceTexture, i8, i9);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i8, int i9) {
            AbstractC5692a.this.f24762C = new C7266q(i8, i9);
            AbstractC5692a.this.m28374C();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: renamed from: com.journeyapps.barcodescanner.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i8, int i9, int i10) {
            if (surfaceHolder == null) {
                Log.e(AbstractC5692a.f24759N, "*** WARNING *** surfaceChanged() gave us a null surface!");
                return;
            }
            AbstractC5692a.this.f24762C = new C7266q(i9, i10);
            AbstractC5692a.this.m28374C();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            AbstractC5692a.this.f24762C = null;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }
    }
}
