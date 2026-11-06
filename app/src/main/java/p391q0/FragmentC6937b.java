package p391q0;

import android.R;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.TextView;
import androidx.leanback.widget.VerticalGridView;
import androidx.preference.DialogPreference;
import androidx.preference.ListPreference;
import androidx.preference.MultiSelectListPreference;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p101L1.AbstractC1534g;
import p408s.C7162b;

/* JADX INFO: renamed from: q0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class FragmentC6937b extends FragmentC6938c {

    /* JADX INFO: renamed from: o */
    private boolean f30023o;

    /* JADX INFO: renamed from: p */
    private CharSequence[] f30024p;

    /* JADX INFO: renamed from: q */
    private CharSequence[] f30025q;

    /* JADX INFO: renamed from: r */
    private CharSequence f30026r;

    /* JADX INFO: renamed from: s */
    private CharSequence f30027s;

    /* JADX INFO: renamed from: t */
    Set f30028t;

    /* JADX INFO: renamed from: u */
    private String f30029u;

    /* JADX INFO: renamed from: q0.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class a extends RecyclerView.AbstractC4083h implements c.a {

        /* JADX INFO: renamed from: d */
        private final CharSequence[] f30030d;

        /* JADX INFO: renamed from: e */
        private final CharSequence[] f30031e;

        /* JADX INFO: renamed from: f */
        private final Set f30032f;

        public a(CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, Set set) {
            this.f30030d = charSequenceArr;
            this.f30031e = charSequenceArr2;
            this.f30032f = new HashSet(set);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public void mo5148C(c cVar, int i8) {
            cVar.m32961P().setChecked(this.f30032f.contains(this.f30031e[i8].toString()));
            cVar.m32960O().setText(this.f30030d[i8]);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c mo5149E(ViewGroup viewGroup, int i8) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6943h.f30051b, viewGroup, false), this);
        }

        @Override // p391q0.FragmentC6937b.c.a
        /* JADX INFO: renamed from: d */
        public void mo32957d(c cVar) {
            int iM21031k = cVar.m21031k();
            if (iM21031k == -1) {
                return;
            }
            String string = this.f30031e[iM21031k].toString();
            if (this.f30032f.contains(string)) {
                this.f30032f.remove(string);
            } else {
                this.f30032f.add(string);
            }
            MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) FragmentC6937b.this.m32962a();
            if (multiSelectListPreference.m20406f(new HashSet(this.f30032f))) {
                multiSelectListPreference.m20359Z0(new HashSet(this.f30032f));
                FragmentC6937b.this.f30028t = this.f30032f;
            } else if (this.f30032f.contains(string)) {
                this.f30032f.remove(string);
            } else {
                this.f30032f.add(string);
            }
            m21083r();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: m */
        public int mo5153m() {
            return this.f30030d.length;
        }
    }

    /* JADX INFO: renamed from: q0.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class b extends RecyclerView.AbstractC4083h implements c.a {

        /* JADX INFO: renamed from: d */
        private final CharSequence[] f30034d;

        /* JADX INFO: renamed from: e */
        private final CharSequence[] f30035e;

        /* JADX INFO: renamed from: f */
        private CharSequence f30036f;

        public b(CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, CharSequence charSequence) {
            this.f30034d = charSequenceArr;
            this.f30035e = charSequenceArr2;
            this.f30036f = charSequence;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public void mo5148C(c cVar, int i8) {
            cVar.m32961P().setChecked(TextUtils.equals(this.f30035e[i8].toString(), this.f30036f));
            cVar.m32960O().setText(this.f30034d[i8]);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c mo5149E(ViewGroup viewGroup, int i8) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6943h.f30052c, viewGroup, false), this);
        }

        @Override // p391q0.FragmentC6937b.c.a
        /* JADX INFO: renamed from: d */
        public void mo32957d(c cVar) {
            int iM21031k = cVar.m21031k();
            if (iM21031k == -1) {
                return;
            }
            CharSequence charSequence = this.f30035e[iM21031k];
            ListPreference listPreference = (ListPreference) FragmentC6937b.this.m32962a();
            if (iM21031k >= 0) {
                String string = this.f30035e[iM21031k].toString();
                if (listPreference.m20406f(string)) {
                    listPreference.m20351c1(string);
                    this.f30036f = charSequence;
                }
            }
            FragmentC6937b.this.getFragmentManager().popBackStack();
            m21083r();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: m */
        public int mo5153m() {
            return this.f30034d.length;
        }
    }

    /* JADX INFO: renamed from: q0.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends RecyclerView.AbstractC4075F implements View.OnClickListener {

        /* JADX INFO: renamed from: H */
        private final Checkable f30038H;

        /* JADX INFO: renamed from: I */
        private final TextView f30039I;

        /* JADX INFO: renamed from: J */
        private final ViewGroup f30040J;

        /* JADX INFO: renamed from: K */
        private final a f30041K;

        /* JADX INFO: renamed from: q0.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public interface a {
            /* JADX INFO: renamed from: d */
            void mo32957d(c cVar);
        }

        public c(View view, a aVar) {
            super(view);
            this.f30038H = (Checkable) view.findViewById(AbstractC6942g.f30045a);
            ViewGroup viewGroup = (ViewGroup) view.findViewById(AbstractC6942g.f30046b);
            this.f30040J = viewGroup;
            this.f30039I = (TextView) view.findViewById(R.id.title);
            viewGroup.setOnClickListener(this);
            this.f30041K = aVar;
        }

        /* JADX INFO: renamed from: O */
        public TextView m32960O() {
            return this.f30039I;
        }

        /* JADX INFO: renamed from: P */
        public Checkable m32961P() {
            return this.f30038H;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f30041K.mo32957d(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static FragmentC6937b m32952b(String str) {
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        FragmentC6937b fragmentC6937b = new FragmentC6937b();
        fragmentC6937b.setArguments(bundle);
        return fragmentC6937b;
    }

    /* JADX INFO: renamed from: c */
    public static FragmentC6937b m32953c(String str) {
        Bundle bundle = new Bundle(1);
        bundle.putString("key", str);
        FragmentC6937b fragmentC6937b = new FragmentC6937b();
        fragmentC6937b.setArguments(bundle);
        return fragmentC6937b;
    }

    /* JADX INFO: renamed from: d */
    public RecyclerView.AbstractC4083h m32954d() {
        return this.f30023o ? new a(this.f30024p, this.f30025q, this.f30028t) : new b(this.f30024p, this.f30025q, this.f30029u);
    }

    @Override // p391q0.FragmentC6938c, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f30026r = bundle.getCharSequence("LeanbackListPreferenceDialogFragment.title");
            this.f30027s = bundle.getCharSequence("LeanbackListPreferenceDialogFragment.message");
            this.f30023o = bundle.getBoolean("LeanbackListPreferenceDialogFragment.isMulti");
            this.f30024p = bundle.getCharSequenceArray("LeanbackListPreferenceDialogFragment.entries");
            this.f30025q = bundle.getCharSequenceArray("LeanbackListPreferenceDialogFragment.entryValues");
            if (!this.f30023o) {
                this.f30029u = bundle.getString("LeanbackListPreferenceDialogFragment.initialSelection");
                return;
            }
            String[] stringArray = bundle.getStringArray("LeanbackListPreferenceDialogFragment.initialSelections");
            C7162b c7162b = new C7162b(stringArray != null ? stringArray.length : 0);
            this.f30028t = c7162b;
            if (stringArray != null) {
                Collections.addAll(c7162b, stringArray);
                return;
            }
            return;
        }
        DialogPreference dialogPreferenceM32962a = m32962a();
        this.f30026r = dialogPreferenceM32962a.m20322T0();
        this.f30027s = dialogPreferenceM32962a.m20321S0();
        if (dialogPreferenceM32962a instanceof ListPreference) {
            this.f30023o = false;
            ListPreference listPreference = (ListPreference) dialogPreferenceM32962a;
            this.f30024p = listPreference.m20347X0();
            this.f30025q = listPreference.m20349Z0();
            this.f30029u = listPreference.m20350a1();
            return;
        }
        if (!(dialogPreferenceM32962a instanceof MultiSelectListPreference)) {
            throw new IllegalArgumentException("Preference must be a ListPreference or MultiSelectListPreference");
        }
        this.f30023o = true;
        MultiSelectListPreference multiSelectListPreference = (MultiSelectListPreference) dialogPreferenceM32962a;
        this.f30024p = multiSelectListPreference.m20356W0();
        this.f30025q = multiSelectListPreference.m20357X0();
        this.f30028t = multiSelectListPreference.m20358Y0();
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(AbstractC1534g.f6470i, typedValue, true);
        int i8 = typedValue.resourceId;
        if (i8 == 0) {
            i8 = AbstractC6944i.f30056a;
        }
        View viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i8)).inflate(AbstractC6943h.f30050a, viewGroup, false);
        VerticalGridView verticalGridView = (VerticalGridView) viewInflate.findViewById(R.id.list);
        verticalGridView.setWindowAlignment(3);
        verticalGridView.setFocusScrollStrategy(0);
        verticalGridView.setAdapter(m32954d());
        verticalGridView.requestFocus();
        CharSequence charSequence = this.f30026r;
        if (!TextUtils.isEmpty(charSequence)) {
            ((TextView) viewInflate.findViewById(AbstractC6942g.f30047c)).setText(charSequence);
        }
        CharSequence charSequence2 = this.f30027s;
        if (!TextUtils.isEmpty(charSequence2)) {
            TextView textView = (TextView) viewInflate.findViewById(R.id.message);
            textView.setVisibility(0);
            textView.setText(charSequence2);
        }
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putCharSequence("LeanbackListPreferenceDialogFragment.title", this.f30026r);
        bundle.putCharSequence("LeanbackListPreferenceDialogFragment.message", this.f30027s);
        bundle.putBoolean("LeanbackListPreferenceDialogFragment.isMulti", this.f30023o);
        bundle.putCharSequenceArray("LeanbackListPreferenceDialogFragment.entries", this.f30024p);
        bundle.putCharSequenceArray("LeanbackListPreferenceDialogFragment.entryValues", this.f30025q);
        if (!this.f30023o) {
            bundle.putString("LeanbackListPreferenceDialogFragment.initialSelection", this.f30029u);
        } else {
            Set set = this.f30028t;
            bundle.putStringArray("LeanbackListPreferenceDialogFragment.initialSelections", (String[]) set.toArray(new String[set.size()]));
        }
    }
}
