package androidx.media3.p245ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.AttachedSurfaceControl;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.SurfaceSyncGroup;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.p245ui.PlayerView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import p001A0.C0005c;
import p010B0.AbstractC0144e0;
import p027D.AbstractC0274b;
import p083J1.AbstractC1232B;
import p083J1.AbstractC1234D;
import p083J1.AbstractC1248m;
import p083J1.AbstractC1249n;
import p083J1.AbstractC1255t;
import p083J1.AbstractC1257v;
import p083J1.AbstractC1259x;
import p083J1.AbstractC1261z;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p208X0.C2778x;
import p217Y0.C2942l;
import p463y0.AbstractC7850H;
import p463y0.AbstractC7853K;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7851I;
import p463y0.C7859Q;
import p463y0.C7860S;
import p463y0.C7864W;
import p463y0.C7866a;
import p463y0.C7883r;
import p463y0.InterfaceC7852J;
import p463y0.InterfaceC7865X;
import p463y0.InterfaceC7885t;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class PlayerView extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private final FrameLayout f18358A;

    /* JADX INFO: renamed from: B */
    private final Handler f18359B;

    /* JADX INFO: renamed from: C */
    private final Class f18360C;

    /* JADX INFO: renamed from: D */
    private final Method f18361D;

    /* JADX INFO: renamed from: E */
    private final Object f18362E;

    /* JADX INFO: renamed from: F */
    private InterfaceC7852J f18363F;

    /* JADX INFO: renamed from: G */
    private boolean f18364G;

    /* JADX INFO: renamed from: H */
    private PlayerControlView.InterfaceC3967m f18365H;

    /* JADX INFO: renamed from: I */
    private int f18366I;

    /* JADX INFO: renamed from: J */
    private int f18367J;

    /* JADX INFO: renamed from: K */
    private Drawable f18368K;

    /* JADX INFO: renamed from: L */
    private int f18369L;

    /* JADX INFO: renamed from: M */
    private boolean f18370M;

    /* JADX INFO: renamed from: N */
    private InterfaceC7885t f18371N;

    /* JADX INFO: renamed from: O */
    private CharSequence f18372O;

    /* JADX INFO: renamed from: P */
    private int f18373P;

    /* JADX INFO: renamed from: Q */
    private boolean f18374Q;

    /* JADX INFO: renamed from: R */
    private boolean f18375R;

    /* JADX INFO: renamed from: S */
    private boolean f18376S;

    /* JADX INFO: renamed from: T */
    private boolean f18377T;

    /* JADX INFO: renamed from: n */
    private final ViewOnClickListenerC3970c f18378n;

    /* JADX INFO: renamed from: o */
    private final AspectRatioFrameLayout f18379o;

    /* JADX INFO: renamed from: p */
    private final View f18380p;

    /* JADX INFO: renamed from: q */
    private final View f18381q;

    /* JADX INFO: renamed from: r */
    private final boolean f18382r;

    /* JADX INFO: renamed from: s */
    private final C3973f f18383s;

    /* JADX INFO: renamed from: t */
    private final ImageView f18384t;

    /* JADX INFO: renamed from: u */
    private final ImageView f18385u;

    /* JADX INFO: renamed from: v */
    private final SubtitleView f18386v;

    /* JADX INFO: renamed from: w */
    private final View f18387w;

    /* JADX INFO: renamed from: x */
    private final TextView f18388x;

    /* JADX INFO: renamed from: y */
    private final PlayerControlView f18389y;

    /* JADX INFO: renamed from: z */
    private final FrameLayout f18390z;

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C3969b {
        /* JADX INFO: renamed from: a */
        public static void m20220a(SurfaceView surfaceView) {
            surfaceView.setSurfaceLifecycle(2);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class ViewOnClickListenerC3970c implements InterfaceC7852J.d, View.OnClickListener, PlayerControlView.InterfaceC3967m, PlayerControlView.InterfaceC3958d {

        /* JADX INFO: renamed from: n */
        private final AbstractC7856N.b f18391n = new AbstractC7856N.b();

        /* JADX INFO: renamed from: o */
        private Object f18392o;

        public ViewOnClickListenerC3970c() {
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: C */
        public /* synthetic */ void mo205C(int i8) {
            AbstractC7853K.m36828q(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: E */
        public /* synthetic */ void mo206E(boolean z8) {
            AbstractC7853K.m36821j(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: F */
        public /* synthetic */ void mo207F(int i8) {
            AbstractC7853K.m36832u(this, i8);
        }

        @Override // androidx.media3.p245ui.PlayerControlView.InterfaceC3958d
        /* JADX INFO: renamed from: G */
        public void mo20141G(boolean z8) {
            PlayerView.m20205p(PlayerView.this);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: H */
        public /* synthetic */ void mo208H(C7883r c7883r) {
            AbstractC7853K.m36816e(this, c7883r);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void mo209I(AbstractC7856N abstractC7856N, int i8) {
            AbstractC7853K.m36807B(this, abstractC7856N, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: J */
        public /* synthetic */ void mo210J(boolean z8) {
            AbstractC7853K.m36819h(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: K */
        public /* synthetic */ void mo211K(float f9) {
            AbstractC7853K.m36811F(this, f9);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: L */
        public void mo212L(InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            if (PlayerView.this.m20171J() && PlayerView.this.f18375R) {
                PlayerView.this.m20217F();
            }
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: M */
        public void mo213M(int i8) {
            PlayerView.this.m20182W();
            PlayerView.this.m20185Z();
            PlayerView.this.m20184Y();
        }

        @Override // androidx.media3.p245ui.PlayerControlView.InterfaceC3967m
        /* JADX INFO: renamed from: N */
        public void mo20163N(int i8) {
            PlayerView.this.m20183X();
            PlayerView.m20204o(PlayerView.this);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo214Q(boolean z8) {
            AbstractC7853K.m36836y(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: T */
        public /* synthetic */ void mo215T(C7843A c7843a, int i8) {
            AbstractC7853K.m36822k(this, c7843a, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: V */
        public /* synthetic */ void mo216V(C7845C c7845c) {
            AbstractC7853K.m36823l(this, c7845c);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: X */
        public /* synthetic */ void mo217X(InterfaceC7852J interfaceC7852J, InterfaceC7852J.c cVar) {
            AbstractC7853K.m36818g(this, interfaceC7852J, cVar);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Y */
        public /* synthetic */ void mo218Y(int i8, boolean z8) {
            AbstractC7853K.m36817f(this, i8, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Z */
        public /* synthetic */ void mo219Z(boolean z8, int i8) {
            AbstractC7853K.m36831t(this, z8, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: a */
        public void mo220a(C7864W c7864w) {
            if (c7864w.equals(C7864W.f34683e) || PlayerView.this.f18363F == null || PlayerView.this.f18363F.mo19366Q() == 1) {
                return;
            }
            PlayerView.this.m20181V();
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: a0 */
        public /* synthetic */ void mo221a0(AbstractC7850H abstractC7850H) {
            AbstractC7853K.m36829r(this, abstractC7850H);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: d0 */
        public /* synthetic */ void mo222d0(InterfaceC7852J.b bVar) {
            AbstractC7853K.m36813b(this, bVar);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo223e(int i8) {
            AbstractC7853K.m36812a(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: e0 */
        public void mo224e0(C7860S c7860s) {
            InterfaceC7852J interfaceC7852J = (InterfaceC7852J) AbstractC1315o.m5662p(PlayerView.this.f18363F);
            AbstractC7856N abstractC7856NMo19383e0 = interfaceC7852J.mo36783X(17) ? interfaceC7852J.mo19383e0() : AbstractC7856N.f34488a;
            if (abstractC7856NMo19383e0.m36846q()) {
                this.f18392o = null;
            } else if (!interfaceC7852J.mo36783X(30) || interfaceC7852J.mo19368S().m36925b()) {
                Object obj = this.f18392o;
                if (obj != null) {
                    int iMo2856b = abstractC7856NMo19383e0.mo2856b(obj);
                    if (iMo2856b != -1) {
                        if (interfaceC7852J.mo19371W() == abstractC7856NMo19383e0.m36842f(iMo2856b, this.f18391n).f34501c) {
                            return;
                        }
                    }
                    this.f18392o = null;
                }
            } else {
                this.f18392o = abstractC7856NMo19383e0.mo2859g(interfaceC7852J.mo19400v(), this.f18391n, true).f34500b;
            }
            PlayerView.this.m20187a0(false);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo225f(boolean z8) {
            AbstractC7853K.m36837z(this, z8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: g0 */
        public /* synthetic */ void mo226g0(int i8) {
            AbstractC7853K.m36835x(this, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: h0 */
        public void mo227h0() {
            if (PlayerView.this.f18380p != null) {
                PlayerView.this.f18380p.setVisibility(4);
                if (PlayerView.this.m20164B()) {
                    PlayerView.this.m20168G();
                } else {
                    PlayerView.this.m20166D();
                }
            }
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo228i(C7851I c7851i) {
            AbstractC7853K.m36826o(this, c7851i);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo229j(C7847E c7847e) {
            AbstractC7853K.m36824m(this, c7847e);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: j0 */
        public /* synthetic */ void mo230j0(AbstractC7850H abstractC7850H) {
            AbstractC7853K.m36830s(this, abstractC7850H);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.m20180U();
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: p0 */
        public void mo231p0(boolean z8, int i8) {
            PlayerView.this.m20182W();
            PlayerView.this.m20184Y();
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: s */
        public /* synthetic */ void mo232s(List list) {
            AbstractC7853K.m36815d(this, list);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: s0 */
        public /* synthetic */ void mo233s0(C7859Q c7859q) {
            AbstractC7853K.m36808C(this, c7859q);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: t0 */
        public void mo234t0(int i8, int i9) {
            if (Build.VERSION.SDK_INT == 34 && (PlayerView.this.f18381q instanceof SurfaceView) && PlayerView.this.f18377T) {
                C3973f c3973f = (C3973f) AbstractC1315o.m5662p(PlayerView.this.f18383s);
                Handler handler = PlayerView.this.f18359B;
                SurfaceView surfaceView = (SurfaceView) PlayerView.this.f18381q;
                final PlayerView playerView = PlayerView.this;
                c3973f.m20224d(handler, surfaceView, new Runnable() { // from class: J1.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        playerView.invalidate();
                    }
                });
            }
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: u */
        public void mo235u(C0005c c0005c) {
            if (PlayerView.this.f18386v != null) {
                PlayerView.this.f18386v.setCues(c0005c.f79a);
            }
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo236v0(boolean z8) {
            AbstractC7853K.m36820i(this, z8);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerView$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3971d {
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerView$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3972e {
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public boolean m20164B() {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        return interfaceC7852J != null && this.f18362E != null && interfaceC7852J.mo36783X(30) && interfaceC7852J.mo19368S().m36926c(4);
    }

    /* JADX INFO: renamed from: C */
    private boolean m20165C() {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        return interfaceC7852J != null && interfaceC7852J.mo36783X(30) && interfaceC7852J.mo19368S().m36926c(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m20166D() {
        m20168G();
        ImageView imageView = this.f18384t;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m20167E() {
        ImageView imageView = this.f18385u;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.f18385u.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m20168G() {
        ImageView imageView = this.f18384t;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: H */
    private boolean m20169H(int i8) {
        return i8 == 19 || i8 == 270 || i8 == 22 || i8 == 271 || i8 == 20 || i8 == 269 || i8 == 21 || i8 == 268 || i8 == 23;
    }

    /* JADX INFO: renamed from: I */
    private boolean m20170I() {
        Drawable drawable;
        ImageView imageView = this.f18384t;
        return (imageView == null || (drawable = imageView.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public boolean m20171J() {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        return interfaceC7852J != null && interfaceC7852J.mo36783X(16) && this.f18363F.mo19377c() && this.f18363F.mo19393n();
    }

    /* JADX INFO: renamed from: K */
    private void m20172K(boolean z8) {
        if (!(m20171J() && this.f18375R) && m20193d0()) {
            boolean z9 = this.f18389y.m20126k0() && this.f18389y.getShowTimeoutMs() <= 0;
            boolean zM20177Q = m20177Q();
            if (z8 || z9 || zM20177Q) {
                m20178S(zM20177Q);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private void m20173M(final Bitmap bitmap) {
        this.f18359B.post(new Runnable() { // from class: J1.j
            @Override // java.lang.Runnable
            public final void run() {
                PlayerView.m20186a(this.f4965n, bitmap);
            }
        });
    }

    /* JADX INFO: renamed from: N */
    private boolean m20174N(InterfaceC7852J interfaceC7852J) {
        byte[] bArr;
        if (interfaceC7852J == null || !interfaceC7852J.mo36783X(18) || (bArr = interfaceC7852J.mo19394n0().f34382i) == null) {
            return false;
        }
        return m20175O(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    /* JADX INFO: renamed from: O */
    private boolean m20175O(Drawable drawable) {
        if (this.f18385u != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.f18366I == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                m20218L(this.f18379o, width);
                this.f18385u.setScaleType(scaleType);
                this.f18385u.setImageDrawable(drawable);
                this.f18385u.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    private static void m20176P(AspectRatioFrameLayout aspectRatioFrameLayout, int i8) {
        aspectRatioFrameLayout.setResizeMode(i8);
    }

    /* JADX INFO: renamed from: Q */
    private boolean m20177Q() {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        if (interfaceC7852J == null) {
            return true;
        }
        int iMo19366Q = interfaceC7852J.mo19366Q();
        if (!this.f18374Q) {
            return false;
        }
        if (this.f18363F.mo36783X(17) && this.f18363F.mo19383e0().m36846q()) {
            return false;
        }
        return iMo19366Q == 1 || iMo19366Q == 4 || !((InterfaceC7852J) AbstractC1315o.m5662p(this.f18363F)).mo19393n();
    }

    /* JADX INFO: renamed from: S */
    private void m20178S(boolean z8) {
        if (m20193d0()) {
            this.f18389y.setShowTimeoutMs(z8 ? 0 : this.f18373P);
            this.f18389y.m20131v0();
        }
    }

    /* JADX INFO: renamed from: T */
    private void m20179T() {
        ImageView imageView = this.f18384t;
        if (imageView != null) {
            imageView.setVisibility(0);
            m20189b0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m20180U() {
        if (!m20193d0() || this.f18363F == null) {
            return;
        }
        if (!this.f18389y.m20126k0()) {
            m20172K(true);
        } else if (this.f18376S) {
            this.f18389y.m20124e0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m20181V() {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        C7864W c7864wMo19403x = interfaceC7852J != null ? interfaceC7852J.mo19403x() : C7864W.f34683e;
        int i8 = c7864wMo19403x.f34687a;
        int i9 = c7864wMo19403x.f34688b;
        m20218L(this.f18379o, this.f18382r ? 0.0f : (i9 == 0 || i8 == 0) ? 0.0f : (i8 * c7864wMo19403x.f34690d) / i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX INFO: renamed from: W */
    public void m20182W() {
        boolean z8;
        if (this.f18387w != null) {
            InterfaceC7852J interfaceC7852J = this.f18363F;
            if (interfaceC7852J == null || interfaceC7852J.mo19366Q() != 2) {
                z8 = false;
            } else {
                int i8 = this.f18369L;
                z8 = true;
                if (i8 != 2 && (i8 != 1 || !this.f18363F.mo19393n())) {
                    z8 = false;
                }
            }
            this.f18387w.setVisibility(z8 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m20183X() {
        PlayerControlView playerControlView = this.f18389y;
        if (playerControlView == null || !this.f18364G) {
            setContentDescription(null);
        } else if (playerControlView.m20126k0()) {
            setContentDescription(this.f18376S ? getResources().getString(AbstractC1232B.f4864e) : null);
        } else {
            setContentDescription(getResources().getString(AbstractC1232B.f4871l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m20184Y() {
        if (m20171J() && this.f18375R) {
            m20217F();
        } else {
            m20172K(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m20185Z() {
        InterfaceC7885t interfaceC7885t;
        TextView textView = this.f18388x;
        if (textView != null) {
            CharSequence charSequence = this.f18372O;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f18388x.setVisibility(0);
                return;
            }
            InterfaceC7852J interfaceC7852J = this.f18363F;
            AbstractC7850H abstractC7850HMo19358I = interfaceC7852J != null ? interfaceC7852J.mo19358I() : null;
            if (abstractC7850HMo19358I == null || (interfaceC7885t = this.f18371N) == null) {
                this.f18388x.setVisibility(8);
            } else {
                this.f18388x.setText((CharSequence) interfaceC7885t.mo7623a(abstractC7850HMo19358I).second);
                this.f18388x.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m20186a(PlayerView playerView, Bitmap bitmap) {
        playerView.getClass();
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        if (playerView.m20165C()) {
            return;
        }
        playerView.m20179T();
        playerView.m20214y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m20187a0(boolean z8) {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        boolean z9 = false;
        boolean z10 = (interfaceC7852J == null || !interfaceC7852J.mo36783X(30) || interfaceC7852J.mo19368S().m36925b()) ? false : true;
        if (!this.f18370M && (!z10 || z8)) {
            m20167E();
            m20214y();
            m20166D();
        }
        if (z10) {
            boolean zM20165C = m20165C();
            boolean zM20164B = m20164B();
            if (!zM20165C && !zM20164B) {
                m20214y();
                m20166D();
            }
            View view = this.f18380p;
            if (view != null && view.getVisibility() == 4 && m20170I()) {
                z9 = true;
            }
            if (zM20164B && !zM20165C && z9) {
                m20214y();
                m20179T();
            } else if (zM20165C && !zM20164B && z9) {
                m20166D();
            }
            if (zM20165C || zM20164B || !m20191c0() || !(m20174N(interfaceC7852J) || m20175O(this.f18368K))) {
                m20167E();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m20188b(PlayerView playerView, Object obj, Method method, Object[] objArr) {
        playerView.getClass();
        if (!method.getName().equals("onImageAvailable")) {
            return null;
        }
        playerView.m20173M((Bitmap) objArr[1]);
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    private void m20189b0() {
        Drawable drawable;
        ImageView imageView = this.f18384t;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.f18367J == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (this.f18384t.getVisibility() == 0) {
            m20218L(this.f18379o, width);
        }
        this.f18384t.setScaleType(scaleType);
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m20191c0() {
        if (this.f18366I == 0) {
            return false;
        }
        AbstractC1315o.m5662p(this.f18385u);
        return true;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m20193d0() {
        if (!this.f18364G) {
            return false;
        }
        AbstractC1315o.m5662p(this.f18389y);
        return true;
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ InterfaceC3971d m20204o(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    /* JADX INFO: renamed from: p */
    static /* synthetic */ InterfaceC3972e m20205p(PlayerView playerView) {
        playerView.getClass();
        return null;
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.f18384t;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        m20189b0();
    }

    private void setImageOutput(InterfaceC7852J interfaceC7852J) {
        Class cls = this.f18360C;
        if (cls == null || !cls.isAssignableFrom(interfaceC7852J.getClass())) {
            return;
        }
        try {
            ((Method) AbstractC1315o.m5662p(this.f18361D)).invoke(interfaceC7852J, AbstractC1315o.m5662p(this.f18362E));
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m20213x(InterfaceC7852J interfaceC7852J) {
        Class cls = this.f18360C;
        if (cls == null || !cls.isAssignableFrom(interfaceC7852J.getClass())) {
            return;
        }
        try {
            ((Method) AbstractC1315o.m5662p(this.f18361D)).invoke(interfaceC7852J, null);
        } catch (IllegalAccessException | InvocationTargetException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m20214y() {
        View view = this.f18380p;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m20215z(Context context, Resources resources, ImageView imageView) {
        imageView.setImageDrawable(AbstractC0144e0.m379c0(context, resources, AbstractC1257v.f4974a));
        imageView.setBackgroundColor(resources.getColor(AbstractC1255t.f4969a, null));
    }

    /* JADX INFO: renamed from: A */
    public boolean m20216A(KeyEvent keyEvent) {
        return m20193d0() && this.f18389y.m20123a0(keyEvent);
    }

    /* JADX INFO: renamed from: F */
    public void m20217F() {
        PlayerControlView playerControlView = this.f18389y;
        if (playerControlView != null) {
            playerControlView.m20124e0();
        }
    }

    /* JADX INFO: renamed from: L */
    protected void m20218L(AspectRatioFrameLayout aspectRatioFrameLayout, float f9) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f9);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m20219R() {
        m20178S(m20177Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        C3973f c3973f;
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT == 34 && (c3973f = this.f18383s) != null && this.f18377T) {
            c3973f.m20223c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC7852J interfaceC7852J = this.f18363F;
        if (interfaceC7852J != null && interfaceC7852J.mo36783X(16) && this.f18363F.mo19377c()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zM20169H = m20169H(keyEvent.getKeyCode());
        if (zM20169H && m20193d0() && !this.f18389y.m20126k0()) {
            m20172K(true);
            return true;
        }
        if (m20216A(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m20172K(true);
            return true;
        }
        if (zM20169H && m20193d0()) {
            m20172K(true);
        }
        return false;
    }

    public List<C7866a> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f18358A;
        if (frameLayout != null) {
            arrayList.add(new C7866a.a(frameLayout, 4).m36940b("Transparent overlay does not impact viewability").m36939a());
        }
        PlayerControlView playerControlView = this.f18389y;
        if (playerControlView != null) {
            arrayList.add(new C7866a.a(playerControlView, 1).m36939a());
        }
        return AbstractC1451w.m6729x(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) AbstractC1315o.m5663q(this.f18390z, "exo_ad_overlay must be present for ad playback");
    }

    public int getArtworkDisplayMode() {
        return this.f18366I;
    }

    public boolean getControllerAutoShow() {
        return this.f18374Q;
    }

    public boolean getControllerHideOnTouch() {
        return this.f18376S;
    }

    public int getControllerShowTimeoutMs() {
        return this.f18373P;
    }

    public Drawable getDefaultArtwork() {
        return this.f18368K;
    }

    public int getImageDisplayMode() {
        return this.f18367J;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f18358A;
    }

    public InterfaceC7852J getPlayer() {
        return this.f18363F;
    }

    public int getResizeMode() {
        AbstractC1315o.m5662p(this.f18379o);
        return this.f18379o.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f18386v;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.f18366I != 0;
    }

    public boolean getUseController() {
        return this.f18364G;
    }

    public View getVideoSurfaceView() {
        return this.f18381q;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m20193d0() || this.f18363F == null) {
            return false;
        }
        m20172K(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        m20180U();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i8) {
        AbstractC1315o.m5667u(i8 == 0 || this.f18385u != null);
        if (this.f18366I != i8) {
            this.f18366I = i8;
            m20187a0(false);
        }
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.InterfaceC3947b interfaceC3947b) {
        AbstractC1315o.m5662p(this.f18379o);
        this.f18379o.setAspectRatioListener(interfaceC3947b);
    }

    public void setControllerAnimationEnabled(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setAnimationEnabled(z8);
    }

    public void setControllerAutoShow(boolean z8) {
        this.f18374Q = z8;
    }

    public void setControllerHideDuringAds(boolean z8) {
        this.f18375R = z8;
    }

    public void setControllerHideOnTouch(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18376S = z8;
        m20183X();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(PlayerControlView.InterfaceC3958d interfaceC3958d) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setOnFullScreenModeChangedListener(interfaceC3958d);
    }

    public void setControllerShowTimeoutMs(int i8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18373P = i8;
        if (this.f18389y.m20126k0()) {
            m20219R();
        }
    }

    public void setControllerVisibilityListener(InterfaceC3971d interfaceC3971d) {
        if (interfaceC3971d != null) {
            setControllerVisibilityListener((PlayerControlView.InterfaceC3967m) null);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        AbstractC1315o.m5667u(this.f18388x != null);
        this.f18372O = charSequence;
        m20185Z();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f18368K != drawable) {
            this.f18368K = drawable;
            m20187a0(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z8) {
        this.f18377T = z8;
    }

    public void setErrorMessageProvider(InterfaceC7885t interfaceC7885t) {
        if (this.f18371N != interfaceC7885t) {
            this.f18371N = interfaceC7885t;
            m20185Z();
        }
    }

    public void setFullscreenButtonClickListener(InterfaceC3972e interfaceC3972e) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setOnFullScreenModeChangedListener(this.f18378n);
    }

    public void setFullscreenButtonState(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.m20121B0(z8);
    }

    public void setImageDisplayMode(int i8) {
        AbstractC1315o.m5667u(this.f18384t != null);
        if (this.f18367J != i8) {
            this.f18367J = i8;
            m20189b0();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z8) {
        if (this.f18370M != z8) {
            this.f18370M = z8;
            m20187a0(false);
        }
    }

    public void setMediaRouteButtonViewProvider(InterfaceC7865X interfaceC7865X) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setMediaRouteButtonViewProvider(interfaceC7865X);
    }

    public void setPlayer(InterfaceC7852J interfaceC7852J) {
        AbstractC1315o.m5667u(Looper.myLooper() == Looper.getMainLooper());
        AbstractC1315o.m5650d(interfaceC7852J == null || interfaceC7852J.mo19385f0() == Looper.getMainLooper());
        InterfaceC7852J interfaceC7852J2 = this.f18363F;
        if (interfaceC7852J2 == interfaceC7852J) {
            return;
        }
        if (interfaceC7852J2 != null) {
            interfaceC7852J2.mo19362M(this.f18378n);
            if (interfaceC7852J2.mo36783X(27)) {
                View view = this.f18381q;
                if (view instanceof TextureView) {
                    interfaceC7852J2.mo19402w((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    interfaceC7852J2.mo19374Z((SurfaceView) view);
                }
            }
            m20213x(interfaceC7852J2);
        }
        SubtitleView subtitleView = this.f18386v;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f18363F = interfaceC7852J;
        if (m20193d0()) {
            this.f18389y.setPlayer(interfaceC7852J);
        }
        m20182W();
        m20185Z();
        m20187a0(true);
        if (interfaceC7852J == null) {
            m20217F();
            return;
        }
        if (interfaceC7852J.mo36783X(27)) {
            View view2 = this.f18381q;
            if (view2 instanceof TextureView) {
                interfaceC7852J.mo19392l0((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                interfaceC7852J.mo19356E((SurfaceView) view2);
            }
            if (!interfaceC7852J.mo36783X(30) || interfaceC7852J.mo19368S().m36927d(2)) {
                m20181V();
            }
        }
        if (this.f18386v != null && interfaceC7852J.mo36783X(28)) {
            this.f18386v.setCues(interfaceC7852J.mo19369U().f79a);
        }
        interfaceC7852J.mo19399t(this.f18378n);
        setImageOutput(interfaceC7852J);
        m20172K(false);
    }

    public void setRepeatToggleModes(int i8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setRepeatToggleModes(i8);
    }

    public void setResizeMode(int i8) {
        AbstractC1315o.m5662p(this.f18379o);
        this.f18379o.setResizeMode(i8);
    }

    public void setShowBuffering(int i8) {
        if (this.f18369L != i8) {
            this.f18369L = i8;
            m20182W();
        }
    }

    public void setShowFastForwardButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowFastForwardButton(z8);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowMultiWindowTimeBar(z8);
    }

    public void setShowNextButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowNextButton(z8);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowPlayButtonIfPlaybackIsSuppressed(z8);
    }

    public void setShowPreviousButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowPreviousButton(z8);
    }

    public void setShowRewindButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowRewindButton(z8);
    }

    public void setShowShuffleButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowShuffleButton(z8);
    }

    public void setShowSubtitleButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowSubtitleButton(z8);
    }

    public void setShowVrButton(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setShowVrButton(z8);
    }

    public void setShutterBackgroundColor(int i8) {
        View view = this.f18380p;
        if (view != null) {
            view.setBackgroundColor(i8);
        }
    }

    public void setTimeBarScrubbingEnabled(boolean z8) {
        AbstractC1315o.m5662p(this.f18389y);
        this.f18389y.setTimeBarScrubbingEnabled(z8);
    }

    @Deprecated
    public void setUseArtwork(boolean z8) {
        setArtworkDisplayMode(!z8 ? 1 : 0);
    }

    public void setUseController(boolean z8) {
        boolean z9 = true;
        AbstractC1315o.m5667u((z8 && this.f18389y == null) ? false : true);
        if (!z8 && !hasOnClickListeners()) {
            z9 = false;
        }
        setClickable(z9);
        if (this.f18364G == z8) {
            return;
        }
        this.f18364G = z8;
        if (m20193d0()) {
            this.f18389y.setPlayer(this.f18363F);
        } else {
            PlayerControlView playerControlView = this.f18389y;
            if (playerControlView != null) {
                playerControlView.m20124e0();
                this.f18389y.setPlayer(null);
            }
        }
        m20183X();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        View view = this.f18381q;
        if (view instanceof SurfaceView) {
            view.setVisibility(i8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i8) {
        int i9;
        int i10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z12;
        boolean z13;
        C3968a c3968a;
        boolean z14;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i18;
        super(context, attributeSet, i8);
        ViewOnClickListenerC3970c viewOnClickListenerC3970c = new ViewOnClickListenerC3970c();
        this.f18378n = viewOnClickListenerC3970c;
        this.f18359B = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.f18379o = null;
            this.f18380p = null;
            this.f18381q = null;
            this.f18382r = false;
            this.f18383s = null;
            this.f18384t = null;
            this.f18385u = null;
            this.f18386v = null;
            this.f18387w = null;
            this.f18388x = null;
            this.f18389y = null;
            this.f18390z = null;
            this.f18358A = null;
            this.f18360C = null;
            this.f18361D = null;
            this.f18362E = null;
            ImageView imageView = new ImageView(context);
            m20215z(context, getResources(), imageView);
            addView(imageView);
            return;
        }
        int i19 = AbstractC1261z.f5046c;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC1234D.f4909W, i8, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC1234D.f4930i0);
                int color = typedArrayObtainStyledAttributes.getColor(AbstractC1234D.f4930i0, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4922e0, i19);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4934k0, true);
                int i20 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4910X, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4912Z, 0);
                int i21 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4918c0, 0);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4936l0, true);
                int i22 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4932j0, 1);
                int i23 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4924f0, 0);
                i9 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4928h0, 5000);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4916b0, true);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4911Y, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(AbstractC1234D.f4926g0, 0);
                this.f18370M = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4920d0, this.f18370M);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4914a0, true);
                typedArrayObtainStyledAttributes.recycle();
                i12 = resourceId2;
                z9 = z17;
                z12 = zHasValue;
                i13 = i23;
                z11 = z19;
                i10 = resourceId;
                z8 = z16;
                z10 = z18;
                z13 = z15;
                i15 = i21;
                i17 = i20;
                i16 = color;
                i14 = i22;
                i11 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i9 = 5000;
            i10 = i19;
            z8 = true;
            z9 = true;
            z10 = true;
            z11 = true;
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 1;
            i15 = 0;
            i16 = 0;
            i17 = 1;
            z12 = false;
            z13 = true;
        }
        LayoutInflater.from(context).inflate(i10, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(AbstractC1259x.f5024i);
        this.f18379o = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m20176P(aspectRatioFrameLayout, i13);
        }
        View viewFindViewById = findViewById(AbstractC1259x.f5008O);
        this.f18380p = viewFindViewById;
        if (viewFindViewById != null && z12) {
            viewFindViewById.setBackgroundColor(i16);
        }
        if (aspectRatioFrameLayout == null || i14 == 0) {
            c3968a = null;
            this.f18381q = null;
            z14 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i14 != 2) {
                if (i14 == 3) {
                    try {
                        int i24 = C2942l.f12342z;
                        this.f18381q = (View) C2942l.class.getConstructor(Context.class).newInstance(context);
                        z14 = true;
                    } catch (Exception e9) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e9);
                    }
                } else if (i14 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (Build.VERSION.SDK_INT >= 34) {
                        C3969b.m20220a(surfaceView);
                    }
                    this.f18381q = surfaceView;
                } else {
                    try {
                        int i25 = C2778x.f11702o;
                        this.f18381q = (View) C2778x.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e10) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e10);
                    }
                }
                this.f18381q.setLayoutParams(layoutParams);
                this.f18381q.setOnClickListener(viewOnClickListenerC3970c);
                this.f18381q.setClickable(false);
                aspectRatioFrameLayout.addView(this.f18381q, 0);
                c3968a = null;
            } else {
                this.f18381q = new TextureView(context);
            }
            z14 = false;
            this.f18381q.setLayoutParams(layoutParams);
            this.f18381q.setOnClickListener(viewOnClickListenerC3970c);
            this.f18381q.setClickable(false);
            aspectRatioFrameLayout.addView(this.f18381q, 0);
            c3968a = null;
        }
        this.f18382r = z14;
        this.f18383s = Build.VERSION.SDK_INT == 34 ? new C3973f() : null;
        this.f18390z = (FrameLayout) findViewById(AbstractC1259x.f5016a);
        this.f18358A = (FrameLayout) findViewById(AbstractC1259x.f4996C);
        this.f18384t = (ImageView) findViewById(AbstractC1259x.f5036u);
        this.f18367J = i15;
        try {
            cls = ExoPlayer.class;
            ImageOutput imageOutput = ImageOutput.f17951a;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new InvocationHandler() { // from class: J1.i
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method2, Object[] objArr) {
                    return PlayerView.m20188b(this.f4964a, obj, method2, objArr);
                }
            });
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.f18360C = cls;
        this.f18361D = method;
        this.f18362E = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(AbstractC1259x.f5017b);
        this.f18385u = imageView2;
        this.f18366I = (!z13 || i17 == 0 || imageView2 == null) ? 0 : i17;
        if (i12 != 0) {
            this.f18368K = AbstractC0274b.m1182e(getContext(), i12);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(AbstractC1259x.f5011R);
        this.f18386v = subtitleView;
        if (subtitleView != null) {
            subtitleView.m20229d();
            subtitleView.m20230e();
        }
        View viewFindViewById2 = findViewById(AbstractC1259x.f5021f);
        this.f18387w = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.f18369L = i11;
        TextView textView = (TextView) findViewById(AbstractC1259x.f5029n);
        this.f18388x = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(AbstractC1259x.f5025j);
        View viewFindViewById3 = findViewById(AbstractC1259x.f5026k);
        if (playerControlView != null) {
            this.f18389y = playerControlView;
            i18 = 0;
        } else if (viewFindViewById3 != null) {
            i18 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f18389y = playerControlView2;
            playerControlView2.setId(AbstractC1259x.f5025j);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i18 = 0;
            this.f18389y = null;
        }
        PlayerControlView playerControlView3 = this.f18389y;
        this.f18373P = playerControlView3 != null ? i9 : i18;
        this.f18376S = z9;
        this.f18374Q = z10;
        this.f18375R = z11;
        this.f18364G = (!z8 || playerControlView3 == null) ? i18 : 1;
        if (playerControlView3 != null) {
            playerControlView3.m20125f0();
            this.f18389y.m20122Y(this.f18378n);
        }
        if (z8) {
            setClickable(true);
        }
        m20183X();
    }

    @Deprecated
    public void setControllerVisibilityListener(PlayerControlView.InterfaceC3967m interfaceC3967m) {
        AbstractC1315o.m5662p(this.f18389y);
        PlayerControlView.InterfaceC3967m interfaceC3967m2 = this.f18365H;
        if (interfaceC3967m2 == interfaceC3967m) {
            return;
        }
        if (interfaceC3967m2 != null) {
            this.f18389y.m20129s0(interfaceC3967m2);
        }
        this.f18365H = interfaceC3967m;
        if (interfaceC3967m != null) {
            this.f18389y.m20122Y(interfaceC3967m);
            setControllerVisibilityListener((InterfaceC3971d) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerView$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C3973f {

        /* JADX INFO: renamed from: a */
        SurfaceSyncGroup f18394a;

        private C3973f() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m20221a(C3973f c3973f, SurfaceView surfaceView, Runnable runnable) {
            c3973f.getClass();
            AttachedSurfaceControl rootSurfaceControl = surfaceView.getRootSurfaceControl();
            if (rootSurfaceControl == null) {
                return;
            }
            SurfaceSyncGroup surfaceSyncGroupM5425a = AbstractC1248m.m5425a("exo-sync-b-334901521");
            c3973f.f18394a = surfaceSyncGroupM5425a;
            AbstractC1315o.m5667u(surfaceSyncGroupM5425a.add(rootSurfaceControl, new Runnable() { // from class: androidx.media3.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.C3973f.m20222b();
                }
            }));
            runnable.run();
            rootSurfaceControl.applyTransactionOnDraw(AbstractC1249n.m5426a());
        }

        /* JADX INFO: renamed from: c */
        public void m20223c() {
            SurfaceSyncGroup surfaceSyncGroup = this.f18394a;
            if (surfaceSyncGroup != null) {
                surfaceSyncGroup.markSyncReady();
                this.f18394a = null;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m20224d(Handler handler, final SurfaceView surfaceView, final Runnable runnable) {
            handler.post(new Runnable() { // from class: androidx.media3.ui.w
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerView.C3973f.m20221a(this.f18494n, surfaceView, runnable);
                }
            });
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m20222b() {
        }
    }
}
