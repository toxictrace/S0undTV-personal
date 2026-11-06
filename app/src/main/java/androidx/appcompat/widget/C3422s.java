package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.core.widget.AbstractC3485f;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: androidx.appcompat.widget.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3422s extends PopupWindow {
    public C3422s(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        m15483a(context, attributeSet, i8, i9);
    }

    /* JADX INFO: renamed from: a */
    private void m15483a(Context context, AttributeSet attributeSet, int i8, int i9) {
        C3393Y c3393yM15340u = C3393Y.m15340u(context, attributeSet, AbstractC6160i.f27699x1, i8, i9);
        if (c3393yM15340u.m15358r(AbstractC6160i.f27707z1)) {
            m15484b(c3393yM15340u.m15341a(AbstractC6160i.f27707z1, false));
        }
        setBackgroundDrawable(c3393yM15340u.m15347g(AbstractC6160i.f27703y1));
        c3393yM15340u.m15360w();
    }

    /* JADX INFO: renamed from: b */
    private void m15484b(boolean z8) {
        AbstractC3485f.m15976a(this, z8);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i8, int i9) {
        super.showAsDropDown(view, i8, i9);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i8, int i9, int i10, int i11) {
        super.update(view, i8, i9, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i8, int i9, int i10) {
        super.showAsDropDown(view, i8, i9, i10);
    }
}
