package p339k3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.AbstractC4430k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p330j3.InterfaceC6467d;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: k3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6532k extends AbstractC6522a {

    /* JADX INFO: renamed from: s */
    private static boolean f28784s;

    /* JADX INFO: renamed from: t */
    private static int f28785t = AbstractC4430k.f20642a;

    /* JADX INFO: renamed from: n */
    protected final View f28786n;

    /* JADX INFO: renamed from: o */
    private final a f28787o;

    /* JADX INFO: renamed from: p */
    private View.OnAttachStateChangeListener f28788p;

    /* JADX INFO: renamed from: q */
    private boolean f28789q;

    /* JADX INFO: renamed from: r */
    private boolean f28790r;

    /* JADX INFO: renamed from: k3.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: e */
        static Integer f28791e;

        /* JADX INFO: renamed from: a */
        private final View f28792a;

        /* JADX INFO: renamed from: b */
        private final List f28793b = new ArrayList();

        /* JADX INFO: renamed from: c */
        boolean f28794c;

        /* JADX INFO: renamed from: d */
        private ViewTreeObserverOnPreDrawListenerC8139a f28795d;

        /* JADX INFO: renamed from: k3.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class ViewTreeObserverOnPreDrawListenerC8139a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: n */
            private final WeakReference f28796n;

            ViewTreeObserverOnPreDrawListenerC8139a(a aVar) {
                this.f28796n = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = (a) this.f28796n.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m31916a();
                return true;
            }
        }

        a(View view) {
            this.f28792a = view;
        }

        /* JADX INFO: renamed from: c */
        private static int m31909c(Context context) {
            if (f28791e == null) {
                Display defaultDisplay = ((WindowManager) AbstractC6725k.m32302e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f28791e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f28791e.intValue();
        }

        /* JADX INFO: renamed from: e */
        private int m31910e(int i8, int i9, int i10) {
            int i11 = i9 - i10;
            if (i11 > 0) {
                return i11;
            }
            if (this.f28794c && this.f28792a.isLayoutRequested()) {
                return 0;
            }
            int i12 = i8 - i10;
            if (i12 > 0) {
                return i12;
            }
            if (this.f28792a.isLayoutRequested() || i9 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m31909c(this.f28792a.getContext());
        }

        /* JADX INFO: renamed from: f */
        private int m31911f() {
            int paddingTop = this.f28792a.getPaddingTop() + this.f28792a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f28792a.getLayoutParams();
            return m31910e(this.f28792a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* JADX INFO: renamed from: g */
        private int m31912g() {
            int paddingLeft = this.f28792a.getPaddingLeft() + this.f28792a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f28792a.getLayoutParams();
            return m31910e(this.f28792a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* JADX INFO: renamed from: h */
        private boolean m31913h(int i8) {
            return i8 > 0 || i8 == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: i */
        private boolean m31914i(int i8, int i9) {
            return m31913h(i8) && m31913h(i9);
        }

        /* JADX INFO: renamed from: j */
        private void m31915j(int i8, int i9) {
            ArrayList arrayList = new ArrayList(this.f28793b);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((InterfaceC6530i) obj).mo31760e(i8, i9);
            }
        }

        /* JADX INFO: renamed from: a */
        void m31916a() {
            if (this.f28793b.isEmpty()) {
                return;
            }
            int iM31912g = m31912g();
            int iM31911f = m31911f();
            if (m31914i(iM31912g, iM31911f)) {
                m31915j(iM31912g, iM31911f);
                m31917b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m31917b() {
            ViewTreeObserver viewTreeObserver = this.f28792a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f28795d);
            }
            this.f28795d = null;
            this.f28793b.clear();
        }

        /* JADX INFO: renamed from: d */
        void m31918d(InterfaceC6530i interfaceC6530i) {
            int iM31912g = m31912g();
            int iM31911f = m31911f();
            if (m31914i(iM31912g, iM31911f)) {
                interfaceC6530i.mo31760e(iM31912g, iM31911f);
                return;
            }
            if (!this.f28793b.contains(interfaceC6530i)) {
                this.f28793b.add(interfaceC6530i);
            }
            if (this.f28795d == null) {
                ViewTreeObserver viewTreeObserver = this.f28792a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC8139a viewTreeObserverOnPreDrawListenerC8139a = new ViewTreeObserverOnPreDrawListenerC8139a(this);
                this.f28795d = viewTreeObserverOnPreDrawListenerC8139a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC8139a);
            }
        }

        /* JADX INFO: renamed from: k */
        void m31919k(InterfaceC6530i interfaceC6530i) {
            this.f28793b.remove(interfaceC6530i);
        }
    }

    public AbstractC6532k(View view) {
        this.f28786n = (View) AbstractC6725k.m32302e(view);
        this.f28787o = new a(view);
    }

    /* JADX INFO: renamed from: f */
    private Object m31905f() {
        return this.f28786n.getTag(f28785t);
    }

    /* JADX INFO: renamed from: l */
    private void m31906l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f28788p;
        if (onAttachStateChangeListener == null || this.f28790r) {
            return;
        }
        this.f28786n.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f28790r = true;
    }

    /* JADX INFO: renamed from: m */
    private void m31907m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f28788p;
        if (onAttachStateChangeListener == null || !this.f28790r) {
            return;
        }
        this.f28786n.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f28790r = false;
    }

    /* JADX INFO: renamed from: o */
    private void m31908o(Object obj) {
        f28784s = true;
        this.f28786n.setTag(f28785t, obj);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: a */
    public InterfaceC6467d mo23209a() {
        Object objM31905f = m31905f();
        if (objM31905f == null) {
            return null;
        }
        if (objM31905f instanceof InterfaceC6467d) {
            return (InterfaceC6467d) objM31905f;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: c */
    public void mo23211c(InterfaceC6530i interfaceC6530i) {
        this.f28787o.m31918d(interfaceC6530i);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: d */
    public void mo23212d(InterfaceC6467d interfaceC6467d) {
        m31908o(interfaceC6467d);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: g */
    public void mo23214g(InterfaceC6530i interfaceC6530i) {
        this.f28787o.m31919k(interfaceC6530i);
    }

    @Override // p339k3.AbstractC6522a, p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: k */
    public void mo23217k(Drawable drawable) {
        super.mo23217k(drawable);
        m31906l();
    }

    @Override // p339k3.AbstractC6522a, p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: n */
    public void mo4257n(Drawable drawable) {
        super.mo4257n(drawable);
        this.f28787o.m31917b();
        if (this.f28789q) {
            return;
        }
        m31907m();
    }

    public String toString() {
        return "Target for: " + this.f28786n;
    }
}
