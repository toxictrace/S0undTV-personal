package p326j;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.C3378T;
import androidx.vectordrawable.graphics.drawable.C4177b;
import androidx.vectordrawable.graphics.drawable.C4182g;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p045F.AbstractC0449n;
import p335k.AbstractC6505b;
import p408s.C7169i;
import p408s.C7177q;

/* JADX INFO: renamed from: j.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6385a extends AbstractC6389e {

    /* JADX INFO: renamed from: B */
    private b f28265B;

    /* JADX INFO: renamed from: C */
    private f f28266C;

    /* JADX INFO: renamed from: D */
    private int f28267D;

    /* JADX INFO: renamed from: E */
    private int f28268E;

    /* JADX INFO: renamed from: F */
    private boolean f28269F;

    /* JADX INFO: renamed from: j.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends f {

        /* JADX INFO: renamed from: a */
        private final Animatable f28270a;

        a(Animatable animatable) {
            super();
            this.f28270a = animatable;
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: c */
        public void mo31464c() {
            this.f28270a.start();
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: d */
        public void mo31465d() {
            this.f28270a.stop();
        }
    }

    /* JADX INFO: renamed from: j.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends AbstractC6389e.a {

        /* JADX INFO: renamed from: K */
        C7169i f28271K;

        /* JADX INFO: renamed from: L */
        C7177q f28272L;

        b(b bVar, C6385a c6385a, Resources resources) {
            super(bVar, c6385a, resources);
            if (bVar != null) {
                this.f28271K = bVar.f28271K;
                this.f28272L = bVar.f28272L;
            } else {
                this.f28271K = new C7169i();
                this.f28272L = new C7177q();
            }
        }

        /* JADX INFO: renamed from: D */
        private static long m31466D(int i8, int i9) {
            return ((long) i9) | (((long) i8) << 32);
        }

        /* JADX INFO: renamed from: B */
        int m31467B(int[] iArr, Drawable drawable, int i8) {
            int iM31515z = super.m31515z(iArr, drawable);
            this.f28272L.m33886i(iM31515z, Integer.valueOf(i8));
            return iM31515z;
        }

        /* JADX INFO: renamed from: C */
        int m31468C(int i8, int i9, Drawable drawable, boolean z8) {
            int iM31490a = super.m31490a(drawable);
            long jM31466D = m31466D(i8, i9);
            long j8 = z8 ? 8589934592L : 0L;
            long j9 = iM31490a;
            this.f28271K.m33827a(jM31466D, Long.valueOf(j9 | j8));
            if (z8) {
                this.f28271K.m33827a(m31466D(i9, i8), Long.valueOf(4294967296L | j9 | j8));
            }
            return iM31490a;
        }

        /* JADX INFO: renamed from: E */
        int m31469E(int i8) {
            if (i8 < 0) {
                return 0;
            }
            return ((Integer) this.f28272L.m33883e(i8, 0)).intValue();
        }

        /* JADX INFO: renamed from: F */
        int m31470F(int[] iArr) {
            int iM31514A = super.m31514A(iArr);
            return iM31514A >= 0 ? iM31514A : super.m31514A(StateSet.WILD_CARD);
        }

        /* JADX INFO: renamed from: G */
        int m31471G(int i8, int i9) {
            return (int) ((Long) this.f28271K.m33832g(m31466D(i8, i9), -1L)).longValue();
        }

        /* JADX INFO: renamed from: H */
        boolean m31472H(int i8, int i9) {
            return (((Long) this.f28271K.m33832g(m31466D(i8, i9), -1L)).longValue() & 4294967296L) != 0;
        }

        /* JADX INFO: renamed from: I */
        boolean m31473I(int i8, int i9) {
            return (((Long) this.f28271K.m33832g(m31466D(i8, i9), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C6385a(this, null);
        }

        @Override // p326j.AbstractC6389e.a, p326j.AbstractC6387c.c
        /* JADX INFO: renamed from: r */
        void mo31474r() {
            this.f28271K = this.f28271K.clone();
            this.f28272L = this.f28272L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C6385a(this, resources);
        }
    }

    /* JADX INFO: renamed from: j.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends f {

        /* JADX INFO: renamed from: a */
        private final C4177b f28273a;

        c(C4177b c4177b) {
            super();
            this.f28273a = c4177b;
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: c */
        public void mo31464c() {
            this.f28273a.start();
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: d */
        public void mo31465d() {
            this.f28273a.stop();
        }
    }

    /* JADX INFO: renamed from: j.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends f {

        /* JADX INFO: renamed from: a */
        private final ObjectAnimator f28274a;

        /* JADX INFO: renamed from: b */
        private final boolean f28275b;

        d(AnimationDrawable animationDrawable, boolean z8, boolean z9) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i8 = z8 ? numberOfFrames - 1 : 0;
            int i9 = z8 ? 0 : numberOfFrames - 1;
            e eVar = new e(animationDrawable, z8);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i8, i9);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(eVar.m31477a());
            objectAnimatorOfInt.setInterpolator(eVar);
            this.f28275b = z9;
            this.f28274a = objectAnimatorOfInt;
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: a */
        public boolean mo31475a() {
            return this.f28275b;
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: b */
        public void mo31476b() {
            this.f28274a.reverse();
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: c */
        public void mo31464c() {
            this.f28274a.start();
        }

        @Override // p326j.C6385a.f
        /* JADX INFO: renamed from: d */
        public void mo31465d() {
            this.f28274a.cancel();
        }
    }

    /* JADX INFO: renamed from: j.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e implements TimeInterpolator {

        /* JADX INFO: renamed from: a */
        private int[] f28276a;

        /* JADX INFO: renamed from: b */
        private int f28277b;

        /* JADX INFO: renamed from: c */
        private int f28278c;

        e(AnimationDrawable animationDrawable, boolean z8) {
            m31478b(animationDrawable, z8);
        }

        /* JADX INFO: renamed from: a */
        int m31477a() {
            return this.f28278c;
        }

        /* JADX INFO: renamed from: b */
        int m31478b(AnimationDrawable animationDrawable, boolean z8) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f28277b = numberOfFrames;
            int[] iArr = this.f28276a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f28276a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f28276a;
            int i8 = 0;
            for (int i9 = 0; i9 < numberOfFrames; i9++) {
                int duration = animationDrawable.getDuration(z8 ? (numberOfFrames - i9) - 1 : i9);
                iArr2[i9] = duration;
                i8 += duration;
            }
            this.f28278c = i8;
            return i8;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f9) {
            int i8 = (int) ((f9 * this.f28278c) + 0.5f);
            int i9 = this.f28277b;
            int[] iArr = this.f28276a;
            int i10 = 0;
            while (i10 < i9) {
                int i11 = iArr[i10];
                if (i8 < i11) {
                    break;
                }
                i8 -= i11;
                i10++;
            }
            return (i10 / i9) + (i10 < i9 ? i8 / this.f28278c : 0.0f);
        }
    }

    /* JADX INFO: renamed from: j.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class f {
        /* JADX INFO: renamed from: a */
        public boolean mo31475a() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo31464c();

        /* JADX INFO: renamed from: d */
        public abstract void mo31465d();

        private f() {
        }

        /* JADX INFO: renamed from: b */
        public void mo31476b() {
        }
    }

    public C6385a() {
        this(null, null);
    }

    /* JADX INFO: renamed from: l */
    public static C6385a m31453l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C6385a c6385a = new C6385a();
            c6385a.m31463m(context, resources, xmlPullParser, attributeSet, theme);
            return c6385a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* JADX INFO: renamed from: n */
    private void m31454n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m31456p(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m31457q(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private void m31455o() {
        onStateChange(getState());
    }

    /* JADX INFO: renamed from: p */
    private int m31456p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC6505b.f28691h);
        int resourceId = typedArrayM2097s.getResourceId(AbstractC6505b.f28692i, 0);
        int resourceId2 = typedArrayM2097s.getResourceId(AbstractC6505b.f28693j, -1);
        Drawable drawableM15262j = resourceId2 > 0 ? C3378T.m15253h().m15262j(context, resourceId2) : null;
        typedArrayM2097s.recycle();
        int[] iArrM31513j = m31513j(attributeSet);
        if (drawableM15262j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM15262j = xmlPullParser.getName().equals("vector") ? C4182g.m21905c(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM15262j != null) {
            return this.f28265B.m31467B(iArrM31513j, drawableM15262j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* JADX INFO: renamed from: q */
    private int m31457q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC6505b.f28694k);
        int resourceId = typedArrayM2097s.getResourceId(AbstractC6505b.f28697n, -1);
        int resourceId2 = typedArrayM2097s.getResourceId(AbstractC6505b.f28696m, -1);
        int resourceId3 = typedArrayM2097s.getResourceId(AbstractC6505b.f28695l, -1);
        Drawable drawableM15262j = resourceId3 > 0 ? C3378T.m15253h().m15262j(context, resourceId3) : null;
        boolean z8 = typedArrayM2097s.getBoolean(AbstractC6505b.f28698o, false);
        typedArrayM2097s.recycle();
        if (drawableM15262j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM15262j = xmlPullParser.getName().equals("animated-vector") ? C4177b.m21878a(context, resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM15262j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f28265B.m31468C(resourceId, resourceId2, drawableM15262j, z8);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    /* JADX INFO: renamed from: r */
    private boolean m31458r(int i8) {
        int iM31483c;
        int iM31471G;
        f aVar;
        f fVar = this.f28266C;
        if (fVar == null) {
            iM31483c = m31483c();
        } else {
            if (i8 == this.f28267D) {
                return true;
            }
            if (i8 == this.f28268E && fVar.mo31475a()) {
                fVar.mo31476b();
                this.f28267D = this.f28268E;
                this.f28268E = i8;
                return true;
            }
            iM31483c = this.f28267D;
            fVar.mo31465d();
        }
        this.f28266C = null;
        this.f28268E = -1;
        this.f28267D = -1;
        b bVar = this.f28265B;
        int iM31469E = bVar.m31469E(iM31483c);
        int iM31469E2 = bVar.m31469E(i8);
        if (iM31469E2 == 0 || iM31469E == 0 || (iM31471G = bVar.m31471G(iM31469E, iM31469E2)) < 0) {
            return false;
        }
        boolean zM31473I = bVar.m31473I(iM31469E, iM31469E2);
        m31484g(iM31471G);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            aVar = new d((AnimationDrawable) current, bVar.m31472H(iM31469E, iM31469E2), zM31473I);
        } else {
            if (!(current instanceof C4177b)) {
                if (current instanceof Animatable) {
                    aVar = new a((Animatable) current);
                }
                return false;
            }
            aVar = new c((C4177b) current);
        }
        aVar.mo31464c();
        this.f28266C = aVar;
        this.f28268E = iM31483c;
        this.f28267D = i8;
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m31459s(TypedArray typedArray) {
        b bVar = this.f28265B;
        bVar.f28305d |= typedArray.getChangingConfigurations();
        bVar.m31510x(typedArray.getBoolean(AbstractC6505b.f28687d, bVar.f28310i));
        bVar.m31506t(typedArray.getBoolean(AbstractC6505b.f28688e, bVar.f28313l));
        bVar.m31507u(typedArray.getInt(AbstractC6505b.f28689f, bVar.f28293A));
        bVar.m31508v(typedArray.getInt(AbstractC6505b.f28690g, bVar.f28294B));
        setDither(typedArray.getBoolean(AbstractC6505b.f28685b, bVar.f28325x));
    }

    @Override // p326j.AbstractC6389e, p326j.AbstractC6387c
    /* JADX INFO: renamed from: h */
    void mo31461h(AbstractC6387c.c cVar) {
        super.mo31461h(cVar);
        if (cVar instanceof b) {
            this.f28265B = (b) cVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p326j.AbstractC6387c, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        f fVar = this.f28266C;
        if (fVar != null) {
            fVar.mo31465d();
            this.f28266C = null;
            m31484g(this.f28267D);
            this.f28267D = -1;
            this.f28268E = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p326j.AbstractC6387c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b mo31460b() {
        return new b(this.f28265B, this, null);
    }

    /* JADX INFO: renamed from: m */
    public void m31463m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC6505b.f28684a);
        setVisible(typedArrayM2097s.getBoolean(AbstractC6505b.f28686c, true), true);
        m31459s(typedArrayM2097s);
        m31485i(resources);
        typedArrayM2097s.recycle();
        m31454n(context, resources, xmlPullParser, attributeSet, theme);
        m31455o();
    }

    @Override // p326j.AbstractC6389e, p326j.AbstractC6387c, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f28269F && super.mutate() == this) {
            this.f28265B.mo31474r();
            this.f28269F = true;
        }
        return this;
    }

    @Override // p326j.AbstractC6389e, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int iM31470F = this.f28265B.m31470F(iArr);
        boolean z8 = iM31470F != m31483c() && (m31458r(iM31470F) || m31484g(iM31470F));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z8 : z8;
    }

    @Override // p326j.AbstractC6387c, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        f fVar = this.f28266C;
        if (fVar != null && (visible || z9)) {
            if (z8) {
                fVar.mo31464c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    C6385a(b bVar, Resources resources) {
        super(null);
        this.f28267D = -1;
        this.f28268E = -1;
        mo31461h(new b(bVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
