package com.google.android.material.button;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3307b;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC3407g;
import com.google.android.material.internal.AbstractC5480k;
import com.google.android.material.internal.AbstractC5483n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p023C4.AbstractC0264d;
import p032D4.AbstractC0342c;
import p059G4.AbstractC0719i;
import p059G4.C0718h;
import p059G4.C0723m;
import p059G4.C0728r;
import p059G4.C0729s;
import p059G4.InterfaceC0722l;
import p059G4.InterfaceC0726p;
import p063H.AbstractC0746a;
import p077I4.AbstractC1137a;
import p189V.AbstractC2569a;
import p278e0.AbstractC5961i;
import p278e0.C5963k;
import p278e0.C5964l;
import p317i.AbstractC6285a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AbstractC3407g implements Checkable, InterfaceC0726p {

    /* JADX INFO: renamed from: e0 */
    private static final int[] f23138e0 = {R.attr.state_checkable};

    /* JADX INFO: renamed from: f0 */
    private static final int[] f23139f0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: g0 */
    private static final int f23140g0 = AbstractC6959i.f30260h;

    /* JADX INFO: renamed from: h0 */
    private static final int f23141h0 = AbstractC6951a.f30088s;

    /* JADX INFO: renamed from: i0 */
    private static final AbstractC5961i f23142i0 = new C5392a("widthIncrease");

    /* JADX INFO: renamed from: A */
    private boolean f23143A;

    /* JADX INFO: renamed from: B */
    private String f23144B;

    /* JADX INFO: renamed from: C */
    private int f23145C;

    /* JADX INFO: renamed from: D */
    private int f23146D;

    /* JADX INFO: renamed from: E */
    private int f23147E;

    /* JADX INFO: renamed from: F */
    private int f23148F;

    /* JADX INFO: renamed from: G */
    private int f23149G;

    /* JADX INFO: renamed from: H */
    private int f23150H;

    /* JADX INFO: renamed from: I */
    private boolean f23151I;

    /* JADX INFO: renamed from: J */
    private boolean f23152J;

    /* JADX INFO: renamed from: K */
    private int f23153K;

    /* JADX INFO: renamed from: L */
    private int f23154L;

    /* JADX INFO: renamed from: M */
    private int f23155M;

    /* JADX INFO: renamed from: N */
    private float f23156N;

    /* JADX INFO: renamed from: O */
    private int f23157O;

    /* JADX INFO: renamed from: P */
    private int f23158P;

    /* JADX INFO: renamed from: Q */
    private LinearLayout.LayoutParams f23159Q;

    /* JADX INFO: renamed from: R */
    private boolean f23160R;

    /* JADX INFO: renamed from: S */
    private int f23161S;

    /* JADX INFO: renamed from: T */
    private boolean f23162T;

    /* JADX INFO: renamed from: U */
    int f23163U;

    /* JADX INFO: renamed from: V */
    C0729s f23164V;

    /* JADX INFO: renamed from: W */
    int f23165W;

    /* JADX INFO: renamed from: a0 */
    private EnumC5395d f23166a0;

    /* JADX INFO: renamed from: b0 */
    private float f23167b0;

    /* JADX INFO: renamed from: c0 */
    private float f23168c0;

    /* JADX INFO: renamed from: d0 */
    private C5963k f23169d0;

    /* JADX INFO: renamed from: r */
    private final C5408k f23170r;

    /* JADX INFO: renamed from: s */
    private final LinkedHashSet f23171s;

    /* JADX INFO: renamed from: t */
    private InterfaceC5393b f23172t;

    /* JADX INFO: renamed from: u */
    private PorterDuff.Mode f23173u;

    /* JADX INFO: renamed from: v */
    private ColorStateList f23174v;

    /* JADX INFO: renamed from: w */
    private Drawable f23175w;

    /* JADX INFO: renamed from: x */
    private PorterDuff.Mode f23176x;

    /* JADX INFO: renamed from: y */
    private ColorStateList f23177y;

    /* JADX INFO: renamed from: z */
    private Drawable f23178z;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5392a extends AbstractC5961i {
        C5392a(String str) {
            super(str);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(MaterialButton materialButton) {
            return materialButton.getDisplayedWidthIncrease();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(MaterialButton materialButton, float f9) {
            materialButton.setDisplayedWidthIncrease(f9);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC5393b {
        /* JADX INFO: renamed from: a */
        void mo26408a(MaterialButton materialButton, boolean z8);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C5394c extends AbstractC2569a {
        public static final Parcelable.Creator<C5394c> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        boolean f23179p;

        /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5394c createFromParcel(Parcel parcel) {
                return new C5394c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5394c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5394c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5394c[] newArray(int i8) {
                return new C5394c[i8];
            }
        }

        public C5394c(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: c */
        private void m26409c(Parcel parcel) {
            this.f23179p = parcel.readInt() == 1;
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f23179p ? 1 : 0);
        }

        public C5394c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m26409c(parcel);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButton$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum EnumC5395d {
        NONE,
        START,
        END,
        BOTH
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30083n);
    }

    /* JADX INFO: renamed from: A */
    private boolean m26369A() {
        int i8 = this.f23154L;
        return i8 == 1 || i8 == 2;
    }

    /* JADX INFO: renamed from: B */
    private boolean m26370B() {
        int i8 = this.f23154L;
        return i8 == 16 || i8 == 32;
    }

    /* JADX INFO: renamed from: C */
    private boolean m26371C() {
        C5408k c5408k = this.f23170r;
        return (c5408k == null || c5408k.m26494s()) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    private void m26372D(boolean z8) {
        if (this.f23164V == null) {
            return;
        }
        if (this.f23169d0 == null) {
            m26397s();
        }
        if (this.f23162T) {
            this.f23169d0.m29954l(Math.min(m26390l(), this.f23164V.m3438e(getDrawableState()).f3165a.m3439a(getWidth())));
            if (z8) {
                this.f23169d0.m29958q();
            }
        }
    }

    /* JADX INFO: renamed from: E */
    private boolean m26373E(final Runnable runnable) {
        C5963k c5963k = this.f23169d0;
        if (c5963k == null || !c5963k.m29921f()) {
            return false;
        }
        post(new Runnable() { // from class: com.google.android.material.button.f
            @Override // java.lang.Runnable
            public final void run() {
                MaterialButton.m26385g(this.f23201n, runnable);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: G */
    private void m26374G(boolean z8) {
        Drawable drawable = this.f23175w;
        if (drawable != null) {
            Drawable drawableMutate = AbstractC0746a.m3526r(drawable).mutate();
            this.f23175w = drawableMutate;
            drawableMutate.setTintList(this.f23174v);
            PorterDuff.Mode mode = this.f23173u;
            if (mode != null) {
                this.f23175w.setTintMode(mode);
            }
            int intrinsicWidth = this.f23145C;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f23175w.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f23145C;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f23175w.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f23175w;
            int i8 = this.f23146D;
            int i9 = this.f23147E;
            drawable2.setBounds(i8, i9, intrinsicWidth + i8, intrinsicHeight + i9);
            this.f23175w.setVisible(true, z8);
        }
        m26379L();
        if (this.f23175w == null && this.f23178z != null && m26389k()) {
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z9 = (m26399v() && compoundDrawablesRelative[0] != this.f23175w) || (m26398u() && compoundDrawablesRelative[2] != this.f23175w) || (m26400w() && compoundDrawablesRelative[1] != this.f23175w);
        if (z8 || z9) {
            if (m26399v()) {
                setCompoundDrawablesRelative(this.f23175w, m26395q(1), m26395q(2), null);
            } else if (m26398u()) {
                setCompoundDrawablesRelative(m26395q(0), m26395q(1), this.f23175w, null);
            } else if (m26400w()) {
                setCompoundDrawablesRelative(m26395q(0), this.f23175w, m26395q(2), null);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private void m26375H(int i8, int i9) {
        if (this.f23175w == null || getLayout() == null) {
            return;
        }
        if (m26399v() || m26398u()) {
            this.f23147E = 0;
            if (m26391m(this.f23153K)) {
                this.f23146D = 0;
                m26374G(false);
                return;
            }
            int iM26393o = m26393o(i8, this.f23153K);
            if (this.f23146D != iM26393o) {
                this.f23146D = iM26393o;
                m26374G(false);
                return;
            }
            return;
        }
        if (m26400w()) {
            this.f23146D = 0;
            if (this.f23153K == 16) {
                this.f23147E = 0;
                m26374G(false);
                return;
            }
            int intrinsicHeight = this.f23145C;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f23175w.getIntrinsicHeight();
            }
            int iM26394p = m26394p(i9, intrinsicHeight);
            if (this.f23147E != iM26394p) {
                this.f23147E = iM26394p;
                m26374G(false);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private void m26376I() {
        int i8 = (int) (this.f23167b0 - this.f23168c0);
        int i9 = (i8 / 2) + (m26402y() ? -this.f23161S : this.f23161S);
        if (getLayoutParams() != null) {
            getLayoutParams().width = (int) (this.f23156N + i8);
        }
        setPaddingRelative(this.f23157O + i9, getPaddingTop(), (this.f23158P + i8) - i9, getPaddingBottom());
    }

    /* JADX INFO: renamed from: J */
    private void m26377J(boolean z8) {
        Drawable drawable = this.f23178z;
        if (drawable != null) {
            Drawable drawableMutate = AbstractC0746a.m3526r(drawable).mutate();
            this.f23178z = drawableMutate;
            drawableMutate.setTintList(this.f23177y);
            PorterDuff.Mode mode = this.f23176x;
            if (mode != null) {
                this.f23178z.setTintMode(mode);
            }
            int intrinsicWidth = this.f23145C;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f23178z.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f23145C;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f23178z.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f23178z;
            int i8 = this.f23149G;
            int i9 = this.f23150H;
            drawable2.setBounds(i8, i9, intrinsicWidth + i8, intrinsicHeight + i9);
            this.f23178z.setVisible(true, z8);
        }
        m26380M();
        if (this.f23178z == null) {
            if (this.f23143A) {
                return;
            }
            if (this.f23175w != null && m26389k()) {
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z9 = (m26369A() && compoundDrawablesRelative[0] != this.f23178z) || (m26403z() && compoundDrawablesRelative[2] != this.f23178z) || (m26370B() && compoundDrawablesRelative[1] != this.f23178z);
        if (z8 || z9) {
            if (m26369A()) {
                setCompoundDrawablesRelative(this.f23178z, m26396r(1), m26396r(2), null);
            } else if (m26403z()) {
                setCompoundDrawablesRelative(m26396r(0), m26396r(1), this.f23178z, null);
            } else if (m26370B()) {
                setCompoundDrawablesRelative(m26396r(0), this.f23178z, m26396r(2), null);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    private void m26378K(int i8, int i9) {
        if (this.f23178z == null || getLayout() == null) {
            return;
        }
        if (m26369A() || m26403z()) {
            this.f23150H = 0;
            if (m26391m(this.f23154L)) {
                this.f23149G = 0;
                m26377J(false);
                return;
            }
            int iM26393o = m26393o(i8, this.f23154L);
            if (this.f23149G != iM26393o) {
                this.f23149G = iM26393o;
                m26377J(false);
                return;
            }
            return;
        }
        if (m26370B()) {
            this.f23149G = 0;
            if (this.f23154L == 16) {
                this.f23150H = 0;
                m26377J(false);
                return;
            }
            int intrinsicHeight = this.f23145C;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f23178z.getIntrinsicHeight();
            }
            int iM26394p = m26394p(i9, intrinsicHeight);
            if (this.f23150H != iM26394p) {
                this.f23150H = iM26394p;
                m26377J(false);
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private void m26379L() {
        if (this.f23175w != null && this.f23178z != null && m26389k()) {
            throw new IllegalArgumentException("iconGravity cannot have the same alignment as secondaryIconGravity");
        }
    }

    /* JADX INFO: renamed from: M */
    private void m26380M() {
        if (this.f23178z != null && this.f23175w != null && m26389k()) {
            throw new IllegalArgumentException("secondaryIconGravity cannot have the same alignment as iconGravity");
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m26382d(MaterialButton materialButton) {
        materialButton.f23161S = materialButton.getOpticalCenterShift();
        materialButton.m26376I();
        materialButton.invalidate();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m26385g(MaterialButton materialButton, Runnable runnable) {
        materialButton.getClass();
        runnable.run();
        materialButton.m26404F();
        materialButton.requestLayout();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.f23167b0;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        C0718h c0718hM26486i;
        if (this.f23160R && this.f23162T && (c0718hM26486i = this.f23170r.m26486i()) != null) {
            return (int) (c0718hM26486i.m3221A() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i8 = 0; i8 < lineCount; i8++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i8));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m26386h(MaterialButton materialButton, float f9) {
        int i8 = (int) (f9 * 0.11f);
        if (materialButton.f23161S != i8) {
            materialButton.f23161S = i8;
            materialButton.m26376I();
            materialButton.invalidate();
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m26389k() {
        if (m26399v() && m26369A()) {
            return true;
        }
        if (m26398u() && m26403z()) {
            return true;
        }
        return m26400w() && m26370B();
    }

    /* JADX INFO: renamed from: l */
    private int m26390l() {
        int iOrdinal = this.f23166a0.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return this.f23165W / 2;
        }
        if (iOrdinal != 3) {
            return 0;
        }
        return this.f23165W;
    }

    /* JADX INFO: renamed from: m */
    private boolean m26391m(int i8) {
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        return i8 == 1 || i8 == 3 || (i8 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i8 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE);
    }

    /* JADX INFO: renamed from: n */
    private C5964l m26392n() {
        return AbstractC0264d.m1118h(getContext(), AbstractC6951a.f30063E, AbstractC6959i.f30253a);
    }

    /* JADX INFO: renamed from: o */
    private int m26393o(int i8, int i9) {
        int intrinsicWidth;
        int intrinsicWidth2;
        Drawable drawable = this.f23175w;
        if (drawable != null) {
            intrinsicWidth = this.f23145C;
            if (intrinsicWidth == 0) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth = 0;
        }
        Drawable drawable2 = this.f23178z;
        if (drawable2 != null) {
            intrinsicWidth2 = this.f23145C;
            if (intrinsicWidth2 == 0) {
                intrinsicWidth2 = drawable2.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth2 = 0;
        }
        int textLayoutWidth = (((((i8 - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - intrinsicWidth2) - this.f23148F) - getPaddingStart();
        if (getActualTextAlignment() == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        return m26402y() != (i9 == 4) ? -textLayoutWidth : textLayoutWidth;
    }

    /* JADX INFO: renamed from: p */
    private int m26394p(int i8, int i9) {
        return Math.max(0, (((((i8 - getTextHeight()) - getPaddingTop()) - i9) - this.f23148F) - getPaddingBottom()) / 2);
    }

    /* JADX INFO: renamed from: q */
    private Drawable m26395q(int i8) {
        if (i8 == 0) {
            if (this.f23178z == null || !m26369A()) {
                return null;
            }
            return this.f23178z;
        }
        if (i8 == 1) {
            if (this.f23178z == null || !m26370B()) {
                return null;
            }
            return this.f23178z;
        }
        if (i8 == 2 && this.f23178z != null && m26403z()) {
            return this.f23178z;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private Drawable m26396r(int i8) {
        if (i8 == 0) {
            if (this.f23175w == null || !m26399v()) {
                return null;
            }
            return this.f23175w;
        }
        if (i8 == 1) {
            if (this.f23175w == null || !m26398u()) {
                return null;
            }
            return this.f23175w;
        }
        if (i8 == 2 && this.f23175w != null && m26398u()) {
            return this.f23175w;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private void m26397s() {
        C5963k c5963k = new C5963k(this, f23142i0);
        this.f23169d0 = c5963k;
        c5963k.m29957p(m26392n());
    }

    private void setCheckedInternal(boolean z8) {
        if (!m26405t() || this.f23151I == z8) {
            return;
        }
        this.f23151I = z8;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            ((MaterialButtonToggleGroup) getParent()).m26425K(this, this.f23151I);
        }
        if (this.f23152J) {
            return;
        }
        this.f23152J = true;
        Iterator it = this.f23171s.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
        this.f23152J = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f9) {
        if (this.f23167b0 != f9) {
            this.f23167b0 = f9;
            m26376I();
            invalidate();
            if (getParent() instanceof AbstractC5407j) {
                ((AbstractC5407j) getParent()).m26455x(this, (int) this.f23167b0);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m26398u() {
        int i8 = this.f23153K;
        return i8 == 3 || i8 == 4;
    }

    /* JADX INFO: renamed from: v */
    private boolean m26399v() {
        int i8 = this.f23153K;
        return i8 == 1 || i8 == 2;
    }

    /* JADX INFO: renamed from: w */
    private boolean m26400w() {
        int i8 = this.f23153K;
        return i8 == 16 || i8 == 32;
    }

    /* JADX INFO: renamed from: x */
    private boolean m26401x() {
        return (getParent() instanceof AbstractC5407j) && ((AbstractC5407j) getParent()).getOrientation() == 0;
    }

    /* JADX INFO: renamed from: y */
    private boolean m26402y() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: z */
    private boolean m26403z() {
        int i8 = this.f23154L;
        return i8 == 3 || i8 == 4;
    }

    /* JADX INFO: renamed from: F */
    void m26404F() {
        LinearLayout.LayoutParams layoutParams = this.f23159Q;
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
            this.f23159Q = null;
            this.f23156N = -2.1474836E9f;
        }
    }

    @SuppressLint({"KotlinPropertyAccess"})
    String getA11yClassName() {
        if (TextUtils.isEmpty(this.f23144B)) {
            return (m26405t() ? CompoundButton.class : Button.class).getName();
        }
        return this.f23144B;
    }

    int getAllowedWidthDecrease() {
        return this.f23163U;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m26371C()) {
            return this.f23170r.m26479b();
        }
        return 0;
    }

    public C5964l getCornerSpringForce() {
        return this.f23170r.m26480c();
    }

    public Drawable getIcon() {
        return this.f23175w;
    }

    public int getIconGravity() {
        return this.f23153K;
    }

    public int getIconPadding() {
        return this.f23148F;
    }

    public int getIconSize() {
        return this.f23145C;
    }

    public ColorStateList getIconTint() {
        return this.f23174v;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f23173u;
    }

    public int getInsetBottom() {
        return this.f23170r.m26481d();
    }

    public int getInsetLeft() {
        return this.f23170r.m26482e();
    }

    public int getInsetRight() {
        return this.f23170r.m26483f();
    }

    public int getInsetTop() {
        return this.f23170r.m26484g();
    }

    public ColorStateList getRippleColor() {
        if (m26371C()) {
            return this.f23170r.m26487k();
        }
        return null;
    }

    public Drawable getSecondaryIcon() {
        return this.f23178z;
    }

    public int getSecondaryIconGravity() {
        return this.f23154L;
    }

    public ColorStateList getSecondaryIconTint() {
        return this.f23177y;
    }

    public PorterDuff.Mode getSecondaryIconTintMode() {
        return this.f23176x;
    }

    public InterfaceC0722l getShapeAppearance() {
        if (m26371C()) {
            return this.f23170r.m26488l();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.");
    }

    public C0723m getShapeAppearanceModel() {
        if (m26371C()) {
            return this.f23170r.m26489m();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m26371C()) {
            return this.f23170r.m26490n();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m26371C()) {
            return this.f23170r.m26491o();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AbstractC3407g
    public ColorStateList getSupportBackgroundTintList() {
        return m26371C() ? this.f23170r.m26492p() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AbstractC3407g
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m26371C() ? this.f23170r.m26493q() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f23151I;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m26371C()) {
            AbstractC0719i.m3270f(this, this.f23170r.m26486i());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i8 + 2);
        if (m26405t()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f23138e0);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f23139f0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m26405t());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.widget.TextView, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int i12;
        super.onLayout(z8, i8, i9, i10, i11);
        m26375H(getMeasuredWidth(), getMeasuredHeight());
        m26378K(getMeasuredWidth(), getMeasuredHeight());
        int i13 = getResources().getConfiguration().orientation;
        if (this.f23155M != i13) {
            this.f23155M = i13;
            this.f23156N = -2.1474836E9f;
        }
        if (this.f23156N == -2.1474836E9f) {
            this.f23156N = getMeasuredWidth();
            if (this.f23159Q == null && (getParent() instanceof AbstractC5407j) && ((AbstractC5407j) getParent()).getButtonSizeChange() != null) {
                this.f23159Q = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f23159Q);
                layoutParams.width = (int) this.f23156N;
                setLayoutParams(layoutParams);
            }
        }
        if (this.f23163U == Integer.MIN_VALUE) {
            if (this.f23175w == null) {
                i12 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.f23145C;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.f23175w.getIntrinsicWidth();
                }
                i12 = iconPadding + intrinsicWidth;
            }
            this.f23163U = (getMeasuredWidth() - getTextLayoutWidth()) - i12;
        }
        if (this.f23157O == Integer.MIN_VALUE) {
            this.f23157O = getPaddingStart();
        }
        if (this.f23158P == Integer.MIN_VALUE) {
            this.f23158P = getPaddingEnd();
        }
        this.f23162T = m26401x();
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5394c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5394c c5394c = (C5394c) parcelable;
        super.onRestoreInstanceState(c5394c.m12162a());
        setChecked(c5394c.f23179p);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        C5394c c5394c = new C5394c(super.onSaveInstanceState());
        c5394c.f23179p = this.f23151I;
        return c5394c;
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        super.onTextChanged(charSequence, i8, i9, i10);
        m26375H(getMeasuredWidth(), getMeasuredHeight());
        m26378K(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean z8;
        if (isEnabled() && this.f23170r.m26496u()) {
            toggle();
            z8 = true;
        } else {
            z8 = false;
        }
        boolean zPerformClick = super.performClick();
        if (z8 && !zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f23175w != null) {
            if (this.f23175w.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f23144B = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        if (m26371C()) {
            this.f23170r.m26498w(i8);
        } else {
            super.setBackgroundColor(i8);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m26371C()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.f23170r.m26499x();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.view.View
    public void setBackgroundResource(int i8) {
        setBackgroundDrawable(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z8) {
        if (m26371C()) {
            this.f23170r.m26500y(z8);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z8) {
        setCheckedInternal(z8);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i8) {
        if (getCompoundDrawablePadding() != i8) {
            this.f23156N = -2.1474836E9f;
        }
        super.setCompoundDrawablePadding(i8);
    }

    public void setCornerRadius(int i8) {
        if (m26371C()) {
            this.f23170r.m26501z(i8);
        }
    }

    public void setCornerRadiusResource(int i8) {
        if (m26371C()) {
            setCornerRadius(getResources().getDimensionPixelSize(i8));
        }
    }

    public void setCornerSpringForce(C5964l c5964l) {
        this.f23170r.m26466B(c5964l);
    }

    void setDisplayedWidthDecrease(int i8) {
        this.f23168c0 = Math.min(i8, this.f23163U);
        m26376I();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        if (m26371C()) {
            this.f23170r.m26486i().m3240c0(f9);
        }
    }

    public void setIcon(final Drawable drawable) {
        if (this.f23175w == drawable || m26373E(new Runnable() { // from class: com.google.android.material.button.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f23195n.setIcon(drawable);
            }
        })) {
            return;
        }
        this.f23156N = -2.1474836E9f;
        this.f23175w = drawable;
        m26374G(true);
        m26375H(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setIconGravity(int i8) {
        if (this.f23153K != i8) {
            m26379L();
            this.f23153K = i8;
            m26375H(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i8) {
        if (this.f23148F != i8) {
            this.f23148F = i8;
            setCompoundDrawablePadding(i8);
        }
    }

    public void setIconResource(int i8) {
        setIcon(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
    }

    public void setIconSize(final int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f23145C == i8 || m26373E(new Runnable() { // from class: com.google.android.material.button.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f23197n.setIconSize(i8);
            }
        })) {
            return;
        }
        this.f23156N = -2.1474836E9f;
        this.f23145C = i8;
        m26374G(true);
        m26377J(true);
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f23174v != colorStateList) {
            this.f23174v = colorStateList;
            m26374G(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f23173u != mode) {
            this.f23173u = mode;
            m26374G(false);
        }
    }

    public void setIconTintResource(int i8) {
        setIconTint(AbstractC6285a.m31209a(getContext(), i8));
    }

    public void setInsetBottom(int i8) {
        this.f23170r.m26467C(i8);
    }

    public void setInsetLeft(int i8) {
        this.f23170r.m26468D(i8);
    }

    public void setInsetRight(int i8) {
        this.f23170r.m26469E(i8);
    }

    public void setInsetTop(int i8) {
        this.f23170r.m26470F(i8);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(InterfaceC5393b interfaceC5393b) {
        this.f23172t = interfaceC5393b;
    }

    public void setOpticalCenterEnabled(boolean z8) {
        if (this.f23160R != z8) {
            this.f23160R = z8;
            if (z8) {
                this.f23170r.m26465A(new C0718h.d() { // from class: com.google.android.material.button.d
                    @Override // p059G4.C0718h.d
                    /* JADX INFO: renamed from: a */
                    public final void mo3260a(float f9) {
                        MaterialButton.m26386h(this.f23199a, f9);
                    }
                });
            } else {
                this.f23170r.m26465A(null);
            }
            post(new Runnable() { // from class: com.google.android.material.button.e
                @Override // java.lang.Runnable
                public final void run() {
                    MaterialButton.m26382d(this.f23200n);
                }
            });
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z8) {
        InterfaceC5393b interfaceC5393b = this.f23172t;
        if (interfaceC5393b != null) {
            interfaceC5393b.mo26408a(this, z8);
        }
        super.setPressed(z8);
        m26372D(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m26371C()) {
            this.f23170r.m26471H(colorStateList);
        }
    }

    public void setRippleColorResource(int i8) {
        if (m26371C()) {
            setRippleColor(AbstractC6285a.m31209a(getContext(), i8));
        }
    }

    public void setSecondaryIcon(final Drawable drawable) {
        if (this.f23178z == drawable || m26373E(new Runnable() { // from class: com.google.android.material.button.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f23193n.setIcon(drawable);
            }
        })) {
            return;
        }
        this.f23156N = -2.1474836E9f;
        this.f23178z = drawable;
        this.f23143A = false;
        m26377J(true);
        m26378K(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setSecondaryIconGravity(int i8) {
        if (this.f23154L != i8) {
            m26380M();
            this.f23154L = i8;
            m26378K(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setSecondaryIconResource(int i8) {
        setSecondaryIcon(i8 != 0 ? AbstractC6285a.m31210b(getContext(), i8) : null);
    }

    public void setSecondaryIconTint(ColorStateList colorStateList) {
        if (this.f23177y != colorStateList) {
            this.f23177y = colorStateList;
            m26377J(false);
        }
    }

    public void setSecondaryIconTintMode(PorterDuff.Mode mode) {
        if (this.f23176x != mode) {
            this.f23176x = mode;
            m26377J(false);
        }
    }

    public void setSecondaryIconTintResource(int i8) {
        setSecondaryIconTint(AbstractC6285a.m31209a(getContext(), i8));
    }

    public void setShapeAppearance(InterfaceC0722l interfaceC0722l) {
        if (!m26371C()) {
            throw new IllegalStateException("Attempted to set ShapeAppearance on a MaterialButton which has an overwritten background.");
        }
        if (this.f23170r.m26480c() == null && interfaceC0722l.mo3277e()) {
            this.f23170r.m26466B(m26392n());
        }
        this.f23170r.m26472I(interfaceC0722l);
    }

    @Override // p059G4.InterfaceC0726p
    public void setShapeAppearanceModel(C0723m c0723m) {
        if (!m26371C()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f23170r.m26472I(c0723m);
    }

    void setShouldDrawSurfaceColorStroke(boolean z8) {
        if (m26371C()) {
            this.f23170r.m26473J(z8);
        }
    }

    void setSizeChange(C0729s c0729s) {
        if (this.f23164V != c0729s) {
            this.f23164V = c0729s;
            m26372D(true);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m26371C()) {
            this.f23170r.m26474K(colorStateList);
        }
    }

    public void setStrokeColorResource(int i8) {
        if (m26371C()) {
            setStrokeColor(AbstractC6285a.m31209a(getContext(), i8));
        }
    }

    public void setStrokeWidth(int i8) {
        if (m26371C()) {
            this.f23170r.m26475L(i8);
        }
    }

    public void setStrokeWidthResource(int i8) {
        if (m26371C()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i8));
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3407g
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (m26371C()) {
            this.f23170r.m26476M(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3407g
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (m26371C()) {
            this.f23170r.m26477N(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f23156N = -2.1474836E9f;
        super.setText(charSequence, bufferType);
    }

    @Override // android.view.View
    public void setTextAlignment(int i8) {
        super.setTextAlignment(i8);
        m26375H(getMeasuredWidth(), getMeasuredHeight());
        m26378K(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        this.f23156N = -2.1474836E9f;
        super.setTextAppearance(context, i8);
    }

    @Override // androidx.appcompat.widget.AbstractC3407g, android.widget.TextView
    public void setTextSize(int i8, float f9) {
        this.f23156N = -2.1474836E9f;
        super.setTextSize(i8, f9);
    }

    public void setToggleCheckedStateOnClick(boolean z8) {
        this.f23170r.m26478O(z8);
    }

    @Override // android.widget.TextView
    public void setWidth(int i8) {
        this.f23156N = -2.1474836E9f;
        super.setWidth(i8);
    }

    void setWidthChangeDirection(EnumC5395d enumC5395d) {
        if (this.f23166a0 != enumC5395d) {
            this.f23166a0 = enumC5395d;
            m26372D(true);
        }
    }

    void setWidthChangeMax(int i8) {
        if (this.f23165W != i8) {
            this.f23165W = i8;
            m26372D(true);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m26405t() {
        C5408k c5408k = this.f23170r;
        return c5408k != null && c5408k.m26495t();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f23151I);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f23140g0;
        super(AbstractC1137a.m5084e(context, attributeSet, i8, i9, new int[]{f23141h0}), attributeSet, i8);
        this.f23171s = new LinkedHashSet();
        this.f23151I = false;
        this.f23152J = false;
        this.f23155M = Integer.MIN_VALUE;
        this.f23156N = -2.1474836E9f;
        this.f23157O = Integer.MIN_VALUE;
        this.f23158P = Integer.MIN_VALUE;
        this.f23163U = Integer.MIN_VALUE;
        this.f23166a0 = EnumC5395d.BOTH;
        Context context2 = getContext();
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context2, attributeSet, AbstractC6960j.f30568t1, i8, i9, new int[0]);
        this.f23148F = typedArrayM27233h.getDimensionPixelSize(AbstractC6960j.f30318H1, 0);
        int i10 = typedArrayM27233h.getInt(AbstractC6960j.f30339K1, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f23173u = AbstractC5483n.m27248h(i10, mode);
        this.f23174v = AbstractC0342c.m1399a(getContext(), typedArrayM27233h, AbstractC6960j.f30332J1);
        this.f23175w = AbstractC0342c.m1401c(getContext(), typedArrayM27233h, AbstractC6960j.f30304F1);
        this.f23153K = typedArrayM27233h.getInteger(AbstractC6960j.f30311G1, 1);
        this.f23145C = typedArrayM27233h.getDimensionPixelSize(AbstractC6960j.f30325I1, 0);
        this.f23176x = AbstractC5483n.m27248h(typedArrayM27233h.getInt(AbstractC6960j.f30375Q1, -1), mode);
        this.f23177y = typedArrayM27233h.hasValue(AbstractC6960j.f30369P1) ? AbstractC0342c.m1399a(getContext(), typedArrayM27233h, AbstractC6960j.f30369P1) : this.f23174v;
        this.f23154L = typedArrayM27233h.getInteger(AbstractC6960j.f30363O1, 3);
        Drawable drawableM1401c = AbstractC0342c.m1401c(getContext(), typedArrayM27233h, AbstractC6960j.f30357N1);
        this.f23178z = drawableM1401c;
        this.f23143A = drawableM1401c == null;
        InterfaceC0722l interfaceC0722lM3412g = C0728r.m3412g(context2, typedArrayM27233h, AbstractC6960j.f30381R1);
        interfaceC0722lM3412g = interfaceC0722lM3412g == null ? C0723m.m3282j(context2, attributeSet, i8, i9).m3326m() : interfaceC0722lM3412g;
        boolean z8 = typedArrayM27233h.getBoolean(AbstractC6960j.f30345L1, false);
        C5408k c5408k = new C5408k(this, interfaceC0722lM3412g);
        this.f23170r = c5408k;
        c5408k.m26497v(typedArrayM27233h);
        setCheckedInternal(typedArrayM27233h.getBoolean(AbstractC6960j.f30582v1, false));
        if (interfaceC0722lM3412g instanceof C0728r) {
            c5408k.m26466B(m26392n());
        }
        setOpticalCenterEnabled(z8);
        typedArrayM27233h.recycle();
        setCompoundDrawablePadding(this.f23148F);
        m26374G(this.f23175w != null);
        m26377J(this.f23178z != null);
    }
}
