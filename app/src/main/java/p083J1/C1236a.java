package p083J1;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;

/* JADX INFO: renamed from: J1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1236a {

    /* JADX INFO: renamed from: g */
    public static final C1236a f4951g = new C1236a(-1, -16777216, 0, 0, -1, null);

    /* JADX INFO: renamed from: a */
    public final int f4952a;

    /* JADX INFO: renamed from: b */
    public final int f4953b;

    /* JADX INFO: renamed from: c */
    public final int f4954c;

    /* JADX INFO: renamed from: d */
    public final int f4955d;

    /* JADX INFO: renamed from: e */
    public final int f4956e;

    /* JADX INFO: renamed from: f */
    public final Typeface f4957f;

    public C1236a(int i8, int i9, int i10, int i11, int i12, Typeface typeface) {
        this.f4952a = i8;
        this.f4953b = i9;
        this.f4954c = i10;
        this.f4955d = i11;
        this.f4956e = i12;
        this.f4957f = typeface;
    }

    /* JADX INFO: renamed from: a */
    public static C1236a m5413a(CaptioningManager.CaptionStyle captionStyle) {
        return new C1236a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f4951g.f4952a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f4951g.f4953b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f4951g.f4954c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f4951g.f4955d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f4951g.f4956e, captionStyle.getTypeface());
    }
}
