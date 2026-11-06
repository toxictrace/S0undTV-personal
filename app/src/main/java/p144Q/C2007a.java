package p144Q;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: Q.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2007a extends ClickableSpan {

    /* JADX INFO: renamed from: n */
    private final int f8527n;

    /* JADX INFO: renamed from: o */
    private final C2031y f8528o;

    /* JADX INFO: renamed from: p */
    private final int f8529p;

    public C2007a(int i8, C2031y c2031y, int i9) {
        this.f8527n = i8;
        this.f8528o = c2031y;
        this.f8529p = i9;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f8527n);
        this.f8528o.m9562h0(this.f8529p, bundle);
    }
}
