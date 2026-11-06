package p372o0;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.IntProperty;
import android.util.Property;

/* JADX INFO: renamed from: o0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6761d extends Drawable {

    /* JADX INFO: renamed from: d */
    public static final Property f29607d;

    /* JADX INFO: renamed from: a */
    final Rect f29608a;

    /* JADX INFO: renamed from: b */
    c f29609b;

    /* JADX INFO: renamed from: c */
    boolean f29610c;

    /* JADX INFO: renamed from: o0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(C6761d c6761d) {
            return Integer.valueOf(c6761d.m32437a());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C6761d c6761d, Integer num) {
            c6761d.m32439d(num.intValue());
        }
    }

    /* JADX INFO: renamed from: o0.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends IntProperty {
        b(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(C6761d c6761d) {
            return Integer.valueOf(c6761d.m32437a());
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(C6761d c6761d, int i8) {
            c6761d.m32439d(i8);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 24) {
            f29607d = m32435b();
        } else {
            f29607d = new a(Integer.class, "verticalOffset");
        }
    }

    public C6761d() {
        this.f29608a = new Rect();
        this.f29610c = false;
        this.f29609b = new c();
    }

    /* JADX INFO: renamed from: b */
    static IntProperty m32435b() {
        return new b("verticalOffset");
    }

    /* JADX INFO: renamed from: e */
    private Rect m32436e() {
        c cVar = this.f29609b;
        Rect rect = cVar.f29613c;
        return rect == null ? cVar.f29614d : rect;
    }

    /* JADX INFO: renamed from: a */
    public int m32437a() {
        return this.f29609b.f29615e;
    }

    /* JADX INFO: renamed from: c */
    public void m32438c(Bitmap bitmap) {
        c cVar = this.f29609b;
        cVar.f29612b = bitmap;
        if (bitmap != null) {
            cVar.f29614d.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        } else {
            cVar.f29614d.set(0, 0, 0, 0);
        }
        this.f29609b.f29613c = null;
    }

    /* JADX INFO: renamed from: d */
    public void m32439d(int i8) {
        this.f29609b.f29615e = i8;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f29609b.f29612b != null) {
            Rect bounds = getBounds();
            Rect rect = this.f29608a;
            rect.left = 0;
            rect.top = this.f29609b.f29615e;
            rect.right = bounds.width();
            Rect rectM32436e = m32436e();
            float fWidth = bounds.width() / rectM32436e.width();
            Rect rect2 = this.f29608a;
            rect2.bottom = rect2.top + ((int) (rectM32436e.height() * fWidth));
            int iSave = canvas.save();
            canvas.clipRect(bounds);
            c cVar = this.f29609b;
            canvas.drawBitmap(cVar.f29612b, rectM32436e, this.f29608a, cVar.f29611a);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f29609b.f29611a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f29609b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap = this.f29609b.f29612b;
        return (bitmap == null || bitmap.hasAlpha() || this.f29609b.f29611a.getAlpha() < 255) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f29610c && super.mutate() == this) {
            this.f29609b = new c(this.f29609b);
            this.f29610c = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (i8 != this.f29609b.f29611a.getAlpha()) {
            this.f29609b.f29611a.setAlpha(i8);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f29609b.f29611a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: o0.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        Paint f29611a;

        /* JADX INFO: renamed from: b */
        Bitmap f29612b;

        /* JADX INFO: renamed from: c */
        Rect f29613c;

        /* JADX INFO: renamed from: d */
        final Rect f29614d;

        /* JADX INFO: renamed from: e */
        int f29615e;

        c() {
            this.f29614d = new Rect();
            this.f29611a = new Paint();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C6761d(this);
        }

        c(c cVar) {
            Rect rect = new Rect();
            this.f29614d = rect;
            this.f29612b = cVar.f29612b;
            this.f29611a = new Paint(cVar.f29611a);
            this.f29613c = cVar.f29613c != null ? new Rect(cVar.f29613c) : null;
            rect.set(cVar.f29614d);
            this.f29615e = cVar.f29615e;
        }
    }

    C6761d(c cVar) {
        this.f29608a = new Rect();
        this.f29610c = false;
        this.f29609b = cVar;
    }
}
