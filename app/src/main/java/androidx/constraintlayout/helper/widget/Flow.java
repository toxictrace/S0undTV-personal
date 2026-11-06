package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.AbstractC3453h;
import androidx.constraintlayout.widget.AbstractC3455j;
import p453x.AbstractC7748l;
import p453x.C7741e;
import p453x.C7743g;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class Flow extends AbstractC3455j {

    /* JADX INFO: renamed from: y */
    private C7743g f14237y;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3455j, androidx.constraintlayout.widget.AbstractC3448c
    /* JADX INFO: renamed from: i */
    protected void mo15628i(AttributeSet attributeSet) {
        super.mo15628i(attributeSet);
        this.f14237y = new C7743g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3453h.f14696V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14704W0) {
                    this.f14237y.m35852E2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14712X0) {
                    this.f14237y.m35902J1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14795h1) {
                    this.f14237y.m35907O1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14803i1) {
                    this.f14237y.m35904L1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14720Y0) {
                    this.f14237y.m35905M1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14728Z0) {
                    this.f14237y.m35908P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14737a1) {
                    this.f14237y.m35906N1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14746b1) {
                    this.f14237y.m35903K1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14585H1) {
                    this.f14237y.m35857J2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14923x1) {
                    this.f14237y.m35865y2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14577G1) {
                    this.f14237y.m35856I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14875r1) {
                    this.f14237y.m35859s2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14939z1) {
                    this.f14237y.m35847A2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14891t1) {
                    this.f14237y.m35861u2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14537B1) {
                    this.f14237y.m35849C2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == AbstractC3453h.f14907v1) {
                    this.f14237y.m35863w2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3453h.f14867q1) {
                    this.f14237y.m35858r2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3453h.f14931y1) {
                    this.f14237y.m35866z2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3453h.f14883s1) {
                    this.f14237y.m35860t2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3453h.f14529A1) {
                    this.f14237y.m35848B2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3453h.f14561E1) {
                    this.f14237y.m35854G2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == AbstractC3453h.f14899u1) {
                    this.f14237y.m35862v2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == AbstractC3453h.f14553D1) {
                    this.f14237y.m35853F2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == AbstractC3453h.f14915w1) {
                    this.f14237y.m35864x2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14569F1) {
                    this.f14237y.m35855H2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == AbstractC3453h.f14545C1) {
                    this.f14237y.m35851D2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f14372q = this.f14237y;
        m15676o();
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c
    /* JADX INFO: renamed from: j */
    public void mo15629j(C7741e c7741e, boolean z8) {
        this.f14237y.m35909u1(z8);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c, android.view.View
    protected void onMeasure(int i8, int i9) {
        mo15630p(this.f14237y, i8, i9);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3455j
    /* JADX INFO: renamed from: p */
    public void mo15630p(AbstractC7748l abstractC7748l, int i8, int i9) {
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        if (abstractC7748l == null) {
            setMeasuredDimension(0, 0);
        } else {
            abstractC7748l.mo35850D1(mode, size, mode2, size2);
            setMeasuredDimension(abstractC7748l.m35913y1(), abstractC7748l.m35912x1());
        }
    }

    public void setFirstHorizontalBias(float f9) {
        this.f14237y.m35858r2(f9);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i8) {
        this.f14237y.m35859s2(i8);
        requestLayout();
    }

    public void setFirstVerticalBias(float f9) {
        this.f14237y.m35860t2(f9);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i8) {
        this.f14237y.m35861u2(i8);
        requestLayout();
    }

    public void setHorizontalAlign(int i8) {
        this.f14237y.m35862v2(i8);
        requestLayout();
    }

    public void setHorizontalBias(float f9) {
        this.f14237y.m35863w2(f9);
        requestLayout();
    }

    public void setHorizontalGap(int i8) {
        this.f14237y.m35864x2(i8);
        requestLayout();
    }

    public void setHorizontalStyle(int i8) {
        this.f14237y.m35865y2(i8);
        requestLayout();
    }

    public void setLastHorizontalBias(float f9) {
        this.f14237y.m35866z2(f9);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i8) {
        this.f14237y.m35847A2(i8);
        requestLayout();
    }

    public void setLastVerticalBias(float f9) {
        this.f14237y.m35848B2(f9);
        requestLayout();
    }

    public void setLastVerticalStyle(int i8) {
        this.f14237y.m35849C2(i8);
        requestLayout();
    }

    public void setMaxElementsWrap(int i8) {
        this.f14237y.m35851D2(i8);
        requestLayout();
    }

    public void setOrientation(int i8) {
        this.f14237y.m35852E2(i8);
        requestLayout();
    }

    public void setPadding(int i8) {
        this.f14237y.m35902J1(i8);
        requestLayout();
    }

    public void setPaddingBottom(int i8) {
        this.f14237y.m35903K1(i8);
        requestLayout();
    }

    public void setPaddingLeft(int i8) {
        this.f14237y.m35905M1(i8);
        requestLayout();
    }

    public void setPaddingRight(int i8) {
        this.f14237y.m35906N1(i8);
        requestLayout();
    }

    public void setPaddingTop(int i8) {
        this.f14237y.m35908P1(i8);
        requestLayout();
    }

    public void setVerticalAlign(int i8) {
        this.f14237y.m35853F2(i8);
        requestLayout();
    }

    public void setVerticalBias(float f9) {
        this.f14237y.m35854G2(f9);
        requestLayout();
    }

    public void setVerticalGap(int i8) {
        this.f14237y.m35855H2(i8);
        requestLayout();
    }

    public void setVerticalStyle(int i8) {
        this.f14237y.m35856I2(i8);
        requestLayout();
    }

    public void setWrapMode(int i8) {
        this.f14237y.m35857J2(i8);
        requestLayout();
    }
}
