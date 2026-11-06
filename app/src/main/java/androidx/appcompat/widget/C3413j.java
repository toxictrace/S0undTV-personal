package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import p054G.AbstractC0577c;
import p297g.AbstractC6152a;
import p297g.AbstractC6153b;
import p297g.AbstractC6154c;
import p297g.AbstractC6155d;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.widget.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3413j {

    /* JADX INFO: renamed from: b */
    private static final PorterDuff.Mode f14099b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    private static C3413j f14100c;

    /* JADX INFO: renamed from: a */
    private C3378T f14101a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C3378T.f {

        /* JADX INFO: renamed from: a */
        private final int[] f14102a = {AbstractC6155d.f27429R, AbstractC6155d.f27427P, AbstractC6155d.f27431a};

        /* JADX INFO: renamed from: b */
        private final int[] f14103b = {AbstractC6155d.f27445o, AbstractC6155d.f27413B, AbstractC6155d.f27450t, AbstractC6155d.f27446p, AbstractC6155d.f27447q, AbstractC6155d.f27449s, AbstractC6155d.f27448r};

        /* JADX INFO: renamed from: c */
        private final int[] f14104c = {AbstractC6155d.f27426O, AbstractC6155d.f27428Q, AbstractC6155d.f27441k, AbstractC6155d.f27422K, AbstractC6155d.f27423L, AbstractC6155d.f27424M, AbstractC6155d.f27425N};

        /* JADX INFO: renamed from: d */
        private final int[] f14105d = {AbstractC6155d.f27453w, AbstractC6155d.f27439i, AbstractC6155d.f27452v};

        /* JADX INFO: renamed from: e */
        private final int[] f14106e = {AbstractC6155d.f27421J, AbstractC6155d.f27430S};

        /* JADX INFO: renamed from: f */
        private final int[] f14107f = {AbstractC6155d.f27433c, AbstractC6155d.f27437g, AbstractC6155d.f27434d, AbstractC6155d.f27438h};

        a() {
        }

        /* JADX INFO: renamed from: f */
        private boolean m15444f(int[] iArr, int i8) {
            for (int i9 : iArr) {
                if (i9 == i8) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        private ColorStateList m15445g(Context context) {
            return m15446h(context, 0);
        }

        /* JADX INFO: renamed from: h */
        private ColorStateList m15446h(Context context, int i8) {
            int iM15333c = AbstractC3391W.m15333c(context, AbstractC6152a.f27384k);
            return new ColorStateList(new int[][]{AbstractC3391W.f13977b, AbstractC3391W.f13980e, AbstractC3391W.f13978c, AbstractC3391W.f13984i}, new int[]{AbstractC3391W.m15332b(context, AbstractC6152a.f27382i), AbstractC0577c.m2712k(iM15333c, i8), AbstractC0577c.m2712k(iM15333c, i8), i8});
        }

        /* JADX INFO: renamed from: i */
        private ColorStateList m15447i(Context context) {
            return m15446h(context, AbstractC3391W.m15333c(context, AbstractC6152a.f27381h));
        }

        /* JADX INFO: renamed from: j */
        private ColorStateList m15448j(Context context) {
            return m15446h(context, AbstractC3391W.m15333c(context, AbstractC6152a.f27382i));
        }

        /* JADX INFO: renamed from: k */
        private ColorStateList m15449k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM15335e = AbstractC3391W.m15335e(context, AbstractC6152a.f27387n);
            if (colorStateListM15335e == null || !colorStateListM15335e.isStateful()) {
                iArr[0] = AbstractC3391W.f13977b;
                iArr2[0] = AbstractC3391W.m15332b(context, AbstractC6152a.f27387n);
                iArr[1] = AbstractC3391W.f13981f;
                iArr2[1] = AbstractC3391W.m15333c(context, AbstractC6152a.f27383j);
                iArr[2] = AbstractC3391W.f13984i;
                iArr2[2] = AbstractC3391W.m15333c(context, AbstractC6152a.f27387n);
            } else {
                int[] iArr3 = AbstractC3391W.f13977b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM15335e.getColorForState(iArr3, 0);
                iArr[1] = AbstractC3391W.f13981f;
                iArr2[1] = AbstractC3391W.m15333c(context, AbstractC6152a.f27383j);
                iArr[2] = AbstractC3391W.f13984i;
                iArr2[2] = colorStateListM15335e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* JADX INFO: renamed from: l */
        private LayerDrawable m15450l(C3378T c3378t, Context context, int i8) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i8);
            Drawable drawableM15262j = c3378t.m15262j(context, AbstractC6155d.f27417F);
            Drawable drawableM15262j2 = c3378t.m15262j(context, AbstractC6155d.f27418G);
            if ((drawableM15262j instanceof BitmapDrawable) && drawableM15262j.getIntrinsicWidth() == dimensionPixelSize && drawableM15262j.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM15262j;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM15262j.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM15262j.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM15262j2 instanceof BitmapDrawable) && drawableM15262j2.getIntrinsicWidth() == dimensionPixelSize && drawableM15262j2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM15262j2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM15262j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM15262j2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* JADX INFO: renamed from: m */
        private void m15451m(Drawable drawable, int i8, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C3413j.f14099b;
            }
            drawableMutate.setColorFilter(C3413j.m15438e(i8, mode));
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x0061  */
        /* JADX WARN: Code duplicated, block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.C3378T.f
        /* JADX INFO: renamed from: a */
        public boolean mo15272a(Context context, int i8, Drawable drawable) {
            int i9;
            boolean z8;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = C3413j.f14099b;
            if (!m15444f(this.f14102a, i8)) {
                if (m15444f(this.f14104c, i8)) {
                    i9 = AbstractC6152a.f27383j;
                } else {
                    if (m15444f(this.f14105d, i8)) {
                        mode = PorterDuff.Mode.MULTIPLY;
                    } else {
                        if (i8 == AbstractC6155d.f27451u) {
                            iRound = Math.round(40.8f);
                            i9 = 16842800;
                            mode = mode;
                        } else if (i8 != AbstractC6155d.f27442l) {
                            i9 = 0;
                            z8 = false;
                            iRound = -1;
                        }
                        z8 = true;
                    }
                    mode = mode;
                    iRound = -1;
                    i9 = 16842801;
                    z8 = true;
                }
                if (z8) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C3413j.m15438e(AbstractC3391W.m15333c(context, i9), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            i9 = AbstractC6152a.f27385l;
            z8 = true;
            iRound = -1;
            if (z8) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C3413j.m15438e(AbstractC3391W.m15333c(context, i9), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.C3378T.f
        /* JADX INFO: renamed from: b */
        public PorterDuff.Mode mo15273b(int i8) {
            if (i8 == AbstractC6155d.f27419H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C3378T.f
        /* JADX INFO: renamed from: c */
        public Drawable mo15274c(C3378T c3378t, Context context, int i8) {
            if (i8 == AbstractC6155d.f27440j) {
                return new LayerDrawable(new Drawable[]{c3378t.m15262j(context, AbstractC6155d.f27439i), c3378t.m15262j(context, AbstractC6155d.f27441k)});
            }
            if (i8 == AbstractC6155d.f27455y) {
                return m15450l(c3378t, context, AbstractC6154c.f27405c);
            }
            if (i8 == AbstractC6155d.f27454x) {
                return m15450l(c3378t, context, AbstractC6154c.f27406d);
            }
            if (i8 == AbstractC6155d.f27456z) {
                return m15450l(c3378t, context, AbstractC6154c.f27407e);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C3378T.f
        /* JADX INFO: renamed from: d */
        public ColorStateList mo15275d(Context context, int i8) {
            if (i8 == AbstractC6155d.f27443m) {
                return AbstractC6285a.m31209a(context, AbstractC6153b.f27399c);
            }
            if (i8 == AbstractC6155d.f27420I) {
                return AbstractC6285a.m31209a(context, AbstractC6153b.f27402f);
            }
            if (i8 == AbstractC6155d.f27419H) {
                return m15449k(context);
            }
            if (i8 == AbstractC6155d.f27436f) {
                return m15448j(context);
            }
            if (i8 == AbstractC6155d.f27432b) {
                return m15445g(context);
            }
            if (i8 == AbstractC6155d.f27435e) {
                return m15447i(context);
            }
            if (i8 == AbstractC6155d.f27415D || i8 == AbstractC6155d.f27416E) {
                return AbstractC6285a.m31209a(context, AbstractC6153b.f27401e);
            }
            if (m15444f(this.f14103b, i8)) {
                return AbstractC3391W.m15335e(context, AbstractC6152a.f27385l);
            }
            if (m15444f(this.f14106e, i8)) {
                return AbstractC6285a.m31209a(context, AbstractC6153b.f27398b);
            }
            if (m15444f(this.f14107f, i8)) {
                return AbstractC6285a.m31209a(context, AbstractC6153b.f27397a);
            }
            if (i8 == AbstractC6155d.f27412A) {
                return AbstractC6285a.m31209a(context, AbstractC6153b.f27400d);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C3378T.f
        /* JADX INFO: renamed from: e */
        public boolean mo15276e(Context context, int i8, Drawable drawable) {
            if (i8 == AbstractC6155d.f27414C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m15451m(layerDrawable.findDrawableByLayerId(R.id.background), AbstractC3391W.m15333c(context, AbstractC6152a.f27385l), C3413j.f14099b);
                m15451m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), AbstractC3391W.m15333c(context, AbstractC6152a.f27385l), C3413j.f14099b);
                m15451m(layerDrawable.findDrawableByLayerId(R.id.progress), AbstractC3391W.m15333c(context, AbstractC6152a.f27383j), C3413j.f14099b);
                return true;
            }
            if (i8 != AbstractC6155d.f27455y && i8 != AbstractC6155d.f27454x && i8 != AbstractC6155d.f27456z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m15451m(layerDrawable2.findDrawableByLayerId(R.id.background), AbstractC3391W.m15332b(context, AbstractC6152a.f27385l), C3413j.f14099b);
            m15451m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), AbstractC3391W.m15333c(context, AbstractC6152a.f27383j), C3413j.f14099b);
            m15451m(layerDrawable2.findDrawableByLayerId(R.id.progress), AbstractC3391W.m15333c(context, AbstractC6152a.f27383j), C3413j.f14099b);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3413j m15437b() {
        try {
            if (f14100c == null) {
                m15439g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f14100c;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m15438e(int i8, PorterDuff.Mode mode) {
        return C3378T.m15255l(i8, mode);
    }

    /* JADX INFO: renamed from: g */
    public static synchronized void m15439g() {
        if (f14100c == null) {
            C3413j c3413j = new C3413j();
            f14100c = c3413j;
            c3413j.f14101a = C3378T.m15253h();
            f14100c.f14101a.m15266s(new a());
        }
    }

    /* JADX INFO: renamed from: h */
    static void m15440h(Drawable drawable, C3392X c3392x, int[] iArr) {
        C3378T.m15261u(drawable, c3392x, iArr);
    }

    /* JADX INFO: renamed from: c */
    public synchronized Drawable m15441c(Context context, int i8) {
        return this.f14101a.m15262j(context, i8);
    }

    /* JADX INFO: renamed from: d */
    synchronized Drawable m15442d(Context context, int i8, boolean z8) {
        return this.f14101a.m15263k(context, i8, z8);
    }

    /* JADX INFO: renamed from: f */
    synchronized ColorStateList m15443f(Context context, int i8) {
        return this.f14101a.m15264m(context, i8);
    }
}
