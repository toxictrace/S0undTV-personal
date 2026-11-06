package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p453x.C7737a;
import p453x.C7741e;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3446a extends AbstractC3448c {

    /* JADX INFO: renamed from: w */
    private int f14349w;

    /* JADX INFO: renamed from: x */
    private int f14350x;

    /* JADX INFO: renamed from: y */
    private C7737a f14351y;

    public C3446a(Context context) {
        super(context);
        super.setVisibility(8);
    }

    /* JADX INFO: renamed from: p */
    private void m15658p(C7741e c7741e, int i8, boolean z8) {
        this.f14350x = i8;
        if (z8) {
            int i9 = this.f14349w;
            if (i9 == 5) {
                this.f14350x = 1;
            } else if (i9 == 6) {
                this.f14350x = 0;
            }
        } else {
            int i10 = this.f14349w;
            if (i10 == 5) {
                this.f14350x = 0;
            } else if (i10 == 6) {
                this.f14350x = 1;
            }
        }
        if (c7741e instanceof C7737a) {
            ((C7737a) c7741e).m35631B1(this.f14350x);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f14351y.m35638v1();
    }

    public int getMargin() {
        return this.f14351y.m35640x1();
    }

    public int getType() {
        return this.f14349w;
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c
    /* JADX INFO: renamed from: i */
    protected void mo15628i(AttributeSet attributeSet) {
        super.mo15628i(attributeSet);
        this.f14351y = new C7737a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3453h.f14696V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14827l1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14819k1) {
                    this.f14351y.m35630A1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == AbstractC3453h.f14835m1) {
                    this.f14351y.m35632C1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f14372q = this.f14351y;
        m15676o();
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c
    /* JADX INFO: renamed from: j */
    public void mo15629j(C7741e c7741e, boolean z8) {
        m15658p(c7741e, this.f14349w, z8);
    }

    public void setAllowsGoneWidget(boolean z8) {
        this.f14351y.m35630A1(z8);
    }

    public void setDpMargin(int i8) {
        this.f14351y.m35632C1((int) ((i8 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i8) {
        this.f14351y.m35632C1(i8);
    }

    public void setType(int i8) {
        this.f14349w = i8;
    }
}
