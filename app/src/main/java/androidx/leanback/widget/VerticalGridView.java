package androidx.leanback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p135P.AbstractC1883a0;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class VerticalGridView extends AbstractC3728e {
    public VerticalGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: Y1 */
    protected void m18503Y1(Context context, AttributeSet attributeSet) {
        m18579U1(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3733g0.f16924n);
        AbstractC1883a0.m8987b0(this, context, AbstractC3733g0.f16924n, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        setColumnWidth(typedArrayObtainStyledAttributes);
        setNumColumns(typedArrayObtainStyledAttributes.getInt(AbstractC3733g0.f16926p, 1));
        typedArrayObtainStyledAttributes.recycle();
    }

    void setColumnWidth(TypedArray typedArray) {
        if (typedArray.peekValue(AbstractC3733g0.f16925o) != null) {
            setColumnWidth(typedArray.getLayoutDimension(AbstractC3733g0.f16925o, 0));
        }
    }

    public void setNumColumns(int i8) {
        this.f16894c1.m18189d4(i8);
        requestLayout();
    }

    public VerticalGridView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16894c1.m18203h4(1);
        m18503Y1(context, attributeSet);
    }

    public void setColumnWidth(int i8) {
        this.f16894c1.m18208j4(i8);
        requestLayout();
    }
}
