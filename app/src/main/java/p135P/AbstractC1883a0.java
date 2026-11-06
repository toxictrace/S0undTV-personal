package p135P;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.AbstractC3307b;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p009B.AbstractC0108b;
import p144Q.C2031y;
import p144Q.InterfaceC2006B;

/* JADX INFO: renamed from: P.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1883a0 {

    /* JADX INFO: renamed from: a */
    private static Field f8162a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f8163b = false;

    /* JADX INFO: renamed from: c */
    private static final int[] f8164c = {AbstractC0108b.f306b, AbstractC0108b.f307c, AbstractC0108b.f318n, AbstractC0108b.f329y, AbstractC0108b.f285B, AbstractC0108b.f286C, AbstractC0108b.f287D, AbstractC0108b.f288E, AbstractC0108b.f289F, AbstractC0108b.f290G, AbstractC0108b.f308d, AbstractC0108b.f309e, AbstractC0108b.f310f, AbstractC0108b.f311g, AbstractC0108b.f312h, AbstractC0108b.f313i, AbstractC0108b.f314j, AbstractC0108b.f315k, AbstractC0108b.f316l, AbstractC0108b.f317m, AbstractC0108b.f319o, AbstractC0108b.f320p, AbstractC0108b.f321q, AbstractC0108b.f322r, AbstractC0108b.f323s, AbstractC0108b.f324t, AbstractC0108b.f325u, AbstractC0108b.f326v, AbstractC0108b.f327w, AbstractC0108b.f328x, AbstractC0108b.f330z, AbstractC0108b.f284A};

    /* JADX INFO: renamed from: d */
    private static final InterfaceC1849J f8165d = new InterfaceC1849J() { // from class: P.Z
        @Override // p135P.InterfaceC1849J
        /* JADX INFO: renamed from: a */
        public final C1891d mo8898a(C1891d c1891d) {
            return AbstractC1883a0.m8984a(c1891d);
        }
    };

    /* JADX INFO: renamed from: e */
    private static final e f8166e = new e();

    /* JADX INFO: renamed from: P.a0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends f {
        a(int i8, Class cls, int i9) {
            super(i8, cls, i9);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo9031c(View view) {
            return Boolean.valueOf(k.m9064c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9032d(View view, Boolean bool) {
            k.m9067f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo9033g(Boolean bool, Boolean bool2) {
            return !m9052a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: P.a0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends f {
        b(int i8, Class cls, int i9, int i10) {
            super(i8, cls, i9, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo9031c(View view) {
            return k.m9062a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9032d(View view, CharSequence charSequence) {
            k.m9066e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo9033g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: P.a0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends f {
        c(int i8, Class cls, int i9, int i10) {
            super(i8, cls, i9, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo9031c(View view) {
            return m.m9071b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9032d(View view, CharSequence charSequence) {
            m.m9073d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo9033g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: P.a0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends f {
        d(int i8, Class cls, int i9) {
            super(i8, cls, i9);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo9031c(View view) {
            return Boolean.valueOf(k.m9063b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo9032d(View view, Boolean bool) {
            k.m9065d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p135P.AbstractC1883a0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo9033g(Boolean bool, Boolean bool2) {
            return !m9052a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: P.a0$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class f {

        /* JADX INFO: renamed from: a */
        private final int f8168a;

        /* JADX INFO: renamed from: b */
        private final Class f8169b;

        /* JADX INFO: renamed from: c */
        private final int f8170c;

        /* JADX INFO: renamed from: d */
        private final int f8171d;

        f(int i8, Class cls, int i9) {
            this(i8, cls, 0, i9);
        }

        /* JADX INFO: renamed from: b */
        private boolean m9051b() {
            return Build.VERSION.SDK_INT >= this.f8170c;
        }

        /* JADX INFO: renamed from: a */
        boolean m9052a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* JADX INFO: renamed from: c */
        abstract Object mo9031c(View view);

        /* JADX INFO: renamed from: d */
        abstract void mo9032d(View view, Object obj);

        /* JADX INFO: renamed from: e */
        Object m9053e(View view) {
            if (m9051b()) {
                return mo9031c(view);
            }
            Object tag = view.getTag(this.f8168a);
            if (this.f8169b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        void m9054f(View view, Object obj) {
            if (m9051b()) {
                mo9032d(view, obj);
            } else if (mo9033g(m9053e(view), obj)) {
                AbstractC1883a0.m9000i(view);
                view.setTag(this.f8168a, obj);
                AbstractC1883a0.m8971N(view, this.f8171d);
            }
        }

        /* JADX INFO: renamed from: g */
        abstract boolean mo9033g(Object obj, Object obj2);

        f(int i8, Class cls, int i9, int i10) {
            this.f8168a = i8;
            this.f8169b = cls;
            this.f8171d = i9;
            this.f8170c = i10;
        }
    }

    /* JADX INFO: renamed from: P.a0$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class g {
        /* JADX INFO: renamed from: a */
        static WindowInsets m9055a(View view, WindowInsets windowInsets) {
            return AbstractC1897f0.f8207b ? AbstractC1897f0.m9140b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }
    }

    /* JADX INFO: renamed from: P.a0$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class h {

        /* JADX INFO: renamed from: P.a0$h$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            C1935y0 f8172a = null;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ View f8173b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC1845H f8174c;

            a(View view, InterfaceC1845H interfaceC1845H) {
                this.f8173b = view;
                this.f8174c = interfaceC1845H;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C1935y0 c1935y0M9256D = C1935y0.m9256D(windowInsets, view);
                int i8 = Build.VERSION.SDK_INT;
                if (i8 < 30) {
                    h.m9056a(windowInsets, this.f8173b);
                    if (c1935y0M9256D.equals(this.f8172a)) {
                        return this.f8174c.mo8894a(view, c1935y0M9256D).m9259B();
                    }
                }
                this.f8172a = c1935y0M9256D;
                C1935y0 c1935y0Mo8894a = this.f8174c.mo8894a(view, c1935y0M9256D);
                if (i8 >= 30) {
                    return c1935y0Mo8894a.m9259B();
                }
                AbstractC1883a0.m8985a0(view);
                return c1935y0Mo8894a.m9259B();
            }
        }

        /* JADX INFO: renamed from: a */
        static void m9056a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(AbstractC0108b.f304U);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* JADX INFO: renamed from: b */
        static C1935y0 m9057b(View view, C1935y0 c1935y0, Rect rect) {
            WindowInsets windowInsetsM9259B = c1935y0.m9259B();
            if (windowInsetsM9259B != null) {
                return C1935y0.m9256D(view.computeSystemWindowInsets(windowInsetsM9259B, rect), view);
            }
            rect.setEmpty();
            return c1935y0;
        }

        /* JADX INFO: renamed from: c */
        static void m9058c(View view, InterfaceC1845H interfaceC1845H) {
            a aVar = interfaceC1845H != null ? new a(view, interfaceC1845H) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(AbstractC0108b.f296M, aVar);
            }
            if (view.getTag(AbstractC0108b.f295L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(AbstractC0108b.f304U));
            }
        }
    }

    /* JADX INFO: renamed from: P.a0$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class i {
        /* JADX INFO: renamed from: a */
        public static C1935y0 m9059a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C1935y0 c1935y0M9255C = C1935y0.m9255C(rootWindowInsets);
            c1935y0M9255C.m9281w(c1935y0M9255C);
            c1935y0M9255C.m9274o(view.getRootView());
            return c1935y0M9255C;
        }
    }

    /* JADX INFO: renamed from: P.a0$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class j {
        /* JADX INFO: renamed from: a */
        static int m9060a(View view) {
            return view.getImportantForAutofill();
        }

        /* JADX INFO: renamed from: b */
        static void m9061b(View view, int i8) {
            view.setImportantForAutofill(i8);
        }
    }

    /* JADX INFO: renamed from: P.a0$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class k {
        /* JADX INFO: renamed from: a */
        static CharSequence m9062a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: renamed from: b */
        static boolean m9063b(View view) {
            return view.isAccessibilityHeading();
        }

        /* JADX INFO: renamed from: c */
        static boolean m9064c(View view) {
            return view.isScreenReaderFocusable();
        }

        /* JADX INFO: renamed from: d */
        static void m9065d(View view, boolean z8) {
            view.setAccessibilityHeading(z8);
        }

        /* JADX INFO: renamed from: e */
        static void m9066e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* JADX INFO: renamed from: f */
        static void m9067f(View view, boolean z8) {
            view.setScreenReaderFocusable(z8);
        }
    }

    /* JADX INFO: renamed from: P.a0$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class l {
        /* JADX INFO: renamed from: a */
        static View.AccessibilityDelegate m9068a(View view) {
            return view.getAccessibilityDelegate();
        }

        /* JADX INFO: renamed from: b */
        static void m9069b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i8, int i9) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i8, i9);
        }
    }

    /* JADX INFO: renamed from: P.a0$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class m {
        /* JADX INFO: renamed from: a */
        static WindowInsets m9070a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        static CharSequence m9071b(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: renamed from: c */
        public static C1887b1 m9072c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C1887b1.m9084d(windowInsetsController);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        static void m9073d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: P.a0$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class n {
        /* JADX INFO: renamed from: a */
        public static String[] m9074a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        /* JADX INFO: renamed from: b */
        public static C1891d m9075b(View view, C1891d c1891d) {
            ContentInfo contentInfoM9107f = c1891d.m9107f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM9107f);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM9107f ? c1891d : C1891d.m9103g(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: renamed from: P.a0$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class o {

        /* JADX INFO: renamed from: d */
        private static final ArrayList f8175d = new ArrayList();

        /* JADX INFO: renamed from: a */
        private WeakHashMap f8176a = null;

        /* JADX INFO: renamed from: b */
        private SparseArray f8177b = null;

        /* JADX INFO: renamed from: c */
        private WeakReference f8178c = null;

        o() {
        }

        /* JADX INFO: renamed from: a */
        static o m9076a(View view) {
            o oVar = (o) view.getTag(AbstractC0108b.f302S);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o();
            view.setTag(AbstractC0108b.f302S, oVar2);
            return oVar2;
        }

        /* JADX INFO: renamed from: c */
        private View m9077c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f8176a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewM9077c = m9077c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewM9077c != null) {
                            return viewM9077c;
                        }
                    }
                }
                if (m9079e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        private SparseArray m9078d() {
            if (this.f8177b == null) {
                this.f8177b = new SparseArray();
            }
            return this.f8177b;
        }

        /* JADX INFO: renamed from: e */
        private boolean m9079e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(AbstractC0108b.f303T);
            if (arrayList == null || (size = arrayList.size() - 1) < 0) {
                return false;
            }
            AbstractC3307b.m14783a(arrayList.get(size));
            throw null;
        }

        /* JADX INFO: renamed from: g */
        private void m9080g() {
            WeakHashMap weakHashMap = this.f8176a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f8175d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f8176a == null) {
                        this.f8176a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f8175d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f8176a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f8176a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m9081b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m9080g();
            }
            View viewM9077c = m9077c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM9077c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m9078d().put(keyCode, new WeakReference(viewM9077c));
                }
            }
            return viewM9077c != null;
        }

        /* JADX INFO: renamed from: f */
        boolean m9082f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f8178c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f8178c = new WeakReference(keyEvent);
            SparseArray sparseArrayM9078d = m9078d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayM9078d.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayM9078d.valueAt(iIndexOfKey);
                sparseArrayM9078d.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayM9078d.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                m9079e(view, keyEvent);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: A */
    public static C1935y0 m8958A(View view) {
        return i.m9059a(view);
    }

    /* JADX INFO: renamed from: B */
    public static CharSequence m8959B(View view) {
        return (CharSequence) m9023t0().m9053e(view);
    }

    /* JADX INFO: renamed from: C */
    public static String m8960C(View view) {
        return view.getTransitionName();
    }

    /* JADX INFO: renamed from: D */
    public static float m8961D(View view) {
        return view.getTranslationZ();
    }

    /* JADX INFO: renamed from: E */
    public static C1887b1 m8962E(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.m9072c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return AbstractC1905j0.m9160a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    public static int m8963F(View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* JADX INFO: renamed from: G */
    public static float m8964G(View view) {
        return view.getZ();
    }

    /* JADX INFO: renamed from: H */
    public static boolean m8965H(View view) {
        return m9004k(view) != null;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m8966I(View view) {
        return view.hasTransientState();
    }

    /* JADX INFO: renamed from: J */
    public static boolean m8967J(View view) {
        Boolean bool = (Boolean) m8986b().m9053e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: K */
    public static boolean m8968K(View view) {
        return view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: L */
    public static boolean m8969L(View view) {
        return view.isLaidOut();
    }

    /* JADX INFO: renamed from: M */
    public static boolean m8970M(View view) {
        Boolean bool = (Boolean) m8989c0().m9053e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: N */
    static void m8971N(View view, int i8) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z8 = m9008m(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z8) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z8 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i8);
                if (z8) {
                    accessibilityEventObtain.getText().add(m9008m(view));
                    m9007l0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i8 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i8);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m9008m(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i8);
                } catch (AbstractMethodError e9) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e9);
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m8972O(View view, int i8) {
        view.offsetLeftAndRight(i8);
    }

    /* JADX INFO: renamed from: P */
    public static void m8973P(View view, int i8) {
        view.offsetTopAndBottom(i8);
    }

    /* JADX INFO: renamed from: Q */
    public static C1935y0 m8974Q(View view, C1935y0 c1935y0) {
        WindowInsets windowInsetsM9259B = c1935y0.m9259B();
        if (windowInsetsM9259B != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsM9259B);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsM9259B)) {
                return C1935y0.m9256D(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return c1935y0;
    }

    /* JADX INFO: renamed from: R */
    public static void m8975R(View view, C2031y c2031y) {
        view.onInitializeAccessibilityNodeInfo(c2031y.m9544R0());
    }

    /* JADX INFO: renamed from: S */
    private static f m8976S() {
        return new b(AbstractC0108b.f294K, CharSequence.class, 8, 28);
    }

    /* JADX INFO: renamed from: T */
    public static C1891d m8977T(View view, C1891d c1891d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c1891d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.m9075b(view, c1891d);
        }
        InterfaceC1847I interfaceC1847I = (InterfaceC1847I) view.getTag(AbstractC0108b.f297N);
        if (interfaceC1847I == null) {
            return m9020s(view).mo8898a(c1891d);
        }
        C1891d c1891dMo8896a = interfaceC1847I.mo8896a(view, c1891d);
        if (c1891dMo8896a == null) {
            return null;
        }
        return m9020s(view).mo8898a(c1891dMo8896a);
    }

    /* JADX INFO: renamed from: U */
    public static void m8978U(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: V */
    public static void m8979V(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: W */
    public static void m8980W(View view, Runnable runnable, long j8) {
        view.postOnAnimationDelayed(runnable, j8);
    }

    /* JADX INFO: renamed from: X */
    public static void m8981X(View view, int i8) {
        m8982Y(i8, view);
        m8971N(view, 0);
    }

    /* JADX INFO: renamed from: Y */
    private static void m8982Y(int i8, View view) {
        List listM9010n = m9010n(view);
        for (int i9 = 0; i9 < listM9010n.size(); i9++) {
            if (((C2031y.a) listM9010n.get(i9)).m9593b() == i8) {
                listM9010n.remove(i9);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public static void m8983Z(View view, C2031y.a aVar, CharSequence charSequence, InterfaceC2006B interfaceC2006B) {
        if (interfaceC2006B == null && charSequence == null) {
            m8981X(view, aVar.m9593b());
        } else {
            m8990d(view, aVar.m9592a(charSequence, interfaceC2006B));
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static void m8985a0(View view) {
        view.requestApplyInsets();
    }

    /* JADX INFO: renamed from: b */
    private static f m8986b() {
        return new d(AbstractC0108b.f293J, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: b0 */
    public static void m8987b0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i8, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.m9069b(view, context, iArr, attributeSet, typedArray, i8, i9);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m8988c(View view, CharSequence charSequence, InterfaceC2006B interfaceC2006B) {
        int iM9012o = m9012o(view, charSequence);
        if (iM9012o != -1) {
            m8990d(view, new C2031y.a(iM9012o, charSequence, interfaceC2006B));
        }
        return iM9012o;
    }

    /* JADX INFO: renamed from: c0 */
    private static f m8989c0() {
        return new a(AbstractC0108b.f299P, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: d */
    private static void m8990d(View view, C2031y.a aVar) {
        m9000i(view);
        m8982Y(aVar.m9593b(), view);
        m9010n(view).add(aVar);
        m8971N(view, 0);
    }

    /* JADX INFO: renamed from: d0 */
    public static void m8991d0(View view, C1882a c1882a) {
        if (c1882a == null && (m9004k(view) instanceof C1882a.a)) {
            c1882a = new C1882a();
        }
        m9007l0(view);
        view.setAccessibilityDelegate(c1882a == null ? null : c1882a.m8952d());
    }

    /* JADX INFO: renamed from: e */
    public static C1935y0 m8992e(View view, C1935y0 c1935y0, Rect rect) {
        return h.m9057b(view, c1935y0, rect);
    }

    /* JADX INFO: renamed from: e0 */
    public static void m8993e0(View view, boolean z8) {
        m8986b().m9054f(view, Boolean.valueOf(z8));
    }

    /* JADX INFO: renamed from: f */
    public static C1935y0 m8994f(View view, C1935y0 c1935y0) {
        WindowInsets windowInsetsM9259B = c1935y0.m9259B();
        if (windowInsetsM9259B != null) {
            WindowInsets windowInsetsM9070a = Build.VERSION.SDK_INT >= 30 ? m.m9070a(view, windowInsetsM9259B) : g.m9055a(view, windowInsetsM9259B);
            if (!windowInsetsM9070a.equals(windowInsetsM9259B)) {
                return C1935y0.m9256D(windowInsetsM9070a, view);
            }
        }
        return c1935y0;
    }

    /* JADX INFO: renamed from: f0 */
    public static void m8995f0(View view, CharSequence charSequence) {
        m8976S().m9054f(view, charSequence);
        if (charSequence != null) {
            f8166e.m9049a(view);
        } else {
            f8166e.m9050d(view);
        }
    }

    /* JADX INFO: renamed from: g */
    static boolean m8996g(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.m9076a(view).m9081b(view, keyEvent);
    }

    /* JADX INFO: renamed from: g0 */
    public static void m8997g0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* JADX INFO: renamed from: h */
    static boolean m8998h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.m9076a(view).m9082f(keyEvent);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m8999h0(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    /* JADX INFO: renamed from: i */
    static void m9000i(View view) {
        C1882a c1882aM9002j = m9002j(view);
        if (c1882aM9002j == null) {
            c1882aM9002j = new C1882a();
        }
        m8991d0(view, c1882aM9002j);
    }

    /* JADX INFO: renamed from: i0 */
    public static void m9001i0(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    /* JADX INFO: renamed from: j */
    public static C1882a m9002j(View view) {
        View.AccessibilityDelegate accessibilityDelegateM9004k = m9004k(view);
        if (accessibilityDelegateM9004k == null) {
            return null;
        }
        return accessibilityDelegateM9004k instanceof C1882a.a ? ((C1882a.a) accessibilityDelegateM9004k).f8161a : new C1882a(accessibilityDelegateM9004k);
    }

    /* JADX INFO: renamed from: j0 */
    public static void m9003j0(View view, float f9) {
        view.setElevation(f9);
    }

    /* JADX INFO: renamed from: k */
    private static View.AccessibilityDelegate m9004k(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.m9068a(view) : m9006l(view);
    }

    /* JADX INFO: renamed from: k0 */
    public static void m9005k0(View view, int i8) {
        view.setImportantForAccessibility(i8);
    }

    /* JADX INFO: renamed from: l */
    private static View.AccessibilityDelegate m9006l(View view) {
        if (f8163b) {
            return null;
        }
        if (f8162a == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f8162a = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f8163b = true;
                return null;
            }
        }
        try {
            Object obj = f8162a.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f8163b = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: l0 */
    private static void m9007l0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: m */
    public static CharSequence m9008m(View view) {
        return (CharSequence) m8976S().m9053e(view);
    }

    /* JADX INFO: renamed from: m0 */
    public static void m9009m0(View view, int i8) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.m9061b(view, i8);
        }
    }

    /* JADX INFO: renamed from: n */
    private static List m9010n(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(AbstractC0108b.f291H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(AbstractC0108b.f291H, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: n0 */
    public static void m9011n0(View view, InterfaceC1845H interfaceC1845H) {
        h.m9058c(view, interfaceC1845H);
    }

    /* JADX INFO: renamed from: o */
    private static int m9012o(View view, CharSequence charSequence) {
        List listM9010n = m9010n(view);
        for (int i8 = 0; i8 < listM9010n.size(); i8++) {
            if (TextUtils.equals(charSequence, ((C2031y.a) listM9010n.get(i8)).m9594c())) {
                return ((C2031y.a) listM9010n.get(i8)).m9593b();
            }
        }
        int i9 = -1;
        int i10 = 0;
        while (true) {
            int[] iArr = f8164c;
            if (i10 >= iArr.length || i9 != -1) {
                break;
            }
            int i11 = iArr[i10];
            boolean z8 = true;
            for (int i12 = 0; i12 < listM9010n.size(); i12++) {
                z8 &= ((C2031y.a) listM9010n.get(i12)).m9593b() != i11;
            }
            if (z8) {
                i9 = i11;
            }
            i10++;
        }
        return i9;
    }

    /* JADX INFO: renamed from: o0 */
    public static void m9013o0(View view, CharSequence charSequence) {
        m9023t0().m9054f(view, charSequence);
    }

    /* JADX INFO: renamed from: p */
    public static ColorStateList m9014p(View view) {
        return view.getBackgroundTintList();
    }

    /* JADX INFO: renamed from: p0 */
    public static void m9015p0(View view, String str) {
        view.setTransitionName(str);
    }

    /* JADX INFO: renamed from: q */
    public static PorterDuff.Mode m9016q(View view) {
        return view.getBackgroundTintMode();
    }

    /* JADX INFO: renamed from: q0 */
    public static void m9017q0(View view, float f9) {
        view.setTranslationZ(f9);
    }

    /* JADX INFO: renamed from: r */
    public static Display m9018r(View view) {
        return view.getDisplay();
    }

    /* JADX INFO: renamed from: r0 */
    public static void m9019r0(View view, C1907k0.b bVar) {
        C1907k0.m9166e(view, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    private static InterfaceC1849J m9020s(View view) {
        return view instanceof InterfaceC1849J ? (InterfaceC1849J) view : f8165d;
    }

    /* JADX INFO: renamed from: s0 */
    public static void m9021s0(View view, float f9) {
        view.setZ(f9);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m9022t(View view) {
        return view.getFitsSystemWindows();
    }

    /* JADX INFO: renamed from: t0 */
    private static f m9023t0() {
        return new c(AbstractC0108b.f300Q, CharSequence.class, 64, 30);
    }

    /* JADX INFO: renamed from: u */
    public static int m9024u(View view) {
        return view.getImportantForAccessibility();
    }

    /* JADX INFO: renamed from: u0 */
    public static void m9025u0(View view) {
        view.stopNestedScroll();
    }

    /* JADX INFO: renamed from: v */
    public static int m9026v(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.m9060a(view);
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public static int m9027w(View view) {
        return view.getLayoutDirection();
    }

    /* JADX INFO: renamed from: x */
    public static int m9028x(View view) {
        return view.getMinimumHeight();
    }

    /* JADX INFO: renamed from: y */
    public static int m9029y(View view) {
        return view.getMinimumWidth();
    }

    /* JADX INFO: renamed from: z */
    public static String[] m9030z(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.m9074a(view) : (String[]) view.getTag(AbstractC0108b.f298O);
    }

    /* JADX INFO: renamed from: P.a0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: n */
        private final WeakHashMap f8167n = new WeakHashMap();

        e() {
        }

        /* JADX INFO: renamed from: b */
        private void m9046b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z8 = view.isShown() && view.getWindowVisibility() == 0;
            if (zBooleanValue != z8) {
                AbstractC1883a0.m8971N(view, z8 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z8));
            }
        }

        /* JADX INFO: renamed from: c */
        private void m9047c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: e */
        private void m9048e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: a */
        void m9049a(View view) {
            this.f8167n.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m9047c(view);
            }
        }

        /* JADX INFO: renamed from: d */
        void m9050d(View view) {
            this.f8167n.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m9048e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f8167n.entrySet().iterator();
                while (it.hasNext()) {
                    m9046b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m9047c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C1891d m8984a(C1891d c1891d) {
        return c1891d;
    }
}
