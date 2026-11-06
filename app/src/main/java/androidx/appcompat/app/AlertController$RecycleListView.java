package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p297g.AbstractC6160i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: n */
    private final int f13438n;

    /* JADX INFO: renamed from: o */
    private final int f13439o;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6160i.f27508B1);
        this.f13439o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6160i.f27512C1, -1);
        this.f13438n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6160i.f27516D1, -1);
    }
}
