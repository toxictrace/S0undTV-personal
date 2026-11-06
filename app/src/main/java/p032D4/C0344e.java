package p032D4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import android.util.Xml;
import p009B.AbstractC0109c;
import p045F.AbstractC0446k;
import p297g.AbstractC6160i;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: D4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0344e {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f1275a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f1276b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f1277c;

    /* JADX INFO: renamed from: d */
    public final String f1278d;

    /* JADX INFO: renamed from: e */
    public String f1279e;

    /* JADX INFO: renamed from: f */
    public final int f1280f;

    /* JADX INFO: renamed from: g */
    public final int f1281g;

    /* JADX INFO: renamed from: h */
    public final boolean f1282h;

    /* JADX INFO: renamed from: i */
    public final float f1283i;

    /* JADX INFO: renamed from: j */
    public final float f1284j;

    /* JADX INFO: renamed from: k */
    public final float f1285k;

    /* JADX INFO: renamed from: l */
    public final boolean f1286l;

    /* JADX INFO: renamed from: m */
    public final float f1287m;

    /* JADX INFO: renamed from: n */
    private ColorStateList f1288n;

    /* JADX INFO: renamed from: o */
    private float f1289o;

    /* JADX INFO: renamed from: p */
    private final int f1290p;

    /* JADX INFO: renamed from: q */
    private boolean f1291q = false;

    /* JADX INFO: renamed from: r */
    private boolean f1292r = false;

    /* JADX INFO: renamed from: s */
    private Typeface f1293s;

    /* JADX INFO: renamed from: D4.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC0446k.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC0346g f1294a;

        a(AbstractC0346g abstractC0346g) {
            this.f1294a = abstractC0346g;
        }

        @Override // p045F.AbstractC0446k.c
        /* JADX INFO: renamed from: f */
        public void mo1427f(int i8) {
            C0344e.this.f1291q = true;
            this.f1294a.mo1382a(i8);
        }

        @Override // p045F.AbstractC0446k.c
        /* JADX INFO: renamed from: g */
        public void mo1428g(Typeface typeface) {
            C0344e c0344e = C0344e.this;
            c0344e.f1293s = Typeface.create(typeface, c0344e.f1280f);
            C0344e.this.f1291q = true;
            this.f1294a.mo1383b(C0344e.this.f1293s, false);
        }
    }

    /* JADX INFO: renamed from: D4.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC0346g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f1296a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextPaint f1297b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC0346g f1298c;

        b(Context context, TextPaint textPaint, AbstractC0346g abstractC0346g) {
            this.f1296a = context;
            this.f1297b = textPaint;
            this.f1298c = abstractC0346g;
        }

        @Override // p032D4.AbstractC0346g
        /* JADX INFO: renamed from: a */
        public void mo1382a(int i8) {
            this.f1298c.mo1382a(i8);
        }

        @Override // p032D4.AbstractC0346g
        /* JADX INFO: renamed from: b */
        public void mo1383b(Typeface typeface, boolean z8) {
            C0344e.this.m1426t(this.f1296a, this.f1297b, typeface);
            this.f1298c.mo1383b(typeface, z8);
        }
    }

    public C0344e(Context context, int i8) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i8, AbstractC6160i.f27588V1);
        m1423q(typedArrayObtainStyledAttributes.getDimension(AbstractC6160i.f27592W1, 0.0f));
        m1422p(AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6160i.f27604Z1));
        this.f1275a = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6160i.f27608a2);
        this.f1276b = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6160i.f27612b2);
        this.f1280f = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27600Y1, 0);
        this.f1281g = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27596X1, 1);
        int iM1402d = AbstractC0342c.m1402d(typedArrayObtainStyledAttributes, AbstractC6160i.f27640i2, AbstractC6160i.f27632g2);
        this.f1290p = typedArrayObtainStyledAttributes.getResourceId(iM1402d, 0);
        this.f1278d = typedArrayObtainStyledAttributes.getString(iM1402d);
        this.f1282h = typedArrayObtainStyledAttributes.getBoolean(AbstractC6160i.f27648k2, false);
        this.f1277c = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6160i.f27616c2);
        this.f1283i = typedArrayObtainStyledAttributes.getFloat(AbstractC6160i.f27620d2, 0.0f);
        this.f1284j = typedArrayObtainStyledAttributes.getFloat(AbstractC6160i.f27624e2, 0.0f);
        this.f1285k = typedArrayObtainStyledAttributes.getFloat(AbstractC6160i.f27628f2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i8, AbstractC6960j.f30418X2);
        this.f1286l = typedArrayObtainStyledAttributes2.hasValue(AbstractC6960j.f30424Y2);
        this.f1287m = typedArrayObtainStyledAttributes2.getFloat(AbstractC6960j.f30424Y2, 0.0f);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1279e = typedArrayObtainStyledAttributes2.getString(AbstractC0342c.m1402d(typedArrayObtainStyledAttributes2, AbstractC6960j.f30437a3, AbstractC6960j.f30430Z2));
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: d */
    private void m1410d() {
        String str;
        if (this.f1293s == null && (str = this.f1278d) != null) {
            this.f1293s = Typeface.create(str, this.f1280f);
        }
        if (this.f1293s == null) {
            int i8 = this.f1281g;
            if (i8 == 1) {
                this.f1293s = Typeface.SANS_SERIF;
            } else if (i8 == 2) {
                this.f1293s = Typeface.SERIF;
            } else if (i8 != 3) {
                this.f1293s = Typeface.DEFAULT;
            } else {
                this.f1293s = Typeface.MONOSPACE;
            }
            this.f1293s = Typeface.create(this.f1293s, this.f1280f);
        }
    }

    /* JADX INFO: renamed from: j */
    private Typeface m1411j(Context context) {
        Typeface typefaceCreate;
        if (this.f1292r) {
            return null;
        }
        this.f1292r = true;
        String strM1413n = m1413n(context, this.f1290p);
        if (strM1413n == null || (typefaceCreate = Typeface.create(strM1413n, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f1280f);
    }

    /* JADX INFO: renamed from: m */
    private boolean m1412m(Context context) {
        if (AbstractC0345f.m1429a()) {
            m1415f(context);
            return true;
        }
        if (this.f1291q) {
            return true;
        }
        int i8 = this.f1290p;
        if (i8 == 0) {
            return false;
        }
        Typeface typefaceM2063c = AbstractC0446k.m2063c(context, i8);
        if (typefaceM2063c != null) {
            this.f1293s = typefaceM2063c;
            this.f1291q = true;
            return true;
        }
        Typeface typefaceM1411j = m1411j(context);
        if (typefaceM1411j == null) {
            return false;
        }
        this.f1293s = typefaceM1411j;
        this.f1291q = true;
        return true;
    }

    /* JADX INFO: renamed from: n */
    private static String m1413n(Context context, int i8) {
        Resources resources = context.getResources();
        if (i8 != 0 && resources.getResourceTypeName(i8).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i8);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), AbstractC0109c.f359h);
                        String string = typedArrayObtainAttributes.getString(AbstractC0109c.f367p);
                        typedArrayObtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Typeface m1414e() {
        m1410d();
        return this.f1293s;
    }

    /* JADX INFO: renamed from: f */
    public Typeface m1415f(Context context) {
        if (this.f1291q) {
            return this.f1293s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM2066f = AbstractC0446k.m2066f(context, this.f1290p);
                this.f1293s = typefaceM2066f;
                if (typefaceM2066f != null) {
                    this.f1293s = Typeface.create(typefaceM2066f, this.f1280f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e9) {
                Log.d("TextAppearance", "Error loading font " + this.f1278d, e9);
            }
        }
        m1410d();
        this.f1291q = true;
        return this.f1293s;
    }

    /* JADX INFO: renamed from: g */
    public void m1416g(Context context, AbstractC0346g abstractC0346g) {
        if (!m1412m(context)) {
            m1410d();
        }
        int i8 = this.f1290p;
        if (i8 == 0) {
            this.f1291q = true;
        }
        if (this.f1291q) {
            abstractC0346g.mo1383b(this.f1293s, true);
            return;
        }
        try {
            AbstractC0446k.m2068h(context, i8, new a(abstractC0346g), null);
        } catch (Resources.NotFoundException unused) {
            this.f1291q = true;
            abstractC0346g.mo1382a(1);
        } catch (Exception e9) {
            Log.d("TextAppearance", "Error loading font " + this.f1278d, e9);
            this.f1291q = true;
            abstractC0346g.mo1382a(-3);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m1417h(Context context, TextPaint textPaint, AbstractC0346g abstractC0346g) {
        m1426t(context, textPaint, m1414e());
        m1416g(context, new b(context, textPaint, abstractC0346g));
    }

    /* JADX INFO: renamed from: i */
    public String m1418i() {
        return this.f1279e;
    }

    /* JADX INFO: renamed from: k */
    public ColorStateList m1419k() {
        return this.f1288n;
    }

    /* JADX INFO: renamed from: l */
    public float m1420l() {
        return this.f1289o;
    }

    /* JADX INFO: renamed from: o */
    public void m1421o(String str) {
        this.f1279e = str;
    }

    /* JADX INFO: renamed from: p */
    public void m1422p(ColorStateList colorStateList) {
        this.f1288n = colorStateList;
    }

    /* JADX INFO: renamed from: q */
    public void m1423q(float f9) {
        this.f1289o = f9;
    }

    /* JADX INFO: renamed from: r */
    public void m1424r(Context context, TextPaint textPaint, AbstractC0346g abstractC0346g) {
        m1425s(context, textPaint, abstractC0346g);
        ColorStateList colorStateList = this.f1288n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f9 = this.f1285k;
        float f10 = this.f1283i;
        float f11 = this.f1284j;
        ColorStateList colorStateList2 = this.f1277c;
        textPaint.setShadowLayer(f9, f10, f11, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: s */
    public void m1425s(Context context, TextPaint textPaint, AbstractC0346g abstractC0346g) {
        Typeface typeface;
        if (m1412m(context) && this.f1291q && (typeface = this.f1293s) != null) {
            m1426t(context, textPaint, typeface);
        } else {
            m1417h(context, textPaint, abstractC0346g);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m1426t(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM1432a = AbstractC0349j.m1432a(context, typeface);
        if (typefaceM1432a != null) {
            typeface = typefaceM1432a;
        }
        textPaint.setTypeface(typeface);
        int i8 = this.f1280f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i8 & 1) != 0);
        textPaint.setTextSkewX((i8 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f1289o);
        if (Build.VERSION.SDK_INT >= 26) {
            textPaint.setFontVariationSettings(null);
            textPaint.setFontVariationSettings(this.f1279e);
        }
        if (this.f1286l) {
            textPaint.setLetterSpacing(this.f1287m);
        }
    }
}
