package p198W;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import org.joda.time.DateTimeConstants;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: W.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2651c {

    /* JADX INFO: renamed from: y */
    private static final Interpolator f11154y = new a();

    /* JADX INFO: renamed from: a */
    private int f11155a;

    /* JADX INFO: renamed from: b */
    private int f11156b;

    /* JADX INFO: renamed from: d */
    private float[] f11158d;

    /* JADX INFO: renamed from: e */
    private float[] f11159e;

    /* JADX INFO: renamed from: f */
    private float[] f11160f;

    /* JADX INFO: renamed from: g */
    private float[] f11161g;

    /* JADX INFO: renamed from: h */
    private int[] f11162h;

    /* JADX INFO: renamed from: i */
    private int[] f11163i;

    /* JADX INFO: renamed from: j */
    private int[] f11164j;

    /* JADX INFO: renamed from: k */
    private int f11165k;

    /* JADX INFO: renamed from: l */
    private VelocityTracker f11166l;

    /* JADX INFO: renamed from: m */
    private final float f11167m;

    /* JADX INFO: renamed from: n */
    private float f11168n;

    /* JADX INFO: renamed from: o */
    private int f11169o;

    /* JADX INFO: renamed from: p */
    private final int f11170p;

    /* JADX INFO: renamed from: q */
    private int f11171q;

    /* JADX INFO: renamed from: r */
    private final OverScroller f11172r;

    /* JADX INFO: renamed from: s */
    private final d f11173s;

    /* JADX INFO: renamed from: t */
    private View f11174t;

    /* JADX INFO: renamed from: u */
    private boolean f11175u;

    /* JADX INFO: renamed from: v */
    private final ViewGroup f11176v;

    /* JADX INFO: renamed from: w */
    private Interpolator f11177w;

    /* JADX INFO: renamed from: c */
    private int f11157c = -1;

    /* JADX INFO: renamed from: x */
    private final Runnable f11178x = new b();

    /* JADX INFO: renamed from: W.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f9) {
            float f10 = f9 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: W.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2651c.this.m12514G(0);
        }
    }

    /* JADX INFO: renamed from: W.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f9) {
            return C2651c.this.f11177w.getInterpolation(f9);
        }
    }

    private C2651c(Context context, ViewGroup viewGroup, d dVar) {
        m12492D(viewGroup, "Parent view may not be null");
        m12492D(dVar, "Callback may not be null");
        this.f11176v = viewGroup;
        this.f11173s = dVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i8 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f11170p = i8;
        this.f11169o = i8;
        this.f11156b = viewConfiguration.getScaledTouchSlop();
        this.f11167m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11168n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f11177w = f11154y;
        this.f11172r = new OverScroller(context, new c());
    }

    /* JADX INFO: renamed from: B */
    private void m12490B() {
        this.f11166l.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND, this.f11167m);
        m12506o(m12498f(this.f11166l.getXVelocity(this.f11157c), this.f11168n, this.f11167m), m12498f(this.f11166l.getYVelocity(this.f11157c), this.f11168n, this.f11167m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [W.c$d] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: C */
    private void m12491C(float f9, float f10, int i8) {
        int i9;
        boolean zM12496d = m12496d(f9, f10, i8, 1);
        ?? r8 = zM12496d;
        if (m12496d(f10, f9, i8, 4)) {
            r8 = (zM12496d ? 1 : 0) | 4;
        }
        ?? r9 = r8;
        if (m12496d(f9, f10, i8, 2)) {
            r9 = (r8 == true ? 1 : 0) | 2;
        }
        ?? r10 = r9;
        if (m12496d(f10, f9, i8, 8)) {
            i9 = (r9 == true ? 1 : 0) | 8;
        }
        if (r10 == 0) {
            r10 = i9;
            return;
        }
        r10 = i9;
        int[] iArr = this.f11163i;
        iArr[i8] = (iArr[i8] | r10) == true ? 1 : 0;
        this.f11173s.m12532f(r10, i8);
    }

    /* JADX INFO: renamed from: D */
    private static Object m12492D(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: E */
    private void m12493E(float f9, float f10, int i8) {
        m12509r(i8);
        float[] fArr = this.f11158d;
        this.f11160f[i8] = f9;
        fArr[i8] = f9;
        float[] fArr2 = this.f11159e;
        this.f11161g[i8] = f10;
        fArr2[i8] = f10;
        this.f11162h[i8] = m12511u((int) f9, (int) f10);
        this.f11165k |= 1 << i8;
    }

    /* JADX INFO: renamed from: F */
    private void m12494F(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i8 = 0; i8 < pointerCount; i8++) {
            int pointerId = motionEvent.getPointerId(i8);
            if (m12512y(pointerId)) {
                float x8 = motionEvent.getX(i8);
                float y8 = motionEvent.getY(i8);
                this.f11160f[pointerId] = x8;
                this.f11161g[pointerId] = y8;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m12496d(float f9, float f10, int i8, int i9) {
        float fAbs = Math.abs(f9);
        float fAbs2 = Math.abs(f10);
        if ((this.f11162h[i8] & i9) == i9 && (this.f11171q & i9) != 0 && (this.f11164j[i8] & i9) != i9 && (this.f11163i[i8] & i9) != i9) {
            int i10 = this.f11156b;
            if (fAbs > i10 || fAbs2 > i10) {
                if (fAbs < fAbs2 * 0.5f && this.f11173s.m12533g(i9)) {
                    int[] iArr = this.f11164j;
                    iArr[i8] = iArr[i8] | i9;
                    return false;
                }
                if ((this.f11163i[i8] & i9) == 0 && fAbs > this.f11156b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m12497e(View view, float f9, float f10) {
        if (view == null) {
            return false;
        }
        boolean z8 = this.f11173s.mo12530d(view) > 0;
        boolean z9 = this.f11173s.mo12531e(view) > 0;
        if (z8 && z9) {
            float f11 = (f9 * f9) + (f10 * f10);
            int i8 = this.f11156b;
            return f11 > ((float) (i8 * i8));
        }
        if (z8) {
            return Math.abs(f9) > ((float) this.f11156b);
        }
        return z9 && Math.abs(f10) > ((float) this.f11156b);
    }

    /* JADX INFO: renamed from: f */
    private float m12498f(float f9, float f10, float f11) {
        float fAbs = Math.abs(f9);
        if (fAbs < f10) {
            return 0.0f;
        }
        if (fAbs > f11) {
            return f9 > 0.0f ? f11 : -f11;
        }
        return f9;
    }

    /* JADX INFO: renamed from: g */
    private int m12499g(int i8, int i9, int i10) {
        int iAbs = Math.abs(i8);
        if (iAbs < i9) {
            return 0;
        }
        if (iAbs > i10) {
            return i8 > 0 ? i10 : -i10;
        }
        return i8;
    }

    /* JADX INFO: renamed from: h */
    private void m12500h() {
        float[] fArr = this.f11158d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f11159e, 0.0f);
        Arrays.fill(this.f11160f, 0.0f);
        Arrays.fill(this.f11161g, 0.0f);
        Arrays.fill(this.f11162h, 0);
        Arrays.fill(this.f11163i, 0);
        Arrays.fill(this.f11164j, 0);
        this.f11165k = 0;
    }

    /* JADX INFO: renamed from: i */
    private void m12501i(int i8) {
        if (this.f11158d == null || !m12525x(i8)) {
            return;
        }
        this.f11158d[i8] = 0.0f;
        this.f11159e[i8] = 0.0f;
        this.f11160f[i8] = 0.0f;
        this.f11161g[i8] = 0.0f;
        this.f11162h[i8] = 0;
        this.f11163i[i8] = 0;
        this.f11164j[i8] = 0;
        this.f11165k = (~(1 << i8)) & this.f11165k;
    }

    /* JADX INFO: renamed from: j */
    private int m12502j(int i8, int i9, int i10) {
        if (i8 == 0) {
            return 0;
        }
        int width = this.f11176v.getWidth();
        float f9 = width / 2;
        float fM12507p = f9 + (m12507p(Math.min(1.0f, Math.abs(i8) / width)) * f9);
        int iAbs = Math.abs(i9);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM12507p / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i8) / i10) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: k */
    private int m12503k(View view, int i8, int i9, int i10, int i11) {
        float f9;
        float f10;
        float f11;
        float f12;
        int iM12499g = m12499g(i10, (int) this.f11168n, (int) this.f11167m);
        int iM12499g2 = m12499g(i11, (int) this.f11168n, (int) this.f11167m);
        int iAbs = Math.abs(i8);
        int iAbs2 = Math.abs(i9);
        int iAbs3 = Math.abs(iM12499g);
        int iAbs4 = Math.abs(iM12499g2);
        int i12 = iAbs3 + iAbs4;
        int i13 = iAbs + iAbs2;
        if (iM12499g != 0) {
            f9 = iAbs3;
            f10 = i12;
        } else {
            f9 = iAbs;
            f10 = i13;
        }
        float f13 = f9 / f10;
        if (iM12499g2 != 0) {
            f11 = iAbs4;
            f12 = i12;
        } else {
            f11 = iAbs2;
            f12 = i13;
        }
        return (int) ((m12502j(i8, iM12499g, this.f11173s.mo12530d(view)) * f13) + (m12502j(i9, iM12499g2, this.f11173s.mo12531e(view)) * (f11 / f12)));
    }

    /* JADX INFO: renamed from: m */
    public static C2651c m12504m(ViewGroup viewGroup, float f9, d dVar) {
        C2651c c2651cM12505n = m12505n(viewGroup, dVar);
        c2651cM12505n.f11156b = (int) (c2651cM12505n.f11156b * (1.0f / f9));
        return c2651cM12505n;
    }

    /* JADX INFO: renamed from: n */
    public static C2651c m12505n(ViewGroup viewGroup, d dVar) {
        return new C2651c(viewGroup.getContext(), viewGroup, dVar);
    }

    /* JADX INFO: renamed from: o */
    private void m12506o(float f9, float f10) {
        this.f11175u = true;
        this.f11173s.mo12538l(this.f11174t, f9, f10);
        this.f11175u = false;
        if (this.f11155a == 1) {
            m12514G(0);
        }
    }

    /* JADX INFO: renamed from: p */
    private float m12507p(float f9) {
        return (float) Math.sin((f9 - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: q */
    private void m12508q(int i8, int i9, int i10, int i11) {
        int left = this.f11174t.getLeft();
        int top = this.f11174t.getTop();
        if (i10 != 0) {
            i8 = this.f11173s.mo12527a(this.f11174t, i8, i10);
            AbstractC1883a0.m8972O(this.f11174t, i8 - left);
        }
        int i12 = i8;
        if (i11 != 0) {
            i9 = this.f11173s.mo12528b(this.f11174t, i9, i11);
            AbstractC1883a0.m8973P(this.f11174t, i9 - top);
        }
        int i13 = i9;
        if (i10 == 0 && i11 == 0) {
            return;
        }
        this.f11173s.mo12537k(this.f11174t, i12, i13, i12 - left, i13 - top);
    }

    /* JADX INFO: renamed from: r */
    private void m12509r(int i8) {
        float[] fArr = this.f11158d;
        if (fArr == null || fArr.length <= i8) {
            int i9 = i8 + 1;
            float[] fArr2 = new float[i9];
            float[] fArr3 = new float[i9];
            float[] fArr4 = new float[i9];
            float[] fArr5 = new float[i9];
            int[] iArr = new int[i9];
            int[] iArr2 = new int[i9];
            int[] iArr3 = new int[i9];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f11159e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f11160f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f11161g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f11162h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f11163i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f11164j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f11158d = fArr2;
            this.f11159e = fArr3;
            this.f11160f = fArr4;
            this.f11161g = fArr5;
            this.f11162h = iArr;
            this.f11163i = iArr2;
            this.f11164j = iArr3;
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m12510t(int i8, int i9, int i10, int i11) {
        int left = this.f11174t.getLeft();
        int top = this.f11174t.getTop();
        int i12 = i8 - left;
        int i13 = i9 - top;
        if (i12 == 0 && i13 == 0) {
            this.f11172r.abortAnimation();
            m12514G(0);
            return false;
        }
        int iM12503k = m12503k(this.f11174t, i12, i13, i10, i11);
        this.f11177w = f11154y;
        this.f11172r.startScroll(left, top, i12, i13, iM12503k);
        m12514G(2);
        return true;
    }

    /* JADX INFO: renamed from: u */
    private int m12511u(int i8, int i9) {
        int i10 = i8 < this.f11176v.getLeft() + this.f11169o ? 1 : 0;
        if (i9 < this.f11176v.getTop() + this.f11169o) {
            i10 |= 4;
        }
        if (i8 > this.f11176v.getRight() - this.f11169o) {
            i10 |= 2;
        }
        return i9 > this.f11176v.getBottom() - this.f11169o ? i10 | 8 : i10;
    }

    /* JADX INFO: renamed from: y */
    private boolean m12512y(int i8) {
        return m12525x(i8);
    }

    /* JADX INFO: renamed from: A */
    public void m12513A(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int i8;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m12519b();
        }
        if (this.f11166l == null) {
            this.f11166l = VelocityTracker.obtain();
        }
        this.f11166l.addMovement(motionEvent);
        int i9 = 0;
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM12522s = m12522s((int) x8, (int) y8);
            m12493E(x8, y8, pointerId);
            m12518K(viewM12522s, pointerId);
            int i10 = this.f11162h[pointerId];
            int i11 = this.f11171q;
            if ((i10 & i11) != 0) {
                this.f11173s.m12534h(i10 & i11, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f11155a == 1) {
                m12490B();
            }
            m12519b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f11155a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i9 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i9);
                    if (m12512y(pointerId2)) {
                        float x9 = motionEvent.getX(i9);
                        float y9 = motionEvent.getY(i9);
                        float f9 = x9 - this.f11158d[pointerId2];
                        float f10 = y9 - this.f11159e[pointerId2];
                        m12491C(f9, f10, pointerId2);
                        if (this.f11155a != 1) {
                            View viewM12522s2 = m12522s((int) x9, (int) y9);
                            if (m12497e(viewM12522s2, f9, f10) && m12518K(viewM12522s2, pointerId2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i9++;
                }
            } else {
                if (!m12512y(this.f11157c) || (iFindPointerIndex = motionEvent.findPointerIndex(this.f11157c)) == -1) {
                    return;
                }
                float x10 = motionEvent.getX(iFindPointerIndex);
                float y10 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f11160f;
                int i12 = this.f11157c;
                int i13 = (int) (x10 - fArr[i12]);
                int i14 = (int) (y10 - this.f11161g[i12]);
                m12508q(this.f11174t.getLeft() + i13, this.f11174t.getTop() + i14, i13, i14);
            }
            m12494F(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f11155a == 1) {
                m12506o(0.0f, 0.0f);
            }
            m12519b();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x11 = motionEvent.getX(actionIndex);
            float y11 = motionEvent.getY(actionIndex);
            m12493E(x11, y11, pointerId3);
            if (this.f11155a != 0) {
                if (m12524w((int) x11, (int) y11)) {
                    m12518K(this.f11174t, pointerId3);
                    return;
                }
                return;
            } else {
                m12518K(m12522s((int) x11, (int) y11), pointerId3);
                int i15 = this.f11162h[pointerId3];
                int i16 = this.f11171q;
                if ((i15 & i16) != 0) {
                    this.f11173s.m12534h(i15 & i16, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f11155a == 1 && pointerId4 == this.f11157c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i9 >= pointerCount2) {
                    i8 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i9);
                if (pointerId5 != this.f11157c) {
                    View viewM12522s3 = m12522s((int) motionEvent.getX(i9), (int) motionEvent.getY(i9));
                    View view = this.f11174t;
                    if (viewM12522s3 == view && m12518K(view, pointerId5)) {
                        i8 = this.f11157c;
                        break;
                    }
                }
                i9++;
            }
            if (i8 == -1) {
                m12490B();
            }
        }
        m12501i(pointerId4);
    }

    /* JADX INFO: renamed from: G */
    void m12514G(int i8) {
        this.f11176v.removeCallbacks(this.f11178x);
        if (this.f11155a != i8) {
            this.f11155a = i8;
            this.f11173s.mo12536j(i8);
            if (this.f11155a == 0) {
                this.f11174t = null;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean m12515H(int i8, int i9) {
        if (this.f11175u) {
            return m12510t(i8, i9, (int) this.f11166l.getXVelocity(this.f11157c), (int) this.f11166l.getYVelocity(this.f11157c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f9  */
    /* JADX INFO: renamed from: I */
    public boolean m12516I(MotionEvent motionEvent) {
        View viewM12522s;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m12519b();
        }
        if (this.f11166l == null) {
            this.f11166l = VelocityTracker.obtain();
        }
        this.f11166l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m12493E(x8, y8, pointerId);
            View viewM12522s2 = m12522s((int) x8, (int) y8);
            if (viewM12522s2 == this.f11174t && this.f11155a == 2) {
                m12518K(viewM12522s2, pointerId);
            }
            int i8 = this.f11162h[pointerId];
            int i9 = this.f11171q;
            if ((i8 & i9) != 0) {
                this.f11173s.m12534h(i8 & i9, pointerId);
            }
        } else if (actionMasked == 1) {
            m12519b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m12519b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x9 = motionEvent.getX(actionIndex);
                float y9 = motionEvent.getY(actionIndex);
                m12493E(x9, y9, pointerId2);
                int i10 = this.f11155a;
                if (i10 == 0) {
                    int i11 = this.f11162h[pointerId2];
                    int i12 = this.f11171q;
                    if ((i11 & i12) != 0) {
                        this.f11173s.m12534h(i11 & i12, pointerId2);
                    }
                } else if (i10 == 2 && (viewM12522s = m12522s((int) x9, (int) y9)) == this.f11174t) {
                    m12518K(viewM12522s, pointerId2);
                }
            } else if (actionMasked == 6) {
                m12501i(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f11158d != null && this.f11159e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i13 = 0; i13 < pointerCount; i13++) {
                int pointerId3 = motionEvent.getPointerId(i13);
                if (m12512y(pointerId3)) {
                    float x10 = motionEvent.getX(i13);
                    float y10 = motionEvent.getY(i13);
                    float f9 = x10 - this.f11158d[pointerId3];
                    float f10 = y10 - this.f11159e[pointerId3];
                    View viewM12522s3 = m12522s((int) x10, (int) y10);
                    boolean zM12497e = m12497e(viewM12522s3, f9, f10);
                    if (!zM12497e) {
                        m12491C(f9, f10, pointerId3);
                        if (this.f11155a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM12522s3.getLeft();
                        int i14 = (int) f9;
                        int iMo12527a = this.f11173s.mo12527a(viewM12522s3, left + i14, i14);
                        int top = viewM12522s3.getTop();
                        int i15 = (int) f10;
                        int iMo12528b = this.f11173s.mo12528b(viewM12522s3, top + i15, i15);
                        int iMo12530d = this.f11173s.mo12530d(viewM12522s3);
                        int iMo12531e = this.f11173s.mo12531e(viewM12522s3);
                        if ((iMo12530d == 0 || (iMo12530d > 0 && iMo12527a == left)) && (iMo12531e == 0 || (iMo12531e > 0 && iMo12528b == top))) {
                            break;
                        }
                        m12491C(f9, f10, pointerId3);
                        if (this.f11155a != 1 || (zM12497e && m12518K(viewM12522s3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m12494F(motionEvent);
        }
        return this.f11155a == 1;
    }

    /* JADX INFO: renamed from: J */
    public boolean m12517J(View view, int i8, int i9) {
        this.f11174t = view;
        this.f11157c = -1;
        boolean zM12510t = m12510t(i8, i9, 0, 0);
        if (!zM12510t && this.f11155a == 0 && this.f11174t != null) {
            this.f11174t = null;
        }
        return zM12510t;
    }

    /* JADX INFO: renamed from: K */
    boolean m12518K(View view, int i8) {
        if (view == this.f11174t && this.f11157c == i8) {
            return true;
        }
        if (view == null || !this.f11173s.mo12539m(view, i8)) {
            return false;
        }
        this.f11157c = i8;
        m12520c(view, i8);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m12519b() {
        this.f11157c = -1;
        m12500h();
        VelocityTracker velocityTracker = this.f11166l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f11166l = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12520c(View view, int i8) {
        if (view.getParent() == this.f11176v) {
            this.f11174t = view;
            this.f11157c = i8;
            this.f11173s.mo12535i(view, i8);
            m12514G(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f11176v + ")");
    }

    /* JADX INFO: renamed from: l */
    public boolean m12521l(boolean z8) {
        if (this.f11155a == 2) {
            boolean zComputeScrollOffset = this.f11172r.computeScrollOffset();
            int currX = this.f11172r.getCurrX();
            int currY = this.f11172r.getCurrY();
            int left = currX - this.f11174t.getLeft();
            int top = currY - this.f11174t.getTop();
            if (left != 0) {
                AbstractC1883a0.m8972O(this.f11174t, left);
            }
            if (top != 0) {
                AbstractC1883a0.m8973P(this.f11174t, top);
            }
            if (left != 0 || top != 0) {
                this.f11173s.mo12537k(this.f11174t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f11172r.getFinalX() && currY == this.f11172r.getFinalY()) {
                this.f11172r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z8) {
                    this.f11176v.post(this.f11178x);
                } else {
                    m12514G(0);
                }
            }
        }
        return this.f11155a == 2;
    }

    /* JADX INFO: renamed from: s */
    public View m12522s(int i8, int i9) {
        for (int childCount = this.f11176v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f11176v.getChildAt(this.f11173s.m12529c(childCount));
            if (i8 >= childAt.getLeft() && i8 < childAt.getRight() && i9 >= childAt.getTop() && i9 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public int m12523v() {
        return this.f11156b;
    }

    /* JADX INFO: renamed from: w */
    public boolean m12524w(int i8, int i9) {
        return m12526z(this.f11174t, i8, i9);
    }

    /* JADX INFO: renamed from: x */
    public boolean m12525x(int i8) {
        return ((1 << i8) & this.f11165k) != 0;
    }

    /* JADX INFO: renamed from: z */
    public boolean m12526z(View view, int i8, int i9) {
        return view != null && i8 >= view.getLeft() && i8 < view.getRight() && i9 >= view.getTop() && i9 < view.getBottom();
    }

    /* JADX INFO: renamed from: W.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class d {
        /* JADX INFO: renamed from: a */
        public abstract int mo12527a(View view, int i8, int i9);

        /* JADX INFO: renamed from: b */
        public abstract int mo12528b(View view, int i8, int i9);

        /* JADX INFO: renamed from: d */
        public int mo12530d(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int mo12531e(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: g */
        public boolean m12533g(int i8) {
            return false;
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo12536j(int i8);

        /* JADX INFO: renamed from: k */
        public abstract void mo12537k(View view, int i8, int i9, int i10, int i11);

        /* JADX INFO: renamed from: l */
        public abstract void mo12538l(View view, float f9, float f10);

        /* JADX INFO: renamed from: m */
        public abstract boolean mo12539m(View view, int i8);

        /* JADX INFO: renamed from: c */
        public int m12529c(int i8) {
            return i8;
        }

        /* JADX INFO: renamed from: f */
        public void m12532f(int i8, int i9) {
        }

        /* JADX INFO: renamed from: h */
        public void m12534h(int i8, int i9) {
        }

        /* JADX INFO: renamed from: i */
        public void mo12535i(View view, int i8) {
        }
    }
}
