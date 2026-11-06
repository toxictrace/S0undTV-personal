package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3694Q extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private HorizontalGridView f16703n;

    public C3694Q(Context context) {
        this(context, null);
    }

    public HorizontalGridView getGridView() {
        return this.f16703n;
    }

    public C3694Q(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C3694Q(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        LayoutInflater.from(context).inflate(AbstractC6598i.f29201w, this);
        HorizontalGridView horizontalGridView = (HorizontalGridView) findViewById(AbstractC6596g.f29150w0);
        this.f16703n = horizontalGridView;
        horizontalGridView.setHasFixedSize(false);
        setOrientation(1);
        setDescendantFocusability(262144);
    }
}
