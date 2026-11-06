package p372o0;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.ArrayList;
import p063H.AbstractC0746a;

/* JADX INFO: renamed from: o0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6760c extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: n */
    b f29592n;

    /* JADX INFO: renamed from: o */
    boolean f29593o;

    public C6760c() {
        this.f29593o = false;
        this.f29592n = new b();
    }

    /* JADX INFO: renamed from: a */
    public void m32411a(Drawable drawable) {
        this.f29592n.f29606a.add(new a(drawable, this));
    }

    /* JADX INFO: renamed from: b */
    public a m32412b(int i8) {
        return (a) this.f29592n.f29606a.get(i8);
    }

    /* JADX INFO: renamed from: c */
    final Drawable m32413c() {
        ArrayList arrayList = this.f29592n.f29606a;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            Drawable drawable = ((a) arrayList.get(i8)).f29603b;
            if (drawable != null) {
                return drawable;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    void m32414d(Rect rect) {
        ArrayList arrayList = this.f29592n.f29606a;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            ((a) arrayList.get(i8)).m32418d(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ArrayList arrayList = this.f29592n.f29606a;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            ((a) arrayList.get(i8)).f29603b.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawableM32413c = m32413c();
        if (drawableM32413c != null) {
            return AbstractC0746a.m3512d(drawableM32413c);
        }
        return 255;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f29592n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f29593o && super.mutate() == this) {
            b bVar = new b(this.f29592n, this, null);
            this.f29592n = bVar;
            ArrayList arrayList = bVar.f29606a;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                Drawable drawable = ((a) arrayList.get(i8)).f29603b;
                if (drawable != null) {
                    drawable.mutate();
                }
            }
            this.f29593o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m32414d(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        scheduleSelf(runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        ArrayList arrayList = this.f29592n.f29606a;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ((a) arrayList.get(i9)).f29603b.setAlpha(i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ArrayList arrayList = this.f29592n.f29606a;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            ((a) arrayList.get(i8)).f29603b.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    /* JADX INFO: renamed from: o0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        final ArrayList f29606a;

        b() {
            this.f29606a = new ArrayList();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C6760c(this);
        }

        b(b bVar, C6760c c6760c, Resources resources) {
            int size = bVar.f29606a.size();
            this.f29606a = new ArrayList(size);
            for (int i8 = 0; i8 < size; i8++) {
                this.f29606a.add(new a((a) bVar.f29606a.get(i8), c6760c, resources));
            }
        }
    }

    C6760c(b bVar) {
        this.f29593o = false;
        this.f29592n = bVar;
    }

    /* JADX INFO: renamed from: o0.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final Property f29594e = new C8145a(Integer.class, "absoluteTop");

        /* JADX INFO: renamed from: f */
        public static final Property f29595f = new b(Integer.class, "absoluteBottom");

        /* JADX INFO: renamed from: g */
        public static final Property f29596g = new c(Integer.class, "absoluteLeft");

        /* JADX INFO: renamed from: h */
        public static final Property f29597h = new d(Integer.class, "absoluteRight");

        /* JADX INFO: renamed from: i */
        public static final Property f29598i = new e(Float.class, "fractionTop");

        /* JADX INFO: renamed from: j */
        public static final Property f29599j = new f(Float.class, "fractionBottom");

        /* JADX INFO: renamed from: k */
        public static final Property f29600k = new g(Float.class, "fractionLeft");

        /* JADX INFO: renamed from: l */
        public static final Property f29601l = new h(Float.class, "fractionRight");

        /* JADX INFO: renamed from: a */
        private final C6758a f29602a;

        /* JADX INFO: renamed from: b */
        final Drawable f29603b;

        /* JADX INFO: renamed from: c */
        private final Rect f29604c;

        /* JADX INFO: renamed from: d */
        final C6760c f29605d;

        /* JADX INFO: renamed from: o0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8145a extends Property {
            C8145a(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer get(a aVar) {
                return aVar.m32415a().f29582b == null ? Integer.valueOf(aVar.f29605d.getBounds().top) : Integer.valueOf(aVar.m32415a().f29582b.m32404b());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Integer num) {
                if (aVar.m32415a().f29582b == null) {
                    aVar.m32415a().f29582b = C6758a.a.m32402a(num.intValue());
                } else {
                    aVar.m32415a().f29582b.m32406e(num.intValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b extends Property {
            b(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer get(a aVar) {
                return aVar.m32415a().f29584d == null ? Integer.valueOf(aVar.f29605d.getBounds().bottom) : Integer.valueOf(aVar.m32415a().f29584d.m32404b());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Integer num) {
                if (aVar.m32415a().f29584d == null) {
                    aVar.m32415a().f29584d = C6758a.a.m32402a(num.intValue());
                } else {
                    aVar.m32415a().f29584d.m32406e(num.intValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class c extends Property {
            c(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer get(a aVar) {
                return aVar.m32415a().f29581a == null ? Integer.valueOf(aVar.f29605d.getBounds().left) : Integer.valueOf(aVar.m32415a().f29581a.m32404b());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Integer num) {
                if (aVar.m32415a().f29581a == null) {
                    aVar.m32415a().f29581a = C6758a.a.m32402a(num.intValue());
                } else {
                    aVar.m32415a().f29581a.m32406e(num.intValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class d extends Property {
            d(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer get(a aVar) {
                return aVar.m32415a().f29583c == null ? Integer.valueOf(aVar.f29605d.getBounds().right) : Integer.valueOf(aVar.m32415a().f29583c.m32404b());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Integer num) {
                if (aVar.m32415a().f29583c == null) {
                    aVar.m32415a().f29583c = C6758a.a.m32402a(num.intValue());
                } else {
                    aVar.m32415a().f29583c.m32406e(num.intValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$e */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class e extends Property {
            e(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(a aVar) {
                return aVar.m32415a().f29582b == null ? Float.valueOf(0.0f) : Float.valueOf(aVar.m32415a().f29582b.m32405c());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Float f9) {
                if (aVar.m32415a().f29582b == null) {
                    aVar.m32415a().f29582b = C6758a.a.m32403d(f9.floatValue());
                } else {
                    aVar.m32415a().f29582b.m32407f(f9.floatValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$f */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class f extends Property {
            f(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(a aVar) {
                return aVar.m32415a().f29584d == null ? Float.valueOf(1.0f) : Float.valueOf(aVar.m32415a().f29584d.m32405c());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Float f9) {
                if (aVar.m32415a().f29584d == null) {
                    aVar.m32415a().f29584d = C6758a.a.m32403d(f9.floatValue());
                } else {
                    aVar.m32415a().f29584d.m32407f(f9.floatValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$g */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class g extends Property {
            g(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(a aVar) {
                return aVar.m32415a().f29581a == null ? Float.valueOf(0.0f) : Float.valueOf(aVar.m32415a().f29581a.m32405c());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Float f9) {
                if (aVar.m32415a().f29581a == null) {
                    aVar.m32415a().f29581a = C6758a.a.m32403d(f9.floatValue());
                } else {
                    aVar.m32415a().f29581a.m32407f(f9.floatValue());
                }
                aVar.m32417c();
            }
        }

        /* JADX INFO: renamed from: o0.c$a$h */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class h extends Property {
            h(Class cls, String str) {
                super(cls, str);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(a aVar) {
                return aVar.m32415a().f29583c == null ? Float.valueOf(1.0f) : Float.valueOf(aVar.m32415a().f29583c.m32405c());
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(a aVar, Float f9) {
                if (aVar.m32415a().f29583c == null) {
                    aVar.m32415a().f29583c = C6758a.a.m32403d(f9.floatValue());
                } else {
                    aVar.m32415a().f29583c.m32407f(f9.floatValue());
                }
                aVar.m32417c();
            }
        }

        public a(Drawable drawable, C6760c c6760c) {
            this.f29604c = new Rect();
            this.f29603b = drawable;
            this.f29605d = c6760c;
            this.f29602a = new C6758a();
            drawable.setCallback(c6760c);
        }

        /* JADX INFO: renamed from: a */
        public C6758a m32415a() {
            return this.f29602a;
        }

        /* JADX INFO: renamed from: b */
        public Drawable m32416b() {
            return this.f29603b;
        }

        /* JADX INFO: renamed from: c */
        public void m32417c() {
            m32418d(this.f29605d.getBounds());
        }

        /* JADX INFO: renamed from: d */
        void m32418d(Rect rect) {
            this.f29602a.m32401a(rect, this.f29604c);
            this.f29603b.setBounds(this.f29604c);
        }

        a(a aVar, C6760c c6760c, Resources resources) {
            Drawable drawableNewDrawable;
            this.f29604c = new Rect();
            Drawable drawable = aVar.f29603b;
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (resources != null) {
                    drawableNewDrawable = constantState.newDrawable(resources);
                } else {
                    drawableNewDrawable = constantState.newDrawable();
                }
                drawableNewDrawable.setCallback(c6760c);
                AbstractC0746a.m3521m(drawableNewDrawable, AbstractC0746a.m3514f(drawable));
                drawableNewDrawable.setBounds(drawable.getBounds());
                drawableNewDrawable.setLevel(drawable.getLevel());
            } else {
                drawableNewDrawable = null;
            }
            C6758a c6758a = aVar.f29602a;
            if (c6758a != null) {
                this.f29602a = new C6758a(c6758a);
            } else {
                this.f29602a = new C6758a();
            }
            this.f29603b = drawableNewDrawable;
            this.f29605d = c6760c;
        }
    }
}
