package androidx.media3.p245ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p083J1.AbstractC1232B;
import p083J1.AbstractC1261z;
import p083J1.C1240e;
import p083J1.InterfaceC1235E;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p463y0.C7857O;
import p463y0.C7858P;
import p463y0.C7860S;
import p463y0.C7889x;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private final int f18405n;

    /* JADX INFO: renamed from: o */
    private final LayoutInflater f18406o;

    /* JADX INFO: renamed from: p */
    private final CheckedTextView f18407p;

    /* JADX INFO: renamed from: q */
    private final CheckedTextView f18408q;

    /* JADX INFO: renamed from: r */
    private final ViewOnClickListenerC3976b f18409r;

    /* JADX INFO: renamed from: s */
    private final List f18410s;

    /* JADX INFO: renamed from: t */
    private final Map f18411t;

    /* JADX INFO: renamed from: u */
    private boolean f18412u;

    /* JADX INFO: renamed from: v */
    private boolean f18413v;

    /* JADX INFO: renamed from: w */
    private InterfaceC1235E f18414w;

    /* JADX INFO: renamed from: x */
    private CheckedTextView[][] f18415x;

    /* JADX INFO: renamed from: y */
    private boolean f18416y;

    /* JADX INFO: renamed from: z */
    private Comparator f18417z;

    /* JADX INFO: renamed from: androidx.media3.ui.TrackSelectionView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class ViewOnClickListenerC3976b implements View.OnClickListener {
        private ViewOnClickListenerC3976b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m20233c(view);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.TrackSelectionView$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class C3977c {

        /* JADX INFO: renamed from: a */
        public final C7860S.a f18419a;

        /* JADX INFO: renamed from: b */
        public final int f18420b;

        public C3977c(C7860S.a aVar, int i8) {
            this.f18419a = aVar;
            this.f18420b = i8;
        }

        /* JADX INFO: renamed from: a */
        public C7889x m20241a() {
            return this.f18419a.m36930b(this.f18420b);
        }
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: b */
    public static Map m20232b(Map map, List list, boolean z8) {
        HashMap map2 = new HashMap();
        for (int i8 = 0; i8 < list.size(); i8++) {
            C7858P c7858p = (C7858P) map.get(((C7860S.a) list.get(i8)).m36929a());
            if (c7858p != null && (z8 || map2.isEmpty())) {
                map2.put(c7858p.f34547a, c7858p);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m20233c(View view) {
        if (view == this.f18407p) {
            m20235e();
        } else if (view == this.f18408q) {
            m20234d();
        } else {
            m20236f(view);
        }
        m20239i();
    }

    /* JADX INFO: renamed from: d */
    private void m20234d() {
        this.f18416y = false;
        this.f18411t.clear();
    }

    /* JADX INFO: renamed from: e */
    private void m20235e() {
        this.f18416y = true;
        this.f18411t.clear();
    }

    /* JADX INFO: renamed from: f */
    private void m20236f(View view) {
        this.f18416y = false;
        C3977c c3977c = (C3977c) AbstractC1315o.m5662p(view.getTag());
        C7857O c7857oM36929a = c3977c.f18419a.m36929a();
        int i8 = c3977c.f18420b;
        C7858P c7858p = (C7858P) this.f18411t.get(c7857oM36929a);
        if (c7858p == null) {
            if (!this.f18413v && !this.f18411t.isEmpty()) {
                this.f18411t.clear();
            }
            this.f18411t.put(c7857oM36929a, new C7858P(c7857oM36929a, AbstractC1451w.m6716C(Integer.valueOf(i8))));
            return;
        }
        ArrayList arrayList = new ArrayList(c7858p.f34548b);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zM20237g = m20237g(c3977c.f18419a);
        boolean z8 = zM20237g || m20238h();
        if (zIsChecked && z8) {
            arrayList.remove(Integer.valueOf(i8));
            if (arrayList.isEmpty()) {
                this.f18411t.remove(c7857oM36929a);
                return;
            } else {
                this.f18411t.put(c7857oM36929a, new C7858P(c7857oM36929a, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zM20237g) {
            this.f18411t.put(c7857oM36929a, new C7858P(c7857oM36929a, AbstractC1451w.m6716C(Integer.valueOf(i8))));
        } else {
            arrayList.add(Integer.valueOf(i8));
            this.f18411t.put(c7857oM36929a, new C7858P(c7857oM36929a, arrayList));
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m20237g(C7860S.a aVar) {
        return this.f18412u && aVar.m36932d();
    }

    /* JADX INFO: renamed from: h */
    private boolean m20238h() {
        return this.f18413v && this.f18410s.size() > 1;
    }

    /* JADX INFO: renamed from: i */
    private void m20239i() {
        this.f18407p.setChecked(this.f18416y);
        this.f18408q.setChecked(!this.f18416y && this.f18411t.isEmpty());
        for (int i8 = 0; i8 < this.f18415x.length; i8++) {
            C7858P c7858p = (C7858P) this.f18411t.get(((C7860S.a) this.f18410s.get(i8)).m36929a());
            int i9 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f18415x[i8];
                if (i9 < checkedTextViewArr.length) {
                    if (c7858p != null) {
                        this.f18415x[i8][i9].setChecked(c7858p.f34548b.contains(Integer.valueOf(((C3977c) AbstractC1315o.m5662p(checkedTextViewArr[i9].getTag())).f18420b)));
                    } else {
                        checkedTextViewArr[i9].setChecked(false);
                    }
                    i9++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m20240j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f18410s.isEmpty()) {
            this.f18407p.setEnabled(false);
            this.f18408q.setEnabled(false);
            return;
        }
        this.f18407p.setEnabled(true);
        this.f18408q.setEnabled(true);
        this.f18415x = new CheckedTextView[this.f18410s.size()][];
        boolean zM20238h = m20238h();
        for (int i8 = 0; i8 < this.f18410s.size(); i8++) {
            C7860S.a aVar = (C7860S.a) this.f18410s.get(i8);
            boolean zM20237g = m20237g(aVar);
            CheckedTextView[][] checkedTextViewArr = this.f18415x;
            int i9 = aVar.f34676a;
            checkedTextViewArr[i8] = new CheckedTextView[i9];
            C3977c[] c3977cArr = new C3977c[i9];
            for (int i10 = 0; i10 < aVar.f34676a; i10++) {
                c3977cArr[i10] = new C3977c(aVar, i10);
            }
            Comparator comparator = this.f18417z;
            if (comparator != null) {
                Arrays.sort(c3977cArr, comparator);
            }
            for (int i11 = 0; i11 < i9; i11++) {
                if (i11 == 0) {
                    addView(this.f18406o.inflate(AbstractC1261z.f5044a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f18406o.inflate((zM20237g || zM20238h) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f18405n);
                checkedTextView.setText(this.f18414w.mo5412a(c3977cArr[i11].m20241a()));
                checkedTextView.setTag(c3977cArr[i11]);
                if (aVar.m36936h(i11)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f18409r);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f18415x[i8][i11] = checkedTextView;
                addView(checkedTextView);
            }
        }
        m20239i();
    }

    public boolean getIsDisabled() {
        return this.f18416y;
    }

    public Map<C7857O, C7858P> getOverrides() {
        return this.f18411t;
    }

    public void setAllowAdaptiveSelections(boolean z8) {
        if (this.f18412u != z8) {
            this.f18412u = z8;
            m20240j();
        }
    }

    public void setAllowMultipleOverrides(boolean z8) {
        if (this.f18413v != z8) {
            this.f18413v = z8;
            if (!z8 && this.f18411t.size() > 1) {
                Map mapM20232b = m20232b(this.f18411t, this.f18410s, false);
                this.f18411t.clear();
                this.f18411t.putAll(mapM20232b);
            }
            m20240j();
        }
    }

    public void setShowDisableOption(boolean z8) {
        this.f18407p.setVisibility(z8 ? 0 : 8);
    }

    public void setTrackNameProvider(InterfaceC1235E interfaceC1235E) {
        this.f18414w = (InterfaceC1235E) AbstractC1315o.m5662p(interfaceC1235E);
        m20240j();
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f18405n = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f18406o = layoutInflaterFrom;
        ViewOnClickListenerC3976b viewOnClickListenerC3976b = new ViewOnClickListenerC3976b();
        this.f18409r = viewOnClickListenerC3976b;
        this.f18414w = new C1240e(getResources());
        this.f18410s = new ArrayList();
        this.f18411t = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f18407p = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(AbstractC1232B.f4883x);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(viewOnClickListenerC3976b);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(AbstractC1261z.f5044a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f18408q = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(AbstractC1232B.f4882w);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(viewOnClickListenerC3976b);
        addView(checkedTextView2);
    }
}
