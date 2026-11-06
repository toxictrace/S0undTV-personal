package androidx.media3.p245ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.util.concurrent.AbstractC5568e;
import com.google.common.util.concurrent.InterfaceC5567d;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.joda.time.DateTimeConstants;
import p001A0.C0005c;
import p010B0.AbstractC0119J;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p045F.AbstractC0446k;
import p073I0.ExecutorC1075j0;
import p083J1.AbstractC1231A;
import p083J1.AbstractC1232B;
import p083J1.AbstractC1233C;
import p083J1.AbstractC1234D;
import p083J1.AbstractC1254s;
import p083J1.AbstractC1256u;
import p083J1.AbstractC1257v;
import p083J1.AbstractC1258w;
import p083J1.AbstractC1259x;
import p083J1.AbstractC1260y;
import p083J1.AbstractC1261z;
import p083J1.C1240e;
import p083J1.InterfaceC1235E;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p463y0.AbstractC7844B;
import p463y0.AbstractC7850H;
import p463y0.AbstractC7853K;
import p463y0.AbstractC7856N;
import p463y0.C7843A;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7851I;
import p463y0.C7857O;
import p463y0.C7858P;
import p463y0.C7859Q;
import p463y0.C7860S;
import p463y0.C7864W;
import p463y0.C7883r;
import p463y0.C7889x;
import p463y0.InterfaceC7852J;
import p463y0.InterfaceC7865X;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* JADX INFO: renamed from: V0 */
    private static final float[] f18249V0;

    /* JADX INFO: renamed from: A */
    private final C3959e f18250A;

    /* JADX INFO: renamed from: A0 */
    private final Drawable f18251A0;

    /* JADX INFO: renamed from: B */
    private final C3964j f18252B;

    /* JADX INFO: renamed from: B0 */
    private final String f18253B0;

    /* JADX INFO: renamed from: C */
    private final C3956b f18254C;

    /* JADX INFO: renamed from: C0 */
    private final String f18255C0;

    /* JADX INFO: renamed from: D */
    private final InterfaceC1235E f18256D;

    /* JADX INFO: renamed from: D0 */
    private InterfaceC7852J f18257D0;

    /* JADX INFO: renamed from: E */
    private final PopupWindow f18258E;

    /* JADX INFO: renamed from: E0 */
    private InterfaceC3958d f18259E0;

    /* JADX INFO: renamed from: F */
    private final int f18260F;

    /* JADX INFO: renamed from: F0 */
    private boolean f18261F0;

    /* JADX INFO: renamed from: G */
    private final ImageView f18262G;

    /* JADX INFO: renamed from: G0 */
    private boolean f18263G0;

    /* JADX INFO: renamed from: H */
    private final ImageView f18264H;

    /* JADX INFO: renamed from: H0 */
    private boolean f18265H0;

    /* JADX INFO: renamed from: I */
    private final ImageView f18266I;

    /* JADX INFO: renamed from: I0 */
    private boolean f18267I0;

    /* JADX INFO: renamed from: J */
    private final View f18268J;

    /* JADX INFO: renamed from: J0 */
    private boolean f18269J0;

    /* JADX INFO: renamed from: K */
    private final View f18270K;

    /* JADX INFO: renamed from: K0 */
    private boolean f18271K0;

    /* JADX INFO: renamed from: L */
    private final TextView f18272L;

    /* JADX INFO: renamed from: L0 */
    private int f18273L0;

    /* JADX INFO: renamed from: M */
    private final TextView f18274M;

    /* JADX INFO: renamed from: M0 */
    private boolean f18275M0;

    /* JADX INFO: renamed from: N */
    private final ImageView f18276N;

    /* JADX INFO: renamed from: N0 */
    private int f18277N0;

    /* JADX INFO: renamed from: O */
    private final ImageView f18278O;

    /* JADX INFO: renamed from: O0 */
    private int f18279O0;

    /* JADX INFO: renamed from: P */
    private final ImageView f18280P;

    /* JADX INFO: renamed from: P0 */
    private long[] f18281P0;

    /* JADX INFO: renamed from: Q */
    private final ImageView f18282Q;

    /* JADX INFO: renamed from: Q0 */
    private boolean[] f18283Q0;

    /* JADX INFO: renamed from: R */
    private final ImageView f18284R;

    /* JADX INFO: renamed from: R0 */
    private long[] f18285R0;

    /* JADX INFO: renamed from: S */
    private final ImageView f18286S;

    /* JADX INFO: renamed from: S0 */
    private boolean[] f18287S0;

    /* JADX INFO: renamed from: T */
    private final View f18288T;

    /* JADX INFO: renamed from: T0 */
    private long f18289T0;

    /* JADX INFO: renamed from: U */
    private final View f18290U;

    /* JADX INFO: renamed from: U0 */
    private boolean f18291U0;

    /* JADX INFO: renamed from: V */
    private final View f18292V;

    /* JADX INFO: renamed from: W */
    private final TextView f18293W;

    /* JADX INFO: renamed from: a0 */
    private final TextView f18294a0;

    /* JADX INFO: renamed from: b0 */
    private final InterfaceC3953F f18295b0;

    /* JADX INFO: renamed from: c0 */
    private final StringBuilder f18296c0;

    /* JADX INFO: renamed from: d0 */
    private final Formatter f18297d0;

    /* JADX INFO: renamed from: e0 */
    private final AbstractC7856N.b f18298e0;

    /* JADX INFO: renamed from: f0 */
    private final AbstractC7856N.c f18299f0;

    /* JADX INFO: renamed from: g0 */
    private final Runnable f18300g0;

    /* JADX INFO: renamed from: h0 */
    private final Drawable f18301h0;

    /* JADX INFO: renamed from: i0 */
    private final Drawable f18302i0;

    /* JADX INFO: renamed from: j0 */
    private final Drawable f18303j0;

    /* JADX INFO: renamed from: k0 */
    private final Drawable f18304k0;

    /* JADX INFO: renamed from: l0 */
    private final Drawable f18305l0;

    /* JADX INFO: renamed from: m0 */
    private final String f18306m0;

    /* JADX INFO: renamed from: n */
    private final C3999v f18307n;

    /* JADX INFO: renamed from: n0 */
    private final String f18308n0;

    /* JADX INFO: renamed from: o */
    private final Resources f18309o;

    /* JADX INFO: renamed from: o0 */
    private final String f18310o0;

    /* JADX INFO: renamed from: p */
    private final Handler f18311p;

    /* JADX INFO: renamed from: p0 */
    private final Drawable f18312p0;

    /* JADX INFO: renamed from: q */
    private final ViewOnClickListenerC3957c f18313q;

    /* JADX INFO: renamed from: q0 */
    private final Drawable f18314q0;

    /* JADX INFO: renamed from: r */
    private final Class f18315r;

    /* JADX INFO: renamed from: r0 */
    private final float f18316r0;

    /* JADX INFO: renamed from: s */
    private final Method f18317s;

    /* JADX INFO: renamed from: s0 */
    private final float f18318s0;

    /* JADX INFO: renamed from: t */
    private final Method f18319t;

    /* JADX INFO: renamed from: t0 */
    private final String f18320t0;

    /* JADX INFO: renamed from: u */
    private final Class f18321u;

    /* JADX INFO: renamed from: u0 */
    private final String f18322u0;

    /* JADX INFO: renamed from: v */
    private final Method f18323v;

    /* JADX INFO: renamed from: v0 */
    private final Drawable f18324v0;

    /* JADX INFO: renamed from: w */
    private final Method f18325w;

    /* JADX INFO: renamed from: w0 */
    private final Drawable f18326w0;

    /* JADX INFO: renamed from: x */
    private final CopyOnWriteArrayList f18327x;

    /* JADX INFO: renamed from: x0 */
    private final String f18328x0;

    /* JADX INFO: renamed from: y */
    private final RecyclerView f18329y;

    /* JADX INFO: renamed from: y0 */
    private final String f18330y0;

    /* JADX INFO: renamed from: z */
    private final C3962h f18331z;

    /* JADX INFO: renamed from: z0 */
    private final Drawable f18332z0;

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3955a implements InterfaceC5567d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f18333a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f18334b;

        C3955a(View view, ViewGroup viewGroup) {
            this.f18333a = view;
            this.f18334b = viewGroup;
        }

        @Override // com.google.common.util.concurrent.InterfaceC5567d
        /* JADX INFO: renamed from: b */
        public void mo20134b(Throwable th) {
            this.f18333a.setVisibility(8);
        }

        @Override // com.google.common.util.concurrent.InterfaceC5567d
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo20133a(View view) {
            ViewGroup.LayoutParams layoutParams = this.f18333a.getLayoutParams();
            if (layoutParams == null) {
                throw new IllegalStateException("The media route button placeholder missing layout params.");
            }
            view.setId(AbstractC1259x.f5038w);
            view.setLayoutParams(layoutParams);
            int iIndexOfChild = this.f18334b.indexOfChild(this.f18333a);
            this.f18334b.removeView(this.f18333a);
            this.f18334b.addView(view, iIndexOfChild);
            view.setVisibility(0);
            PlayerControlView.this.f18307n.m20299V(view, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class C3956b extends AbstractC3966l {
        private C3956b() {
            super();
        }

        /* JADX INFO: renamed from: T */
        public static /* synthetic */ void m20136T(C3956b c3956b, View view) {
            if (PlayerControlView.this.f18257D0 == null || !PlayerControlView.this.f18257D0.mo36783X(29)) {
                return;
            }
            ((InterfaceC7852J) AbstractC0144e0.m396i(PlayerControlView.this.f18257D0)).mo19397r(PlayerControlView.this.f18257D0.mo19387h0().mo11230a().mo11255K(1).mo11263V(1, false).mo11254J());
            PlayerControlView.this.f18331z.m20155Q(1, PlayerControlView.this.getResources().getString(AbstractC1232B.f4882w));
            PlayerControlView.this.f18258E.dismiss();
        }

        /* JADX INFO: renamed from: U */
        private boolean m20137U(C7859Q c7859q) {
            for (int i8 = 0; i8 < this.f18356d.size(); i8++) {
                if (c7859q.f34596H.containsKey(((C3965k) this.f18356d.get(i8)).f18353a.m36929a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.p245ui.PlayerControlView.AbstractC3966l
        /* JADX INFO: renamed from: Q */
        public void mo20138Q(C3963i c3963i) {
            c3963i.f18350H.setText(AbstractC1232B.f4882w);
            c3963i.f18351I.setVisibility(m20137U(((InterfaceC7852J) AbstractC1315o.m5662p(PlayerControlView.this.f18257D0)).mo19387h0()) ? 4 : 0);
            c3963i.f18936n.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.C3956b.m20136T(this.f18430n, view);
                }
            });
        }

        @Override // androidx.media3.p245ui.PlayerControlView.AbstractC3966l
        /* JADX INFO: renamed from: S */
        public void mo20139S(String str) {
            PlayerControlView.this.f18331z.m20155Q(1, str);
        }

        /* JADX INFO: renamed from: V */
        public void m20140V(List list) {
            this.f18356d = list;
            C7859Q c7859qMo19387h0 = ((InterfaceC7852J) AbstractC1315o.m5662p(PlayerControlView.this.f18257D0)).mo19387h0();
            if (list.isEmpty()) {
                PlayerControlView.this.f18331z.m20155Q(1, PlayerControlView.this.getResources().getString(AbstractC1232B.f4883x));
                return;
            }
            if (!m20137U(c7859qMo19387h0)) {
                PlayerControlView.this.f18331z.m20155Q(1, PlayerControlView.this.getResources().getString(AbstractC1232B.f4882w));
                return;
            }
            for (int i8 = 0; i8 < list.size(); i8++) {
                C3965k c3965k = (C3965k) list.get(i8);
                if (c3965k.m20159a()) {
                    PlayerControlView.this.f18331z.m20155Q(1, c3965k.f18355c);
                    return;
                }
            }
        }

        /* synthetic */ C3956b(PlayerControlView playerControlView, C3955a c3955a) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class ViewOnClickListenerC3957c implements InterfaceC7852J.d, InterfaceC3953F.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private ViewOnClickListenerC3957c() {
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

        @Override // androidx.media3.p245ui.InterfaceC3953F.a
        /* JADX INFO: renamed from: G */
        public void mo20030G(InterfaceC3953F interfaceC3953F, long j8) {
            PlayerControlView.this.f18271K0 = true;
            if (PlayerControlView.this.f18294a0 != null) {
                PlayerControlView.this.f18294a0.setText(AbstractC0144e0.m433u0(PlayerControlView.this.f18296c0, PlayerControlView.this.f18297d0, j8));
            }
            PlayerControlView.this.f18307n.m20296S();
            if (PlayerControlView.this.f18257D0 != null && PlayerControlView.this.f18275M0) {
                PlayerControlView playerControlView = PlayerControlView.this;
                if (playerControlView.m20095j0(playerControlView.f18257D0)) {
                    try {
                        ((Method) AbstractC1315o.m5662p(PlayerControlView.this.f18317s)).invoke(PlayerControlView.this.f18257D0, Boolean.TRUE);
                    } catch (IllegalAccessException | InvocationTargetException e9) {
                        throw new RuntimeException(e9);
                    }
                } else {
                    PlayerControlView playerControlView2 = PlayerControlView.this;
                    if (playerControlView2.m20093i0(playerControlView2.f18257D0)) {
                        try {
                            ((Method) AbstractC1315o.m5662p(PlayerControlView.this.f18323v)).invoke(PlayerControlView.this.f18257D0, Boolean.TRUE);
                        } catch (IllegalAccessException | InvocationTargetException e10) {
                            throw new RuntimeException(e10);
                        }
                    } else {
                        AbstractC0172u.m613h("PlayerControlView", "Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=" + ((InterfaceC7852J) AbstractC1315o.m5662p(PlayerControlView.this.f18257D0)).getClass());
                    }
                }
            }
            PlayerControlView playerControlView3 = PlayerControlView.this;
            if (playerControlView3.m20100m0(playerControlView3.f18257D0)) {
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.m20112u0(playerControlView4.f18257D0, j8);
            }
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
        public /* synthetic */ void mo212L(InterfaceC7852J.e eVar, InterfaceC7852J.e eVar2, int i8) {
            AbstractC7853K.m36833v(this, eVar, eVar2, i8);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void mo213M(int i8) {
            AbstractC7853K.m36827p(this, i8);
        }

        @Override // androidx.media3.p245ui.InterfaceC3953F.a
        /* JADX INFO: renamed from: N */
        public void mo20031N(InterfaceC3953F interfaceC3953F, long j8) {
            if (PlayerControlView.this.f18294a0 != null) {
                PlayerControlView.this.f18294a0.setText(AbstractC0144e0.m433u0(PlayerControlView.this.f18296c0, PlayerControlView.this.f18297d0, j8));
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            if (playerControlView.m20100m0(playerControlView.f18257D0)) {
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.m20112u0(playerControlView2.f18257D0, j8);
            }
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ void mo214Q(boolean z8) {
            AbstractC7853K.m36836y(this, z8);
        }

        @Override // androidx.media3.p245ui.InterfaceC3953F.a
        /* JADX INFO: renamed from: R */
        public void mo20032R(InterfaceC3953F interfaceC3953F, long j8, boolean z8) {
            PlayerControlView.this.f18271K0 = false;
            if (PlayerControlView.this.f18257D0 != null) {
                if (!z8) {
                    PlayerControlView playerControlView = PlayerControlView.this;
                    playerControlView.m20112u0(playerControlView.f18257D0, j8);
                }
                PlayerControlView playerControlView2 = PlayerControlView.this;
                if (playerControlView2.m20095j0(playerControlView2.f18257D0)) {
                    try {
                        ((Method) AbstractC1315o.m5662p(PlayerControlView.this.f18317s)).invoke(PlayerControlView.this.f18257D0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e9) {
                        throw new RuntimeException(e9);
                    }
                } else {
                    PlayerControlView playerControlView3 = PlayerControlView.this;
                    if (playerControlView3.m20093i0(playerControlView3.f18257D0)) {
                        try {
                            ((Method) AbstractC1315o.m5662p(PlayerControlView.this.f18323v)).invoke(PlayerControlView.this.f18257D0, Boolean.FALSE);
                        } catch (IllegalAccessException | InvocationTargetException e10) {
                            throw new RuntimeException(e10);
                        }
                    }
                }
            }
            PlayerControlView.this.f18307n.m20297T();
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
        public void mo217X(InterfaceC7852J interfaceC7852J, InterfaceC7852J.c cVar) {
            if (cVar.m36804a(4, 5, 13)) {
                PlayerControlView.this.m20048D0();
            }
            if (cVar.m36804a(4, 5, 7, 13)) {
                PlayerControlView.this.m20052F0();
            }
            if (cVar.m36804a(8, 13)) {
                PlayerControlView.this.m20054G0();
            }
            if (cVar.m36804a(9, 13)) {
                PlayerControlView.this.m20062K0();
            }
            if (cVar.m36804a(8, 9, 11, 0, 16, 17, 13)) {
                PlayerControlView.this.m20046C0();
            }
            if (cVar.m36804a(11, 0, 13)) {
                PlayerControlView.this.m20064L0();
            }
            if (cVar.m36804a(12, 13)) {
                PlayerControlView.this.m20050E0();
            }
            if (cVar.m36804a(2, 13)) {
                PlayerControlView.this.m20066M0();
            }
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
        public /* synthetic */ void mo220a(C7864W c7864w) {
            AbstractC7853K.m36810E(this, c7864w);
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
        public /* synthetic */ void mo224e0(C7860S c7860s) {
            AbstractC7853K.m36809D(this, c7860s);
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
        public /* synthetic */ void mo227h0() {
            AbstractC7853K.m36834w(this);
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
            InterfaceC7852J interfaceC7852J = PlayerControlView.this.f18257D0;
            if (interfaceC7852J == null) {
                return;
            }
            PlayerControlView.this.f18307n.m20297T();
            if (PlayerControlView.this.f18264H == view) {
                if (interfaceC7852J.mo36783X(9)) {
                    interfaceC7852J.mo36789j0();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f18262G == view) {
                if (interfaceC7852J.mo36783X(7)) {
                    interfaceC7852J.mo36780H();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f18268J == view) {
                if (interfaceC7852J.mo19366Q() == 4 || !interfaceC7852J.mo36783X(12)) {
                    return;
                }
                interfaceC7852J.mo36791k0();
                return;
            }
            if (PlayerControlView.this.f18270K == view) {
                if (interfaceC7852J.mo36783X(11)) {
                    interfaceC7852J.mo36792m0();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f18266I == view) {
                AbstractC0144e0.m327D0(interfaceC7852J, PlayerControlView.this.f18267I0);
                return;
            }
            if (PlayerControlView.this.f18276N == view) {
                if (interfaceC7852J.mo36783X(15)) {
                    interfaceC7852J.mo19373Y(AbstractC0119J.m191a(interfaceC7852J.mo19378c0(), PlayerControlView.this.f18279O0));
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f18278O == view) {
                if (interfaceC7852J.mo36783X(14)) {
                    interfaceC7852J.mo19396q(!interfaceC7852J.mo19386g0());
                    return;
                }
                return;
            }
            if (PlayerControlView.this.f18288T == view) {
                PlayerControlView.this.f18307n.m20296S();
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.m20081b0(playerControlView.f18331z, PlayerControlView.this.f18288T);
                return;
            }
            if (PlayerControlView.this.f18290U == view) {
                PlayerControlView.this.f18307n.m20296S();
                PlayerControlView playerControlView2 = PlayerControlView.this;
                playerControlView2.m20081b0(playerControlView2.f18250A, PlayerControlView.this.f18290U);
            } else if (PlayerControlView.this.f18292V == view) {
                PlayerControlView.this.f18307n.m20296S();
                PlayerControlView playerControlView3 = PlayerControlView.this;
                playerControlView3.m20081b0(playerControlView3.f18254C, PlayerControlView.this.f18292V);
            } else if (PlayerControlView.this.f18282Q == view) {
                PlayerControlView.this.f18307n.m20296S();
                PlayerControlView playerControlView4 = PlayerControlView.this;
                playerControlView4.m20081b0(playerControlView4.f18252B, PlayerControlView.this.f18282Q);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (PlayerControlView.this.f18291U0) {
                PlayerControlView.this.f18307n.m20297T();
            }
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: p0 */
        public /* synthetic */ void mo231p0(boolean z8, int i8) {
            AbstractC7853K.m36825n(this, z8, i8);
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
        public /* synthetic */ void mo234t0(int i8, int i9) {
            AbstractC7853K.m36806A(this, i8, i9);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: u */
        public /* synthetic */ void mo235u(C0005c c0005c) {
            AbstractC7853K.m36814c(this, c0005c);
        }

        @Override // p463y0.InterfaceC7852J.d
        /* JADX INFO: renamed from: v0 */
        public /* synthetic */ void mo236v0(boolean z8) {
            AbstractC7853K.m36820i(this, z8);
        }

        /* synthetic */ ViewOnClickListenerC3957c(PlayerControlView playerControlView, C3955a c3955a) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3958d {
        /* JADX INFO: renamed from: G */
        void mo20141G(boolean z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class C3959e extends RecyclerView.AbstractC4083h {

        /* JADX INFO: renamed from: d */
        private final String[] f18338d;

        /* JADX INFO: renamed from: e */
        private final float[] f18339e;

        /* JADX INFO: renamed from: f */
        private int f18340f;

        public C3959e(String[] strArr, float[] fArr) {
            this.f18338d = strArr;
            this.f18339e = fArr;
        }

        /* JADX INFO: renamed from: N */
        public static /* synthetic */ void m20142N(C3959e c3959e, int i8, View view) {
            if (i8 != c3959e.f18340f) {
                PlayerControlView.this.setPlaybackSpeed(c3959e.f18339e[i8]);
            }
            PlayerControlView.this.f18258E.dismiss();
        }

        /* JADX INFO: renamed from: O */
        public String m20143O() {
            return this.f18338d[this.f18340f];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void mo5148C(C3963i c3963i, final int i8) {
            String[] strArr = this.f18338d;
            if (i8 < strArr.length) {
                c3963i.f18350H.setText(strArr[i8]);
            }
            if (i8 == this.f18340f) {
                c3963i.f18936n.setSelected(true);
                c3963i.f18351I.setVisibility(0);
            } else {
                c3963i.f18936n.setSelected(false);
                c3963i.f18351I.setVisibility(4);
            }
            c3963i.f18936n.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.C3959e.m20142N(this.f18431n, i8, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public C3963i mo5149E(ViewGroup viewGroup, int i8) {
            return new C3963i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(AbstractC1261z.f5049f, viewGroup, false));
        }

        /* JADX INFO: renamed from: R */
        public void m20146R(float f9) {
            int i8 = 0;
            float f10 = Float.MAX_VALUE;
            int i9 = 0;
            while (true) {
                float[] fArr = this.f18339e;
                if (i8 >= fArr.length) {
                    this.f18340f = i9;
                    return;
                }
                float fAbs = Math.abs(f9 - fArr[i8]);
                if (fAbs < f10) {
                    i9 = i8;
                    f10 = fAbs;
                }
                i8++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: m */
        public int mo5153m() {
            return this.f18338d.length;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3960f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class C3961g extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        private final TextView f18342H;

        /* JADX INFO: renamed from: I */
        private final TextView f18343I;

        /* JADX INFO: renamed from: J */
        private final ImageView f18344J;

        public C3961g(View view) {
            super(view);
            if (Build.VERSION.SDK_INT < 26) {
                view.setFocusable(true);
            }
            this.f18342H = (TextView) view.findViewById(AbstractC1259x.f5037v);
            this.f18343I = (TextView) view.findViewById(AbstractC1259x.f5009P);
            this.f18344J = (ImageView) view.findViewById(AbstractC1259x.f5035t);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    PlayerControlView.C3961g c3961g = this.f18433n;
                    PlayerControlView.this.m20108r0(c3961g.m21032l());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3962h extends RecyclerView.AbstractC4083h {

        /* JADX INFO: renamed from: d */
        private final String[] f18346d;

        /* JADX INFO: renamed from: e */
        private final String[] f18347e;

        /* JADX INFO: renamed from: f */
        private final Drawable[] f18348f;

        public C3962h(String[] strArr, Drawable[] drawableArr) {
            this.f18346d = strArr;
            this.f18347e = new String[strArr.length];
            this.f18348f = drawableArr;
        }

        /* JADX INFO: renamed from: R */
        private boolean m20151R(int i8) {
            if (PlayerControlView.this.f18257D0 == null) {
                return false;
            }
            if (i8 == 0) {
                return PlayerControlView.this.f18257D0.mo36783X(13);
            }
            if (i8 != 1) {
                return true;
            }
            return PlayerControlView.this.f18257D0.mo36783X(30) && PlayerControlView.this.f18257D0.mo36783X(29);
        }

        /* JADX INFO: renamed from: N */
        public boolean m20152N() {
            return m20151R(1) || m20151R(0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public void mo5148C(C3961g c3961g, int i8) {
            if (m20151R(i8)) {
                c3961g.f18936n.setLayoutParams(new RecyclerView.C4093r(-1, -2));
            } else {
                c3961g.f18936n.setLayoutParams(new RecyclerView.C4093r(0, 0));
            }
            c3961g.f18342H.setText(this.f18346d[i8]);
            if (this.f18347e[i8] == null) {
                c3961g.f18343I.setVisibility(8);
            } else {
                c3961g.f18343I.setText(this.f18347e[i8]);
            }
            if (this.f18348f[i8] == null) {
                c3961g.f18344J.setVisibility(8);
            } else {
                c3961g.f18344J.setImageDrawable(this.f18348f[i8]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public C3961g mo5149E(ViewGroup viewGroup, int i8) {
            return PlayerControlView.this.new C3961g(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(AbstractC1261z.f5048e, viewGroup, false));
        }

        /* JADX INFO: renamed from: Q */
        public void m20155Q(int i8, String str) {
            this.f18347e[i8] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: m */
        public int mo5153m() {
            return this.f18346d.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: n */
        public long mo18362n(int i8) {
            return i8;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C3963i extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        public final TextView f18350H;

        /* JADX INFO: renamed from: I */
        public final View f18351I;

        public C3963i(View view) {
            super(view);
            if (Build.VERSION.SDK_INT < 26) {
                view.setFocusable(true);
            }
            this.f18350H = (TextView) view.findViewById(AbstractC1259x.f5012S);
            this.f18351I = view.findViewById(AbstractC1259x.f5023h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class C3964j extends AbstractC3966l {
        private C3964j() {
            super();
        }

        /* JADX INFO: renamed from: T */
        public static /* synthetic */ void m20156T(C3964j c3964j, View view) {
            if (PlayerControlView.this.f18257D0 == null || !PlayerControlView.this.f18257D0.mo36783X(29)) {
                return;
            }
            PlayerControlView.this.f18257D0.mo19397r(PlayerControlView.this.f18257D0.mo19387h0().mo11230a().mo11255K(3).mo11257P(-3).mo11260S(null).mo11262U(0).mo11254J());
            PlayerControlView.this.f18258E.dismiss();
        }

        @Override // androidx.media3.p245ui.PlayerControlView.AbstractC3966l, androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void mo5148C(C3963i c3963i, int i8) {
            super.mo5148C(c3963i, i8);
            if (i8 > 0) {
                c3963i.f18351I.setVisibility(((C3965k) this.f18356d.get(i8 + (-1))).m20159a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.p245ui.PlayerControlView.AbstractC3966l
        /* JADX INFO: renamed from: Q */
        public void mo20138Q(C3963i c3963i) {
            boolean z8;
            c3963i.f18350H.setText(AbstractC1232B.f4883x);
            int i8 = 0;
            while (true) {
                if (i8 >= this.f18356d.size()) {
                    z8 = true;
                    break;
                } else {
                    if (((C3965k) this.f18356d.get(i8)).m20159a()) {
                        z8 = false;
                        break;
                    }
                    i8++;
                }
            }
            c3963i.f18351I.setVisibility(z8 ? 0 : 4);
            c3963i.f18936n.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.C3964j.m20156T(this.f18434n, view);
                }
            });
        }

        /* JADX INFO: renamed from: U */
        public void m20158U(List list) {
            boolean z8 = false;
            for (int i8 = 0; i8 < list.size(); i8++) {
                if (((C3965k) list.get(i8)).m20159a()) {
                    z8 = true;
                    break;
                }
            }
            if (PlayerControlView.this.f18282Q != null) {
                ImageView imageView = PlayerControlView.this.f18282Q;
                PlayerControlView playerControlView = PlayerControlView.this;
                imageView.setImageDrawable(z8 ? playerControlView.f18324v0 : playerControlView.f18326w0);
                PlayerControlView.this.f18282Q.setContentDescription(z8 ? PlayerControlView.this.f18328x0 : PlayerControlView.this.f18330y0);
            }
            this.f18356d = list;
        }

        /* synthetic */ C3964j(PlayerControlView playerControlView, C3955a c3955a) {
            this();
        }

        @Override // androidx.media3.p245ui.PlayerControlView.AbstractC3966l
        /* JADX INFO: renamed from: S */
        public void mo20139S(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C3965k {

        /* JADX INFO: renamed from: a */
        public final C7860S.a f18353a;

        /* JADX INFO: renamed from: b */
        public final int f18354b;

        /* JADX INFO: renamed from: c */
        public final String f18355c;

        public C3965k(C7860S c7860s, int i8, int i9, String str) {
            this.f18353a = (C7860S.a) c7860s.m36924a().get(i8);
            this.f18354b = i9;
            this.f18355c = str;
        }

        /* JADX INFO: renamed from: a */
        public boolean m20159a() {
            return this.f18353a.m36935g(this.f18354b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    abstract class AbstractC3966l extends RecyclerView.AbstractC4083h {

        /* JADX INFO: renamed from: d */
        protected List f18356d = new ArrayList();

        protected AbstractC3966l() {
        }

        /* JADX INFO: renamed from: N */
        public static /* synthetic */ void m20160N(AbstractC3966l abstractC3966l, InterfaceC7852J interfaceC7852J, C7857O c7857o, C3965k c3965k, View view) {
            abstractC3966l.getClass();
            if (interfaceC7852J.mo36783X(29)) {
                interfaceC7852J.mo19397r(interfaceC7852J.mo19387h0().mo11230a().mo11259R(new C7858P(c7857o, AbstractC1451w.m6716C(Integer.valueOf(c3965k.f18354b)))).mo11263V(c3965k.f18353a.m36931c(), false).mo11254J());
                abstractC3966l.mo20139S(c3965k.f18355c);
                PlayerControlView.this.f18258E.dismiss();
            }
        }

        /* JADX INFO: renamed from: O */
        protected void m20161O() {
            this.f18356d = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: P */
        public void mo5148C(C3963i c3963i, int i8) {
            final InterfaceC7852J interfaceC7852J = PlayerControlView.this.f18257D0;
            if (interfaceC7852J == null) {
                return;
            }
            if (i8 == 0) {
                mo20138Q(c3963i);
                return;
            }
            final C3965k c3965k = (C3965k) this.f18356d.get(i8 - 1);
            final C7857O c7857oM36929a = c3965k.f18353a.m36929a();
            boolean z8 = interfaceC7852J.mo19387h0().f34596H.get(c7857oM36929a) != null && c3965k.m20159a();
            c3963i.f18350H.setText(c3965k.f18355c);
            c3963i.f18351I.setVisibility(z8 ? 0 : 4);
            c3963i.f18936n.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerControlView.AbstractC3966l.m20160N(this.f18435n, interfaceC7852J, c7857oM36929a, c3965k, view);
                }
            });
        }

        /* JADX INFO: renamed from: Q */
        protected abstract void mo20138Q(C3963i c3963i);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public C3963i mo5149E(ViewGroup viewGroup, int i8) {
            return new C3963i(LayoutInflater.from(PlayerControlView.this.getContext()).inflate(AbstractC1261z.f5049f, viewGroup, false));
        }

        /* JADX INFO: renamed from: S */
        protected abstract void mo20139S(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: m */
        public int mo5153m() {
            if (this.f18356d.isEmpty()) {
                return 0;
            }
            return this.f18356d.size() + 1;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.PlayerControlView$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3967m {
        /* JADX INFO: renamed from: N */
        void mo20163N(int i8);
    }

    static {
        AbstractC7844B.m36654b("media3.ui");
        f18249V0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: A0 */
    private static void m20043A0(View view, boolean z8) {
        if (view == null) {
            return;
        }
        if (z8) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public void m20046C0() {
        boolean zMo36783X;
        boolean zMo36783X2;
        boolean zMo36783X3;
        boolean zMo36783X4;
        boolean zMo36783X5;
        if (m20127n0() && this.f18263G0) {
            InterfaceC7852J interfaceC7852J = this.f18257D0;
            if (interfaceC7852J != null) {
                zMo36783X = (this.f18265H0 && m20078Z(interfaceC7852J, this.f18299f0)) ? interfaceC7852J.mo36783X(10) : interfaceC7852J.mo36783X(5);
                zMo36783X3 = interfaceC7852J.mo36783X(7);
                zMo36783X4 = interfaceC7852J.mo36783X(11);
                zMo36783X5 = interfaceC7852J.mo36783X(12);
                zMo36783X2 = interfaceC7852J.mo36783X(9);
            } else {
                zMo36783X = false;
                zMo36783X2 = false;
                zMo36783X3 = false;
                zMo36783X4 = false;
                zMo36783X5 = false;
            }
            if (zMo36783X4) {
                m20056H0();
            }
            if (zMo36783X5) {
                m20118y0();
            }
            m20116x0(zMo36783X3, this.f18262G);
            m20116x0(zMo36783X4, this.f18270K);
            m20116x0(zMo36783X5, this.f18268J);
            m20116x0(zMo36783X2, this.f18264H);
            InterfaceC3953F interfaceC3953F = this.f18295b0;
            if (interfaceC3953F != null) {
                interfaceC3953F.setEnabled(zMo36783X);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public void m20048D0() {
        if (m20127n0() && this.f18263G0 && this.f18266I != null) {
            boolean zM425r1 = AbstractC0144e0.m425r1(this.f18257D0, this.f18267I0);
            Drawable drawable = zM425r1 ? this.f18301h0 : this.f18302i0;
            int i8 = zM425r1 ? AbstractC1232B.f4866g : AbstractC1232B.f4865f;
            this.f18266I.setImageDrawable(drawable);
            this.f18266I.setContentDescription(this.f18309o.getString(i8));
            m20116x0(AbstractC0144e0.m422q1(this.f18257D0), this.f18266I);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public void m20050E0() {
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        if (interfaceC7852J == null) {
            return;
        }
        this.f18250A.m20146R(interfaceC7852J.mo19382e().f34455a);
        this.f18331z.m20155Q(0, this.f18250A.m20143O());
        m20058I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public void m20052F0() {
        long jMo19361L;
        long jMo19388i0;
        if (m20127n0() && this.f18263G0) {
            InterfaceC7852J interfaceC7852J = this.f18257D0;
            if (interfaceC7852J == null || !interfaceC7852J.mo36783X(16)) {
                jMo19361L = 0;
                jMo19388i0 = 0;
            } else {
                jMo19361L = this.f18289T0 + interfaceC7852J.mo19361L();
                jMo19388i0 = this.f18289T0 + interfaceC7852J.mo19388i0();
            }
            TextView textView = this.f18294a0;
            if (textView != null && !this.f18271K0) {
                textView.setText(AbstractC0144e0.m433u0(this.f18296c0, this.f18297d0, jMo19361L));
            }
            InterfaceC3953F interfaceC3953F = this.f18295b0;
            if (interfaceC3953F != null) {
                interfaceC3953F.setPosition(jMo19361L);
                InterfaceC3953F interfaceC3953F2 = this.f18295b0;
                if (m20100m0(interfaceC7852J)) {
                    jMo19388i0 = jMo19361L;
                }
                interfaceC3953F2.setBufferedPosition(jMo19388i0);
            }
            removeCallbacks(this.f18300g0);
            int iMo19366Q = interfaceC7852J == null ? 1 : interfaceC7852J.mo19366Q();
            if (interfaceC7852J == null || !interfaceC7852J.isPlaying()) {
                if (iMo19366Q == 4 || iMo19366Q == 1) {
                    return;
                }
                postDelayed(this.f18300g0, 1000L);
                return;
            }
            InterfaceC3953F interfaceC3953F3 = this.f18295b0;
            long jMin = Math.min(interfaceC3953F3 != null ? interfaceC3953F3.getPreferredUpdateDelay() : 1000L, 1000 - (jMo19361L % 1000));
            float f9 = interfaceC7852J.mo19382e().f34455a;
            postDelayed(this.f18300g0, AbstractC0144e0.m420q(f9 > 0.0f ? (long) (jMin / f9) : 1000L, this.f18277N0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public void m20054G0() {
        ImageView imageView;
        if (m20127n0() && this.f18263G0 && (imageView = this.f18276N) != null) {
            if (this.f18279O0 == 0) {
                m20116x0(false, imageView);
                return;
            }
            InterfaceC7852J interfaceC7852J = this.f18257D0;
            if (interfaceC7852J == null || !interfaceC7852J.mo36783X(15)) {
                m20116x0(false, this.f18276N);
                this.f18276N.setImageDrawable(this.f18303j0);
                this.f18276N.setContentDescription(this.f18306m0);
                return;
            }
            m20116x0(true, this.f18276N);
            int iMo19378c0 = interfaceC7852J.mo19378c0();
            if (iMo19378c0 == 0) {
                this.f18276N.setImageDrawable(this.f18303j0);
                this.f18276N.setContentDescription(this.f18306m0);
            } else if (iMo19378c0 == 1) {
                this.f18276N.setImageDrawable(this.f18304k0);
                this.f18276N.setContentDescription(this.f18308n0);
            } else {
                if (iMo19378c0 != 2) {
                    return;
                }
                this.f18276N.setImageDrawable(this.f18305l0);
                this.f18276N.setContentDescription(this.f18310o0);
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m20056H0() {
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        int iMo19395o0 = (int) ((interfaceC7852J != null ? interfaceC7852J.mo19395o0() : 5000L) / 1000);
        TextView textView = this.f18274M;
        if (textView != null) {
            textView.setText(String.valueOf(iMo19395o0));
        }
        View view = this.f18270K;
        if (view != null) {
            view.setContentDescription(this.f18309o.getQuantityString(AbstractC1231A.f4854b, iMo19395o0, Integer.valueOf(iMo19395o0)));
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m20058I0() {
        m20116x0(this.f18331z.m20152N(), this.f18288T);
    }

    /* JADX INFO: renamed from: J0 */
    private void m20060J0() {
        this.f18329y.measure(0, 0);
        this.f18258E.setWidth(Math.min(this.f18329y.getMeasuredWidth(), getWidth() - (this.f18260F * 2)));
        this.f18258E.setHeight(Math.min(getHeight() - (this.f18260F * 2), this.f18329y.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public void m20062K0() {
        ImageView imageView;
        if (m20127n0() && this.f18263G0 && (imageView = this.f18278O) != null) {
            InterfaceC7852J interfaceC7852J = this.f18257D0;
            if (!this.f18307n.m20289B(imageView)) {
                m20116x0(false, this.f18278O);
                return;
            }
            if (interfaceC7852J == null || !interfaceC7852J.mo36783X(14)) {
                m20116x0(false, this.f18278O);
                this.f18278O.setImageDrawable(this.f18314q0);
                this.f18278O.setContentDescription(this.f18322u0);
            } else {
                m20116x0(true, this.f18278O);
                this.f18278O.setImageDrawable(interfaceC7852J.mo19386g0() ? this.f18312p0 : this.f18314q0);
                this.f18278O.setContentDescription(interfaceC7852J.mo19386g0() ? this.f18320t0 : this.f18322u0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: L0 */
    public void m20064L0() {
        int i8;
        long jM365W0;
        AbstractC7856N.c cVar;
        long j8;
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        if (interfaceC7852J == null) {
            return;
        }
        boolean z8 = true;
        this.f18269J0 = this.f18265H0 && m20078Z(interfaceC7852J, this.f18299f0);
        long j9 = 0;
        this.f18289T0 = 0L;
        AbstractC7856N abstractC7856NMo19383e0 = interfaceC7852J.mo36783X(17) ? interfaceC7852J.mo19383e0() : AbstractC7856N.f34488a;
        long j10 = -9223372036854775807L;
        if (!abstractC7856NMo19383e0.m36846q()) {
            int iMo19371W = interfaceC7852J.mo19371W();
            boolean z9 = this.f18269J0;
            int i9 = z9 ? 0 : iMo19371W;
            int iMo9640p = z9 ? abstractC7856NMo19383e0.mo9640p() - 1 : iMo19371W;
            i8 = 0;
            long j11 = 0;
            while (i9 <= iMo9640p) {
                if (i9 == iMo19371W) {
                    this.f18289T0 = AbstractC0144e0.m323B1(j11);
                }
                abstractC7856NMo19383e0.m36845n(i9, this.f18299f0);
                AbstractC7856N.c cVar2 = this.f18299f0;
                boolean z10 = z8;
                long j12 = j9;
                if (cVar2.f34534m == j10) {
                    AbstractC1315o.m5667u(this.f18269J0 ^ z10);
                    break;
                }
                int i10 = cVar2.f34535n;
                while (true) {
                    cVar = this.f18299f0;
                    if (i10 <= cVar.f34536o) {
                        abstractC7856NMo19383e0.m36842f(i10, this.f18298e0);
                        int iM36863p = this.f18298e0.m36863p();
                        int iM36850c = this.f18298e0.m36850c();
                        while (iM36863p < iM36850c) {
                            long jM36853f = this.f18298e0.m36853f(iM36863p);
                            if (jM36853f == Long.MIN_VALUE) {
                                j8 = j10;
                                long j13 = this.f18298e0.f34502d;
                                if (j13 != j8) {
                                    jM36853f = j13;
                                }
                                iM36863p++;
                                j10 = j8;
                            } else {
                                j8 = j10;
                            }
                            long jM36862o = jM36853f + this.f18298e0.m36862o();
                            if (jM36862o >= j12) {
                                long[] jArr = this.f18281P0;
                                if (i8 == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.f18281P0 = Arrays.copyOf(jArr, (int) length);
                                    this.f18283Q0 = Arrays.copyOf(this.f18283Q0, (int) length);
                                }
                                this.f18281P0[i8] = AbstractC0144e0.m323B1(j11 + jM36862o);
                                this.f18283Q0[i8] = this.f18298e0.m36864q(iM36863p);
                                i8++;
                            }
                            iM36863p++;
                            j10 = j8;
                        }
                        i10++;
                    }
                }
                j11 += cVar.f34534m;
                i9++;
                z8 = z10;
                j9 = j12;
            }
            jM365W0 = j11;
        } else if (interfaceC7852J.mo36783X(16)) {
            long jMo36796u = interfaceC7852J.mo36796u();
            if (jMo36796u != -9223372036854775807L) {
                jM365W0 = AbstractC0144e0.m365W0(jMo36796u);
                i8 = 0;
            } else {
                i8 = 0;
                jM365W0 = 0;
            }
        } else {
            i8 = 0;
            jM365W0 = 0;
        }
        long jM323B1 = AbstractC0144e0.m323B1(jM365W0);
        TextView textView = this.f18293W;
        if (textView != null) {
            textView.setText(AbstractC0144e0.m433u0(this.f18296c0, this.f18297d0, jM323B1));
        }
        InterfaceC3953F interfaceC3953F = this.f18295b0;
        if (interfaceC3953F != null) {
            interfaceC3953F.setDuration(jM323B1);
            int length2 = this.f18285R0.length;
            int i11 = i8 + length2;
            long[] jArr2 = this.f18281P0;
            if (i11 > jArr2.length) {
                this.f18281P0 = Arrays.copyOf(jArr2, i11);
                this.f18283Q0 = Arrays.copyOf(this.f18283Q0, i11);
            }
            System.arraycopy(this.f18285R0, 0, this.f18281P0, i8, length2);
            System.arraycopy(this.f18287S0, 0, this.f18283Q0, i8, length2);
            this.f18295b0.mo20019b(this.f18281P0, this.f18283Q0, i11);
        }
        m20052F0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public void m20066M0() {
        m20089g0();
        m20116x0(this.f18252B.mo5153m() > 0, this.f18282Q);
        m20058I0();
    }

    /* JADX INFO: renamed from: Z */
    private static boolean m20078Z(InterfaceC7852J interfaceC7852J, AbstractC7856N.c cVar) {
        AbstractC7856N abstractC7856NMo19383e0;
        int iMo9640p;
        if (!interfaceC7852J.mo36783X(17) || (iMo9640p = (abstractC7856NMo19383e0 = interfaceC7852J.mo19383e0()).mo9640p()) <= 1 || iMo9640p > 100) {
            return false;
        }
        for (int i8 = 0; i8 < iMo9640p; i8++) {
            if (abstractC7856NMo19383e0.m36845n(i8, cVar).f34534m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public void m20081b0(RecyclerView.AbstractC4083h abstractC4083h, View view) {
        this.f18329y.setAdapter(abstractC4083h);
        m20060J0();
        this.f18291U0 = false;
        this.f18258E.dismiss();
        this.f18291U0 = true;
        this.f18258E.showAsDropDown(view, (getWidth() - this.f18258E.getWidth()) - this.f18260F, (-this.f18258E.getHeight()) - this.f18260F);
    }

    /* JADX INFO: renamed from: c0 */
    private AbstractC1451w m20083c0(C7860S c7860s, int i8) {
        AbstractC1451w.a aVar = new AbstractC1451w.a();
        AbstractC1451w abstractC1451wM36924a = c7860s.m36924a();
        for (int i9 = 0; i9 < abstractC1451wM36924a.size(); i9++) {
            C7860S.a aVar2 = (C7860S.a) abstractC1451wM36924a.get(i9);
            if (aVar2.m36931c() == i8) {
                for (int i10 = 0; i10 < aVar2.f34676a; i10++) {
                    if (aVar2.m36936h(i10)) {
                        C7889x c7889xM36930b = aVar2.m36930b(i10);
                        if ((c7889xM36930b.f34881e & 2) == 0) {
                            aVar.mo6354a(new C3965k(c7860s, i9, i10, this.f18256D.mo5412a(c7889xM36930b)));
                        }
                    }
                }
            }
        }
        return aVar.m6738k();
    }

    /* JADX INFO: renamed from: d0 */
    private static int m20085d0(TypedArray typedArray, int i8) {
        return typedArray.getInt(AbstractC1234D.f4892F, i8);
    }

    /* JADX INFO: renamed from: g0 */
    private void m20089g0() {
        this.f18252B.m20161O();
        this.f18254C.m20161O();
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        if (interfaceC7852J != null && interfaceC7852J.mo36783X(30) && this.f18257D0.mo36783X(29)) {
            C7860S c7860sMo19368S = this.f18257D0.mo19368S();
            this.f18254C.m20140V(m20083c0(c7860sMo19368S, 1));
            if (this.f18307n.m20289B(this.f18282Q)) {
                this.f18252B.m20158U(m20083c0(c7860sMo19368S, 3));
            } else {
                this.f18252B.m20158U(AbstractC1451w.m6715B());
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    private static void m20091h0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public boolean m20093i0(InterfaceC7852J interfaceC7852J) {
        Class cls;
        return (interfaceC7852J == null || (cls = this.f18321u) == null || !cls.isAssignableFrom(interfaceC7852J.getClass())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public boolean m20095j0(InterfaceC7852J interfaceC7852J) {
        Class cls;
        return (interfaceC7852J == null || (cls = this.f18315r) == null || !cls.isAssignableFrom(interfaceC7852J.getClass())) ? false : true;
    }

    /* JADX INFO: renamed from: l0 */
    private static boolean m20098l0(int i8) {
        return i8 == 90 || i8 == 89 || i8 == 85 || i8 == 79 || i8 == 126 || i8 == 127 || i8 == 87 || i8 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public boolean m20100m0(InterfaceC7852J interfaceC7852J) {
        try {
            if (m20095j0(interfaceC7852J) && ((Boolean) AbstractC1315o.m5662p(((Method) AbstractC1315o.m5662p(this.f18319t)).invoke(interfaceC7852J, null))).booleanValue()) {
                return true;
            }
            return m20093i0(interfaceC7852J) && ((Boolean) AbstractC1315o.m5662p(((Method) AbstractC1315o.m5662p(this.f18325w)).invoke(interfaceC7852J, null))).booleanValue();
        } catch (IllegalAccessException e9) {
            e = e9;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e10) {
            e = e10;
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public void m20104p0(View view) {
        m20121B0(!this.f18261F0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public void m20106q0(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = i11 - i9;
        int i17 = i15 - i13;
        if (!(i10 - i8 == i14 - i12 && i16 == i17) && this.f18258E.isShowing()) {
            m20060J0();
            this.f18258E.update(view, (getWidth() - this.f18258E.getWidth()) - this.f18260F, (-this.f18258E.getHeight()) - this.f18260F, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public void m20108r0(int i8) {
        if (i8 == 0) {
            m20081b0(this.f18250A, (View) AbstractC1315o.m5662p(this.f18288T));
        } else if (i8 == 1) {
            m20081b0(this.f18254C, (View) AbstractC1315o.m5662p(this.f18288T));
        } else {
            this.f18258E.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f9) {
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        if (interfaceC7852J == null || !interfaceC7852J.mo36783X(13)) {
            return;
        }
        InterfaceC7852J interfaceC7852J2 = this.f18257D0;
        interfaceC7852J2.mo19380d(interfaceC7852J2.mo19382e().m36776b(f9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public void m20112u0(InterfaceC7852J interfaceC7852J, long j8) {
        if (this.f18269J0) {
            if (interfaceC7852J.mo36783X(17) && interfaceC7852J.mo36783X(10)) {
                AbstractC7856N abstractC7856NMo19383e0 = interfaceC7852J.mo19383e0();
                int iMo9640p = abstractC7856NMo19383e0.mo9640p();
                int i8 = 0;
                while (true) {
                    long jM36871d = abstractC7856NMo19383e0.m36845n(i8, this.f18299f0).m36871d();
                    if (j8 < jM36871d) {
                        break;
                    }
                    if (i8 == iMo9640p - 1) {
                        j8 = jM36871d;
                        break;
                    } else {
                        j8 -= jM36871d;
                        i8++;
                    }
                }
                interfaceC7852J.mo36790k(i8, j8);
            }
        } else if (interfaceC7852J.mo36783X(5)) {
            interfaceC7852J.mo36779F(j8);
        }
        m20052F0();
    }

    /* JADX INFO: renamed from: x0 */
    private void m20116x0(boolean z8, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z8);
        view.setAlpha(z8 ? this.f18316r0 : this.f18318s0);
    }

    /* JADX INFO: renamed from: y0 */
    private void m20118y0() {
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        int iMo19360K = (int) ((interfaceC7852J != null ? interfaceC7852J.mo19360K() : 15000L) / 1000);
        TextView textView = this.f18272L;
        if (textView != null) {
            textView.setText(String.valueOf(iMo19360K));
        }
        View view = this.f18268J;
        if (view != null) {
            view.setContentDescription(this.f18309o.getQuantityString(AbstractC1231A.f4853a, iMo19360K, Integer.valueOf(iMo19360K)));
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m20120z0(ImageView imageView, boolean z8) {
        if (imageView == null) {
            return;
        }
        if (z8) {
            imageView.setImageDrawable(this.f18332z0);
            imageView.setContentDescription(this.f18253B0);
        } else {
            imageView.setImageDrawable(this.f18251A0);
            imageView.setContentDescription(this.f18255C0);
        }
    }

    /* JADX INFO: renamed from: B0 */
    public void m20121B0(boolean z8) {
        if (this.f18261F0 == z8) {
            return;
        }
        this.f18261F0 = z8;
        m20120z0(this.f18284R, z8);
        m20120z0(this.f18286S, z8);
        InterfaceC3958d interfaceC3958d = this.f18259E0;
        if (interfaceC3958d != null) {
            interfaceC3958d.mo20141G(z8);
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m20122Y(InterfaceC3967m interfaceC3967m) {
        AbstractC1315o.m5662p(interfaceC3967m);
        this.f18327x.add(interfaceC3967m);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m20123a0(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        if (interfaceC7852J == null || !m20098l0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (interfaceC7852J.mo19366Q() == 4 || !interfaceC7852J.mo36783X(12)) {
                return true;
            }
            interfaceC7852J.mo36791k0();
            return true;
        }
        if (keyCode == 89 && interfaceC7852J.mo36783X(11)) {
            interfaceC7852J.mo36792m0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            AbstractC0144e0.m327D0(interfaceC7852J, this.f18267I0);
            return true;
        }
        if (keyCode == 87) {
            if (!interfaceC7852J.mo36783X(9)) {
                return true;
            }
            interfaceC7852J.mo36789j0();
            return true;
        }
        if (keyCode == 88) {
            if (!interfaceC7852J.mo36783X(7)) {
                return true;
            }
            interfaceC7852J.mo36780H();
            return true;
        }
        if (keyCode == 126) {
            AbstractC0144e0.m325C0(interfaceC7852J);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        AbstractC0144e0.m322B0(interfaceC7852J);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m20123a0(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: e0 */
    public void m20124e0() {
        this.f18307n.m20290D();
    }

    /* JADX INFO: renamed from: f0 */
    public void m20125f0() {
        this.f18307n.m20291G();
    }

    public InterfaceC7852J getPlayer() {
        return this.f18257D0;
    }

    public int getRepeatToggleModes() {
        return this.f18279O0;
    }

    public boolean getShowShuffleButton() {
        return this.f18307n.m20289B(this.f18278O);
    }

    public boolean getShowSubtitleButton() {
        return this.f18307n.m20289B(this.f18282Q);
    }

    public int getShowTimeoutMs() {
        return this.f18273L0;
    }

    public boolean getShowVrButton() {
        return this.f18307n.m20289B(this.f18280P);
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m20126k0() {
        return this.f18307n.m20292J();
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m20127n0() {
        return getVisibility() == 0;
    }

    /* JADX INFO: renamed from: o0 */
    void m20128o0() {
        Iterator it = this.f18327x.iterator();
        while (it.hasNext()) {
            ((InterfaceC3967m) it.next()).mo20163N(getVisibility());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18307n.m20293L();
        this.f18263G0 = true;
        if (m20126k0()) {
            this.f18307n.m20297T();
        }
        m20132w0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18307n.m20294M();
        this.f18263G0 = false;
        removeCallbacks(this.f18300g0);
        this.f18307n.m20296S();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        this.f18307n.m20295N(z8, i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: s0 */
    public void m20129s0(InterfaceC3967m interfaceC3967m) {
        this.f18327x.remove(interfaceC3967m);
    }

    public void setAnimationEnabled(boolean z8) {
        this.f18307n.m20298U(z8);
    }

    public void setMediaRouteButtonViewProvider(InterfaceC7865X interfaceC7865X) {
        View viewFindViewById = findViewById(AbstractC1259x.f5038w);
        if (viewFindViewById == null) {
            throw new IllegalStateException("The media route button placeholder is missing.");
        }
        if (interfaceC7865X == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
        if (viewGroup == null) {
            throw new IllegalStateException("The media route button placeholder has no parent view.");
        }
        InterfaceFutureC5571h interfaceFutureC5571hM36938a = interfaceC7865X.m36938a(viewGroup);
        C3955a c3955a = new C3955a(viewFindViewById, viewGroup);
        Handler handler = this.f18311p;
        Objects.requireNonNull(handler);
        AbstractC5568e.m27764a(interfaceFutureC5571hM36938a, c3955a, new ExecutorC1075j0(handler));
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC3958d interfaceC3958d) {
        this.f18259E0 = interfaceC3958d;
        m20043A0(this.f18284R, interfaceC3958d != null);
        m20043A0(this.f18286S, interfaceC3958d != null);
    }

    public void setPlayer(InterfaceC7852J interfaceC7852J) {
        AbstractC1315o.m5667u(Looper.myLooper() == Looper.getMainLooper());
        AbstractC1315o.m5650d(interfaceC7852J == null || interfaceC7852J.mo19385f0() == Looper.getMainLooper());
        InterfaceC7852J interfaceC7852J2 = this.f18257D0;
        if (interfaceC7852J2 == interfaceC7852J) {
            return;
        }
        if (interfaceC7852J2 != null) {
            interfaceC7852J2.mo19362M(this.f18313q);
        }
        this.f18257D0 = interfaceC7852J;
        if (interfaceC7852J != null) {
            interfaceC7852J.mo19399t(this.f18313q);
        }
        m20132w0();
    }

    public void setRepeatToggleModes(int i8) {
        this.f18279O0 = i8;
        InterfaceC7852J interfaceC7852J = this.f18257D0;
        if (interfaceC7852J != null && interfaceC7852J.mo36783X(15)) {
            int iMo19378c0 = this.f18257D0.mo19378c0();
            if (i8 == 0 && iMo19378c0 != 0) {
                this.f18257D0.mo19373Y(0);
            } else if (i8 == 1 && iMo19378c0 == 2) {
                this.f18257D0.mo19373Y(1);
            } else if (i8 == 2 && iMo19378c0 == 1) {
                this.f18257D0.mo19373Y(2);
            }
        }
        this.f18307n.m20299V(this.f18276N, i8 != 0);
        m20054G0();
    }

    public void setShowFastForwardButton(boolean z8) {
        this.f18307n.m20299V(this.f18268J, z8);
        m20046C0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z8) {
        this.f18265H0 = z8;
        m20064L0();
    }

    public void setShowNextButton(boolean z8) {
        this.f18307n.m20299V(this.f18264H, z8);
        m20046C0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z8) {
        this.f18267I0 = z8;
        m20048D0();
    }

    public void setShowPreviousButton(boolean z8) {
        this.f18307n.m20299V(this.f18262G, z8);
        m20046C0();
    }

    public void setShowRewindButton(boolean z8) {
        this.f18307n.m20299V(this.f18270K, z8);
        m20046C0();
    }

    public void setShowShuffleButton(boolean z8) {
        this.f18307n.m20299V(this.f18278O, z8);
        m20062K0();
    }

    public void setShowSubtitleButton(boolean z8) {
        this.f18307n.m20299V(this.f18282Q, z8);
    }

    public void setShowTimeoutMs(int i8) {
        this.f18273L0 = i8;
        if (m20126k0()) {
            this.f18307n.m20297T();
        }
    }

    public void setShowVrButton(boolean z8) {
        this.f18307n.m20299V(this.f18280P, z8);
    }

    public void setTimeBarMinUpdateInterval(int i8) {
        this.f18277N0 = AbstractC0144e0.m417p(i8, 16, DateTimeConstants.MILLIS_PER_SECOND);
    }

    public void setTimeBarScrubbingEnabled(boolean z8) {
        this.f18275M0 = z8;
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f18280P;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            m20116x0(onClickListener != null, this.f18280P);
        }
    }

    /* JADX INFO: renamed from: t0 */
    void m20130t0() {
        ImageView imageView = this.f18266I;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void m20131v0() {
        this.f18307n.m20300Y();
    }

    /* JADX INFO: renamed from: w0 */
    void m20132w0() {
        m20048D0();
        m20046C0();
        m20054G0();
        m20062K0();
        m20066M0();
        m20050E0();
        m20064L0();
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:101:0x048d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0499  */
    /* JADX WARN: Code duplicated, block: B:105:0x0603  */
    /* JADX WARN: Code duplicated, block: B:106:0x0605  */
    /* JADX WARN: Code duplicated, block: B:47:0x028c  */
    /* JADX WARN: Code duplicated, block: B:50:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:56:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x0312 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0314  */
    /* JADX WARN: Code duplicated, block: B:62:0x0365  */
    /* JADX WARN: Code duplicated, block: B:65:0x0387  */
    /* JADX WARN: Code duplicated, block: B:68:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:71:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:74:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x03fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0407  */
    /* JADX WARN: Code duplicated, block: B:83:0x040f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0426  */
    /* JADX WARN: Code duplicated, block: B:87:0x0432 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0434  */
    /* JADX WARN: Code duplicated, block: B:89:0x043c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0444  */
    /* JADX WARN: Code duplicated, block: B:95:0x0455  */
    /* JADX WARN: Code duplicated, block: B:98:0x0466  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.media3.ui.F] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.view.View, android.view.ViewGroup, android.widget.TextView, androidx.media3.ui.PlayerControlView$a] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    public PlayerControlView(Context context, AttributeSet attributeSet, int i8, AttributeSet attributeSet2) throws Throwable {
        final PlayerControlView playerControlView;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i23;
        int i24;
        boolean z15;
        String str;
        Method method;
        Method method2;
        boolean z16;
        Method method3;
        Method method4;
        Class<?> cls;
        Method method5;
        ImageView imageView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        InterfaceC3953F interfaceC3953F;
        View viewFindViewById4;
        ImageView imageView2;
        final PlayerControlView playerControlView2;
        Context context2;
        Method r9;
        InterfaceC3953F interfaceC3953F2;
        Resources resources;
        ImageView imageView3;
        ImageView imageView4;
        ImageView imageView5;
        Typeface typefaceM2066f;
        ImageView imageView6;
        TextView textView;
        View view;
        ImageView imageView7;
        TextView textView2;
        View view2;
        ImageView imageView8;
        ImageView imageView9;
        ImageView imageView10;
        boolean z17;
        boolean z18;
        boolean z19;
        super(context, attributeSet, i8);
        Class<?> cls2 = Boolean.TYPE;
        int i25 = AbstractC1261z.f5045b;
        int i26 = AbstractC1257v.f4980g;
        int i27 = AbstractC1257v.f4979f;
        int i28 = AbstractC1257v.f4978e;
        int i29 = AbstractC1257v.f4987n;
        int i30 = AbstractC1257v.f4981h;
        int i31 = AbstractC1257v.f4988o;
        int i32 = AbstractC1257v.f4977d;
        int i33 = AbstractC1257v.f4976c;
        int i34 = AbstractC1257v.f4983j;
        int i35 = AbstractC1257v.f4984k;
        int i36 = AbstractC1257v.f4982i;
        String str2 = "isScrubbingModeEnabled";
        int i37 = AbstractC1257v.f4986m;
        int i38 = AbstractC1257v.f4985l;
        int i39 = AbstractC1257v.f4991r;
        int resourceId = AbstractC1257v.f4990q;
        int i40 = AbstractC1257v.f4992s;
        this.f18267I0 = true;
        this.f18273L0 = 5000;
        this.f18279O0 = 0;
        this.f18277N0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, AbstractC1234D.f4943s, i8, 0);
            try {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4945u, i25);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4887A, i26);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4950z, i27);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4949y, i28);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4946v, i29);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4888B, i30);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4893G, i31);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4948x, i32);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4947w, i33);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4890D, i34);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4891E, i35);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4889C, i36);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4903Q, i37);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4902P, i38);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4905S, i39);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4904R, resourceId);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1234D.f4908V, i40);
                playerControlView = this;
                try {
                    playerControlView.f18273L0 = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4900N, playerControlView.f18273L0);
                    playerControlView.f18279O0 = m20085d0(typedArrayObtainStyledAttributes, playerControlView.f18279O0);
                    boolean z20 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4897K, true);
                    boolean z21 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4894H, true);
                    z12 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4896J, true);
                    boolean z22 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4895I, true);
                    boolean z23 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4898L, false);
                    boolean z24 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4899M, false);
                    boolean z25 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4901O, false);
                    playerControlView.f18275M0 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4907U, false);
                    playerControlView.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4906T, playerControlView.f18277N0));
                    boolean z26 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1234D.f4944t, true);
                    typedArrayObtainStyledAttributes.recycle();
                    z15 = z26;
                    i24 = resourceId11;
                    i14 = resourceId5;
                    i15 = resourceId9;
                    i16 = resourceId6;
                    i17 = resourceId10;
                    i18 = resourceId7;
                    i19 = resourceId8;
                    z13 = z20;
                    z10 = z23;
                    z14 = z21;
                    z11 = z22;
                    i11 = resourceId12;
                    i12 = resourceId4;
                    i13 = resourceId3;
                    i10 = resourceId2;
                    z8 = z25;
                    i22 = resourceId13;
                    i20 = resourceId16;
                    i9 = resourceId15;
                    i23 = resourceId17;
                    z9 = z24;
                    i21 = resourceId14;
                } catch (Throwable th) {
                    th = th;
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            playerControlView = this;
            i9 = i38;
            i10 = i25;
            i11 = i35;
            i12 = i27;
            i13 = i26;
            i14 = i28;
            i15 = i32;
            i16 = i29;
            i17 = i33;
            i18 = i30;
            i19 = i31;
            i20 = i39;
            i21 = i37;
            i22 = i36;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = true;
            z12 = true;
            z13 = true;
            z14 = true;
            i23 = i40;
            i24 = i34;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i10, playerControlView);
        playerControlView.setDescendantFocusability(262144);
        playerControlView.f18313q = new ViewOnClickListenerC3957c(playerControlView, null);
        playerControlView.f18327x = new CopyOnWriteArrayList();
        playerControlView.f18298e0 = new AbstractC7856N.b();
        playerControlView.f18299f0 = new AbstractC7856N.c();
        StringBuilder sb = new StringBuilder();
        playerControlView.f18296c0 = sb;
        int i41 = i23;
        playerControlView.f18297d0 = new Formatter(sb, Locale.getDefault());
        playerControlView.f18281P0 = new long[0];
        playerControlView.f18283Q0 = new boolean[0];
        playerControlView.f18285R0 = new long[0];
        playerControlView.f18287S0 = new boolean[0];
        playerControlView.f18300g0 = new Runnable() { // from class: J1.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f4961n.m20052F0();
            }
        };
        try {
            str = "setScrubbingModeEnabled";
            try {
                method = ExoPlayer.class.getMethod(str, cls2);
                str2 = str2;
                try {
                    method2 = ExoPlayer.class.getMethod(str2, null);
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    method2 = null;
                }
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                method = null;
                method2 = null;
                Method method6 = method;
                playerControlView.f18315r = ExoPlayer.class;
                playerControlView.f18317s = method6;
                playerControlView.f18319t = method2;
                cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
                z16 = true;
                Class<?>[] clsArr = new Class[1];
                try {
                    clsArr[0] = cls2;
                    method4 = cls.getMethod(str, clsArr);
                    method3 = null;
                    try {
                        method5 = cls.getMethod(str2, null);
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                        method5 = method3;
                    }
                } catch (ClassNotFoundException | NoSuchMethodException unused4) {
                    method3 = null;
                    method4 = null;
                    method5 = method3;
                    playerControlView.f18321u = cls;
                    playerControlView.f18323v = method4;
                    playerControlView.f18325w = method5;
                    playerControlView.f18293W = (TextView) playerControlView.findViewById(AbstractC1259x.f5028m);
                    playerControlView.f18294a0 = (TextView) playerControlView.findViewById(AbstractC1259x.f4999F);
                    imageView = (ImageView) playerControlView.findViewById(AbstractC1259x.f5010Q);
                    playerControlView.f18282Q = imageView;
                    if (imageView != null) {
                        imageView.setOnClickListener(playerControlView.f18313q);
                    }
                    ImageView imageView11 = (ImageView) playerControlView.findViewById(AbstractC1259x.f5034s);
                    playerControlView.f18284R = imageView11;
                    m20091h0(imageView11, new View.OnClickListener() { // from class: J1.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.f4962n.m20104p0(view3);
                        }
                    });
                    ImageView imageView12 = (ImageView) playerControlView.findViewById(AbstractC1259x.f5040y);
                    playerControlView.f18286S = imageView12;
                    m20091h0(imageView12, new View.OnClickListener() { // from class: J1.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            this.f4962n.m20104p0(view3);
                        }
                    });
                    viewFindViewById = playerControlView.findViewById(AbstractC1259x.f5006M);
                    playerControlView.f18288T = viewFindViewById;
                    if (viewFindViewById != null) {
                        viewFindViewById.setOnClickListener(playerControlView.f18313q);
                    }
                    viewFindViewById2 = playerControlView.findViewById(AbstractC1259x.f4998E);
                    playerControlView.f18290U = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setOnClickListener(playerControlView.f18313q);
                    }
                    viewFindViewById3 = playerControlView.findViewById(AbstractC1259x.f5018c);
                    playerControlView.f18292V = viewFindViewById3;
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setOnClickListener(playerControlView.f18313q);
                    }
                    interfaceC3953F = (InterfaceC3953F) playerControlView.findViewById(AbstractC1259x.f5001H);
                    viewFindViewById4 = playerControlView.findViewById(AbstractC1259x.f5002I);
                    if (interfaceC3953F != null) {
                        playerControlView.f18295b0 = interfaceC3953F;
                        imageView2 = imageView;
                        playerControlView2 = playerControlView;
                        context2 = context;
                        r9 = method3;
                    } else if (viewFindViewById4 != null) {
                        imageView2 = imageView;
                        playerControlView2 = this;
                        r9 = method3;
                        context2 = context;
                        DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, AbstractC1233C.f4886a);
                        defaultTimeBar.setId(AbstractC1259x.f5001H);
                        defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
                        ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
                        int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
                        viewGroup.removeView(viewFindViewById4);
                        viewGroup.addView(defaultTimeBar, iIndexOfChild);
                        playerControlView2.f18295b0 = defaultTimeBar;
                    } else {
                        imageView2 = imageView;
                        playerControlView2 = playerControlView;
                        context2 = context;
                        Method r10 = method3;
                        playerControlView2.f18295b0 = r10;
                        r9 = r10;
                    }
                    interfaceC3953F2 = playerControlView2.f18295b0;
                    if (interfaceC3953F2 != null) {
                        interfaceC3953F2.mo20018a(playerControlView2.f18313q);
                    }
                    playerControlView2.f18311p = AbstractC0144e0.m318A();
                    resources = context2.getResources();
                    playerControlView2.f18309o = resources;
                    imageView3 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f4997D);
                    playerControlView2.f18266I = imageView3;
                    if (imageView3 != null) {
                        imageView3.setOnClickListener(playerControlView2.f18313q);
                    }
                    imageView4 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5000G);
                    playerControlView2.f18262G = imageView4;
                    if (imageView4 != null) {
                        imageView4.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i18));
                        imageView4.setOnClickListener(playerControlView2.f18313q);
                    }
                    imageView5 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5041z);
                    playerControlView2.f18264H = imageView5;
                    if (imageView5 != null) {
                        imageView5.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i14));
                        imageView5.setOnClickListener(playerControlView2.f18313q);
                    }
                    typefaceM2066f = AbstractC0446k.m2066f(context2, AbstractC1258w.f4993a);
                    imageView6 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5004K);
                    textView = (TextView) playerControlView2.findViewById(AbstractC1259x.f5005L);
                    if (imageView6 != null) {
                        imageView6.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i19));
                        playerControlView2.f18270K = imageView6;
                        playerControlView2.f18274M = r9;
                    } else if (textView != null) {
                        textView.setTypeface(typefaceM2066f);
                        playerControlView2.f18274M = textView;
                        playerControlView2.f18270K = textView;
                    } else {
                        playerControlView2.f18274M = r9;
                        playerControlView2.f18270K = r9;
                    }
                    view = playerControlView2.f18270K;
                    if (view != null) {
                        view.setOnClickListener(playerControlView2.f18313q);
                    }
                    imageView7 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5032q);
                    textView2 = (TextView) playerControlView2.findViewById(AbstractC1259x.f5033r);
                    if (imageView7 != null) {
                        imageView7.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i16));
                        playerControlView2.f18268J = imageView7;
                        playerControlView2.f18272L = r9;
                    } else if (textView2 != null) {
                        textView2.setTypeface(typefaceM2066f);
                        playerControlView2.f18272L = textView2;
                        playerControlView2.f18268J = textView2;
                    } else {
                        playerControlView2.f18272L = r9;
                        playerControlView2.f18268J = r9;
                    }
                    view2 = playerControlView2.f18268J;
                    if (view2 != null) {
                        view2.setOnClickListener(playerControlView2.f18313q);
                    }
                    imageView8 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5003J);
                    playerControlView2.f18276N = imageView8;
                    if (imageView8 != null) {
                        imageView8.setOnClickListener(playerControlView2.f18313q);
                    }
                    imageView9 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5007N);
                    playerControlView2.f18278O = imageView9;
                    if (imageView9 != null) {
                        imageView9.setOnClickListener(playerControlView2.f18313q);
                    }
                    playerControlView2.f18316r0 = resources.getInteger(AbstractC1260y.f5043b) / 100.0f;
                    playerControlView2.f18318s0 = resources.getInteger(AbstractC1260y.f5042a) / 100.0f;
                    imageView10 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5015V);
                    playerControlView2.f18280P = imageView10;
                    if (imageView10 != null) {
                        imageView10.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i41));
                        z17 = false;
                        playerControlView2.m20116x0(false, imageView10);
                    } else {
                        z17 = false;
                    }
                    C3999v c3999v = new C3999v(playerControlView2);
                    playerControlView2.f18307n = c3999v;
                    c3999v.m20298U(z15);
                    String string = resources.getString(AbstractC1232B.f4867h);
                    Drawable drawableM379c0 = AbstractC0144e0.m379c0(context2, resources, AbstractC1257v.f4989p);
                    String[] strArr = {string, resources.getString(AbstractC1232B.f4884y)};
                    Drawable drawableM379c1 = AbstractC0144e0.m379c0(context2, resources, AbstractC1257v.f4975b);
                    z18 = z17;
                    Drawable[] drawableArr = new Drawable[2];
                    drawableArr[z18 ? 1 : 0] = drawableM379c0;
                    drawableArr[z16] = drawableM379c1;
                    C3962h c3962h = playerControlView2.new C3962h(strArr, drawableArr);
                    playerControlView2.f18331z = c3962h;
                    playerControlView2.f18260F = resources.getDimensionPixelSize(AbstractC1256u.f4970a);
                    RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(AbstractC1261z.f5047d, r9);
                    playerControlView2.f18329y = recyclerView;
                    recyclerView.setAdapter(c3962h);
                    recyclerView.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
                    boolean z27 = z16;
                    PopupWindow popupWindow = new PopupWindow(recyclerView, -2, -2, z27);
                    playerControlView2.f18258E = popupWindow;
                    popupWindow.setOnDismissListener(playerControlView2.f18313q);
                    playerControlView2.f18291U0 = z27;
                    playerControlView2.f18256D = new C1240e(playerControlView2.getResources());
                    playerControlView2.f18324v0 = AbstractC0144e0.m379c0(context2, resources, i20);
                    playerControlView2.f18326w0 = AbstractC0144e0.m379c0(context2, resources, resourceId);
                    playerControlView2.f18328x0 = resources.getString(AbstractC1232B.f4861b);
                    playerControlView2.f18330y0 = resources.getString(AbstractC1232B.f4860a);
                    playerControlView2.f18252B = new C3964j(playerControlView2, r9);
                    playerControlView2.f18254C = new C3956b(playerControlView2, r9);
                    playerControlView2.f18250A = playerControlView2.new C3959e(resources.getStringArray(AbstractC1254s.f4968a), f18249V0);
                    playerControlView2.f18301h0 = AbstractC0144e0.m379c0(context2, resources, i13);
                    playerControlView2.f18302i0 = AbstractC0144e0.m379c0(context2, resources, i12);
                    playerControlView2.f18332z0 = AbstractC0144e0.m379c0(context2, resources, i15);
                    playerControlView2.f18251A0 = AbstractC0144e0.m379c0(context2, resources, i17);
                    playerControlView2.f18303j0 = AbstractC0144e0.m379c0(context2, resources, i24);
                    playerControlView2.f18304k0 = AbstractC0144e0.m379c0(context2, resources, i11);
                    playerControlView2.f18305l0 = AbstractC0144e0.m379c0(context2, resources, i22);
                    playerControlView2.f18312p0 = AbstractC0144e0.m379c0(context2, resources, i21);
                    playerControlView2.f18314q0 = AbstractC0144e0.m379c0(context2, resources, i9);
                    playerControlView2.f18253B0 = resources.getString(AbstractC1232B.f4863d);
                    playerControlView2.f18255C0 = resources.getString(AbstractC1232B.f4862c);
                    playerControlView2.f18306m0 = resources.getString(AbstractC1232B.f4869j);
                    playerControlView2.f18308n0 = resources.getString(AbstractC1232B.f4870k);
                    playerControlView2.f18310o0 = resources.getString(AbstractC1232B.f4868i);
                    playerControlView2.f18320t0 = resources.getString(AbstractC1232B.f4873n);
                    playerControlView2.f18322u0 = resources.getString(AbstractC1232B.f4872m);
                    c3999v.m20299V((ViewGroup) playerControlView2.findViewById(AbstractC1259x.f5020e), true);
                    c3999v.m20299V(playerControlView2.f18268J, z14);
                    c3999v.m20299V(playerControlView2.f18270K, z13);
                    c3999v.m20299V(imageView4, z12);
                    c3999v.m20299V(imageView5, z11);
                    c3999v.m20299V(imageView9, z10);
                    c3999v.m20299V(imageView2, z9);
                    c3999v.m20299V(imageView10, z8);
                    if (playerControlView2.f18279O0 != 0) {
                        z19 = true;
                    } else {
                        z19 = z18 ? 1 : 0;
                    }
                    c3999v.m20299V(imageView8, z19);
                    playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: J1.h
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view3, int i42, int i43, int i44, int i45, int i46, int i47, int i48, int i49) {
                            this.f4963a.m20106q0(view3, i42, i43, i44, i45, i46, i47, i48, i49);
                        }
                    });
                }
                playerControlView.f18321u = cls;
                playerControlView.f18323v = method4;
                playerControlView.f18325w = method5;
                playerControlView.f18293W = (TextView) playerControlView.findViewById(AbstractC1259x.f5028m);
                playerControlView.f18294a0 = (TextView) playerControlView.findViewById(AbstractC1259x.f4999F);
                imageView = (ImageView) playerControlView.findViewById(AbstractC1259x.f5010Q);
                playerControlView.f18282Q = imageView;
                if (imageView != null) {
                    imageView.setOnClickListener(playerControlView.f18313q);
                }
                ImageView imageView13 = (ImageView) playerControlView.findViewById(AbstractC1259x.f5034s);
                playerControlView.f18284R = imageView13;
                m20091h0(imageView13, new View.OnClickListener() { // from class: J1.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.f4962n.m20104p0(view3);
                    }
                });
                ImageView imageView14 = (ImageView) playerControlView.findViewById(AbstractC1259x.f5040y);
                playerControlView.f18286S = imageView14;
                m20091h0(imageView14, new View.OnClickListener() { // from class: J1.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        this.f4962n.m20104p0(view3);
                    }
                });
                viewFindViewById = playerControlView.findViewById(AbstractC1259x.f5006M);
                playerControlView.f18288T = viewFindViewById;
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(playerControlView.f18313q);
                }
                viewFindViewById2 = playerControlView.findViewById(AbstractC1259x.f4998E);
                playerControlView.f18290U = viewFindViewById2;
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(playerControlView.f18313q);
                }
                viewFindViewById3 = playerControlView.findViewById(AbstractC1259x.f5018c);
                playerControlView.f18292V = viewFindViewById3;
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setOnClickListener(playerControlView.f18313q);
                }
                interfaceC3953F = (InterfaceC3953F) playerControlView.findViewById(AbstractC1259x.f5001H);
                viewFindViewById4 = playerControlView.findViewById(AbstractC1259x.f5002I);
                if (interfaceC3953F != null) {
                    playerControlView.f18295b0 = interfaceC3953F;
                    imageView2 = imageView;
                    playerControlView2 = playerControlView;
                    context2 = context;
                    r9 = method3;
                } else if (viewFindViewById4 != null) {
                    imageView2 = imageView;
                    playerControlView2 = this;
                    r9 = method3;
                    context2 = context;
                    DefaultTimeBar defaultTimeBar2 = new DefaultTimeBar(context2, null, 0, attributeSet2, AbstractC1233C.f4886a);
                    defaultTimeBar2.setId(AbstractC1259x.f5001H);
                    defaultTimeBar2.setLayoutParams(viewFindViewById4.getLayoutParams());
                    ViewGroup viewGroup2 = (ViewGroup) viewFindViewById4.getParent();
                    int iIndexOfChild2 = viewGroup2.indexOfChild(viewFindViewById4);
                    viewGroup2.removeView(viewFindViewById4);
                    viewGroup2.addView(defaultTimeBar2, iIndexOfChild2);
                    playerControlView2.f18295b0 = defaultTimeBar2;
                } else {
                    imageView2 = imageView;
                    playerControlView2 = playerControlView;
                    context2 = context;
                    Method r11 = method3;
                    playerControlView2.f18295b0 = r11;
                    r9 = r11;
                }
                interfaceC3953F2 = playerControlView2.f18295b0;
                if (interfaceC3953F2 != null) {
                    interfaceC3953F2.mo20018a(playerControlView2.f18313q);
                }
                playerControlView2.f18311p = AbstractC0144e0.m318A();
                resources = context2.getResources();
                playerControlView2.f18309o = resources;
                imageView3 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f4997D);
                playerControlView2.f18266I = imageView3;
                if (imageView3 != null) {
                    imageView3.setOnClickListener(playerControlView2.f18313q);
                }
                imageView4 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5000G);
                playerControlView2.f18262G = imageView4;
                if (imageView4 != null) {
                    imageView4.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i18));
                    imageView4.setOnClickListener(playerControlView2.f18313q);
                }
                imageView5 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5041z);
                playerControlView2.f18264H = imageView5;
                if (imageView5 != null) {
                    imageView5.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i14));
                    imageView5.setOnClickListener(playerControlView2.f18313q);
                }
                typefaceM2066f = AbstractC0446k.m2066f(context2, AbstractC1258w.f4993a);
                imageView6 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5004K);
                textView = (TextView) playerControlView2.findViewById(AbstractC1259x.f5005L);
                if (imageView6 != null) {
                    imageView6.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i19));
                    playerControlView2.f18270K = imageView6;
                    playerControlView2.f18274M = r9;
                } else if (textView != null) {
                    textView.setTypeface(typefaceM2066f);
                    playerControlView2.f18274M = textView;
                    playerControlView2.f18270K = textView;
                } else {
                    playerControlView2.f18274M = r9;
                    playerControlView2.f18270K = r9;
                }
                view = playerControlView2.f18270K;
                if (view != null) {
                    view.setOnClickListener(playerControlView2.f18313q);
                }
                imageView7 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5032q);
                textView2 = (TextView) playerControlView2.findViewById(AbstractC1259x.f5033r);
                if (imageView7 != null) {
                    imageView7.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i16));
                    playerControlView2.f18268J = imageView7;
                    playerControlView2.f18272L = r9;
                } else if (textView2 != null) {
                    textView2.setTypeface(typefaceM2066f);
                    playerControlView2.f18272L = textView2;
                    playerControlView2.f18268J = textView2;
                } else {
                    playerControlView2.f18272L = r9;
                    playerControlView2.f18268J = r9;
                }
                view2 = playerControlView2.f18268J;
                if (view2 != null) {
                    view2.setOnClickListener(playerControlView2.f18313q);
                }
                imageView8 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5003J);
                playerControlView2.f18276N = imageView8;
                if (imageView8 != null) {
                    imageView8.setOnClickListener(playerControlView2.f18313q);
                }
                imageView9 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5007N);
                playerControlView2.f18278O = imageView9;
                if (imageView9 != null) {
                    imageView9.setOnClickListener(playerControlView2.f18313q);
                }
                playerControlView2.f18316r0 = resources.getInteger(AbstractC1260y.f5043b) / 100.0f;
                playerControlView2.f18318s0 = resources.getInteger(AbstractC1260y.f5042a) / 100.0f;
                imageView10 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5015V);
                playerControlView2.f18280P = imageView10;
                if (imageView10 != null) {
                    imageView10.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i41));
                    z17 = false;
                    playerControlView2.m20116x0(false, imageView10);
                } else {
                    z17 = false;
                }
                C3999v c3999v2 = new C3999v(playerControlView2);
                playerControlView2.f18307n = c3999v2;
                c3999v2.m20298U(z15);
                String string2 = resources.getString(AbstractC1232B.f4867h);
                Drawable drawableM379c2 = AbstractC0144e0.m379c0(context2, resources, AbstractC1257v.f4989p);
                String[] strArr2 = {string2, resources.getString(AbstractC1232B.f4884y)};
                Drawable drawableM379c3 = AbstractC0144e0.m379c0(context2, resources, AbstractC1257v.f4975b);
                z18 = z17;
                Drawable[] drawableArr2 = new Drawable[2];
                drawableArr2[z18 ? 1 : 0] = drawableM379c2;
                drawableArr2[z16] = drawableM379c3;
                C3962h c3962h2 = playerControlView2.new C3962h(strArr2, drawableArr2);
                playerControlView2.f18331z = c3962h2;
                playerControlView2.f18260F = resources.getDimensionPixelSize(AbstractC1256u.f4970a);
                RecyclerView recyclerView2 = (RecyclerView) LayoutInflater.from(context2).inflate(AbstractC1261z.f5047d, r9);
                playerControlView2.f18329y = recyclerView2;
                recyclerView2.setAdapter(c3962h2);
                recyclerView2.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
                boolean z28 = z16;
                PopupWindow popupWindow2 = new PopupWindow(recyclerView2, -2, -2, z28);
                playerControlView2.f18258E = popupWindow2;
                popupWindow2.setOnDismissListener(playerControlView2.f18313q);
                playerControlView2.f18291U0 = z28;
                playerControlView2.f18256D = new C1240e(playerControlView2.getResources());
                playerControlView2.f18324v0 = AbstractC0144e0.m379c0(context2, resources, i20);
                playerControlView2.f18326w0 = AbstractC0144e0.m379c0(context2, resources, resourceId);
                playerControlView2.f18328x0 = resources.getString(AbstractC1232B.f4861b);
                playerControlView2.f18330y0 = resources.getString(AbstractC1232B.f4860a);
                playerControlView2.f18252B = new C3964j(playerControlView2, r9);
                playerControlView2.f18254C = new C3956b(playerControlView2, r9);
                playerControlView2.f18250A = playerControlView2.new C3959e(resources.getStringArray(AbstractC1254s.f4968a), f18249V0);
                playerControlView2.f18301h0 = AbstractC0144e0.m379c0(context2, resources, i13);
                playerControlView2.f18302i0 = AbstractC0144e0.m379c0(context2, resources, i12);
                playerControlView2.f18332z0 = AbstractC0144e0.m379c0(context2, resources, i15);
                playerControlView2.f18251A0 = AbstractC0144e0.m379c0(context2, resources, i17);
                playerControlView2.f18303j0 = AbstractC0144e0.m379c0(context2, resources, i24);
                playerControlView2.f18304k0 = AbstractC0144e0.m379c0(context2, resources, i11);
                playerControlView2.f18305l0 = AbstractC0144e0.m379c0(context2, resources, i22);
                playerControlView2.f18312p0 = AbstractC0144e0.m379c0(context2, resources, i21);
                playerControlView2.f18314q0 = AbstractC0144e0.m379c0(context2, resources, i9);
                playerControlView2.f18253B0 = resources.getString(AbstractC1232B.f4863d);
                playerControlView2.f18255C0 = resources.getString(AbstractC1232B.f4862c);
                playerControlView2.f18306m0 = resources.getString(AbstractC1232B.f4869j);
                playerControlView2.f18308n0 = resources.getString(AbstractC1232B.f4870k);
                playerControlView2.f18310o0 = resources.getString(AbstractC1232B.f4868i);
                playerControlView2.f18320t0 = resources.getString(AbstractC1232B.f4873n);
                playerControlView2.f18322u0 = resources.getString(AbstractC1232B.f4872m);
                c3999v2.m20299V((ViewGroup) playerControlView2.findViewById(AbstractC1259x.f5020e), true);
                c3999v2.m20299V(playerControlView2.f18268J, z14);
                c3999v2.m20299V(playerControlView2.f18270K, z13);
                c3999v2.m20299V(imageView4, z12);
                c3999v2.m20299V(imageView5, z11);
                c3999v2.m20299V(imageView9, z10);
                c3999v2.m20299V(imageView2, z9);
                c3999v2.m20299V(imageView10, z8);
                if (playerControlView2.f18279O0 != 0) {
                    z19 = true;
                } else {
                    z19 = z18 ? 1 : 0;
                }
                c3999v2.m20299V(imageView8, z19);
                playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: J1.h
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i42, int i43, int i44, int i45, int i46, int i47, int i48, int i49) {
                        this.f4963a.m20106q0(view3, i42, i43, i44, i45, i46, i47, i48, i49);
                    }
                });
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused5) {
            str = "setScrubbingModeEnabled";
        }
        Method method7 = method;
        playerControlView.f18315r = ExoPlayer.class;
        playerControlView.f18317s = method7;
        playerControlView.f18319t = method2;
        try {
            cls = Class.forName("androidx.media3.transformer.CompositionPlayer");
            z16 = true;
            try {
                Class<?>[] clsArr2 = new Class[1];
                clsArr2[0] = cls2;
                method4 = cls.getMethod(str, clsArr2);
                method3 = null;
                method5 = cls.getMethod(str2, null);
            } catch (ClassNotFoundException unused6) {
            } catch (NoSuchMethodException unused7) {
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused8) {
            z16 = true;
            method3 = null;
            method4 = null;
            cls = null;
        }
        playerControlView.f18321u = cls;
        playerControlView.f18323v = method4;
        playerControlView.f18325w = method5;
        playerControlView.f18293W = (TextView) playerControlView.findViewById(AbstractC1259x.f5028m);
        playerControlView.f18294a0 = (TextView) playerControlView.findViewById(AbstractC1259x.f4999F);
        imageView = (ImageView) playerControlView.findViewById(AbstractC1259x.f5010Q);
        playerControlView.f18282Q = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(playerControlView.f18313q);
        }
        ImageView imageView15 = (ImageView) playerControlView.findViewById(AbstractC1259x.f5034s);
        playerControlView.f18284R = imageView15;
        m20091h0(imageView15, new View.OnClickListener() { // from class: J1.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f4962n.m20104p0(view3);
            }
        });
        ImageView imageView16 = (ImageView) playerControlView.findViewById(AbstractC1259x.f5040y);
        playerControlView.f18286S = imageView16;
        m20091h0(imageView16, new View.OnClickListener() { // from class: J1.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f4962n.m20104p0(view3);
            }
        });
        viewFindViewById = playerControlView.findViewById(AbstractC1259x.f5006M);
        playerControlView.f18288T = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(playerControlView.f18313q);
        }
        viewFindViewById2 = playerControlView.findViewById(AbstractC1259x.f4998E);
        playerControlView.f18290U = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(playerControlView.f18313q);
        }
        viewFindViewById3 = playerControlView.findViewById(AbstractC1259x.f5018c);
        playerControlView.f18292V = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(playerControlView.f18313q);
        }
        interfaceC3953F = (InterfaceC3953F) playerControlView.findViewById(AbstractC1259x.f5001H);
        viewFindViewById4 = playerControlView.findViewById(AbstractC1259x.f5002I);
        if (interfaceC3953F != null) {
            playerControlView.f18295b0 = interfaceC3953F;
            imageView2 = imageView;
            playerControlView2 = playerControlView;
            context2 = context;
            r9 = method3;
        } else if (viewFindViewById4 != null) {
            imageView2 = imageView;
            playerControlView2 = this;
            r9 = method3;
            context2 = context;
            DefaultTimeBar defaultTimeBar3 = new DefaultTimeBar(context2, null, 0, attributeSet2, AbstractC1233C.f4886a);
            defaultTimeBar3.setId(AbstractC1259x.f5001H);
            defaultTimeBar3.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup3 = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild3 = viewGroup3.indexOfChild(viewFindViewById4);
            viewGroup3.removeView(viewFindViewById4);
            viewGroup3.addView(defaultTimeBar3, iIndexOfChild3);
            playerControlView2.f18295b0 = defaultTimeBar3;
        } else {
            imageView2 = imageView;
            playerControlView2 = playerControlView;
            context2 = context;
            Method r12 = method3;
            playerControlView2.f18295b0 = r12;
            r9 = r12;
        }
        interfaceC3953F2 = playerControlView2.f18295b0;
        if (interfaceC3953F2 != null) {
            interfaceC3953F2.mo20018a(playerControlView2.f18313q);
        }
        playerControlView2.f18311p = AbstractC0144e0.m318A();
        resources = context2.getResources();
        playerControlView2.f18309o = resources;
        imageView3 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f4997D);
        playerControlView2.f18266I = imageView3;
        if (imageView3 != null) {
            imageView3.setOnClickListener(playerControlView2.f18313q);
        }
        imageView4 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5000G);
        playerControlView2.f18262G = imageView4;
        if (imageView4 != null) {
            imageView4.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i18));
            imageView4.setOnClickListener(playerControlView2.f18313q);
        }
        imageView5 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5041z);
        playerControlView2.f18264H = imageView5;
        if (imageView5 != null) {
            imageView5.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i14));
            imageView5.setOnClickListener(playerControlView2.f18313q);
        }
        typefaceM2066f = AbstractC0446k.m2066f(context2, AbstractC1258w.f4993a);
        imageView6 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5004K);
        textView = (TextView) playerControlView2.findViewById(AbstractC1259x.f5005L);
        if (imageView6 != null) {
            imageView6.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i19));
            playerControlView2.f18270K = imageView6;
            playerControlView2.f18274M = r9;
        } else if (textView != null) {
            textView.setTypeface(typefaceM2066f);
            playerControlView2.f18274M = textView;
            playerControlView2.f18270K = textView;
        } else {
            playerControlView2.f18274M = r9;
            playerControlView2.f18270K = r9;
        }
        view = playerControlView2.f18270K;
        if (view != null) {
            view.setOnClickListener(playerControlView2.f18313q);
        }
        imageView7 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5032q);
        textView2 = (TextView) playerControlView2.findViewById(AbstractC1259x.f5033r);
        if (imageView7 != null) {
            imageView7.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i16));
            playerControlView2.f18268J = imageView7;
            playerControlView2.f18272L = r9;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceM2066f);
            playerControlView2.f18272L = textView2;
            playerControlView2.f18268J = textView2;
        } else {
            playerControlView2.f18272L = r9;
            playerControlView2.f18268J = r9;
        }
        view2 = playerControlView2.f18268J;
        if (view2 != null) {
            view2.setOnClickListener(playerControlView2.f18313q);
        }
        imageView8 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5003J);
        playerControlView2.f18276N = imageView8;
        if (imageView8 != null) {
            imageView8.setOnClickListener(playerControlView2.f18313q);
        }
        imageView9 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5007N);
        playerControlView2.f18278O = imageView9;
        if (imageView9 != null) {
            imageView9.setOnClickListener(playerControlView2.f18313q);
        }
        playerControlView2.f18316r0 = resources.getInteger(AbstractC1260y.f5043b) / 100.0f;
        playerControlView2.f18318s0 = resources.getInteger(AbstractC1260y.f5042a) / 100.0f;
        imageView10 = (ImageView) playerControlView2.findViewById(AbstractC1259x.f5015V);
        playerControlView2.f18280P = imageView10;
        if (imageView10 != null) {
            imageView10.setImageDrawable(AbstractC0144e0.m379c0(context2, resources, i41));
            z17 = false;
            playerControlView2.m20116x0(false, imageView10);
        } else {
            z17 = false;
        }
        C3999v c3999v3 = new C3999v(playerControlView2);
        playerControlView2.f18307n = c3999v3;
        c3999v3.m20298U(z15);
        String string3 = resources.getString(AbstractC1232B.f4867h);
        Drawable drawableM379c4 = AbstractC0144e0.m379c0(context2, resources, AbstractC1257v.f4989p);
        String[] strArr3 = {string3, resources.getString(AbstractC1232B.f4884y)};
        Drawable drawableM379c5 = AbstractC0144e0.m379c0(context2, resources, AbstractC1257v.f4975b);
        z18 = z17;
        Drawable[] drawableArr3 = new Drawable[2];
        drawableArr3[z18 ? 1 : 0] = drawableM379c4;
        drawableArr3[z16] = drawableM379c5;
        C3962h c3962h3 = playerControlView2.new C3962h(strArr3, drawableArr3);
        playerControlView2.f18331z = c3962h3;
        playerControlView2.f18260F = resources.getDimensionPixelSize(AbstractC1256u.f4970a);
        RecyclerView recyclerView3 = (RecyclerView) LayoutInflater.from(context2).inflate(AbstractC1261z.f5047d, r9);
        playerControlView2.f18329y = recyclerView3;
        recyclerView3.setAdapter(c3962h3);
        recyclerView3.setLayoutManager(new LinearLayoutManager(playerControlView2.getContext()));
        boolean z29 = z16;
        PopupWindow popupWindow3 = new PopupWindow(recyclerView3, -2, -2, z29);
        playerControlView2.f18258E = popupWindow3;
        popupWindow3.setOnDismissListener(playerControlView2.f18313q);
        playerControlView2.f18291U0 = z29;
        playerControlView2.f18256D = new C1240e(playerControlView2.getResources());
        playerControlView2.f18324v0 = AbstractC0144e0.m379c0(context2, resources, i20);
        playerControlView2.f18326w0 = AbstractC0144e0.m379c0(context2, resources, resourceId);
        playerControlView2.f18328x0 = resources.getString(AbstractC1232B.f4861b);
        playerControlView2.f18330y0 = resources.getString(AbstractC1232B.f4860a);
        playerControlView2.f18252B = new C3964j(playerControlView2, r9);
        playerControlView2.f18254C = new C3956b(playerControlView2, r9);
        playerControlView2.f18250A = playerControlView2.new C3959e(resources.getStringArray(AbstractC1254s.f4968a), f18249V0);
        playerControlView2.f18301h0 = AbstractC0144e0.m379c0(context2, resources, i13);
        playerControlView2.f18302i0 = AbstractC0144e0.m379c0(context2, resources, i12);
        playerControlView2.f18332z0 = AbstractC0144e0.m379c0(context2, resources, i15);
        playerControlView2.f18251A0 = AbstractC0144e0.m379c0(context2, resources, i17);
        playerControlView2.f18303j0 = AbstractC0144e0.m379c0(context2, resources, i24);
        playerControlView2.f18304k0 = AbstractC0144e0.m379c0(context2, resources, i11);
        playerControlView2.f18305l0 = AbstractC0144e0.m379c0(context2, resources, i22);
        playerControlView2.f18312p0 = AbstractC0144e0.m379c0(context2, resources, i21);
        playerControlView2.f18314q0 = AbstractC0144e0.m379c0(context2, resources, i9);
        playerControlView2.f18253B0 = resources.getString(AbstractC1232B.f4863d);
        playerControlView2.f18255C0 = resources.getString(AbstractC1232B.f4862c);
        playerControlView2.f18306m0 = resources.getString(AbstractC1232B.f4869j);
        playerControlView2.f18308n0 = resources.getString(AbstractC1232B.f4870k);
        playerControlView2.f18310o0 = resources.getString(AbstractC1232B.f4868i);
        playerControlView2.f18320t0 = resources.getString(AbstractC1232B.f4873n);
        playerControlView2.f18322u0 = resources.getString(AbstractC1232B.f4872m);
        c3999v3.m20299V((ViewGroup) playerControlView2.findViewById(AbstractC1259x.f5020e), true);
        c3999v3.m20299V(playerControlView2.f18268J, z14);
        c3999v3.m20299V(playerControlView2.f18270K, z13);
        c3999v3.m20299V(imageView4, z12);
        c3999v3.m20299V(imageView5, z11);
        c3999v3.m20299V(imageView9, z10);
        c3999v3.m20299V(imageView2, z9);
        c3999v3.m20299V(imageView10, z8);
        if (playerControlView2.f18279O0 != 0) {
            z19 = true;
        } else {
            z19 = z18 ? 1 : 0;
        }
        c3999v3.m20299V(imageView8, z19);
        playerControlView2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: J1.h
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i42, int i43, int i44, int i45, int i46, int i47, int i48, int i49) {
                this.f4963a.m20106q0(view3, i42, i43, i44, i45, i46, i47, i48, i49);
            }
        });
    }

    public void setProgressUpdateListener(InterfaceC3960f interfaceC3960f) {
    }
}
