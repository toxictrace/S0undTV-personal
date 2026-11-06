package p307h;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: h.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6249a extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public int f27887a;

    public AbstractC6249a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27887a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6160i.f27673r);
        this.f27887a = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27677s, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public AbstractC6249a(int i8, int i9) {
        super(i8, i9);
        this.f27887a = 8388627;
    }

    public AbstractC6249a(AbstractC6249a abstractC6249a) {
        super((ViewGroup.MarginLayoutParams) abstractC6249a);
        this.f27887a = 0;
        this.f27887a = abstractC6249a.f27887a;
    }

    public AbstractC6249a(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f27887a = 0;
    }
}
