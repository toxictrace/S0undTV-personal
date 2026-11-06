package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.C3419p;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p189V.AbstractC2569a;
import p297g.AbstractC6152a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends C3419p implements Checkable {

    /* JADX INFO: renamed from: u */
    private static final int[] f23625u = {R.attr.state_checked};

    /* JADX INFO: renamed from: q */
    private boolean f23626q;

    /* JADX INFO: renamed from: r */
    private boolean f23627r;

    /* JADX INFO: renamed from: s */
    private boolean f23628s;

    /* JADX INFO: renamed from: t */
    private InterfaceC5467b f23629t;

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5466a extends C1882a {
        C5466a() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: f */
        public void mo8953f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo8953f(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9572o0(CheckableImageButton.this.m27110a());
            c2031y.m9573p0(CheckableImageButton.this.isChecked());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC5467b {
        /* JADX INFO: renamed from: a */
        void mo27111a(View view, boolean z8);
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C5468c extends AbstractC2569a {
        public static final Parcelable.Creator<C5468c> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        boolean f23631p;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5468c createFromParcel(Parcel parcel) {
                return new C5468c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5468c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5468c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5468c[] newArray(int i8) {
                return new C5468c[i8];
            }
        }

        public C5468c(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: c */
        private void m27112c(Parcel parcel) {
            this.f23631p = parcel.readInt() == 1;
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f23631p ? 1 : 0);
        }

        public C5468c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m27112c(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27390q);
    }

    /* JADX INFO: renamed from: a */
    public boolean m27110a() {
        return this.f23627r;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f23626q;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i8) {
        if (!this.f23626q) {
            return super.onCreateDrawableState(i8);
        }
        int[] iArr = f23625u;
        return View.mergeDrawableStates(super.onCreateDrawableState(i8 + iArr.length), iArr);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.f23629t = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C5468c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C5468c c5468c = (C5468c) parcelable;
        super.onRestoreInstanceState(c5468c.m12162a());
        setChecked(c5468c.f23631p);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C5468c c5468c = new C5468c(super.onSaveInstanceState());
        c5468c.f23631p = this.f23626q;
        return c5468c;
    }

    public void setCheckable(boolean z8) {
        if (this.f23627r != z8) {
            this.f23627r = z8;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z8) {
        if (!this.f23627r || this.f23626q == z8) {
            return;
        }
        this.f23626q = z8;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    @Override // android.view.View
    public void setFocusable(boolean z8) {
        InterfaceC5467b interfaceC5467b;
        boolean zIsFocusable = isFocusable();
        super.setFocusable(z8);
        if (zIsFocusable == z8 || (interfaceC5467b = this.f23629t) == null) {
            return;
        }
        interfaceC5467b.mo27111a(this, z8);
    }

    public void setOnFocusableChangedListener(InterfaceC5467b interfaceC5467b) {
        this.f23629t = interfaceC5467b;
    }

    public void setPressable(boolean z8) {
        this.f23628s = z8;
    }

    @Override // android.view.View
    public void setPressed(boolean z8) {
        if (this.f23628s) {
            super.setPressed(z8);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f23626q);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f23627r = true;
        this.f23628s = true;
        AbstractC1883a0.m8991d0(this, new C5466a());
    }
}
