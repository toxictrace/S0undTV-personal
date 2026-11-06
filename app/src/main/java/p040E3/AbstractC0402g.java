package p040E3;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import p049F3.C0488g;
import p305g7.AbstractC6232n;
import p439v3.C7489a;

/* JADX INFO: renamed from: E3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0402g extends AbstractC0403h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0402g(C7489a c7489a, C0488g c0488g) {
        super(c7489a, c0488g);
        AbstractC6232n.m31003e(c7489a, "animator");
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
    }

    /* JADX INFO: renamed from: A */
    protected final void m1850A(Canvas canvas, Path path, int i8, int i9) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(path, "filledPath");
        int i10 = (i8 & 16777215) | (i9 << 24);
        int iSave = canvas.save();
        canvas.clipPath(path);
        canvas.drawColor(i10);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: B */
    protected final void m1851B(Canvas canvas, Path path, Drawable drawable) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(path, "filledPath");
        AbstractC6232n.m31003e(drawable, "drawable");
        int iSave = canvas.save();
        canvas.clipPath(path);
        drawable.setBounds((int) m1863a().m2427k(), (int) m1863a().m2430n(), (int) m1863a().m2429m(), (int) m1863a().m2424h());
        drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }
}
