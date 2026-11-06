package androidx.media3.p245ui;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p083J1.C1236a;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: androidx.media3.ui.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3954G extends FrameLayout implements SubtitleView.InterfaceC3974a {

    /* JADX INFO: renamed from: n */
    private final C3979b f18240n;

    /* JADX INFO: renamed from: o */
    private final WebView f18241o;

    /* JADX INFO: renamed from: p */
    private List f18242p;

    /* JADX INFO: renamed from: q */
    private C1236a f18243q;

    /* JADX INFO: renamed from: r */
    private float f18244r;

    /* JADX INFO: renamed from: s */
    private int f18245s;

    /* JADX INFO: renamed from: t */
    private float f18246t;

    /* JADX INFO: renamed from: androidx.media3.ui.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends WebView {
        a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // android.webkit.WebView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            super.onTouchEvent(motionEvent);
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            super.performClick();
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.G$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f18248a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            f18248a = iArr;
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18248a[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18248a[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C3954G(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    private static int m20033b(int i8) {
        if (i8 != 1) {
            return i8 != 2 ? 0 : -100;
        }
        return -50;
    }

    /* JADX INFO: renamed from: c */
    private static String m20034c(Layout.Alignment alignment) {
        if (alignment == null) {
            return "center";
        }
        int i8 = b.f18248a[alignment.ordinal()];
        if (i8 != 1) {
            return i8 != 2 ? "center" : "end";
        }
        return "start";
    }

    /* JADX INFO: renamed from: d */
    private static String m20035d(C1236a c1236a) {
        int i8 = c1236a.f4955d;
        if (i8 == 1) {
            return AbstractC0144e0.m332G("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", AbstractC3980c.m20246b(c1236a.f4956e));
        }
        if (i8 == 2) {
            return AbstractC0144e0.m332G("0.1em 0.12em 0.15em %s", AbstractC3980c.m20246b(c1236a.f4956e));
        }
        if (i8 != 3) {
            return i8 != 4 ? "unset" : AbstractC0144e0.m332G("-0.05em -0.05em 0.15em %s", AbstractC3980c.m20246b(c1236a.f4956e));
        }
        return AbstractC0144e0.m332G("0.06em 0.08em 0.15em %s", AbstractC3980c.m20246b(c1236a.f4956e));
    }

    /* JADX INFO: renamed from: e */
    private String m20036e(int i8, float f9) {
        float fM20029f = AbstractC3952E.m20029f(i8, f9, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return fM20029f == -3.4028235E38f ? "unset" : AbstractC0144e0.m332G("%.2fpx", Float.valueOf(fM20029f / getContext().getResources().getDisplayMetrics().density));
    }

    /* JADX INFO: renamed from: f */
    private static String m20037f(int i8) {
        if (i8 != 1) {
            return i8 != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    /* JADX INFO: renamed from: h */
    private static String m20038h(C0003a c0003a) {
        float f9 = c0003a.f55q;
        if (f9 == 0.0f) {
            return "";
        }
        int i8 = c0003a.f54p;
        return AbstractC0144e0.m332G("%s(%.2fdeg)", (i8 == 2 || i8 == 1) ? "skewY" : "skewX", Float.valueOf(f9));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x010b  */
    /* JADX WARN: Code duplicated, block: B:27:0x011c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0138  */
    /* JADX WARN: Code duplicated, block: B:31:0x013b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0152  */
    /* JADX WARN: Code duplicated, block: B:36:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0157  */
    /* JADX WARN: Code duplicated, block: B:40:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0162  */
    /* JADX WARN: Code duplicated, block: B:43:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0171  */
    /* JADX WARN: Code duplicated, block: B:54:0x019a  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x0235  */
    /* JADX WARN: Code duplicated, block: B:65:0x024f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    private void m20039i() {
        char c9;
        float f9;
        String strM332G;
        int iM20033b;
        int i8;
        float f10;
        int i9;
        String strM332G2;
        int i10;
        int i11;
        String str;
        String str2;
        String str3;
        AbstractC4002y.b bVarM20301a;
        Layout.Alignment alignment;
        String str4;
        boolean z8;
        StringBuilder sb = new StringBuilder();
        float f11 = 1.2f;
        char c10 = 4;
        int i12 = 0;
        int i13 = 1;
        char c11 = 3;
        sb.append(AbstractC0144e0.m332G("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", AbstractC3980c.m20246b(this.f18243q.f4952a), m20036e(this.f18245s, this.f18244r), Float.valueOf(1.2f), m20035d(this.f18243q)));
        HashMap map = new HashMap();
        map.put(AbstractC3980c.m20245a("default_bg"), AbstractC0144e0.m332G("background-color:%s;", AbstractC3980c.m20246b(this.f18243q.f4953b)));
        int i14 = 0;
        while (i14 < this.f18242p.size()) {
            C0003a c0003a = (C0003a) this.f18242p.get(i14);
            float f12 = c0003a.f46h;
            float f13 = f12 != -3.4028235E38f ? f12 * 100.0f : 50.0f;
            int iM20033b2 = m20033b(c0003a.f47i);
            float f14 = f11;
            float f15 = c0003a.f43e;
            char c12 = c11;
            if (f15 != -3.4028235E38f) {
                c9 = c10;
                if (c0003a.f44f != i13) {
                    Object[] objArr = new Object[i13];
                    objArr[i12] = Float.valueOf(f15 * 100.0f);
                    strM332G = AbstractC0144e0.m332G("%.2f%%", objArr);
                    iM20033b = c0003a.f54p == i13 ? -m20033b(c0003a.f45g) : m20033b(c0003a.f45g);
                    f9 = -3.4028235E38f;
                    i8 = i12;
                } else {
                    f9 = -3.4028235E38f;
                    if (f15 >= 0.0f) {
                        Object[] objArr2 = new Object[i13];
                        objArr2[i12] = Float.valueOf(f15 * f14);
                        strM332G = AbstractC0144e0.m332G("%.2fem", objArr2);
                        iM20033b = i12;
                        i8 = iM20033b;
                    } else {
                        Object[] objArr3 = new Object[i13];
                        objArr3[i12] = Float.valueOf(((-f15) - 1.0f) * f14);
                        strM332G = AbstractC0144e0.m332G("%.2fem", objArr3);
                        i8 = i13;
                        iM20033b = i12;
                    }
                }
                f10 = c0003a.f48j;
                if (f10 != f9) {
                    i9 = i12;
                    Object[] objArr4 = new Object[i13];
                    objArr4[i9] = Float.valueOf(f10 * 100.0f);
                    strM332G2 = AbstractC0144e0.m332G("%.2f%%", objArr4);
                } else {
                    i9 = i12;
                    strM332G2 = "fit-content";
                }
                String strM20034c = m20034c(c0003a.f40b);
                String strM20037f = m20037f(c0003a.f54p);
                String strM20036e = m20036e(c0003a.f52n, c0003a.f53o);
                if (c0003a.f50l) {
                    i10 = c0003a.f51m;
                } else {
                    i10 = this.f18243q.f4954c;
                }
                String strM20246b = AbstractC3980c.m20246b(i10);
                i11 = c0003a.f54p;
                str = "right";
                str2 = "top";
                if (i11 != 1) {
                    if (i11 != 2) {
                        str = i8 != 0 ? "bottom" : "top";
                        str2 = "left";
                    } else if (i8 == 0) {
                        str = "left";
                    }
                } else if (i8 != 0) {
                    str = "left";
                }
                if (i11 != 2 || i11 == 1) {
                    str3 = "height";
                    iM20033b2 = iM20033b;
                    iM20033b = iM20033b2;
                } else {
                    str3 = "width";
                }
                bVarM20301a = AbstractC4002y.m20301a(c0003a.f39a, getContext().getResources().getDisplayMetrics().density);
                for (String str5 : map.keySet()) {
                    String str6 = str3;
                    String str7 = strM332G;
                    str4 = (String) map.put(str5, (String) map.get(str5));
                    if (str4 != null || str4.equals(map.get(str5))) {
                        z8 = 1;
                    } else {
                        z8 = i9;
                    }
                    AbstractC1315o.m5667u(z8);
                    str3 = str6;
                    strM332G = str7;
                }
                String str8 = str3;
                String str9 = strM332G;
                Integer numValueOf = Integer.valueOf(i14);
                Float fValueOf = Float.valueOf(f13);
                Integer numValueOf2 = Integer.valueOf(iM20033b2);
                Integer numValueOf3 = Integer.valueOf(iM20033b);
                String strM20038h = m20038h(c0003a);
                Object[] objArr5 = new Object[14];
                objArr5[i9] = numValueOf;
                objArr5[1] = str2;
                objArr5[2] = fValueOf;
                objArr5[c12] = str;
                objArr5[c9] = str9;
                objArr5[5] = str8;
                objArr5[6] = strM332G2;
                objArr5[7] = strM20034c;
                objArr5[8] = strM20037f;
                objArr5[9] = strM20036e;
                objArr5[10] = strM20246b;
                objArr5[11] = numValueOf2;
                objArr5[12] = numValueOf3;
                objArr5[13] = strM20038h;
                sb.append(AbstractC0144e0.m332G("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr5));
                Object[] objArr6 = new Object[1];
                objArr6[i9] = "default_bg";
                sb.append(AbstractC0144e0.m332G("<span class='%s'>", objArr6));
                alignment = c0003a.f41c;
                if (alignment != null) {
                    Object[] objArr7 = new Object[1];
                    objArr7[i9] = m20034c(alignment);
                    sb.append(AbstractC0144e0.m332G("<span style='display:inline-block; text-align:%s;'>", objArr7));
                    sb.append(bVarM20301a.f18498a);
                    sb.append("</span>");
                } else {
                    sb.append(bVarM20301a.f18498a);
                }
                sb.append("</span>");
                sb.append("</div>");
                i14++;
                f11 = f14;
                c10 = c9;
                i12 = i9;
                c11 = c12;
                i13 = 1;
            } else {
                c9 = c10;
                f9 = -3.4028235E38f;
                Object[] objArr8 = new Object[i13];
                objArr8[i12] = Float.valueOf((1.0f - this.f18246t) * 100.0f);
                strM332G = AbstractC0144e0.m332G("%.2f%%", objArr8);
                iM20033b = -100;
                i8 = i12;
            }
            f10 = c0003a.f48j;
            if (f10 != f9) {
                i9 = i12;
                Object[] objArr9 = new Object[i13];
                objArr9[i9] = Float.valueOf(f10 * 100.0f);
                strM332G2 = AbstractC0144e0.m332G("%.2f%%", objArr9);
            } else {
                i9 = i12;
                strM332G2 = "fit-content";
            }
            String strM20034c2 = m20034c(c0003a.f40b);
            String strM20037f2 = m20037f(c0003a.f54p);
            String strM20036e2 = m20036e(c0003a.f52n, c0003a.f53o);
            if (c0003a.f50l) {
                i10 = c0003a.f51m;
            } else {
                i10 = this.f18243q.f4954c;
            }
            String strM20246b2 = AbstractC3980c.m20246b(i10);
            i11 = c0003a.f54p;
            str = "right";
            str2 = "top";
            if (i11 != 1) {
                if (i11 != 2) {
                    str = i8 != 0 ? "bottom" : "top";
                    str2 = "left";
                } else if (i8 == 0) {
                    str = "left";
                }
            } else if (i8 != 0) {
                str = "left";
            }
            if (i11 != 2) {
                str3 = "height";
                iM20033b2 = iM20033b;
                iM20033b = iM20033b2;
            } else {
                str3 = "height";
                iM20033b2 = iM20033b;
                iM20033b = iM20033b2;
            }
            bVarM20301a = AbstractC4002y.m20301a(c0003a.f39a, getContext().getResources().getDisplayMetrics().density);
            while (r13.hasNext()) {
                String str10 = str3;
                String str11 = strM332G;
                str4 = (String) map.put(str5, (String) map.get(str5));
                if (str4 != null) {
                    z8 = 1;
                } else {
                    z8 = 1;
                }
                AbstractC1315o.m5667u(z8);
                str3 = str10;
                strM332G = str11;
            }
            String str12 = str3;
            String str13 = strM332G;
            Integer numValueOf4 = Integer.valueOf(i14);
            Float fValueOf2 = Float.valueOf(f13);
            Integer numValueOf5 = Integer.valueOf(iM20033b2);
            Integer numValueOf6 = Integer.valueOf(iM20033b);
            String strM20038h2 = m20038h(c0003a);
            Object[] objArr10 = new Object[14];
            objArr10[i9] = numValueOf4;
            objArr10[1] = str2;
            objArr10[2] = fValueOf2;
            objArr10[c12] = str;
            objArr10[c9] = str13;
            objArr10[5] = str12;
            objArr10[6] = strM332G2;
            objArr10[7] = strM20034c2;
            objArr10[8] = strM20037f2;
            objArr10[9] = strM20036e2;
            objArr10[10] = strM20246b2;
            objArr10[11] = numValueOf5;
            objArr10[12] = numValueOf6;
            objArr10[13] = strM20038h2;
            sb.append(AbstractC0144e0.m332G("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", objArr10));
            Object[] objArr11 = new Object[1];
            objArr11[i9] = "default_bg";
            sb.append(AbstractC0144e0.m332G("<span class='%s'>", objArr11));
            alignment = c0003a.f41c;
            if (alignment != null) {
                Object[] objArr12 = new Object[1];
                objArr12[i9] = m20034c(alignment);
                sb.append(AbstractC0144e0.m332G("<span style='display:inline-block; text-align:%s;'>", objArr12));
                sb.append(bVarM20301a.f18498a);
                sb.append("</span>");
            } else {
                sb.append(bVarM20301a.f18498a);
            }
            sb.append("</span>");
            sb.append("</div>");
            i14++;
            f11 = f14;
            c10 = c9;
            i12 = i9;
            c11 = c12;
            i13 = 1;
        }
        int i15 = i12;
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str14 : map.keySet()) {
            sb2.append(str14);
            sb2.append("{");
            sb2.append((String) map.get(str14));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(i15, (CharSequence) sb2);
        this.f18241o.loadData(Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // androidx.media3.p245ui.SubtitleView.InterfaceC3974a
    /* JADX INFO: renamed from: a */
    public void mo20040a(List list, C1236a c1236a, float f9, int i8, float f10) {
        this.f18243q = c1236a;
        this.f18244r = f9;
        this.f18245s = i8;
        this.f18246t = f10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            C0003a c0003a = (C0003a) list.get(i9);
            if (c0003a.f42d != null) {
                arrayList.add(c0003a);
            } else {
                arrayList2.add(c0003a);
            }
        }
        if (!this.f18242p.isEmpty() || !arrayList2.isEmpty()) {
            this.f18242p = arrayList2;
            m20039i();
        }
        this.f18240n.mo20040a(arrayList, c1236a, f9, i8, f10);
        invalidate();
    }

    /* JADX INFO: renamed from: g */
    public void m20041g() {
        this.f18241o.destroy();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        if (!z8 || this.f18242p.isEmpty()) {
            return;
        }
        m20039i();
    }

    public C3954G(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18242p = Collections.EMPTY_LIST;
        this.f18243q = C1236a.f4951g;
        this.f18244r = 0.0533f;
        this.f18245s = 0;
        this.f18246t = 0.08f;
        C3979b c3979b = new C3979b(context, attributeSet);
        this.f18240n = c3979b;
        a aVar = new a(context, attributeSet);
        this.f18241o = aVar;
        aVar.setBackgroundColor(0);
        aVar.getSettings().setAllowContentAccess(false);
        addView(c3979b);
        addView(aVar);
    }
}
