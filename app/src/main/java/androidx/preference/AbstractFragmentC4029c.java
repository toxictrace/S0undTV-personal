package androidx.preference;

import android.R;
import android.app.DialogFragment;
import android.app.Fragment;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1537j;
import p101L1.AbstractC1539l;
import p101L1.AbstractC1540m;
import p101L1.DialogFragmentC1528a;
import p101L1.DialogFragmentC1529b;
import p101L1.DialogFragmentC1530c;

/* JADX INFO: renamed from: androidx.preference.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractFragmentC4029c extends Fragment implements C4032f.c, C4032f.a, C4032f.b, DialogPreference.InterfaceC4005a {

    /* JADX INFO: renamed from: o */
    private C4032f f18630o;

    /* JADX INFO: renamed from: p */
    RecyclerView f18631p;

    /* JADX INFO: renamed from: q */
    private boolean f18632q;

    /* JADX INFO: renamed from: r */
    private boolean f18633r;

    /* JADX INFO: renamed from: s */
    private Context f18634s;

    /* JADX INFO: renamed from: u */
    private Runnable f18636u;

    /* JADX INFO: renamed from: n */
    private final c f18629n = new c();

    /* JADX INFO: renamed from: t */
    private int f18635t = AbstractC1537j.f6482c;

    /* JADX INFO: renamed from: v */
    private final Handler f18637v = new a();

    /* JADX INFO: renamed from: w */
    private final Runnable f18638w = new b();

    /* JADX INFO: renamed from: androidx.preference.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            AbstractFragmentC4029c.this.m20500f();
        }
    }

    /* JADX INFO: renamed from: androidx.preference.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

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
        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = AbstractFragmentC4029c.this.f18631p;
            recyclerView.focusableViewAvailable(recyclerView);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c extends RecyclerView.AbstractC4091p {

        /* JADX INFO: renamed from: a */
        private Drawable f18641a;

        /* JADX INFO: renamed from: b */
        private int f18642b;

        /* JADX INFO: renamed from: c */
        private boolean f18643c = true;

        c() {
        }

        /* JADX INFO: renamed from: m */
        private boolean m20514m(View view, RecyclerView recyclerView) {
            RecyclerView.AbstractC4075F abstractC4075FM20952n0 = recyclerView.m20952n0(view);
            if (!(abstractC4075FM20952n0 instanceof C4033g) || !((C4033g) abstractC4075FM20952n0).m20569Q()) {
                return false;
            }
            boolean z8 = this.f18643c;
            int iIndexOfChild = recyclerView.indexOfChild(view);
            if (iIndexOfChild >= recyclerView.getChildCount() - 1) {
                return z8;
            }
            RecyclerView.AbstractC4075F abstractC4075FM20952n1 = recyclerView.m20952n0(recyclerView.getChildAt(iIndexOfChild + 1));
            return (abstractC4075FM20952n1 instanceof C4033g) && ((C4033g) abstractC4075FM20952n1).m20568P();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4091p
        /* JADX INFO: renamed from: e */
        public void mo20515e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C4071B c4071b) {
            if (m20514m(view, recyclerView)) {
                rect.bottom = this.f18642b;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4091p
        /* JADX INFO: renamed from: i */
        public void mo20516i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C4071B c4071b) {
            if (this.f18641a == null) {
                return;
            }
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = recyclerView.getChildAt(i8);
                if (m20514m(childAt, recyclerView)) {
                    int y8 = ((int) childAt.getY()) + childAt.getHeight();
                    this.f18641a.setBounds(0, y8, width, this.f18642b + y8);
                    this.f18641a.draw(canvas);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public void m20517j(boolean z8) {
            this.f18643c = z8;
        }

        /* JADX INFO: renamed from: k */
        public void m20518k(Drawable drawable) {
            if (drawable != null) {
                this.f18642b = drawable.getIntrinsicHeight();
            } else {
                this.f18642b = 0;
            }
            this.f18641a = drawable;
            AbstractFragmentC4029c.this.f18631p.m20885D0();
        }

        /* JADX INFO: renamed from: l */
        public void m20519l(int i8) {
            this.f18642b = i8;
            AbstractFragmentC4029c.this.f18631p.m20885D0();
        }
    }

    /* JADX INFO: renamed from: androidx.preference.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: d */
        boolean mo20520d(AbstractFragmentC4029c abstractFragmentC4029c, Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: b */
        boolean mo20521b(AbstractFragmentC4029c abstractFragmentC4029c, Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.c$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: c */
        boolean mo20522c(AbstractFragmentC4029c abstractFragmentC4029c, PreferenceScreen preferenceScreen);
    }

    /* JADX INFO: renamed from: p */
    private void m20493p() {
        if (this.f18637v.hasMessages(1)) {
            return;
        }
        this.f18637v.obtainMessage(1).sendToTarget();
    }

    /* JADX INFO: renamed from: q */
    private void m20494q() {
        if (this.f18630o == null) {
            throw new RuntimeException("This should be called after super.onCreate.");
        }
    }

    /* JADX INFO: renamed from: v */
    private void m20495v() {
        PreferenceScreen preferenceScreenM20504j = m20504j();
        if (preferenceScreenM20504j != null) {
            preferenceScreenM20504j.mo20401Z();
        }
        m20509o();
    }

    @Override // androidx.preference.DialogPreference.InterfaceC4005a
    /* JADX INFO: renamed from: a */
    public Preference mo20326a(CharSequence charSequence) {
        C4032f c4032f = this.f18630o;
        if (c4032f == null) {
            return null;
        }
        return c4032f.m20549b(charSequence);
    }

    @Override // androidx.preference.C4032f.a
    /* JADX INFO: renamed from: b */
    public void mo20496b(Preference preference) {
        DialogFragment dialogFragmentM7230i;
        boolean zMo20520d = mo20501g() instanceof d ? ((d) mo20501g()).mo20520d(this, preference) : false;
        if (!zMo20520d && (getActivity() instanceof d)) {
            zMo20520d = ((d) getActivity()).mo20520d(this, preference);
        }
        if (!zMo20520d && getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") == null) {
            if (preference instanceof EditTextPreference) {
                dialogFragmentM7230i = DialogFragmentC1528a.m7222i(preference.m20428v());
            } else if (preference instanceof ListPreference) {
                dialogFragmentM7230i = DialogFragmentC1529b.m7227i(preference.m20428v());
            } else {
                if (!(preference instanceof MultiSelectListPreference)) {
                    throw new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                }
                dialogFragmentM7230i = DialogFragmentC1530c.m7230i(preference.m20428v());
            }
            dialogFragmentM7230i.setTargetFragment(this, 0);
            dialogFragmentM7230i.show(getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
        }
    }

    @Override // androidx.preference.C4032f.b
    /* JADX INFO: renamed from: c */
    public void mo20497c(PreferenceScreen preferenceScreen) {
        if ((mo20501g() instanceof f ? ((f) mo20501g()).mo20522c(this, preferenceScreen) : false) || !(getActivity() instanceof f)) {
            return;
        }
        ((f) getActivity()).mo20522c(this, preferenceScreen);
    }

    @Override // androidx.preference.C4032f.c
    /* JADX INFO: renamed from: d */
    public boolean mo20498d(Preference preference) {
        boolean zMo20521b = false;
        if (preference.m20423s() != null) {
            zMo20521b = mo20501g() instanceof e ? ((e) mo20501g()).mo20521b(this, preference) : false;
            if (!zMo20521b && (getActivity() instanceof e)) {
                return ((e) getActivity()).mo20521b(this, preference);
            }
        }
        return zMo20521b;
    }

    /* JADX INFO: renamed from: e */
    public void m20499e(int i8) {
        m20494q();
        m20512t(this.f18630o.m20558n(this.f18634s, i8, m20504j()));
    }

    /* JADX INFO: renamed from: f */
    void m20500f() {
        PreferenceScreen preferenceScreenM20504j = m20504j();
        if (preferenceScreenM20504j != null) {
            m20502h().setAdapter(m20506l(preferenceScreenM20504j));
            preferenceScreenM20504j.mo20397T();
        }
        m20505k();
    }

    /* JADX INFO: renamed from: g */
    public abstract Fragment mo20501g();

    /* JADX INFO: renamed from: h */
    public final RecyclerView m20502h() {
        return this.f18631p;
    }

    /* JADX INFO: renamed from: i */
    public C4032f m20503i() {
        return this.f18630o;
    }

    /* JADX INFO: renamed from: j */
    public PreferenceScreen m20504j() {
        return this.f18630o.m20556l();
    }

    /* JADX INFO: renamed from: l */
    protected RecyclerView.AbstractC4083h m20506l(PreferenceScreen preferenceScreen) {
        return new C4030d(preferenceScreen);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo20507m(Bundle bundle, String str);

    /* JADX INFO: renamed from: n */
    public abstract RecyclerView mo20508n(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(AbstractC1534g.f6470i, typedValue, true);
        int i8 = typedValue.resourceId;
        if (i8 == 0) {
            i8 = AbstractC1539l.f6488a;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getActivity(), i8);
        this.f18634s = contextThemeWrapper;
        C4032f c4032f = new C4032f(contextThemeWrapper);
        this.f18630o = c4032f;
        c4032f.m20560s(this);
        mo20507m(bundle, getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.f18634s;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC1540m.f6573b1, AbstractC0449n.m2079a(context, AbstractC1534g.f6467f, R.attr.preferenceFragmentStyle), 0);
        this.f18635t = typedArrayObtainStyledAttributes.getResourceId(AbstractC1540m.f6577c1, this.f18635t);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC1540m.f6581d1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1540m.f6584e1, -1);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(AbstractC1540m.f6587f1, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.f18634s);
        View viewInflate = layoutInflaterCloneInContext.inflate(this.f18635t, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new RuntimeException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        RecyclerView recyclerViewMo20508n = mo20508n(layoutInflaterCloneInContext, viewGroup2, bundle);
        if (recyclerViewMo20508n == null) {
            throw new RuntimeException("Could not create RecyclerView");
        }
        this.f18631p = recyclerViewMo20508n;
        recyclerViewMo20508n.m20937i(this.f18629n);
        m20510r(drawable);
        if (dimensionPixelSize != -1) {
            m20511s(dimensionPixelSize);
        }
        this.f18629n.m20517j(z8);
        if (this.f18631p.getParent() == null) {
            viewGroup2.addView(this.f18631p);
        }
        this.f18637v.post(this.f18638w);
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        this.f18637v.removeCallbacks(this.f18638w);
        this.f18637v.removeMessages(1);
        if (this.f18632q) {
            m20495v();
        }
        this.f18631p = null;
        super.onDestroyView();
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreenM20504j = m20504j();
        if (preferenceScreenM20504j != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreenM20504j.m20424s0(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f18630o.m20561t(this);
        this.f18630o.m20559r(this);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f18630o.m20561t(null);
        this.f18630o.m20559r(null);
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        PreferenceScreen preferenceScreenM20504j;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreenM20504j = m20504j()) != null) {
            preferenceScreenM20504j.m20422r0(bundle2);
        }
        if (this.f18632q) {
            m20500f();
            Runnable runnable = this.f18636u;
            if (runnable != null) {
                runnable.run();
                this.f18636u = null;
            }
        }
        this.f18633r = true;
    }

    /* JADX INFO: renamed from: r */
    public void m20510r(Drawable drawable) {
        this.f18629n.m20518k(drawable);
    }

    /* JADX INFO: renamed from: s */
    public void m20511s(int i8) {
        this.f18629n.m20519l(i8);
    }

    /* JADX INFO: renamed from: t */
    public void m20512t(PreferenceScreen preferenceScreen) {
        if (!this.f18630o.m20562u(preferenceScreen) || preferenceScreen == null) {
            return;
        }
        m20509o();
        this.f18632q = true;
        if (this.f18633r) {
            m20493p();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m20513u(int i8, String str) {
        Preference preferenceM20447S0;
        m20494q();
        PreferenceScreen preferenceScreenM20558n = this.f18630o.m20558n(this.f18634s, i8, null);
        PreferenceScreen preferenceScreen = preferenceScreenM20558n;
        if (str != null) {
            preferenceM20447S0 = preferenceScreenM20558n.m20447S0(str);
            if (!(preferenceM20447S0 instanceof PreferenceScreen)) {
                preferenceScreen = preferenceM20447S0;
                throw new IllegalArgumentException("Preference object with key " + str + " is not a PreferenceScreen");
            }
        }
        preferenceScreen = preferenceM20447S0;
        m20512t(preferenceScreen);
    }

    /* JADX INFO: renamed from: k */
    protected void m20505k() {
    }

    /* JADX INFO: renamed from: o */
    protected void m20509o() {
    }
}
