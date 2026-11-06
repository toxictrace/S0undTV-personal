package androidx.preference;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p045F.AbstractC0449n;
import p101L1.AbstractC1532e;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1536i;
import p101L1.AbstractC1537j;
import p101L1.AbstractC1538k;
import p101L1.AbstractC1540m;
import p135P.AbstractC1883a0;
import p144Q.C2031y;
import p317i.AbstractC6285a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: A */
    private String f18535A;

    /* JADX INFO: renamed from: B */
    private Bundle f18536B;

    /* JADX INFO: renamed from: C */
    private boolean f18537C;

    /* JADX INFO: renamed from: D */
    private boolean f18538D;

    /* JADX INFO: renamed from: E */
    private boolean f18539E;

    /* JADX INFO: renamed from: F */
    private boolean f18540F;

    /* JADX INFO: renamed from: G */
    private String f18541G;

    /* JADX INFO: renamed from: H */
    private Object f18542H;

    /* JADX INFO: renamed from: I */
    private boolean f18543I;

    /* JADX INFO: renamed from: J */
    private boolean f18544J;

    /* JADX INFO: renamed from: K */
    private boolean f18545K;

    /* JADX INFO: renamed from: L */
    private boolean f18546L;

    /* JADX INFO: renamed from: M */
    private boolean f18547M;

    /* JADX INFO: renamed from: N */
    private boolean f18548N;

    /* JADX INFO: renamed from: O */
    private boolean f18549O;

    /* JADX INFO: renamed from: P */
    private boolean f18550P;

    /* JADX INFO: renamed from: Q */
    private boolean f18551Q;

    /* JADX INFO: renamed from: R */
    private boolean f18552R;

    /* JADX INFO: renamed from: S */
    private int f18553S;

    /* JADX INFO: renamed from: T */
    private int f18554T;

    /* JADX INFO: renamed from: U */
    private InterfaceC4014c f18555U;

    /* JADX INFO: renamed from: V */
    private List f18556V;

    /* JADX INFO: renamed from: W */
    private PreferenceGroup f18557W;

    /* JADX INFO: renamed from: X */
    private boolean f18558X;

    /* JADX INFO: renamed from: Y */
    private boolean f18559Y;

    /* JADX INFO: renamed from: Z */
    private ViewOnCreateContextMenuListenerC4016e f18560Z;

    /* JADX INFO: renamed from: a0 */
    private InterfaceC4017f f18561a0;

    /* JADX INFO: renamed from: b0 */
    private final View.OnClickListener f18562b0;

    /* JADX INFO: renamed from: n */
    private Context f18563n;

    /* JADX INFO: renamed from: o */
    private C4032f f18564o;

    /* JADX INFO: renamed from: p */
    private long f18565p;

    /* JADX INFO: renamed from: q */
    private boolean f18566q;

    /* JADX INFO: renamed from: r */
    private InterfaceC4015d f18567r;

    /* JADX INFO: renamed from: s */
    private int f18568s;

    /* JADX INFO: renamed from: t */
    private int f18569t;

    /* JADX INFO: renamed from: u */
    private CharSequence f18570u;

    /* JADX INFO: renamed from: v */
    private CharSequence f18571v;

    /* JADX INFO: renamed from: w */
    private int f18572w;

    /* JADX INFO: renamed from: x */
    private Drawable f18573x;

    /* JADX INFO: renamed from: y */
    private String f18574y;

    /* JADX INFO: renamed from: z */
    private Intent f18575z;

    /* JADX INFO: renamed from: androidx.preference.Preference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnClickListenerC4012a implements View.OnClickListener {
        ViewOnClickListenerC4012a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.mo20318j0(view);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4013b extends AbsSavedState {
        public static final Parcelable.Creator<C4013b> CREATOR = new a();

        /* JADX INFO: renamed from: androidx.preference.Preference$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4013b createFromParcel(Parcel parcel) {
                return new C4013b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4013b[] newArray(int i8) {
                return new C4013b[i8];
            }
        }

        public C4013b(Parcel parcel) {
            super(parcel);
        }

        public C4013b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC4014c {
        /* JADX INFO: renamed from: c */
        void mo20440c(Preference preference);

        /* JADX INFO: renamed from: e */
        void mo20441e(Preference preference);

        /* JADX INFO: renamed from: f */
        void mo20442f(Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4015d {
        /* JADX INFO: renamed from: a */
        boolean mo20443a(Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class ViewOnCreateContextMenuListenerC4016e implements View.OnCreateContextMenuListener, MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: n */
        private final Preference f18577n;

        ViewOnCreateContextMenuListenerC4016e(Preference preference) {
            this.f18577n = preference;
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            CharSequence charSequenceMo20344G = this.f18577n.mo20344G();
            if (!this.f18577n.m20389L() || TextUtils.isEmpty(charSequenceMo20344G)) {
                return;
            }
            contextMenu.setHeaderTitle(charSequenceMo20344G);
            contextMenu.add(0, 0, 0, AbstractC1538k.f6483a).setOnMenuItemClickListener(this);
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            ClipboardManager clipboardManager = (ClipboardManager) this.f18577n.m20418p().getSystemService("clipboard");
            CharSequence charSequenceMo20344G = this.f18577n.mo20344G();
            clipboardManager.setPrimaryClip(ClipData.newPlainText("Preference", charSequenceMo20344G));
            Toast.makeText(this.f18577n.m20418p(), this.f18577n.m20418p().getString(AbstractC1538k.f6486d, charSequenceMo20344G), 0).show();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.preference.Preference$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4017f {
        /* JADX INFO: renamed from: a */
        CharSequence mo20341a(Preference preference);
    }

    public Preference(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f18568s = Integer.MAX_VALUE;
        this.f18569t = 0;
        this.f18537C = true;
        this.f18538D = true;
        this.f18540F = true;
        this.f18543I = true;
        this.f18544J = true;
        this.f18545K = true;
        this.f18546L = true;
        this.f18547M = true;
        this.f18549O = true;
        this.f18552R = true;
        this.f18553S = AbstractC1537j.f6481b;
        this.f18562b0 = new ViewOnClickListenerC4012a();
        this.f18563n = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6619q0, i8, i9);
        this.f18572w = AbstractC0449n.m2092n(typedArrayObtainStyledAttributes, AbstractC1540m.f6532O0, AbstractC1540m.f6622r0, 0);
        this.f18574y = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6541R0, AbstractC1540m.f6640x0);
        this.f18570u = AbstractC0449n.m2094p(typedArrayObtainStyledAttributes, AbstractC1540m.f6565Z0, AbstractC1540m.f6634v0);
        this.f18571v = AbstractC0449n.m2094p(typedArrayObtainStyledAttributes, AbstractC1540m.f6562Y0, AbstractC1540m.f6643y0);
        this.f18568s = AbstractC0449n.m2082d(typedArrayObtainStyledAttributes, AbstractC1540m.f6547T0, AbstractC1540m.f6646z0, Integer.MAX_VALUE);
        this.f18535A = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6529N0, AbstractC1540m.f6502E0);
        this.f18553S = AbstractC0449n.m2092n(typedArrayObtainStyledAttributes, AbstractC1540m.f6544S0, AbstractC1540m.f6631u0, AbstractC1537j.f6481b);
        this.f18554T = AbstractC0449n.m2092n(typedArrayObtainStyledAttributes, AbstractC1540m.f6569a1, AbstractC1540m.f6490A0, 0);
        this.f18537C = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6526M0, AbstractC1540m.f6628t0, true);
        this.f18538D = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6553V0, AbstractC1540m.f6637w0, true);
        this.f18540F = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6550U0, AbstractC1540m.f6625s0, true);
        this.f18541G = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6520K0, AbstractC1540m.f6493B0);
        int i10 = AbstractC1540m.f6511H0;
        this.f18546L = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i10, i10, this.f18538D);
        int i11 = AbstractC1540m.f6514I0;
        this.f18547M = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i11, i11, this.f18538D);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1540m.f6517J0)) {
            this.f18542H = mo20334a0(typedArrayObtainStyledAttributes, AbstractC1540m.f6517J0);
        } else if (typedArrayObtainStyledAttributes.hasValue(AbstractC1540m.f6496C0)) {
            this.f18542H = mo20334a0(typedArrayObtainStyledAttributes, AbstractC1540m.f6496C0);
        }
        this.f18552R = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6556W0, AbstractC1540m.f6499D0, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(AbstractC1540m.f6559X0);
        this.f18548N = zHasValue;
        if (zHasValue) {
            this.f18549O = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6559X0, AbstractC1540m.f6505F0, true);
        }
        this.f18550P = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6535P0, AbstractC1540m.f6508G0, false);
        int i12 = AbstractC1540m.f6538Q0;
        this.f18545K = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i12, i12, true);
        int i13 = AbstractC1540m.f6523L0;
        this.f18551Q = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i13, i13, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: N0 */
    private void m20362N0(SharedPreferences.Editor editor) {
        if (this.f18564o.m20565x()) {
            editor.apply();
        }
    }

    /* JADX INFO: renamed from: O0 */
    private void m20363O0() {
        Preference preferenceM20417o;
        String str = this.f18541G;
        if (str == null || (preferenceM20417o = m20417o(str)) == null) {
            return;
        }
        preferenceM20417o.m20364P0(this);
    }

    /* JADX INFO: renamed from: P0 */
    private void m20364P0(Preference preference) {
        List list = this.f18556V;
        if (list != null) {
            list.remove(preference);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m20365n() {
        m20375D();
        if (m20391M0() && m20379F().contains(this.f18574y)) {
            m20407h0(true, null);
            return;
        }
        Object obj = this.f18542H;
        if (obj != null) {
            m20407h0(false, obj);
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m20366o0() {
        if (TextUtils.isEmpty(this.f18541G)) {
            return;
        }
        Preference preferenceM20417o = m20417o(this.f18541G);
        if (preferenceM20417o != null) {
            preferenceM20417o.m20367p0(this);
            return;
        }
        throw new IllegalStateException("Dependency \"" + this.f18541G + "\" not found for preference \"" + this.f18574y + "\" (title: \"" + ((Object) this.f18570u) + "\"");
    }

    /* JADX INFO: renamed from: p0 */
    private void m20367p0(Preference preference) {
        if (this.f18556V == null) {
            this.f18556V = new ArrayList();
        }
        this.f18556V.add(preference);
        preference.m20400Y(this, mo20331L0());
    }

    /* JADX INFO: renamed from: u0 */
    private void m20368u0(View view, boolean z8) {
        view.setEnabled(z8);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                m20368u0(viewGroup.getChildAt(childCount), z8);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    protected int m20369A(int i8) {
        if (!m20391M0()) {
            return i8;
        }
        m20375D();
        return this.f18564o.m20557m().getInt(this.f18574y, i8);
    }

    /* JADX INFO: renamed from: A0 */
    final void m20370A0(InterfaceC4014c interfaceC4014c) {
        this.f18555U = interfaceC4014c;
    }

    /* JADX INFO: renamed from: B */
    protected String m20371B(String str) {
        if (!m20391M0()) {
            return str;
        }
        m20375D();
        return this.f18564o.m20557m().getString(this.f18574y, str);
    }

    /* JADX INFO: renamed from: B0 */
    public void m20372B0(InterfaceC4015d interfaceC4015d) {
        this.f18567r = interfaceC4015d;
    }

    /* JADX INFO: renamed from: C */
    public Set m20373C(Set set) {
        if (!m20391M0()) {
            return set;
        }
        m20375D();
        return this.f18564o.m20557m().getStringSet(this.f18574y, set);
    }

    /* JADX INFO: renamed from: C0 */
    public void m20374C0(int i8) {
        if (i8 != this.f18568s) {
            this.f18568s = i8;
            m20396S();
        }
    }

    /* JADX INFO: renamed from: D */
    public AbstractC1532e m20375D() {
        C4032f c4032f = this.f18564o;
        if (c4032f != null) {
            c4032f.m20555k();
        }
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public void m20376D0(boolean z8) {
        this.f18540F = z8;
    }

    /* JADX INFO: renamed from: E */
    public C4032f m20377E() {
        return this.f18564o;
    }

    /* JADX INFO: renamed from: E0 */
    public void m20378E0(boolean z8) {
        if (this.f18538D != z8) {
            this.f18538D = z8;
            mo20329Q();
        }
    }

    /* JADX INFO: renamed from: F */
    public SharedPreferences m20379F() {
        if (this.f18564o == null) {
            return null;
        }
        m20375D();
        return this.f18564o.m20557m();
    }

    /* JADX INFO: renamed from: F0 */
    public void m20380F0(int i8) {
        mo20345G0(this.f18563n.getString(i8));
    }

    /* JADX INFO: renamed from: G */
    public CharSequence mo20344G() {
        return m20381H() != null ? m20381H().mo20341a(this) : this.f18571v;
    }

    /* JADX INFO: renamed from: G0 */
    public void mo20345G0(CharSequence charSequence) {
        if (m20381H() != null) {
            throw new IllegalStateException("Preference already has a SummaryProvider set.");
        }
        if (TextUtils.equals(this.f18571v, charSequence)) {
            return;
        }
        this.f18571v = charSequence;
        mo20329Q();
    }

    /* JADX INFO: renamed from: H */
    public final InterfaceC4017f m20381H() {
        return this.f18561a0;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m20382H0(InterfaceC4017f interfaceC4017f) {
        this.f18561a0 = interfaceC4017f;
        mo20329Q();
    }

    /* JADX INFO: renamed from: I */
    public CharSequence m20383I() {
        return this.f18570u;
    }

    /* JADX INFO: renamed from: I0 */
    public void m20384I0(int i8) {
        m20386J0(this.f18563n.getString(i8));
    }

    /* JADX INFO: renamed from: J */
    public final int m20385J() {
        return this.f18554T;
    }

    /* JADX INFO: renamed from: J0 */
    public void m20386J0(CharSequence charSequence) {
        if ((charSequence != null || this.f18570u == null) && (charSequence == null || charSequence.equals(this.f18570u))) {
            return;
        }
        this.f18570u = charSequence;
        mo20329Q();
    }

    /* JADX INFO: renamed from: K */
    public boolean m20387K() {
        return !TextUtils.isEmpty(this.f18574y);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m20388K0(boolean z8) {
        if (this.f18545K != z8) {
            this.f18545K = z8;
            InterfaceC4014c interfaceC4014c = this.f18555U;
            if (interfaceC4014c != null) {
                interfaceC4014c.mo20441e(this);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public boolean m20389L() {
        return this.f18551Q;
    }

    /* JADX INFO: renamed from: L0 */
    public boolean mo20331L0() {
        return !mo20390M();
    }

    /* JADX INFO: renamed from: M */
    public boolean mo20390M() {
        return this.f18537C && this.f18543I && this.f18544J;
    }

    /* JADX INFO: renamed from: M0 */
    protected boolean m20391M0() {
        return this.f18564o != null && m20392N() && m20387K();
    }

    /* JADX INFO: renamed from: N */
    public boolean m20392N() {
        return this.f18540F;
    }

    /* JADX INFO: renamed from: O */
    public boolean m20393O() {
        return this.f18538D;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m20394P() {
        return this.f18545K;
    }

    /* JADX INFO: renamed from: Q */
    protected void mo20329Q() {
        InterfaceC4014c interfaceC4014c = this.f18555U;
        if (interfaceC4014c != null) {
            interfaceC4014c.mo20442f(this);
        }
    }

    /* JADX INFO: renamed from: R */
    public void mo20395R(boolean z8) {
        List list = this.f18556V;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((Preference) list.get(i8)).m20400Y(this, z8);
        }
    }

    /* JADX INFO: renamed from: S */
    protected void m20396S() {
        InterfaceC4014c interfaceC4014c = this.f18555U;
        if (interfaceC4014c != null) {
            interfaceC4014c.mo20440c(this);
        }
    }

    /* JADX INFO: renamed from: T */
    public void mo20397T() {
        m20366o0();
    }

    /* JADX INFO: renamed from: U */
    protected void m20398U(C4032f c4032f) {
        this.f18564o = c4032f;
        if (!this.f18566q) {
            this.f18565p = c4032f.m20551g();
        }
        m20365n();
    }

    /* JADX INFO: renamed from: V */
    protected void m20399V(C4032f c4032f, long j8) {
        this.f18565p = j8;
        this.f18566q = true;
        try {
            m20398U(c4032f);
        } finally {
            this.f18566q = false;
        }
    }

    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        Integer numValueOf;
        View view = c4033g.f18936n;
        view.setOnClickListener(this.f18562b0);
        view.setId(this.f18569t);
        TextView textView = (TextView) c4033g.m20567O(R.id.summary);
        if (textView != null) {
            CharSequence charSequenceMo20344G = mo20344G();
            if (TextUtils.isEmpty(charSequenceMo20344G)) {
                textView.setVisibility(8);
                numValueOf = null;
            } else {
                textView.setText(charSequenceMo20344G);
                textView.setVisibility(0);
                numValueOf = Integer.valueOf(textView.getCurrentTextColor());
            }
        } else {
            numValueOf = null;
        }
        TextView textView2 = (TextView) c4033g.m20567O(R.id.title);
        if (textView2 != null) {
            CharSequence charSequenceM20383I = m20383I();
            if (TextUtils.isEmpty(charSequenceM20383I)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(charSequenceM20383I);
                textView2.setVisibility(0);
                if (this.f18548N) {
                    textView2.setSingleLine(this.f18549O);
                }
                if (!m20393O() && mo20390M() && numValueOf != null) {
                    textView2.setTextColor(numValueOf.intValue());
                }
            }
        }
        ImageView imageView = (ImageView) c4033g.m20567O(R.id.icon);
        if (imageView != null) {
            int i8 = this.f18572w;
            if (i8 != 0 || this.f18573x != null) {
                if (this.f18573x == null) {
                    this.f18573x = AbstractC6285a.m31210b(this.f18563n, i8);
                }
                Drawable drawable = this.f18573x;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (this.f18573x != null) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(this.f18550P ? 4 : 8);
            }
        }
        View viewM20567O = c4033g.m20567O(AbstractC1536i.f6475a);
        if (viewM20567O == null) {
            viewM20567O = c4033g.m20567O(R.id.icon_frame);
        }
        if (viewM20567O != null) {
            if (this.f18573x != null) {
                viewM20567O.setVisibility(0);
            } else {
                viewM20567O.setVisibility(this.f18550P ? 4 : 8);
            }
        }
        if (this.f18552R) {
            m20368u0(view, mo20390M());
        } else {
            m20368u0(view, true);
        }
        boolean zM20393O = m20393O();
        view.setFocusable(zM20393O);
        view.setClickable(zM20393O);
        c4033g.m20570R(this.f18546L);
        c4033g.m20571S(this.f18547M);
        boolean zM20389L = m20389L();
        if (zM20389L && this.f18560Z == null) {
            this.f18560Z = new ViewOnCreateContextMenuListenerC4016e(this);
        }
        view.setOnCreateContextMenuListener(zM20389L ? this.f18560Z : null);
        view.setLongClickable(zM20389L);
        if (!zM20389L || zM20393O) {
            return;
        }
        AbstractC1883a0.m8997g0(view, null);
    }

    /* JADX INFO: renamed from: Y */
    public void m20400Y(Preference preference, boolean z8) {
        if (this.f18543I == z8) {
            this.f18543I = !z8;
            mo20395R(mo20331L0());
            mo20329Q();
        }
    }

    /* JADX INFO: renamed from: Z */
    public void mo20401Z() {
        m20363O0();
        this.f18558X = true;
    }

    /* JADX INFO: renamed from: a0 */
    protected Object mo20334a0(TypedArray typedArray, int i8) {
        return null;
    }

    /* JADX INFO: renamed from: b */
    void m20402b(PreferenceGroup preferenceGroup) {
        if (preferenceGroup != null && this.f18557W != null) {
            throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
        }
        this.f18557W = preferenceGroup;
    }

    /* JADX INFO: renamed from: c0 */
    public void m20404c0(Preference preference, boolean z8) {
        if (this.f18544J == z8) {
            this.f18544J = !z8;
            mo20395R(mo20331L0());
            mo20329Q();
        }
    }

    /* JADX INFO: renamed from: d0 */
    protected void m20405d0() {
        m20363O0();
    }

    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        this.f18559Y = true;
        if (parcelable != AbsSavedState.EMPTY_STATE && parcelable != null) {
            throw new IllegalArgumentException("Wrong state class -- expecting Preference State");
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m20406f(Object obj) {
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        this.f18559Y = true;
        return AbsSavedState.EMPTY_STATE;
    }

    /* JADX INFO: renamed from: h0 */
    protected void m20407h0(boolean z8, Object obj) {
        mo20337g0(obj);
    }

    /* JADX INFO: renamed from: i */
    final void m20408i() {
        this.f18558X = false;
    }

    /* JADX INFO: renamed from: i0 */
    public void m20409i0() {
        C4032f.c cVarM20553i;
        if (mo20390M() && m20393O()) {
            mo20325X();
            InterfaceC4015d interfaceC4015d = this.f18567r;
            if (interfaceC4015d == null || !interfaceC4015d.mo20443a(this)) {
                C4032f c4032fM20377E = m20377E();
                if ((c4032fM20377E == null || (cVarM20553i = c4032fM20377E.m20553i()) == null || !cVarM20553i.mo20498d(this)) && this.f18575z != null) {
                    m20418p().startActivity(this.f18575z);
                }
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i8 = this.f18568s;
        int i9 = preference.f18568s;
        if (i8 != i9) {
            return i8 - i9;
        }
        CharSequence charSequence = this.f18570u;
        CharSequence charSequence2 = preference.f18570u;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f18570u.toString());
    }

    /* JADX INFO: renamed from: j0 */
    protected void mo20318j0(View view) {
        m20409i0();
    }

    /* JADX INFO: renamed from: k */
    void mo20411k(Bundle bundle) {
        Parcelable parcelable;
        if (!m20387K() || (parcelable = bundle.getParcelable(this.f18574y)) == null) {
            return;
        }
        this.f18559Y = false;
        mo20335e0(parcelable);
        if (!this.f18559Y) {
            throw new IllegalStateException("Derived class did not call super.onRestoreInstanceState()");
        }
    }

    /* JADX INFO: renamed from: k0 */
    protected boolean m20412k0(boolean z8) {
        if (!m20391M0()) {
            return false;
        }
        if (z8 == m20436z(!z8)) {
            return true;
        }
        m20375D();
        SharedPreferences.Editor editorM20550f = this.f18564o.m20550f();
        editorM20550f.putBoolean(this.f18574y, z8);
        m20362N0(editorM20550f);
        return true;
    }

    /* JADX INFO: renamed from: l0 */
    protected boolean m20413l0(int i8) {
        if (!m20391M0()) {
            return false;
        }
        if (i8 == m20369A(~i8)) {
            return true;
        }
        m20375D();
        SharedPreferences.Editor editorM20550f = this.f18564o.m20550f();
        editorM20550f.putInt(this.f18574y, i8);
        m20362N0(editorM20550f);
        return true;
    }

    /* JADX INFO: renamed from: m */
    void mo20414m(Bundle bundle) {
        if (m20387K()) {
            this.f18559Y = false;
            Parcelable parcelableMo20336f0 = mo20336f0();
            if (!this.f18559Y) {
                throw new IllegalStateException("Derived class did not call super.onSaveInstanceState()");
            }
            if (parcelableMo20336f0 != null) {
                bundle.putParcelable(this.f18574y, parcelableMo20336f0);
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    protected boolean m20415m0(String str) {
        if (!m20391M0()) {
            return false;
        }
        if (TextUtils.equals(str, m20371B(null))) {
            return true;
        }
        m20375D();
        SharedPreferences.Editor editorM20550f = this.f18564o.m20550f();
        editorM20550f.putString(this.f18574y, str);
        m20362N0(editorM20550f);
        return true;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m20416n0(Set set) {
        if (!m20391M0()) {
            return false;
        }
        if (set.equals(m20373C(null))) {
            return true;
        }
        m20375D();
        SharedPreferences.Editor editorM20550f = this.f18564o.m20550f();
        editorM20550f.putStringSet(this.f18574y, set);
        m20362N0(editorM20550f);
        return true;
    }

    /* JADX INFO: renamed from: o */
    protected Preference m20417o(String str) {
        C4032f c4032f = this.f18564o;
        if (c4032f == null) {
            return null;
        }
        return c4032f.m20549b(str);
    }

    /* JADX INFO: renamed from: p */
    public Context m20418p() {
        return this.f18563n;
    }

    /* JADX INFO: renamed from: q */
    public Bundle m20419q() {
        if (this.f18536B == null) {
            this.f18536B = new Bundle();
        }
        return this.f18536B;
    }

    /* JADX INFO: renamed from: q0 */
    void m20420q0() {
        if (TextUtils.isEmpty(this.f18574y)) {
            throw new IllegalStateException("Preference does not have a key assigned.");
        }
        this.f18539E = true;
    }

    /* JADX INFO: renamed from: r */
    StringBuilder m20421r() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequenceM20383I = m20383I();
        if (!TextUtils.isEmpty(charSequenceM20383I)) {
            sb.append(charSequenceM20383I);
            sb.append(' ');
        }
        CharSequence charSequenceMo20344G = mo20344G();
        if (!TextUtils.isEmpty(charSequenceMo20344G)) {
            sb.append(charSequenceMo20344G);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    /* JADX INFO: renamed from: r0 */
    public void m20422r0(Bundle bundle) {
        mo20411k(bundle);
    }

    /* JADX INFO: renamed from: s */
    public String m20423s() {
        return this.f18535A;
    }

    /* JADX INFO: renamed from: s0 */
    public void m20424s0(Bundle bundle) {
        mo20414m(bundle);
    }

    /* JADX INFO: renamed from: t */
    long mo20425t() {
        return this.f18565p;
    }

    /* JADX INFO: renamed from: t0 */
    public void m20426t0(boolean z8) {
        if (this.f18537C != z8) {
            this.f18537C = z8;
            mo20395R(mo20331L0());
            mo20329Q();
        }
    }

    public String toString() {
        return m20421r().toString();
    }

    /* JADX INFO: renamed from: u */
    public Intent m20427u() {
        return this.f18575z;
    }

    /* JADX INFO: renamed from: v */
    public String m20428v() {
        return this.f18574y;
    }

    /* JADX INFO: renamed from: v0 */
    public void m20429v0(int i8) {
        m20431w0(AbstractC6285a.m31210b(this.f18563n, i8));
        this.f18572w = i8;
    }

    /* JADX INFO: renamed from: w */
    public final int m20430w() {
        return this.f18553S;
    }

    /* JADX INFO: renamed from: w0 */
    public void m20431w0(Drawable drawable) {
        if (this.f18573x != drawable) {
            this.f18573x = drawable;
            this.f18572w = 0;
            mo20329Q();
        }
    }

    /* JADX INFO: renamed from: x */
    public int m20432x() {
        return this.f18568s;
    }

    /* JADX INFO: renamed from: x0 */
    public void m20433x0(Intent intent) {
        this.f18575z = intent;
    }

    /* JADX INFO: renamed from: y */
    public PreferenceGroup m20434y() {
        return this.f18557W;
    }

    /* JADX INFO: renamed from: y0 */
    public void m20435y0(String str) {
        this.f18574y = str;
        if (!this.f18539E || m20387K()) {
            return;
        }
        m20420q0();
    }

    /* JADX INFO: renamed from: z */
    protected boolean m20436z(boolean z8) {
        if (!m20391M0()) {
            return z8;
        }
        m20375D();
        return this.f18564o.m20557m().getBoolean(this.f18574y, z8);
    }

    /* JADX INFO: renamed from: z0 */
    public void m20437z0(int i8) {
        this.f18553S = i8;
    }

    /* JADX INFO: renamed from: X */
    protected void mo20325X() {
    }

    /* JADX INFO: renamed from: b0 */
    public void mo20403b0(C2031y c2031y) {
    }

    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
    }

    public Preference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6469h, R.attr.preferenceStyle));
    }

    public Preference(Context context) {
        this(context, null);
    }
}
