package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.C3374S;
import com.google.android.material.internal.AbstractC5480k;
import com.google.android.material.internal.AbstractC5483n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p032D4.AbstractC0341b;
import p059G4.C0711a;
import p059G4.C0723m;
import p059G4.C0727q;
import p059G4.C0728r;
import p059G4.C0729s;
import p059G4.InterfaceC0714d;
import p059G4.InterfaceC0722l;
import p077I4.AbstractC1137a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6958h;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.button.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5407j extends LinearLayout {

    /* JADX INFO: renamed from: G */
    private static final int f23206G = AbstractC6959i.f30257e;

    /* JADX INFO: renamed from: H */
    public static final Object f23207H = new Object();

    /* JADX INFO: renamed from: A */
    private C3374S f23208A;

    /* JADX INFO: renamed from: B */
    private final Map f23209B;

    /* JADX INFO: renamed from: C */
    private final Map f23210C;

    /* JADX INFO: renamed from: D */
    private final List f23211D;

    /* JADX INFO: renamed from: E */
    private final List f23212E;

    /* JADX INFO: renamed from: F */
    private final List f23213F;

    /* JADX INFO: renamed from: n */
    private int f23214n;

    /* JADX INFO: renamed from: o */
    private final List f23215o;

    /* JADX INFO: renamed from: p */
    private final d f23216p;

    /* JADX INFO: renamed from: q */
    private final Comparator f23217q;

    /* JADX INFO: renamed from: r */
    private Integer[] f23218r;

    /* JADX INFO: renamed from: s */
    C0727q f23219s;

    /* JADX INFO: renamed from: t */
    private C0728r f23220t;

    /* JADX INFO: renamed from: u */
    private int f23221u;

    /* JADX INFO: renamed from: v */
    private C0729s f23222v;

    /* JADX INFO: renamed from: w */
    private boolean f23223w;

    /* JADX INFO: renamed from: x */
    private final int f23224x;

    /* JADX INFO: renamed from: y */
    private boolean f23225y;

    /* JADX INFO: renamed from: z */
    private MaterialButton f23226z;

    /* JADX INFO: renamed from: com.google.android.material.button.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static CharSequence m26456a(View view, CharSequence charSequence) {
            if (!TextUtils.isEmpty(charSequence)) {
                return charSequence;
            }
            if (view instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) view;
                if (!TextUtils.isEmpty(materialButton.getText())) {
                    return materialButton.getText();
                }
            }
            return view.getContentDescription();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.j$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class d implements MaterialButton.InterfaceC5393b {
        private d() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC5393b
        /* JADX INFO: renamed from: a */
        public void mo26408a(MaterialButton materialButton, boolean z8) {
            AbstractC5407j.this.invalidate();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC5407j(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f23206G;
        super(AbstractC1137a.m5083d(context, attributeSet, i8, i9), attributeSet, i8);
        this.f23214n = 0;
        this.f23215o = new ArrayList();
        this.f23216p = new d();
        this.f23217q = new Comparator() { // from class: com.google.android.material.button.g
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC5407j.m26431b(this.f23203n, (MaterialButton) obj, (MaterialButton) obj2);
            }
        };
        this.f23223w = true;
        this.f23209B = new HashMap();
        this.f23210C = new HashMap();
        this.f23211D = new ArrayList();
        this.f23212E = new ArrayList();
        this.f23213F = new ArrayList();
        Context context2 = getContext();
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context2, attributeSet, AbstractC6960j.f30405V1, i8, i9, new int[0]);
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30423Y1)) {
            this.f23222v = C0729s.m3432b(context2, typedArrayM27233h, AbstractC6960j.f30423Y1);
        }
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30450c2)) {
            C0728r c0728rM3412g = C0728r.m3412g(context2, typedArrayM27233h, AbstractC6960j.f30450c2);
            this.f23220t = c0728rM3412g;
            if (c0728rM3412g == null) {
                this.f23220t = new C0728r.b(C0723m.m3279g(context2, typedArrayM27233h.getResourceId(AbstractC6960j.f30450c2, 0), typedArrayM27233h.getResourceId(AbstractC6960j.f30457d2, 0)).m3326m()).m3429j();
            }
        }
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30429Z1)) {
            this.f23219s = C0727q.m3404c(context2, typedArrayM27233h, AbstractC6960j.f30429Z1, new C0711a(0.0f));
        }
        this.f23221u = typedArrayM27233h.getDimensionPixelSize(AbstractC6960j.f30417X1, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM27233h.getBoolean(AbstractC6960j.f30411W1, true));
        setOverflowMode(typedArrayM27233h.getInt(AbstractC6960j.f30443b2, 0));
        this.f23224x = getResources().getDimensionPixelOffset(AbstractC6953c.f30142k);
        if (mo26426s()) {
            m26454q(context2, typedArrayM27233h);
        }
        typedArrayM27233h.recycle();
    }

    /* JADX INFO: renamed from: A */
    private void m26428A() {
        TreeMap treeMap = new TreeMap(this.f23217q);
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            treeMap.put(m26453m(i8), Integer.valueOf(i8));
        }
        this.f23218r = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* JADX INFO: renamed from: C */
    private void m26429C() {
        for (Map.Entry entry : this.f23210C.entrySet()) {
            Button button = (Button) entry.getKey();
            MenuItem menuItem = (MenuItem) entry.getValue();
            if (entry.getKey() instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) button;
                menuItem.setCheckable(materialButton.m26405t());
                menuItem.setChecked(materialButton.isChecked());
            }
            menuItem.setEnabled(button.isEnabled());
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m26430a(Button button, MenuItem menuItem) {
        button.performClick();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m26431b(AbstractC5407j abstractC5407j, MaterialButton materialButton, MaterialButton materialButton2) {
        abstractC5407j.getClass();
        int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(abstractC5407j.indexOfChild(materialButton), abstractC5407j.indexOfChild(materialButton2));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m26432c(AbstractC5407j abstractC5407j, View view) {
        abstractC5407j.m26429C();
        abstractC5407j.f23208A.m15223c();
    }

    /* JADX INFO: renamed from: d */
    private MenuItem m26433d(Menu menu, final Button button) {
        if (!(button.getLayoutParams() instanceof b)) {
            return null;
        }
        b bVar = (b) button.getLayoutParams();
        CharSequence charSequenceM26456a = c.m26456a(button, bVar.f23228b);
        Drawable drawable = bVar.f23227a;
        MenuItem menuItemAdd = menu.add(charSequenceM26456a);
        if (drawable != null) {
            int i8 = this.f23224x;
            menuItemAdd.setIcon(new InsetDrawable(drawable, i8, 0, i8, 0));
        }
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.android.material.button.h
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return AbstractC5407j.m26430a(button, menuItem);
            }
        });
        return menuItemAdd;
    }

    /* JADX INFO: renamed from: e */
    private void m26434e() {
        int iMin;
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i8 = firstVisibleChildIndex + 1; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            View childAt2 = getChildAt(i8 - 1);
            if ((childAt instanceof MaterialButton) && (childAt2 instanceof MaterialButton)) {
                MaterialButton materialButton = (MaterialButton) childAt;
                MaterialButton materialButton2 = (MaterialButton) childAt2;
                if (this.f23221u <= 0) {
                    iMin = Math.min(materialButton.getStrokeWidth(), materialButton2.getStrokeWidth());
                    materialButton.setShouldDrawSurfaceColorStroke(true);
                    materialButton2.setShouldDrawSurfaceColorStroke(true);
                } else {
                    materialButton.setShouldDrawSurfaceColorStroke(false);
                    materialButton2.setShouldDrawSurfaceColorStroke(false);
                    iMin = 0;
                }
            } else {
                iMin = 0;
            }
            LinearLayout.LayoutParams layoutParamsM26449h = m26449h(childAt);
            if (getOrientation() == 0) {
                layoutParamsM26449h.setMarginEnd(0);
                layoutParamsM26449h.setMarginStart(this.f23221u - iMin);
                layoutParamsM26449h.topMargin = 0;
            } else {
                layoutParamsM26449h.bottomMargin = 0;
                layoutParamsM26449h.topMargin = this.f23221u - iMin;
                layoutParamsM26449h.setMarginStart(0);
            }
            childAt.setLayoutParams(layoutParamsM26449h);
        }
        m26447z(firstVisibleChildIndex);
    }

    /* JADX INFO: renamed from: f */
    private void m26435f() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        if (firstVisibleChildIndex == -1 || this.f23222v == null) {
            return;
        }
        if (this.f23214n != 2) {
            m26436g(firstVisibleChildIndex, lastVisibleChildIndex);
            return;
        }
        int i8 = 0;
        while (i8 < this.f23213F.size()) {
            m26436g(((Integer) this.f23213F.get(i8)).intValue(), (i8 == this.f23213F.size() + (-1) ? getChildCount() : ((Integer) this.f23213F.get(i8 + 1)).intValue()) - 1);
            i8++;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m26436g(int i8, int i9) {
        MaterialButton.EnumC5395d enumC5395d;
        if (i8 == i9) {
            m26453m(i8).setWidthChangeDirection(MaterialButton.EnumC5395d.NONE);
            return;
        }
        int iMin = Integer.MAX_VALUE;
        int i10 = i8;
        while (i10 <= i9) {
            if (m26441r(i10)) {
                MaterialButton materialButtonM26453m = m26453m(i10);
                if (i10 == i8) {
                    enumC5395d = MaterialButton.EnumC5395d.END;
                } else {
                    enumC5395d = i10 == i9 ? MaterialButton.EnumC5395d.START : MaterialButton.EnumC5395d.BOTH;
                }
                materialButtonM26453m.setWidthChangeDirection(enumC5395d);
                int iM26437l = m26437l(i10);
                if (i10 != i8 && i10 != i9) {
                    iM26437l /= 2;
                }
                iMin = Math.min(iMin, iM26437l);
            }
            i10++;
        }
        while (i8 <= i9) {
            if (m26441r(i8)) {
                MaterialButton materialButtonM26453m2 = m26453m(i8);
                materialButtonM26453m2.setSizeChange(this.f23222v);
                materialButtonM26453m2.setWidthChangeMax(iMin * 2);
            }
            i8++;
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            if (m26441r(i8)) {
                return i8;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m26441r(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private int m26437l(int i8) {
        if (!m26441r(i8) || this.f23222v == null) {
            return 0;
        }
        int iMax = Math.max(0, this.f23222v.m3437c(m26453m(i8).getWidth()));
        MaterialButton materialButtonM26440p = m26440p(i8, true);
        int allowedWidthDecrease = materialButtonM26440p == null ? 0 : materialButtonM26440p.getAllowedWidthDecrease();
        MaterialButton materialButtonM26438n = m26438n(i8, true);
        return Math.min(iMax, allowedWidthDecrease + (materialButtonM26438n != null ? materialButtonM26438n.getAllowedWidthDecrease() : 0));
    }

    /* JADX INFO: renamed from: n */
    private MaterialButton m26438n(int i8, boolean z8) {
        int childCount = getChildCount();
        int i9 = i8 + 1;
        while (true) {
            if (i9 >= childCount) {
                i9 = -1;
                break;
            }
            if (m26441r(i9)) {
                break;
            }
            i9++;
        }
        if (z8 && !this.f23213F.isEmpty()) {
            int i10 = 0;
            while (i10 < this.f23213F.size()) {
                int iIntValue = ((Integer) this.f23213F.get(i10)).intValue();
                int iIntValue2 = i10 == this.f23213F.size() + (-1) ? childCount - 1 : ((Integer) this.f23213F.get(i10 + 1)).intValue() - 1;
                if (i8 >= iIntValue && i8 <= iIntValue2 && (i9 < iIntValue || i9 > iIntValue2)) {
                    return null;
                }
                i10++;
            }
        }
        if (i9 == -1) {
            return null;
        }
        return m26453m(i9);
    }

    /* JADX INFO: renamed from: o */
    private C0728r.b m26439o(boolean z8, boolean z9, int i8) {
        InterfaceC0722l interfaceC0722l = this.f23220t;
        if (interfaceC0722l == null || (!z8 && !z9)) {
            interfaceC0722l = (InterfaceC0722l) this.f23215o.get(i8);
        }
        return !(interfaceC0722l instanceof C0728r) ? new C0728r.b((C0723m) this.f23215o.get(i8)) : ((C0728r) interfaceC0722l).m3417l();
    }

    /* JADX INFO: renamed from: p */
    private MaterialButton m26440p(int i8, boolean z8) {
        int childCount = getChildCount();
        int i9 = i8 - 1;
        while (true) {
            if (i9 < 0) {
                i9 = -1;
                break;
            }
            if (m26441r(i9)) {
                break;
            }
            i9--;
        }
        if (z8 && !this.f23213F.isEmpty()) {
            int i10 = 0;
            while (i10 < this.f23213F.size()) {
                int iIntValue = ((Integer) this.f23213F.get(i10)).intValue();
                int iIntValue2 = i10 == this.f23213F.size() + (-1) ? childCount : ((Integer) this.f23213F.get(i10 + 1)).intValue();
                if (i8 >= iIntValue && i8 < iIntValue2 && (i9 < iIntValue || i9 >= iIntValue2)) {
                    return null;
                }
                i10++;
            }
        }
        if (i9 == -1) {
            return null;
        }
        return m26453m(i9);
    }

    /* JADX INFO: renamed from: r */
    private boolean m26441r(int i8) {
        return getChildAt(i8).getVisibility() != 8;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    /* JADX INFO: renamed from: t */
    private void m26442t(int i8, int i9) {
        if (this.f23225y) {
            if (this.f23214n != 1) {
                this.f23226z.setVisibility(8);
                return;
            }
            boolean z8 = getOrientation() == 0;
            this.f23211D.clear();
            int size = z8 ? View.MeasureSpec.getSize(i8) : View.MeasureSpec.getSize(i9);
            int iM26445w = m26445w(z8, this.f23226z, i8, i9);
            int iM26445w2 = 0;
            for (int i10 = 0; i10 < getChildCount() - 1; i10++) {
                MaterialButton materialButtonM26453m = m26453m(i10);
                iM26445w2 += m26445w(z8, materialButtonM26453m, i8, i9);
                if (iM26445w2 + iM26445w > size) {
                    this.f23211D.add(materialButtonM26453m);
                }
                if (iM26445w2 > size) {
                    for (int i11 = i10 + 1; i11 < getChildCount() - 1; i11++) {
                        this.f23211D.add(m26453m(i11));
                    }
                    this.f23226z.setVisibility(0);
                    m26443u();
                }
            }
            this.f23226z.setVisibility(8);
            this.f23211D.clear();
            m26443u();
        }
    }

    /* JADX INFO: renamed from: u */
    private void m26443u() {
        if (this.f23211D.equals(this.f23212E)) {
            return;
        }
        for (int i8 = 0; i8 < getChildCount() - 1; i8++) {
            MaterialButton materialButtonM26453m = m26453m(i8);
            if (this.f23210C.containsKey(materialButtonM26453m)) {
                materialButtonM26453m.setVisibility(0);
            }
        }
        this.f23212E.clear();
        this.f23212E.addAll(this.f23211D);
        Menu menuM15221a = this.f23208A.m15221a();
        this.f23209B.clear();
        this.f23210C.clear();
        menuM15221a.clear();
        for (Button button : this.f23212E) {
            MenuItem menuItemM26433d = m26433d(menuM15221a, button);
            if (menuItemM26433d != null) {
                this.f23209B.put(Integer.valueOf(menuItemM26433d.getItemId()), button);
                this.f23210C.put(button, menuItemM26433d);
                button.setVisibility(8);
            }
        }
        m26429C();
    }

    /* JADX INFO: renamed from: v */
    private int m26444v(int i8, int i9) {
        this.f23213F.clear();
        int size = View.MeasureSpec.getSize(i8);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        int iMax = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (m26441r(i12)) {
                MaterialButton materialButtonM26453m = m26453m(i12);
                measureChild(materialButtonM26453m, i8, i9);
                int measuredWidth = materialButtonM26453m.getMeasuredWidth();
                int measuredHeight = materialButtonM26453m.getMeasuredHeight();
                if (measuredWidth > 0) {
                    LinearLayout.LayoutParams layoutParamsM26449h = m26449h(materialButtonM26453m);
                    if (i10 + measuredWidth + (arrayList.isEmpty() ? 0 : this.f23221u) > size || arrayList.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            arrayList2.add(Integer.valueOf(i10));
                        }
                        i11 += iMax + (this.f23213F.isEmpty() ? 0 : this.f23221u);
                        this.f23213F.add(Integer.valueOf(i12));
                        layoutParamsM26449h.setMarginStart(-i10);
                        arrayList.clear();
                        i10 = 0;
                        iMax = 0;
                    }
                    i10 += measuredWidth + (i10 == 0 ? 0 : this.f23221u);
                    iMax = Math.max(iMax, measuredHeight);
                    arrayList.add(Integer.valueOf(i12));
                    layoutParamsM26449h.topMargin += i11;
                    materialButtonM26453m.setLayoutParams(layoutParamsM26449h);
                }
            }
        }
        arrayList2.add(Integer.valueOf(i10));
        int iIntValue = ((Integer) Collections.max(arrayList2)).intValue();
        int i13 = 0;
        for (int i14 = 0; i14 < this.f23213F.size(); i14++) {
            int iIntValue2 = ((Integer) this.f23213F.get(i14)).intValue();
            int iIntValue3 = ((Integer) arrayList2.get(i14)).intValue();
            MaterialButton materialButtonM26453m2 = m26453m(iIntValue2);
            LinearLayout.LayoutParams layoutParamsM26449h2 = m26449h(materialButtonM26453m2);
            int i15 = layoutParamsM26449h2.gravity & 8388615;
            int absoluteGravity = Gravity.getAbsoluteGravity(i15, getLayoutDirection());
            int i16 = iIntValue - iIntValue3;
            if (i15 != 8388611) {
                if (absoluteGravity == 1) {
                    i16 /= 2;
                }
                layoutParamsM26449h2.setMarginStart((layoutParamsM26449h2.getMarginStart() + i16) - i13);
                materialButtonM26453m2.setLayoutParams(layoutParamsM26449h2);
                i13 = i16;
            }
        }
        return i11 + iMax + getPaddingTop() + getPaddingBottom();
    }

    /* JADX INFO: renamed from: w */
    private int m26445w(boolean z8, Button button, int i8, int i9) {
        int i10;
        int i11;
        measureChild(button, i8, i9);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        int measuredWidth = z8 ? button.getMeasuredWidth() : button.getMeasuredHeight();
        if (z8) {
            i10 = layoutParams.leftMargin;
            i11 = layoutParams.rightMargin;
        } else {
            i10 = layoutParams.topMargin;
            i11 = layoutParams.bottomMargin;
        }
        int i12 = i10 + i11;
        if (measuredWidth == 0) {
            measuredWidth = z8 ? button.getMinimumWidth() : button.getMinimumHeight();
        }
        return measuredWidth + i12;
    }

    /* JADX INFO: renamed from: y */
    private void m26446y() {
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            m26453m(i8).m26404F();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m26447z(int i8) {
        if (getChildCount() == 0 || i8 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParamsM26449h = m26449h(m26453m(i8));
        if (getOrientation() == 1) {
            layoutParamsM26449h.topMargin = 0;
            layoutParamsM26449h.bottomMargin = 0;
        } else {
            layoutParamsM26449h.setMarginEnd(0);
            layoutParamsM26449h.setMarginStart(0);
            layoutParamsM26449h.leftMargin = 0;
            layoutParamsM26449h.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: B */
    void m26448B() {
        int iM3415k;
        if (!(this.f23219s == null && this.f23220t == null) && this.f23223w) {
            this.f23223w = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i8 = 0;
            while (i8 < childCount) {
                MaterialButton materialButtonM26453m = m26453m(i8);
                if (materialButtonM26453m.getVisibility() != 8) {
                    boolean z8 = i8 == firstVisibleChildIndex;
                    boolean z9 = i8 == lastVisibleChildIndex;
                    C0728r.b bVarM26439o = m26439o(z8, z9, i8);
                    boolean z10 = getOrientation() == 0;
                    boolean zM27247g = AbstractC5483n.m27247g(this);
                    if (z10) {
                        iM3415k = z8 ? 5 : 0;
                        if (z9) {
                            iM3415k |= 10;
                        }
                        if (zM27247g) {
                            iM3415k = C0728r.m3415k(iM3415k);
                        }
                    } else {
                        iM3415k = z8 ? 3 : 0;
                        if (z9) {
                            iM3415k |= 12;
                        }
                    }
                    C0728r c0728rM3429j = bVarM26439o.m3430m(this.f23219s, ~iM3415k).m3429j();
                    boolean zMo3277e = c0728rM3429j.mo3277e();
                    C0728r c0728rM3416h = c0728rM3429j;
                    if (!zMo3277e) {
                        c0728rM3416h = c0728rM3429j.m3416h(true);
                    }
                    materialButtonM26453m.setShapeAppearance(c0728rM3416h);
                }
                i8++;
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        m26446y();
        this.f23223w = true;
        int iIndexOfChild = indexOfChild(this.f23226z);
        if (iIndexOfChild < 0 || i8 != -1) {
            super.addView(view, i8, layoutParams);
        } else {
            super.addView(view, iIndexOfChild, layoutParams);
        }
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.f23216p);
        this.f23215o.add(materialButton.getShapeAppearance());
        materialButton.setEnabled(isEnabled());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m26428A();
        super.dispatchDraw(canvas);
    }

    public C0729s getButtonSizeChange() {
        return this.f23222v;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i8, int i9) {
        Integer[] numArr = this.f23218r;
        if (numArr != null && i9 < numArr.length) {
            return numArr[i9].intValue();
        }
        Log.w("MButtonGroup", "Child order wasn't updated");
        return i9;
    }

    public InterfaceC0714d getInnerCornerSize() {
        return this.f23219s.m3409e();
    }

    public C0727q getInnerCornerSizeStateList() {
        return this.f23219s;
    }

    public Drawable getOverflowButtonIcon() {
        return this.f23226z.getIcon();
    }

    public int getOverflowMode() {
        return this.f23214n;
    }

    public C0723m getShapeAppearance() {
        C0728r c0728r = this.f23220t;
        if (c0728r == null) {
            return null;
        }
        return c0728r.m3416h(true);
    }

    public int getSpacing() {
        return this.f23221u;
    }

    public C0728r getStateListShapeAppearance() {
        return this.f23220t;
    }

    /* JADX INFO: renamed from: h */
    LinearLayout.LayoutParams m26449h(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new b(layoutParams.width, layoutParams.height);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new b((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    /* JADX INFO: renamed from: m */
    MaterialButton m26453m(int i8) {
        return (MaterialButton) getChildAt(i8);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (z8) {
            m26446y();
            m26435f();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        int iM26444v;
        m26434e();
        if (this.f23214n != 2) {
            iM26444v = 0;
        } else {
            if (getOrientation() == 1) {
                throw new IllegalArgumentException("The wrap overflow mode is not compatible to the vertical orientation.");
            }
            if (View.MeasureSpec.getMode(i8) == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("The wrap overflow mode is not compatible with wrap_content layout width.");
            }
            iM26444v = m26444v(i8, i9);
        }
        m26442t(i8, i9);
        m26448B();
        super.onMeasure(i8, i9);
        if (this.f23214n != 2 || iM26444v == getMeasuredHeight()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), iM26444v);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f23215o.remove(iIndexOfChild);
        }
        this.f23223w = true;
        m26448B();
        m26446y();
        m26434e();
    }

    /* JADX INFO: renamed from: q */
    void m26454q(Context context, TypedArray typedArray) {
        Drawable drawable = typedArray.getDrawable(AbstractC6960j.f30436a2);
        MaterialButton materialButton = (MaterialButton) LayoutInflater.from(context).inflate(AbstractC6957g.f30208d, (ViewGroup) this, false);
        this.f23226z = materialButton;
        materialButton.setTag(f23207H);
        setOverflowButtonIcon(drawable);
        if (this.f23226z.getContentDescription() == null) {
            this.f23226z.setContentDescription(getResources().getString(AbstractC6958h.f30237k));
        }
        this.f23226z.setVisibility(8);
        C3374S c3374s = new C3374S(getContext(), this.f23226z, 17, 0, AbstractC0341b.m1396k(this, AbstractC6951a.f30082m));
        this.f23208A = c3374s;
        c3374s.m15222b(true);
        this.f23226z.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.button.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AbstractC5407j.m26432c(this.f23205n, view);
            }
        });
        addView(this.f23226z);
        this.f23225y = true;
    }

    /* JADX INFO: renamed from: s */
    abstract boolean mo26426s();

    public void setButtonSizeChange(C0729s c0729s) {
        if (this.f23222v != c0729s) {
            this.f23222v = c0729s;
            m26435f();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z8) {
        super.setEnabled(z8);
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            m26453m(i8).setEnabled(z8);
        }
    }

    public void setInnerCornerSize(InterfaceC0714d interfaceC0714d) {
        this.f23219s = C0727q.m3403b(interfaceC0714d);
        this.f23223w = true;
        m26448B();
        invalidate();
    }

    public void setInnerCornerSizeStateList(C0727q c0727q) {
        this.f23219s = c0727q;
        this.f23223w = true;
        m26448B();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i8) {
        if (getOrientation() != i8) {
            this.f23223w = true;
        }
        super.setOrientation(i8);
    }

    public void setOverflowButtonIcon(Drawable drawable) {
        this.f23226z.setIcon(drawable);
    }

    public void setOverflowButtonIconResource(int i8) {
        this.f23226z.setIconResource(i8);
    }

    public void setOverflowMode(int i8) {
        if (this.f23214n != i8) {
            this.f23214n = i8;
            requestLayout();
            invalidate();
        }
    }

    public void setShapeAppearance(C0723m c0723m) {
        this.f23220t = new C0728r.b(c0723m).m3429j();
        this.f23223w = true;
        m26448B();
        invalidate();
    }

    public void setSpacing(int i8) {
        this.f23221u = i8;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(C0728r c0728r) {
        this.f23220t = c0728r;
        this.f23223w = true;
        m26448B();
        invalidate();
    }

    /* JADX INFO: renamed from: x */
    void m26455x(MaterialButton materialButton, int i8) {
        int iIndexOfChild = indexOfChild(materialButton);
        if (iIndexOfChild < 0) {
            return;
        }
        MaterialButton materialButtonM26440p = m26440p(iIndexOfChild, true);
        MaterialButton materialButtonM26438n = m26438n(iIndexOfChild, true);
        if (materialButtonM26440p == null && materialButtonM26438n == null) {
            return;
        }
        if (materialButtonM26440p == null) {
            materialButtonM26438n.setDisplayedWidthDecrease(i8);
        }
        if (materialButtonM26438n == null) {
            materialButtonM26440p.setDisplayedWidthDecrease(i8);
        }
        if (materialButtonM26440p == null || materialButtonM26438n == null) {
            return;
        }
        materialButtonM26440p.setDisplayedWidthDecrease(i8 / 2);
        materialButtonM26438n.setDisplayedWidthDecrease((i8 + 1) / 2);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        public Drawable f23227a;

        /* JADX INFO: renamed from: b */
        public CharSequence f23228b;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f23227a = null;
            this.f23228b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30464e2);
            this.f23227a = typedArrayObtainStyledAttributes.getDrawable(AbstractC6960j.f30471f2);
            this.f23228b = typedArrayObtainStyledAttributes.getText(AbstractC6960j.f30478g2);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b(int i8, int i9) {
            super(i8, i9);
            this.f23227a = null;
            this.f23228b = null;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f23227a = null;
            this.f23228b = null;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f23227a = null;
            this.f23228b = null;
        }

        public b(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f23227a = null;
            this.f23228b = null;
        }
    }
}
