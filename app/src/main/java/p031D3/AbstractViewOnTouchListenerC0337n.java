package p031D3;

import android.support.v4.media.session.AbstractC3307b;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.github.mikephil.charting.charts.AbstractC4455c;
import p160R6.AbstractC2276h;
import p160R6.C2267A;
import p160R6.EnumC2279k;
import p160R6.InterfaceC2275g;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p475z3.C7998b;

/* JADX INFO: renamed from: D3.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0337n extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: s */
    public static final b f1254s = new b(null);

    /* JADX INFO: renamed from: n */
    private final AbstractC4455c f1255n;

    /* JADX INFO: renamed from: o */
    private a f1256o;

    /* JADX INFO: renamed from: p */
    private int f1257p;

    /* JADX INFO: renamed from: q */
    private C7998b f1258q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC2275g f1259r;

    /* JADX INFO: renamed from: D3.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        NONE,
        DRAG,
        X_ZOOM,
        Y_ZOOM,
        PINCH_ZOOM,
        ROTATE,
        SINGLE_TAP,
        DOUBLE_TAP,
        LONG_PRESS,
        FLING;


        /* JADX INFO: renamed from: y */
        private static final /* synthetic */ InterfaceC2980a f1271y = AbstractC2981b.m13799a(m1371b());
    }

    /* JADX INFO: renamed from: D3.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final float m1372a(float f9, float f10, float f11, float f12) {
            float f13 = f9 - f10;
            float f14 = f11 - f12;
            return (float) Math.sqrt((f13 * f13) + (f14 * f14));
        }

        private b() {
        }
    }

    public AbstractViewOnTouchListenerC0337n(AbstractC4455c abstractC4455c) {
        AbstractC6232n.m31003e(abstractC4455c, "chart");
        this.f1255n = abstractC4455c;
        this.f1256o = a.NONE;
        this.f1259r = AbstractC2276h.m10686a(EnumC2279k.NONE, new InterfaceC6112a() { // from class: D3.l
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return AbstractViewOnTouchListenerC0337n.m1359f(this.f1251n);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final C2267A m1358e(MotionEvent motionEvent, AbstractViewOnTouchListenerC0337n abstractViewOnTouchListenerC0337n, InterfaceC0338o interfaceC0338o) {
        AbstractC6232n.m31003e(interfaceC0338o, "it");
        interfaceC0338o.m1374b(motionEvent, abstractViewOnTouchListenerC0337n.f1256o);
        return C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final GestureDetector m1359f(AbstractViewOnTouchListenerC0337n abstractViewOnTouchListenerC0337n) {
        return new GestureDetector(abstractViewOnTouchListenerC0337n.f1255n.getContext(), abstractViewOnTouchListenerC0337n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final C2267A m1360p(MotionEvent motionEvent, AbstractViewOnTouchListenerC0337n abstractViewOnTouchListenerC0337n, InterfaceC0338o interfaceC0338o) {
        AbstractC6232n.m31003e(interfaceC0338o, "it");
        interfaceC0338o.m1373a(motionEvent, abstractViewOnTouchListenerC0337n.f1256o);
        return C2267A.f9604a;
    }

    /* JADX INFO: renamed from: d */
    public final void m1361d(final MotionEvent motionEvent) {
        AbstractC6232n.m31003e(motionEvent, "me");
        this.f1255n.m23389v(new InterfaceC6123l() { // from class: D3.k
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                MotionEvent motionEvent2 = motionEvent;
                AbstractViewOnTouchListenerC0337n abstractViewOnTouchListenerC0337n = this;
                AbstractC3307b.m14783a(obj);
                return AbstractViewOnTouchListenerC0337n.m1358e(motionEvent2, abstractViewOnTouchListenerC0337n, null);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    protected final AbstractC4455c m1362g() {
        return this.f1255n;
    }

    /* JADX INFO: renamed from: h */
    protected final GestureDetector m1363h() {
        return (GestureDetector) this.f1259r.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final C7998b m1364i() {
        return this.f1258q;
    }

    /* JADX INFO: renamed from: j */
    public final int m1365j() {
        return this.f1257p;
    }

    /* JADX INFO: renamed from: k */
    protected final void m1366k(C7998b c7998b, MotionEvent motionEvent) {
        AbstractC6232n.m31003e(motionEvent, "e");
        if (c7998b == null || c7998b.m37502a(this.f1258q)) {
            this.f1255n.m23383m(null, true);
            this.f1258q = null;
        } else {
            this.f1255n.m23383m(c7998b, true);
            this.f1258q = c7998b;
        }
    }

    /* JADX INFO: renamed from: l */
    protected final void m1367l(a aVar) {
        AbstractC6232n.m31003e(aVar, "<set-?>");
        this.f1256o = aVar;
    }

    /* JADX INFO: renamed from: m */
    public final void m1368m(C7998b c7998b) {
        this.f1258q = c7998b;
    }

    /* JADX INFO: renamed from: n */
    protected final void m1369n(int i8) {
        this.f1257p = i8;
    }

    /* JADX INFO: renamed from: o */
    public final void m1370o(final MotionEvent motionEvent) {
        AbstractC6232n.m31003e(motionEvent, "me");
        this.f1255n.m23389v(new InterfaceC6123l() { // from class: D3.m
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                MotionEvent motionEvent2 = motionEvent;
                AbstractViewOnTouchListenerC0337n abstractViewOnTouchListenerC0337n = this;
                AbstractC3307b.m14783a(obj);
                return AbstractViewOnTouchListenerC0337n.m1360p(motionEvent2, abstractViewOnTouchListenerC0337n, null);
            }
        });
    }
}
