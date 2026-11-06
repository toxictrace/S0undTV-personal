package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p045F.AbstractC0449n;
import p063H.AbstractC0746a;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4177b extends AbstractC4181f implements Animatable {

    /* JADX INFO: renamed from: o */
    private b f19518o;

    /* JADX INFO: renamed from: p */
    private Context f19519p;

    /* JADX INFO: renamed from: q */
    private ArgbEvaluator f19520q;

    /* JADX INFO: renamed from: r */
    private Animator.AnimatorListener f19521r;

    /* JADX INFO: renamed from: s */
    ArrayList f19522s;

    /* JADX INFO: renamed from: t */
    final Drawable.Callback f19523t;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C4177b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
            C4177b.this.scheduleSelf(runnable, j8);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C4177b.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        int f19525a;

        /* JADX INFO: renamed from: b */
        C4182g f19526b;

        /* JADX INFO: renamed from: c */
        AnimatorSet f19527c;

        /* JADX INFO: renamed from: d */
        ArrayList f19528d;

        /* JADX INFO: renamed from: e */
        C7161a f19529e;

        public b(Context context, b bVar, Drawable.Callback callback, Resources resources) {
            if (bVar != null) {
                this.f19525a = bVar.f19525a;
                C4182g c4182g = bVar.f19526b;
                if (c4182g != null) {
                    Drawable.ConstantState constantState = c4182g.getConstantState();
                    if (resources != null) {
                        this.f19526b = (C4182g) constantState.newDrawable(resources);
                    } else {
                        this.f19526b = (C4182g) constantState.newDrawable();
                    }
                    C4182g c4182g2 = (C4182g) this.f19526b.mutate();
                    this.f19526b = c4182g2;
                    c4182g2.setCallback(callback);
                    this.f19526b.setBounds(bVar.f19526b.getBounds());
                    this.f19526b.m21911h(false);
                }
                ArrayList arrayList = bVar.f19528d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f19528d = new ArrayList(size);
                    this.f19529e = new C7161a(size);
                    for (int i8 = 0; i8 < size; i8++) {
                        Animator animator = (Animator) bVar.f19528d.get(i8);
                        Animator animatorClone = animator.clone();
                        String str = (String) bVar.f19529e.get(animator);
                        animatorClone.setTarget(this.f19526b.m21910d(str));
                        this.f19528d.add(animatorClone);
                        this.f19529e.put(animatorClone, str);
                    }
                    m21880a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m21880a() {
            if (this.f19527c == null) {
                this.f19527c = new AnimatorSet();
            }
            this.f19527c.playTogether(this.f19528d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f19525a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    C4177b() {
        this(null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C4177b m21878a(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C4177b c4177b = new C4177b(context);
        c4177b.inflate(resources, xmlPullParser, attributeSet, theme);
        return c4177b;
    }

    /* JADX INFO: renamed from: b */
    private void m21879b(String str, Animator animator) {
        animator.setTarget(this.f19518o.f19526b.m21910d(str));
        b bVar = this.f19518o;
        if (bVar.f19528d == null) {
            bVar.f19528d = new ArrayList();
            this.f19518o.f19529e = new C7161a();
        }
        this.f19518o.f19528d.add(animator);
        this.f19518o.f19529e.put(animator, str);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3509a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            return AbstractC0746a.m3510b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f19518o.f19526b.draw(canvas);
        if (this.f19518o.f19527c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f19533n;
        return drawable != null ? AbstractC0746a.m3512d(drawable) : this.f19518o.f19526b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f19518o.f19525a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f19533n;
        return drawable != null ? AbstractC0746a.m3513e(drawable) : this.f19518o.f19526b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f19533n == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f19533n.getConstantState());
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f19518o.f19526b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f19518o.f19526b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getOpacity() : this.f19518o.f19526b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3515g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19510e);
                    int resourceId = typedArrayM2097s.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C4182g c4182gM21904b = C4182g.m21904b(resources, resourceId, theme);
                        c4182gM21904b.m21911h(false);
                        c4182gM21904b.setCallback(this.f19523t);
                        C4182g c4182g = this.f19518o.f19526b;
                        if (c4182g != null) {
                            c4182g.setCallback(null);
                        }
                        this.f19518o.f19526b = c4182gM21904b;
                    }
                    typedArrayM2097s.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC4176a.f19511f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f19519p;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m21879b(string, AbstractC4179d.m21890i(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f19518o.m21880a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f19533n;
        return drawable != null ? AbstractC0746a.m3516h(drawable) : this.f19518o.f19526b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f19533n;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f19518o.f19527c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.isStateful() : this.f19518o.f19526b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f19518o.f19526b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.setLevel(i8) : this.f19518o.f19526b.setLevel(i8);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.setState(iArr) : this.f19518o.f19526b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.setAlpha(i8);
        } else {
            this.f19518o.f19526b.setAlpha(i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3518j(drawable, z8);
        } else {
            this.f19518o.f19526b.setAutoMirrored(z8);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i8) {
        super.setChangingConfigurations(i8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i8, PorterDuff.Mode mode) {
        super.setColorFilter(i8, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z8) {
        super.setFilterBitmap(z8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f9, float f10) {
        super.setHotspot(f9, f10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i8, int i9, int i10, int i11) {
        super.setHotspotBounds(i8, i9, i10, i11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i8) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3522n(drawable, i8);
        } else {
            this.f19518o.f19526b.setTint(i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3523o(drawable, colorStateList);
        } else {
            this.f19518o.f19526b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3524p(drawable, mode);
        } else {
            this.f19518o.f19526b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            return drawable.setVisible(z8, z9);
        }
        this.f19518o.f19526b.setVisible(z8, z9);
        return super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f19518o.f19527c.isStarted()) {
                return;
            }
            this.f19518o.f19527c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f19518o.f19527c.end();
        }
    }

    private C4177b(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f19518o.f19526b.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        private final Drawable.ConstantState f19530a;

        public c(Drawable.ConstantState constantState) {
            this.f19530a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f19530a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f19530a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C4177b c4177b = new C4177b();
            Drawable drawableNewDrawable = this.f19530a.newDrawable();
            c4177b.f19533n = drawableNewDrawable;
            drawableNewDrawable.setCallback(c4177b.f19523t);
            return c4177b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C4177b c4177b = new C4177b();
            Drawable drawableNewDrawable = this.f19530a.newDrawable(resources);
            c4177b.f19533n = drawableNewDrawable;
            drawableNewDrawable.setCallback(c4177b.f19523t);
            return c4177b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C4177b c4177b = new C4177b();
            Drawable drawableNewDrawable = this.f19530a.newDrawable(resources, theme);
            c4177b.f19533n = drawableNewDrawable;
            drawableNewDrawable.setCallback(c4177b.f19523t);
            return c4177b;
        }
    }

    private C4177b(Context context, b bVar, Resources resources) {
        this.f19520q = null;
        this.f19521r = null;
        this.f19522s = null;
        a aVar = new a();
        this.f19523t = aVar;
        this.f19519p = context;
        if (bVar != null) {
            this.f19518o = bVar;
        } else {
            this.f19518o = new b(context, bVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
