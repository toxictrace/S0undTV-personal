package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.internal.AbstractC5480k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p059G4.C0711a;
import p059G4.C0727q;
import p077I4.AbstractC1137a;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends AbstractC5407j {

    /* JADX INFO: renamed from: O */
    private static final int f23185O = AbstractC6959i.f30262j;

    /* JADX INFO: renamed from: I */
    private final LinkedHashSet f23186I;

    /* JADX INFO: renamed from: J */
    private boolean f23187J;

    /* JADX INFO: renamed from: K */
    private boolean f23188K;

    /* JADX INFO: renamed from: L */
    private boolean f23189L;

    /* JADX INFO: renamed from: M */
    private final int f23190M;

    /* JADX INFO: renamed from: N */
    private Set f23191N;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5396a extends C1882a {
        C5396a() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9580t0(C2031y.h.m9611f(0, 1, MaterialButtonToggleGroup.this.m26417I(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5397b {
        /* JADX INFO: renamed from: a */
        void mo26427a(MaterialButtonToggleGroup materialButtonToggleGroup, int i8, boolean z8);
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30084o);
    }

    /* JADX INFO: renamed from: F */
    private void m26415F(int i8, boolean z8) {
        if (i8 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i8);
            return;
        }
        HashSet hashSet = new HashSet(this.f23191N);
        if (z8 && !hashSet.contains(Integer.valueOf(i8))) {
            if (this.f23188K && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i8));
        } else {
            if (z8 || !hashSet.contains(Integer.valueOf(i8))) {
                return;
            }
            if (!this.f23189L || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i8));
            }
        }
        m26419M(hashSet);
    }

    /* JADX INFO: renamed from: H */
    private void m26416H(int i8, boolean z8) {
        Iterator it = this.f23186I.iterator();
        while (it.hasNext()) {
            ((InterfaceC5397b) it.next()).mo26427a(this, i8, z8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public int m26417I(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if (getChildAt(i9) == view) {
                return i8;
            }
            if ((getChildAt(i9) instanceof MaterialButton) && m26421r(i9)) {
                i8++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: L */
    private void m26418L(int i8, boolean z8) {
        View viewFindViewById = findViewById(i8);
        if (viewFindViewById instanceof MaterialButton) {
            this.f23187J = true;
            ((MaterialButton) viewFindViewById).setChecked(z8);
            this.f23187J = false;
        }
    }

    /* JADX INFO: renamed from: M */
    private void m26419M(Set set) {
        Set set2 = this.f23191N;
        this.f23191N = new HashSet(set);
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            int id = m26453m(i8).getId();
            m26418L(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                m26416H(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    /* JADX INFO: renamed from: N */
    private void m26420N() {
        String childrenA11yClassName = getChildrenA11yClassName();
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            m26453m(i8).setA11yClassName(childrenA11yClassName);
        }
    }

    private String getChildrenA11yClassName() {
        return (this.f23188K ? RadioButton.class : ToggleButton.class).getName();
    }

    private int getVisibleButtonCount() {
        int i8 = 0;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            if ((getChildAt(i9) instanceof MaterialButton) && m26421r(i9)) {
                i8++;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: r */
    private boolean m26421r(int i8) {
        return getChildAt(i8).getVisibility() != 8;
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setA11yClassName(getChildrenA11yClassName());
    }

    /* JADX INFO: renamed from: E */
    public void m26422E(InterfaceC5397b interfaceC5397b) {
        this.f23186I.add(interfaceC5397b);
    }

    /* JADX INFO: renamed from: G */
    public void m26423G() {
        m26419M(new HashSet());
    }

    /* JADX INFO: renamed from: J */
    public boolean m26424J() {
        return this.f23188K;
    }

    /* JADX INFO: renamed from: K */
    void m26425K(MaterialButton materialButton, boolean z8) {
        if (this.f23187J) {
            return;
        }
        m26415F(materialButton.getId(), z8);
    }

    @Override // com.google.android.material.button.AbstractC5407j, android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i8, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setupButtonChild(materialButton);
        m26415F(materialButton.getId(), materialButton.isChecked());
        AbstractC1883a0.m8991d0(materialButton, new C5396a());
    }

    public int getCheckedButtonId() {
        if (!this.f23188K || this.f23191N.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f23191N.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            int id = m26453m(i8).getId();
            if (this.f23191N.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i8 = this.f23190M;
        if (i8 != -1) {
            m26419M(Collections.singleton(Integer.valueOf(i8)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C2031y.m9499S0(accessibilityNodeInfo).m9578s0(C2031y.g.m9610a(1, getVisibleButtonCount(), false, m26424J() ? 1 : 2));
    }

    @Override // com.google.android.material.button.AbstractC5407j
    /* JADX INFO: renamed from: s */
    boolean mo26426s() {
        return false;
    }

    public void setSelectionRequired(boolean z8) {
        this.f23189L = z8;
    }

    public void setSingleSelection(boolean z8) {
        if (this.f23188K != z8) {
            this.f23188K = z8;
            m26423G();
        }
        m26420N();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f23185O;
        super(AbstractC1137a.m5083d(context, attributeSet, i8, i9), attributeSet, i8);
        this.f23186I = new LinkedHashSet();
        this.f23187J = false;
        this.f23191N = new HashSet();
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(getContext(), attributeSet, AbstractC6960j.f30485h2, i8, i9, new int[0]);
        setSingleSelection(typedArrayM27233h.getBoolean(AbstractC6960j.f30513l2, false));
        this.f23190M = typedArrayM27233h.getResourceId(AbstractC6960j.f30499j2, -1);
        this.f23189L = typedArrayM27233h.getBoolean(AbstractC6960j.f30506k2, false);
        if (this.f23219s == null) {
            this.f23219s = C0727q.m3403b(new C0711a(0.0f));
        }
        setEnabled(typedArrayM27233h.getBoolean(AbstractC6960j.f30492i2, true));
        typedArrayM27233h.recycle();
        setImportantForAccessibility(1);
    }

    public void setSingleSelection(int i8) {
        setSingleSelection(getResources().getBoolean(i8));
    }
}
