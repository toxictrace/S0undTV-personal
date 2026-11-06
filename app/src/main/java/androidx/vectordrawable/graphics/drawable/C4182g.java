package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p045F.AbstractC0446k;
import p045F.AbstractC0449n;
import p045F.C0439d;
import p054G.AbstractC0580f;
import p063H.AbstractC0746a;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4182g extends AbstractC4181f {

    /* JADX INFO: renamed from: x */
    static final PorterDuff.Mode f19534x = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: o */
    private h f19535o;

    /* JADX INFO: renamed from: p */
    private PorterDuffColorFilter f19536p;

    /* JADX INFO: renamed from: q */
    private ColorFilter f19537q;

    /* JADX INFO: renamed from: r */
    private boolean f19538r;

    /* JADX INFO: renamed from: s */
    private boolean f19539s;

    /* JADX INFO: renamed from: t */
    private Drawable.ConstantState f19540t;

    /* JADX INFO: renamed from: u */
    private final float[] f19541u;

    /* JADX INFO: renamed from: v */
    private final Matrix f19542v;

    /* JADX INFO: renamed from: w */
    private final Rect f19543w;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends f {
        b() {
        }

        /* JADX INFO: renamed from: f */
        private void m21913f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f19570b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f19569a = AbstractC0580f.m2731d(string2);
            }
            this.f19571c = AbstractC0449n.m2089k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.C4182g.f
        /* JADX INFO: renamed from: c */
        public boolean mo21914c() {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public void m21915e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (AbstractC0449n.m2096r(xmlPullParser, "pathData")) {
                TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19509d);
                m21913f(typedArrayM2097s, xmlPullParser);
                typedArrayM2097s.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class e {
        private e() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo21919a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo21920b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        int f19590a;

        /* JADX INFO: renamed from: b */
        g f19591b;

        /* JADX INFO: renamed from: c */
        ColorStateList f19592c;

        /* JADX INFO: renamed from: d */
        PorterDuff.Mode f19593d;

        /* JADX INFO: renamed from: e */
        boolean f19594e;

        /* JADX INFO: renamed from: f */
        Bitmap f19595f;

        /* JADX INFO: renamed from: g */
        ColorStateList f19596g;

        /* JADX INFO: renamed from: h */
        PorterDuff.Mode f19597h;

        /* JADX INFO: renamed from: i */
        int f19598i;

        /* JADX INFO: renamed from: j */
        boolean f19599j;

        /* JADX INFO: renamed from: k */
        boolean f19600k;

        /* JADX INFO: renamed from: l */
        Paint f19601l;

        public h(h hVar) {
            this.f19592c = null;
            this.f19593d = C4182g.f19534x;
            if (hVar != null) {
                this.f19590a = hVar.f19590a;
                g gVar = new g(hVar.f19591b);
                this.f19591b = gVar;
                if (hVar.f19591b.f19578e != null) {
                    gVar.f19578e = new Paint(hVar.f19591b.f19578e);
                }
                if (hVar.f19591b.f19577d != null) {
                    this.f19591b.f19577d = new Paint(hVar.f19591b.f19577d);
                }
                this.f19592c = hVar.f19592c;
                this.f19593d = hVar.f19593d;
                this.f19594e = hVar.f19594e;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m21933a(int i8, int i9) {
            return i8 == this.f19595f.getWidth() && i9 == this.f19595f.getHeight();
        }

        /* JADX INFO: renamed from: b */
        public boolean m21934b() {
            return !this.f19600k && this.f19596g == this.f19592c && this.f19597h == this.f19593d && this.f19599j == this.f19594e && this.f19598i == this.f19591b.getRootAlpha();
        }

        /* JADX INFO: renamed from: c */
        public void m21935c(int i8, int i9) {
            if (this.f19595f == null || !m21933a(i8, i9)) {
                this.f19595f = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                this.f19600k = true;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m21936d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f19595f, (Rect) null, rect, m21937e(colorFilter));
        }

        /* JADX INFO: renamed from: e */
        public Paint m21937e(ColorFilter colorFilter) {
            if (!m21938f() && colorFilter == null) {
                return null;
            }
            if (this.f19601l == null) {
                Paint paint = new Paint();
                this.f19601l = paint;
                paint.setFilterBitmap(true);
            }
            this.f19601l.setAlpha(this.f19591b.getRootAlpha());
            this.f19601l.setColorFilter(colorFilter);
            return this.f19601l;
        }

        /* JADX INFO: renamed from: f */
        public boolean m21938f() {
            return this.f19591b.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: g */
        public boolean m21939g() {
            return this.f19591b.m21931f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f19590a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m21940h(int[] iArr) {
            boolean zM21932g = this.f19591b.m21932g(iArr);
            this.f19600k |= zM21932g;
            return zM21932g;
        }

        /* JADX INFO: renamed from: i */
        public void m21941i() {
            this.f19596g = this.f19592c;
            this.f19597h = this.f19593d;
            this.f19598i = this.f19591b.getRootAlpha();
            this.f19599j = this.f19594e;
            this.f19600k = false;
        }

        /* JADX INFO: renamed from: j */
        public void m21942j(int i8, int i9) {
            this.f19595f.eraseColor(0);
            this.f19591b.m21930b(new Canvas(this.f19595f), i8, i9, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C4182g(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C4182g(this);
        }

        public h() {
            this.f19592c = null;
            this.f19593d = C4182g.f19534x;
            this.f19591b = new g();
        }
    }

    C4182g() {
        this.f19539s = true;
        this.f19541u = new float[9];
        this.f19542v = new Matrix();
        this.f19543w = new Rect();
        this.f19535o = new h();
    }

    /* JADX INFO: renamed from: a */
    static int m21903a(int i8, float f9) {
        return (i8 & 16777215) | (((int) (Color.alpha(i8) * f9)) << 24);
    }

    /* JADX INFO: renamed from: b */
    public static C4182g m21904b(Resources resources, int i8, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            C4182g c4182g = new C4182g();
            c4182g.f19533n = AbstractC0446k.m2065e(resources, i8, theme);
            c4182g.f19540t = new i(c4182g.f19533n.getConstantState());
            return c4182g;
        }
        try {
            XmlResourceParser xml = resources.getXml(i8);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return m21905c(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e9) {
            Log.e("VectorDrawableCompat", "parser error", e9);
            return null;
        } catch (XmlPullParserException e10) {
            Log.e("VectorDrawableCompat", "parser error", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C4182g m21905c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C4182g c4182g = new C4182g();
        c4182g.inflate(resources, xmlPullParser, attributeSet, theme);
        return c4182g;
    }

    /* JADX INFO: renamed from: e */
    private void m21906e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f19535o;
        g gVar = hVar.f19591b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f19581h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z8 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.m21921g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f19557b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f19589p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f19590a = cVar.f19572d | hVar.f19590a;
                    z8 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.m21915e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f19557b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f19589p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f19590a = bVar.f19572d | hVar.f19590a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.m21924c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f19557b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f19589p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f19590a = dVar2.f19566k | hVar.f19590a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z8) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m21907f() {
        return isAutoMirrored() && AbstractC0746a.m3514f(this) == 1;
    }

    /* JADX INFO: renamed from: g */
    private static PorterDuff.Mode m21908g(int i8, PorterDuff.Mode mode) {
        if (i8 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i8 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i8 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i8) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m21909i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f19535o;
        g gVar = hVar.f19591b;
        hVar.f19593d = m21908g(AbstractC0449n.m2089k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM2085g = AbstractC0449n.m2085g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM2085g != null) {
            hVar.f19592c = colorStateListM2085g;
        }
        hVar.f19594e = AbstractC0449n.m2083e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f19594e);
        gVar.f19584k = AbstractC0449n.m2088j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f19584k);
        float fM2088j = AbstractC0449n.m2088j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f19585l);
        gVar.f19585l = fM2088j;
        if (gVar.f19584k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM2088j <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f19582i = typedArray.getDimension(3, gVar.f19582i);
        float dimension = typedArray.getDimension(2, gVar.f19583j);
        gVar.f19583j = dimension;
        if (gVar.f19582i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(AbstractC0449n.m2088j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f19587n = string;
            gVar.f19589p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f19533n;
        if (drawable == null) {
            return false;
        }
        AbstractC0746a.m3510b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    Object m21910d(String str) {
        return this.f19535o.f19591b.f19589p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f19543w);
        if (this.f19543w.width() <= 0 || this.f19543w.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f19537q;
        if (colorFilter == null) {
            colorFilter = this.f19536p;
        }
        canvas.getMatrix(this.f19542v);
        this.f19542v.getValues(this.f19541u);
        float fAbs = Math.abs(this.f19541u[0]);
        float fAbs2 = Math.abs(this.f19541u[4]);
        float fAbs3 = Math.abs(this.f19541u[1]);
        float fAbs4 = Math.abs(this.f19541u[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f19543w.width() * fAbs);
        int iHeight = (int) (this.f19543w.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f19543w;
        canvas.translate(rect.left, rect.top);
        if (m21907f()) {
            canvas.translate(this.f19543w.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f19543w.offsetTo(0, 0);
        this.f19535o.m21935c(iMin, iMin2);
        if (!this.f19539s) {
            this.f19535o.m21942j(iMin, iMin2);
        } else if (!this.f19535o.m21934b()) {
            this.f19535o.m21942j(iMin, iMin2);
            this.f19535o.m21941i();
        }
        this.f19535o.m21936d(canvas, colorFilter, this.f19543w);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f19533n;
        return drawable != null ? AbstractC0746a.m3512d(drawable) : this.f19535o.f19591b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f19535o.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f19533n;
        return drawable != null ? AbstractC0746a.m3513e(drawable) : this.f19537q;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f19533n != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f19533n.getConstantState());
        }
        this.f19535o.f19590a = getChangingConfigurations();
        return this.f19535o;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC4181f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f19535o.f19591b.f19583j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f19535o.f19591b.f19582i;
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
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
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

    /* JADX INFO: renamed from: h */
    void m21911h(boolean z8) {
        this.f19539s = z8;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f19533n;
        return drawable != null ? AbstractC0746a.m3516h(drawable) : this.f19535o.f19594e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f19535o;
        if (hVar == null) {
            return false;
        }
        if (hVar.m21939g()) {
            return true;
        }
        ColorStateList colorStateList = this.f19535o.f19592c;
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: j */
    PorterDuffColorFilter m21912j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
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
            return this;
        }
        if (!this.f19538r && super.mutate() == this) {
            this.f19535o = new h(this.f19535o);
            this.f19538r = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z8;
        PorterDuff.Mode mode;
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f19535o;
        ColorStateList colorStateList = hVar.f19592c;
        if (colorStateList == null || (mode = hVar.f19593d) == null) {
            z8 = false;
        } else {
            this.f19536p = m21912j(this.f19536p, colorStateList, mode);
            invalidateSelf();
            z8 = true;
        }
        if (!hVar.m21939g() || !hVar.m21940h(iArr)) {
            return z8;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j8) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j8);
        } else {
            super.scheduleSelf(runnable, j8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.setAlpha(i8);
        } else if (this.f19535o.f19591b.getRootAlpha() != i8) {
            this.f19535o.f19591b.setRootAlpha(i8);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z8) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3518j(drawable, z8);
        } else {
            this.f19535o.f19594e = z8;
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
            setTintList(ColorStateList.valueOf(i8));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3523o(drawable, colorStateList);
            return;
        }
        h hVar = this.f19535o;
        if (hVar.f19592c != colorStateList) {
            hVar.f19592c = colorStateList;
            this.f19536p = m21912j(this.f19536p, colorStateList, hVar.f19593d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3524p(drawable, mode);
            return;
        }
        h hVar = this.f19535o;
        if (hVar.f19593d != mode) {
            hVar.f19593d = mode;
            this.f19536p = m21912j(this.f19536p, hVar.f19592c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        Drawable drawable = this.f19533n;
        return drawable != null ? drawable.setVisible(z8, z9) : super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        private final Drawable.ConstantState f19602a;

        public i(Drawable.ConstantState constantState) {
            this.f19602a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f19602a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f19602a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C4182g c4182g = new C4182g();
            c4182g.f19533n = (VectorDrawable) this.f19602a.newDrawable();
            return c4182g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C4182g c4182g = new C4182g();
            c4182g.f19533n = (VectorDrawable) this.f19602a.newDrawable(resources);
            return c4182g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C4182g c4182g = new C4182g();
            c4182g.f19533n = (VectorDrawable) this.f19602a.newDrawable(resources, theme);
            return c4182g;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f19537q = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a */
        protected AbstractC0580f.b[] f19569a;

        /* JADX INFO: renamed from: b */
        String f19570b;

        /* JADX INFO: renamed from: c */
        int f19571c;

        /* JADX INFO: renamed from: d */
        int f19572d;

        public f() {
            super();
            this.f19569a = null;
            this.f19571c = 0;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo21914c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void m21925d(Path path) {
            path.reset();
            AbstractC0580f.b[] bVarArr = this.f19569a;
            if (bVarArr != null) {
                AbstractC0580f.b.m2746i(bVarArr, path);
            }
        }

        public AbstractC0580f.b[] getPathData() {
            return this.f19569a;
        }

        public String getPathName() {
            return this.f19570b;
        }

        public void setPathData(AbstractC0580f.b[] bVarArr) {
            if (AbstractC0580f.m2729b(this.f19569a, bVarArr)) {
                AbstractC0580f.m2738k(this.f19569a, bVarArr);
            } else {
                this.f19569a = AbstractC0580f.m2733f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f19569a = null;
            this.f19571c = 0;
            this.f19570b = fVar.f19570b;
            this.f19572d = fVar.f19572d;
            this.f19569a = AbstractC0580f.m2733f(fVar.f19569a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f19533n;
        if (drawable != null) {
            AbstractC0746a.m3515g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f19535o;
        hVar.f19591b = new g();
        TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19506a);
        m21909i(typedArrayM2097s, xmlPullParser, theme);
        typedArrayM2097s.recycle();
        hVar.f19590a = getChangingConfigurations();
        hVar.f19600k = true;
        m21906e(resources, xmlPullParser, attributeSet, theme);
        this.f19536p = m21912j(this.f19536p, hVar.f19592c, hVar.f19593d);
    }

    C4182g(h hVar) {
        this.f19539s = true;
        this.f19541u = new float[9];
        this.f19542v = new Matrix();
        this.f19543w = new Rect();
        this.f19535o = hVar;
        this.f19536p = m21912j(this.f19536p, hVar.f19592c, hVar.f19593d);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends f {

        /* JADX INFO: renamed from: e */
        private int[] f19544e;

        /* JADX INFO: renamed from: f */
        C0439d f19545f;

        /* JADX INFO: renamed from: g */
        float f19546g;

        /* JADX INFO: renamed from: h */
        C0439d f19547h;

        /* JADX INFO: renamed from: i */
        float f19548i;

        /* JADX INFO: renamed from: j */
        float f19549j;

        /* JADX INFO: renamed from: k */
        float f19550k;

        /* JADX INFO: renamed from: l */
        float f19551l;

        /* JADX INFO: renamed from: m */
        float f19552m;

        /* JADX INFO: renamed from: n */
        Paint.Cap f19553n;

        /* JADX INFO: renamed from: o */
        Paint.Join f19554o;

        /* JADX INFO: renamed from: p */
        float f19555p;

        c() {
            this.f19546g = 0.0f;
            this.f19548i = 1.0f;
            this.f19549j = 1.0f;
            this.f19550k = 0.0f;
            this.f19551l = 1.0f;
            this.f19552m = 0.0f;
            this.f19553n = Paint.Cap.BUTT;
            this.f19554o = Paint.Join.MITER;
            this.f19555p = 4.0f;
        }

        /* JADX INFO: renamed from: e */
        private Paint.Cap m21916e(int i8, Paint.Cap cap) {
            if (i8 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i8 != 1) {
                return i8 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        /* JADX INFO: renamed from: f */
        private Paint.Join m21917f(int i8, Paint.Join join) {
            if (i8 == 0) {
                return Paint.Join.MITER;
            }
            if (i8 != 1) {
                return i8 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* JADX INFO: renamed from: h */
        private void m21918h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f19544e = null;
            if (AbstractC0449n.m2096r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f19570b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f19569a = AbstractC0580f.m2731d(string2);
                }
                this.f19547h = AbstractC0449n.m2087i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f19549j = AbstractC0449n.m2088j(typedArray, xmlPullParser, "fillAlpha", 12, this.f19549j);
                this.f19553n = m21916e(AbstractC0449n.m2089k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f19553n);
                this.f19554o = m21917f(AbstractC0449n.m2089k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f19554o);
                this.f19555p = AbstractC0449n.m2088j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f19555p);
                this.f19545f = AbstractC0449n.m2087i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f19548i = AbstractC0449n.m2088j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f19548i);
                this.f19546g = AbstractC0449n.m2088j(typedArray, xmlPullParser, "strokeWidth", 4, this.f19546g);
                this.f19551l = AbstractC0449n.m2088j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f19551l);
                this.f19552m = AbstractC0449n.m2088j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f19552m);
                this.f19550k = AbstractC0449n.m2088j(typedArray, xmlPullParser, "trimPathStart", 5, this.f19550k);
                this.f19571c = AbstractC0449n.m2089k(typedArray, xmlPullParser, "fillType", 13, this.f19571c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.C4182g.e
        /* JADX INFO: renamed from: a */
        public boolean mo21919a() {
            return this.f19547h.m2027i() || this.f19545f.m2027i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C4182g.e
        /* JADX INFO: renamed from: b */
        public boolean mo21920b(int[] iArr) {
            return this.f19545f.m2028j(iArr) | this.f19547h.m2028j(iArr);
        }

        /* JADX INFO: renamed from: g */
        public void m21921g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19508c);
            m21918h(typedArrayM2097s, xmlPullParser, theme);
            typedArrayM2097s.recycle();
        }

        float getFillAlpha() {
            return this.f19549j;
        }

        int getFillColor() {
            return this.f19547h.m2024e();
        }

        float getStrokeAlpha() {
            return this.f19548i;
        }

        int getStrokeColor() {
            return this.f19545f.m2024e();
        }

        float getStrokeWidth() {
            return this.f19546g;
        }

        float getTrimPathEnd() {
            return this.f19551l;
        }

        float getTrimPathOffset() {
            return this.f19552m;
        }

        float getTrimPathStart() {
            return this.f19550k;
        }

        void setFillAlpha(float f9) {
            this.f19549j = f9;
        }

        void setFillColor(int i8) {
            this.f19547h.m2029k(i8);
        }

        void setStrokeAlpha(float f9) {
            this.f19548i = f9;
        }

        void setStrokeColor(int i8) {
            this.f19545f.m2029k(i8);
        }

        void setStrokeWidth(float f9) {
            this.f19546g = f9;
        }

        void setTrimPathEnd(float f9) {
            this.f19551l = f9;
        }

        void setTrimPathOffset(float f9) {
            this.f19552m = f9;
        }

        void setTrimPathStart(float f9) {
            this.f19550k = f9;
        }

        c(c cVar) {
            super(cVar);
            this.f19546g = 0.0f;
            this.f19548i = 1.0f;
            this.f19549j = 1.0f;
            this.f19550k = 0.0f;
            this.f19551l = 1.0f;
            this.f19552m = 0.0f;
            this.f19553n = Paint.Cap.BUTT;
            this.f19554o = Paint.Join.MITER;
            this.f19555p = 4.0f;
            this.f19544e = cVar.f19544e;
            this.f19545f = cVar.f19545f;
            this.f19546g = cVar.f19546g;
            this.f19548i = cVar.f19548i;
            this.f19547h = cVar.f19547h;
            this.f19571c = cVar.f19571c;
            this.f19549j = cVar.f19549j;
            this.f19550k = cVar.f19550k;
            this.f19551l = cVar.f19551l;
            this.f19552m = cVar.f19552m;
            this.f19553n = cVar.f19553n;
            this.f19554o = cVar.f19554o;
            this.f19555p = cVar.f19555p;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class g {

        /* JADX INFO: renamed from: q */
        private static final Matrix f19573q = new Matrix();

        /* JADX INFO: renamed from: a */
        private final Path f19574a;

        /* JADX INFO: renamed from: b */
        private final Path f19575b;

        /* JADX INFO: renamed from: c */
        private final Matrix f19576c;

        /* JADX INFO: renamed from: d */
        Paint f19577d;

        /* JADX INFO: renamed from: e */
        Paint f19578e;

        /* JADX INFO: renamed from: f */
        private PathMeasure f19579f;

        /* JADX INFO: renamed from: g */
        private int f19580g;

        /* JADX INFO: renamed from: h */
        final d f19581h;

        /* JADX INFO: renamed from: i */
        float f19582i;

        /* JADX INFO: renamed from: j */
        float f19583j;

        /* JADX INFO: renamed from: k */
        float f19584k;

        /* JADX INFO: renamed from: l */
        float f19585l;

        /* JADX INFO: renamed from: m */
        int f19586m;

        /* JADX INFO: renamed from: n */
        String f19587n;

        /* JADX INFO: renamed from: o */
        Boolean f19588o;

        /* JADX INFO: renamed from: p */
        final C7161a f19589p;

        public g() {
            this.f19576c = new Matrix();
            this.f19582i = 0.0f;
            this.f19583j = 0.0f;
            this.f19584k = 0.0f;
            this.f19585l = 0.0f;
            this.f19586m = 255;
            this.f19587n = null;
            this.f19588o = null;
            this.f19589p = new C7161a();
            this.f19581h = new d();
            this.f19574a = new Path();
            this.f19575b = new Path();
        }

        /* JADX INFO: renamed from: a */
        private static float m21926a(float f9, float f10, float f11, float f12) {
            return (f9 * f12) - (f10 * f11);
        }

        /* JADX INFO: renamed from: c */
        private void m21927c(d dVar, Matrix matrix, Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f19556a.set(matrix);
            dVar2.f19556a.preConcat(dVar2.f19565j);
            canvas.save();
            int i10 = 0;
            while (i10 < dVar2.f19557b.size()) {
                e eVar = (e) dVar2.f19557b.get(i10);
                if (eVar instanceof d) {
                    m21927c((d) eVar, dVar2.f19556a, canvas, i8, i9, colorFilter);
                } else if (eVar instanceof f) {
                    m21928d(dVar2, (f) eVar, canvas, i8, i9, colorFilter);
                }
                i10++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: d */
        private void m21928d(d dVar, f fVar, Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            float f9 = i8 / this.f19584k;
            float f10 = i9 / this.f19585l;
            float fMin = Math.min(f9, f10);
            Matrix matrix = dVar.f19556a;
            this.f19576c.set(matrix);
            this.f19576c.postScale(f9, f10);
            float fM21929e = m21929e(matrix);
            if (fM21929e == 0.0f) {
                return;
            }
            fVar.m21925d(this.f19574a);
            Path path = this.f19574a;
            this.f19575b.reset();
            if (fVar.mo21914c()) {
                this.f19575b.setFillType(fVar.f19571c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f19575b.addPath(path, this.f19576c);
                canvas.clipPath(this.f19575b);
                return;
            }
            c cVar = (c) fVar;
            float f11 = cVar.f19550k;
            if (f11 != 0.0f || cVar.f19551l != 1.0f) {
                float f12 = cVar.f19552m;
                float f13 = (f11 + f12) % 1.0f;
                float f14 = (cVar.f19551l + f12) % 1.0f;
                if (this.f19579f == null) {
                    this.f19579f = new PathMeasure();
                }
                this.f19579f.setPath(this.f19574a, false);
                float length = this.f19579f.getLength();
                float f15 = f13 * length;
                float f16 = f14 * length;
                path.reset();
                if (f15 > f16) {
                    this.f19579f.getSegment(f15, length, path, true);
                    this.f19579f.getSegment(0.0f, f16, path, true);
                } else {
                    this.f19579f.getSegment(f15, f16, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f19575b.addPath(path, this.f19576c);
            if (cVar.f19547h.m2030l()) {
                C0439d c0439d = cVar.f19547h;
                if (this.f19578e == null) {
                    Paint paint = new Paint(1);
                    this.f19578e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f19578e;
                if (c0439d.m2026h()) {
                    Shader shaderM2025f = c0439d.m2025f();
                    shaderM2025f.setLocalMatrix(this.f19576c);
                    paint2.setShader(shaderM2025f);
                    paint2.setAlpha(Math.round(cVar.f19549j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C4182g.m21903a(c0439d.m2024e(), cVar.f19549j));
                }
                paint2.setColorFilter(colorFilter);
                this.f19575b.setFillType(cVar.f19571c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f19575b, paint2);
            }
            if (cVar.f19545f.m2030l()) {
                C0439d c0439d2 = cVar.f19545f;
                if (this.f19577d == null) {
                    Paint paint3 = new Paint(1);
                    this.f19577d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f19577d;
                Paint.Join join = cVar.f19554o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f19553n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f19555p);
                if (c0439d2.m2026h()) {
                    Shader shaderM2025f2 = c0439d2.m2025f();
                    shaderM2025f2.setLocalMatrix(this.f19576c);
                    paint4.setShader(shaderM2025f2);
                    paint4.setAlpha(Math.round(cVar.f19548i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(C4182g.m21903a(c0439d2.m2024e(), cVar.f19548i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f19546g * fMin * fM21929e);
                canvas.drawPath(this.f19575b, paint4);
            }
        }

        /* JADX INFO: renamed from: e */
        private float m21929e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM21926a = m21926a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM21926a) / fMax;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public void m21930b(Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            m21927c(this.f19581h, f19573q, canvas, i8, i9, colorFilter);
        }

        /* JADX INFO: renamed from: f */
        public boolean m21931f() {
            if (this.f19588o == null) {
                this.f19588o = Boolean.valueOf(this.f19581h.mo21919a());
            }
            return this.f19588o.booleanValue();
        }

        /* JADX INFO: renamed from: g */
        public boolean m21932g(int[] iArr) {
            return this.f19581h.mo21920b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f19586m;
        }

        public void setAlpha(float f9) {
            setRootAlpha((int) (f9 * 255.0f));
        }

        public void setRootAlpha(int i8) {
            this.f19586m = i8;
        }

        public g(g gVar) {
            this.f19576c = new Matrix();
            this.f19582i = 0.0f;
            this.f19583j = 0.0f;
            this.f19584k = 0.0f;
            this.f19585l = 0.0f;
            this.f19586m = 255;
            this.f19587n = null;
            this.f19588o = null;
            C7161a c7161a = new C7161a();
            this.f19589p = c7161a;
            this.f19581h = new d(gVar.f19581h, c7161a);
            this.f19574a = new Path(gVar.f19574a);
            this.f19575b = new Path(gVar.f19575b);
            this.f19582i = gVar.f19582i;
            this.f19583j = gVar.f19583j;
            this.f19584k = gVar.f19584k;
            this.f19585l = gVar.f19585l;
            this.f19580g = gVar.f19580g;
            this.f19586m = gVar.f19586m;
            this.f19587n = gVar.f19587n;
            String str = gVar.f19587n;
            if (str != null) {
                c7161a.put(str, this);
            }
            this.f19588o = gVar.f19588o;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends e {

        /* JADX INFO: renamed from: a */
        final Matrix f19556a;

        /* JADX INFO: renamed from: b */
        final ArrayList f19557b;

        /* JADX INFO: renamed from: c */
        float f19558c;

        /* JADX INFO: renamed from: d */
        private float f19559d;

        /* JADX INFO: renamed from: e */
        private float f19560e;

        /* JADX INFO: renamed from: f */
        private float f19561f;

        /* JADX INFO: renamed from: g */
        private float f19562g;

        /* JADX INFO: renamed from: h */
        private float f19563h;

        /* JADX INFO: renamed from: i */
        private float f19564i;

        /* JADX INFO: renamed from: j */
        final Matrix f19565j;

        /* JADX INFO: renamed from: k */
        int f19566k;

        /* JADX INFO: renamed from: l */
        private int[] f19567l;

        /* JADX INFO: renamed from: m */
        private String f19568m;

        public d(d dVar, C7161a c7161a) {
            f bVar;
            super();
            this.f19556a = new Matrix();
            this.f19557b = new ArrayList();
            this.f19558c = 0.0f;
            this.f19559d = 0.0f;
            this.f19560e = 0.0f;
            this.f19561f = 1.0f;
            this.f19562g = 1.0f;
            this.f19563h = 0.0f;
            this.f19564i = 0.0f;
            Matrix matrix = new Matrix();
            this.f19565j = matrix;
            this.f19568m = null;
            this.f19558c = dVar.f19558c;
            this.f19559d = dVar.f19559d;
            this.f19560e = dVar.f19560e;
            this.f19561f = dVar.f19561f;
            this.f19562g = dVar.f19562g;
            this.f19563h = dVar.f19563h;
            this.f19564i = dVar.f19564i;
            this.f19567l = dVar.f19567l;
            String str = dVar.f19568m;
            this.f19568m = str;
            this.f19566k = dVar.f19566k;
            if (str != null) {
                c7161a.put(str, this);
            }
            matrix.set(dVar.f19565j);
            ArrayList arrayList = dVar.f19557b;
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                Object obj = arrayList.get(i8);
                if (obj instanceof d) {
                    this.f19557b.add(new d((d) obj, c7161a));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f19557b.add(bVar);
                    Object obj2 = bVar.f19570b;
                    if (obj2 != null) {
                        c7161a.put(obj2, bVar);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private void m21922d() {
            this.f19565j.reset();
            this.f19565j.postTranslate(-this.f19559d, -this.f19560e);
            this.f19565j.postScale(this.f19561f, this.f19562g);
            this.f19565j.postRotate(this.f19558c, 0.0f, 0.0f);
            this.f19565j.postTranslate(this.f19563h + this.f19559d, this.f19564i + this.f19560e);
        }

        /* JADX INFO: renamed from: e */
        private void m21923e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f19567l = null;
            this.f19558c = AbstractC0449n.m2088j(typedArray, xmlPullParser, "rotation", 5, this.f19558c);
            this.f19559d = typedArray.getFloat(1, this.f19559d);
            this.f19560e = typedArray.getFloat(2, this.f19560e);
            this.f19561f = AbstractC0449n.m2088j(typedArray, xmlPullParser, "scaleX", 3, this.f19561f);
            this.f19562g = AbstractC0449n.m2088j(typedArray, xmlPullParser, "scaleY", 4, this.f19562g);
            this.f19563h = AbstractC0449n.m2088j(typedArray, xmlPullParser, "translateX", 6, this.f19563h);
            this.f19564i = AbstractC0449n.m2088j(typedArray, xmlPullParser, "translateY", 7, this.f19564i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f19568m = string;
            }
            m21922d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C4182g.e
        /* JADX INFO: renamed from: a */
        public boolean mo21919a() {
            for (int i8 = 0; i8 < this.f19557b.size(); i8++) {
                if (((e) this.f19557b.get(i8)).mo21919a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C4182g.e
        /* JADX INFO: renamed from: b */
        public boolean mo21920b(int[] iArr) {
            boolean zMo21920b = false;
            for (int i8 = 0; i8 < this.f19557b.size(); i8++) {
                zMo21920b |= ((e) this.f19557b.get(i8)).mo21920b(iArr);
            }
            return zMo21920b;
        }

        /* JADX INFO: renamed from: c */
        public void m21924c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM2097s = AbstractC0449n.m2097s(resources, theme, attributeSet, AbstractC4176a.f19507b);
            m21923e(typedArrayM2097s, xmlPullParser);
            typedArrayM2097s.recycle();
        }

        public String getGroupName() {
            return this.f19568m;
        }

        public Matrix getLocalMatrix() {
            return this.f19565j;
        }

        public float getPivotX() {
            return this.f19559d;
        }

        public float getPivotY() {
            return this.f19560e;
        }

        public float getRotation() {
            return this.f19558c;
        }

        public float getScaleX() {
            return this.f19561f;
        }

        public float getScaleY() {
            return this.f19562g;
        }

        public float getTranslateX() {
            return this.f19563h;
        }

        public float getTranslateY() {
            return this.f19564i;
        }

        public void setPivotX(float f9) {
            if (f9 != this.f19559d) {
                this.f19559d = f9;
                m21922d();
            }
        }

        public void setPivotY(float f9) {
            if (f9 != this.f19560e) {
                this.f19560e = f9;
                m21922d();
            }
        }

        public void setRotation(float f9) {
            if (f9 != this.f19558c) {
                this.f19558c = f9;
                m21922d();
            }
        }

        public void setScaleX(float f9) {
            if (f9 != this.f19561f) {
                this.f19561f = f9;
                m21922d();
            }
        }

        public void setScaleY(float f9) {
            if (f9 != this.f19562g) {
                this.f19562g = f9;
                m21922d();
            }
        }

        public void setTranslateX(float f9) {
            if (f9 != this.f19563h) {
                this.f19563h = f9;
                m21922d();
            }
        }

        public void setTranslateY(float f9) {
            if (f9 != this.f19564i) {
                this.f19564i = f9;
                m21922d();
            }
        }

        public d() {
            super();
            this.f19556a = new Matrix();
            this.f19557b = new ArrayList();
            this.f19558c = 0.0f;
            this.f19559d = 0.0f;
            this.f19560e = 0.0f;
            this.f19561f = 1.0f;
            this.f19562g = 1.0f;
            this.f19563h = 0.0f;
            this.f19564i = 0.0f;
            this.f19565j = new Matrix();
            this.f19568m = null;
        }
    }
}
