package p040E3;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import java.util.List;
import p013B3.InterfaceC0182b;
import p049F3.C0487f;
import p049F3.C0488g;
import p305g7.AbstractC6232n;
import p439v3.C7489a;
import p457x3.C7773i;
import p466y3.InterfaceC7920g;

/* JADX INFO: renamed from: E3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0399d extends AbstractC0405j {

    /* JADX INFO: renamed from: b */
    private final C7489a f1639b;

    /* JADX INFO: renamed from: c */
    private final Paint f1640c;

    /* JADX INFO: renamed from: d */
    private final Paint f1641d;

    /* JADX INFO: renamed from: e */
    private final Paint f1642e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0399d(C7489a c7489a, C0488g c0488g) {
        super(c0488g);
        AbstractC6232n.m31003e(c7489a, "animator");
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        this.f1639b = c7489a;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f1640c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(2.0f);
        paint2.setColor(Color.rgb(255, 187, 115));
        this.f1641d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.rgb(63, 63, 63));
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setTextSize(C0487f.f2093a.m2378e(9.0f));
        this.f1642e = paint3;
    }

    /* JADX INFO: renamed from: b */
    protected final void m1816b(InterfaceC0182b interfaceC0182b) {
        AbstractC6232n.m31003e(interfaceC0182b, "set");
        this.f1642e.setTypeface(interfaceC0182b.mo673J());
        this.f1642e.setTextSize(C0487f.f2093a.m2378e(interfaceC0182b.mo701y()));
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo1817c(Canvas canvas);

    /* JADX INFO: renamed from: d */
    public abstract void mo1818d(Canvas canvas);

    /* JADX INFO: renamed from: e */
    public abstract void mo1819e(Canvas canvas, List list);

    /* JADX INFO: renamed from: f */
    public void m1820f(Canvas canvas, InterfaceC7920g interfaceC7920g, float f9, C7773i c7773i, int i8, float f10, float f11, int i9) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(interfaceC7920g, "formatter");
        AbstractC6232n.m31003e(c7773i, "entry");
        this.f1642e.setColor(i9);
        canvas.drawText(interfaceC7920g.mo37200a(f9, c7773i, i8, m1863a()), f10, f11, this.f1642e);
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo1821g(Canvas canvas);

    /* JADX INFO: renamed from: h */
    protected final C7489a m1822h() {
        return this.f1639b;
    }

    /* JADX INFO: renamed from: i */
    protected final Paint m1823i() {
        return this.f1641d;
    }

    /* JADX INFO: renamed from: j */
    protected final Paint m1824j() {
        return this.f1640c;
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo1825k();
}
