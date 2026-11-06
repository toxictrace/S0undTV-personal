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

/* JADX INFO: renamed from: k3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6525d implements InterfaceC6531j {

    /* JADX INFO: renamed from: s */
    private static final int f28769s = AbstractC4430k.f20642a;

    /* JADX INFO: renamed from: n */
    private final a f28770n;

    /* JADX INFO: renamed from: o */
    protected final View f28771o;

    /* JADX INFO: renamed from: p */
    private View.OnAttachStateChangeListener f28772p;

    /* JADX INFO: renamed from: q */
    private boolean f28773q;

    /* JADX INFO: renamed from: r */
    private boolean f28774r;

    /* JADX INFO: renamed from: k3.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: e */
        static Integer f28775e;

        /* JADX INFO: renamed from: a */
        private final View f28776a;

        /* JADX INFO: renamed from: b */
        private final List f28777b = new ArrayList();

        /* JADX INFO: renamed from: c */
        boolean f28778c;

        /* JADX INFO: renamed from: d */
        private ViewTreeObserverOnPreDrawListenerC8138a f28779d;

        /* JADX INFO: renamed from: k3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static final class ViewTreeObserverOnPreDrawListenerC8138a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: n */
            private final WeakReference f28780n;

            ViewTreeObserverOnPreDrawListenerC8138a(a aVar) {
                this.f28780n = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = (a) this.f28780n.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m31894a();
                return true;
            }
        }

        a(View view) {
            this.f28776a = view;
        }

        /* JADX INFO: renamed from: c */
        private static int m31887c(Context context) {
            if (f28775e == null) {
                Display defaultDisplay = ((WindowManager) AbstractC6725k.m32302e((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f28775e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f28775e.intValue();
        }

        /* JADX INFO: renamed from: e */
        private int m31888e(int i8, int i9, int i10) {
            int i11 = i9 - i10;
            if (i11 > 0) {
                return i11;
            }
            if (this.f28778c && this.f28776a.isLayoutRequested()) {
                return 0;
            }
            int i12 = i8 - i10;
            if (i12 > 0) {
                return i12;
            }
            if (this.f28776a.isLayoutRequested() || i9 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return m31887c(this.f28776a.getContext());
        }

        /* JADX INFO: renamed from: f */
        private int m31889f() {
            int paddingTop = this.f28776a.getPaddingTop() + this.f28776a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f28776a.getLayoutParams();
            return m31888e(this.f28776a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* JADX INFO: renamed from: g */
        private int m31890g() {
            int paddingLeft = this.f28776a.getPaddingLeft() + this.f28776a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f28776a.getLayoutParams();
            return m31888e(this.f28776a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* JADX INFO: renamed from: h */
        private boolean m31891h(int i8) {
            return i8 > 0 || i8 == Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: i */
        private boolean m31892i(int i8, int i9) {
            return m31891h(i8) && m31891h(i9);
        }

        /* JADX INFO: renamed from: j */
        private void m31893j(int i8, int i9) {
            ArrayList arrayList = new ArrayList(this.f28777b);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((InterfaceC6530i) obj).mo31760e(i8, i9);
            }
        }

        /* JADX INFO: renamed from: a */
        void m31894a() {
            if (this.f28777b.isEmpty()) {
                return;
            }
            int iM31890g = m31890g();
            int iM31889f = m31889f();
            if (m31892i(iM31890g, iM31889f)) {
                m31893j(iM31890g, iM31889f);
                m31895b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m31895b() {
            ViewTreeObserver viewTreeObserver = this.f28776a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f28779d);
            }
            this.f28779d = null;
            this.f28777b.clear();
        }

        /* JADX INFO: renamed from: d */
        void m31896d(InterfaceC6530i interfaceC6530i) {
            int iM31890g = m31890g();
            int iM31889f = m31889f();
            if (m31892i(iM31890g, iM31889f)) {
                interfaceC6530i.mo31760e(iM31890g, iM31889f);
                return;
            }
            if (!this.f28777b.contains(interfaceC6530i)) {
                this.f28777b.add(interfaceC6530i);
            }
            if (this.f28779d == null) {
                ViewTreeObserver viewTreeObserver = this.f28776a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC8138a viewTreeObserverOnPreDrawListenerC8138a = new ViewTreeObserverOnPreDrawListenerC8138a(this);
                this.f28779d = viewTreeObserverOnPreDrawListenerC8138a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC8138a);
            }
        }

        /* JADX INFO: renamed from: k */
        void m31897k(InterfaceC6530i interfaceC6530i) {
            this.f28777b.remove(interfaceC6530i);
        }
    }

    public AbstractC6525d(View view) {
        this.f28771o = (View) AbstractC6725k.m32302e(view);
        this.f28770n = new a(view);
    }

    /* JADX INFO: renamed from: f */
    private Object m31882f() {
        return this.f28771o.getTag(f28769s);
    }

    /* JADX INFO: renamed from: l */
    private void m31883l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f28772p;
        if (onAttachStateChangeListener == null || this.f28774r) {
            return;
        }
        this.f28771o.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f28774r = true;
    }

    /* JADX INFO: renamed from: m */
    private void m31884m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f28772p;
        if (onAttachStateChangeListener == null || !this.f28774r) {
            return;
        }
        this.f28771o.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f28774r = false;
    }

    /* JADX INFO: renamed from: q */
    private void m31885q(Object obj) {
        this.f28771o.setTag(f28769s, obj);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: a */
    public final InterfaceC6467d mo23209a() {
        Object objM31882f = m31882f();
        if (objM31882f == null) {
            return null;
        }
        if (objM31882f instanceof InterfaceC6467d) {
            return (InterfaceC6467d) objM31882f;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: c */
    public final void mo23211c(InterfaceC6530i interfaceC6530i) {
        this.f28770n.m31896d(interfaceC6530i);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: d */
    public final void mo23212d(InterfaceC6467d interfaceC6467d) {
        m31885q(interfaceC6467d);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: g */
    public final void mo23214g(InterfaceC6530i interfaceC6530i) {
        this.f28770n.m31897k(interfaceC6530i);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: k */
    public final void mo23217k(Drawable drawable) {
        m31883l();
        m31886p(drawable);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: n */
    public final void mo4257n(Drawable drawable) {
        this.f28770n.m31895b();
        mo23340o(drawable);
        if (this.f28773q) {
            return;
        }
        m31884m();
    }

    /* JADX INFO: renamed from: o */
    protected abstract void mo23340o(Drawable drawable);

    public String toString() {
        return "Target for: " + this.f28771o;
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: b */
    public void mo23210b() {
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: e */
    public void mo23213e() {
    }

    @Override // p301g3.InterfaceC6191l
    /* JADX INFO: renamed from: i */
    public void mo23216i() {
    }

    /* JADX INFO: renamed from: p */
    protected void m31886p(Drawable drawable) {
    }
}
