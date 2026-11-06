package p040E3;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.List;
import p013B3.InterfaceC0182b;
import p049F3.C0482a;
import p049F3.C0487f;
import p049F3.C0488g;
import p160R6.C2280l;
import p305g7.AbstractC6232n;
import p448w3.C7720e;
import p448w3.C7721f;
import p457x3.AbstractC7771g;

/* JADX INFO: renamed from: E3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0400e extends AbstractC0405j {

    /* JADX INFO: renamed from: b */
    private final C7720e f1643b;

    /* JADX INFO: renamed from: c */
    private Paint f1644c;

    /* JADX INFO: renamed from: d */
    private final Paint f1645d;

    /* JADX INFO: renamed from: e */
    private final List f1646e;

    /* JADX INFO: renamed from: f */
    private final Paint.FontMetrics f1647f;

    /* JADX INFO: renamed from: g */
    private final Path f1648g;

    /* JADX INFO: renamed from: E3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1649a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1650b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f1651c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f1652d;

        static {
            int[] iArr = new int[C7720e.c.values().length];
            try {
                iArr[C7720e.c.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C7720e.c.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C7720e.c.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1649a = iArr;
            int[] iArr2 = new int[C7720e.e.values().length];
            try {
                iArr2[C7720e.e.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C7720e.e.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C7720e.e.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f1650b = iArr2;
            int[] iArr3 = new int[C7720e.d.values().length];
            try {
                iArr3[C7720e.d.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[C7720e.d.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f1651c = iArr3;
            int[] iArr4 = new int[C7720e.b.values().length];
            try {
                iArr4[C7720e.b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[C7720e.b.EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[C7720e.b.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[C7720e.b.CIRCLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[C7720e.b.SQUARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[C7720e.b.LINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f1652d = iArr4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0400e(C0488g c0488g, C7720e c7720e) {
        super(c0488g);
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        AbstractC6232n.m31003e(c7720e, "legend");
        this.f1643b = c7720e;
        Paint paint = new Paint(1);
        paint.setTextSize(C0487f.f2093a.m2378e(9.0f));
        paint.setTextAlign(Paint.Align.LEFT);
        this.f1644c = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.f1645d = paint2;
        this.f1646e = new ArrayList(16);
        this.f1647f = new Paint.FontMetrics();
        this.f1648g = new Path();
    }

    /* JADX INFO: renamed from: b */
    public final void m1826b(AbstractC7771g abstractC7771g) {
        AbstractC6232n.m31003e(abstractC7771g, "data");
        if (!this.f1643b.m35515J()) {
            this.f1646e.clear();
            int iM36047g = abstractC7771g.m36047g();
            for (int i8 = 0; i8 < iM36047g; i8++) {
                InterfaceC0182b interfaceC0182bM36046f = abstractC7771g.m36046f(i8);
                if (interfaceC0182bM36046f != null) {
                    List listMo675M = interfaceC0182bM36046f.mo675M();
                    int iMo685X = interfaceC0182bM36046f.mo685X();
                    int i9 = 0;
                    while (i9 < listMo675M.size() && i9 < iMo685X) {
                        this.f1646e.add(new C7721f((i9 >= listMo675M.size() + (-1) || i9 >= iMo685X + (-1)) ? interfaceC0182bM36046f.mo699s() : null, interfaceC0182bM36046f.mo698q(), interfaceC0182bM36046f.mo671F(), interfaceC0182bM36046f.mo669B(), interfaceC0182bM36046f.mo696m(), ((Number) listMo675M.get(i9)).intValue()));
                        i9++;
                    }
                }
            }
            this.f1646e.addAll(this.f1643b.m35528r());
            this.f1643b.m35516K(this.f1646e);
        }
        Typeface typefaceM35494c = this.f1643b.m35494c();
        if (typefaceM35494c != null) {
            this.f1644c.setTypeface(typefaceM35494c);
        }
        this.f1644c.setTextSize(C0487f.f2093a.m2378e(this.f1643b.m35493b()));
        this.f1644c.setColor(this.f1643b.m35492a());
        this.f1643b.m35522l(this.f1644c, m1863a());
    }

    /* JADX INFO: renamed from: c */
    protected void m1827c(Canvas canvas, float f9, float f10, C7721f c7721f, C7720e c7720e) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(c7721f, "entry");
        AbstractC6232n.m31003e(c7720e, "legend");
        if (c7721f.m35543b() == 1122868 || c7721f.m35543b() == 1122867 || c7721f.m35543b() == 0) {
            return;
        }
        int iSave = canvas.save();
        C7720e.b bVarM35542a = c7721f.m35542a();
        if (bVarM35542a == C7720e.b.DEFAULT) {
            bVarM35542a = c7720e.m35529s();
        }
        this.f1645d.setColor(c7721f.m35543b());
        C0487f c0487f = C0487f.f2093a;
        float fM2378e = c0487f.m2378e(Float.isNaN(c7721f.m35546e()) ? c7720e.m35532v() : c7721f.m35546e());
        float f11 = fM2378e / 2.0f;
        switch (a.f1652d[bVarM35542a.ordinal()]) {
            case 1:
            case 2:
                break;
            case 3:
            case 4:
                this.f1645d.setStyle(Paint.Style.FILL);
                canvas.drawCircle(f9 + f11, f10, f11, this.f1645d);
                break;
            case 5:
                this.f1645d.setStyle(Paint.Style.FILL);
                canvas.drawRect(f9, f10 - f11, f9 + fM2378e, f10 + f11, this.f1645d);
                break;
            case 6:
                float fM2378e2 = c0487f.m2378e(Float.isNaN(c7721f.m35545d()) ? c7720e.m35531u() : c7721f.m35545d());
                DashPathEffect dashPathEffectM35544c = c7721f.m35544c();
                if (dashPathEffectM35544c == null) {
                    dashPathEffectM35544c = c7720e.m35530t();
                }
                this.f1645d.setStyle(Paint.Style.STROKE);
                this.f1645d.setStrokeWidth(fM2378e2);
                this.f1645d.setPathEffect(dashPathEffectM35544c);
                this.f1648g.reset();
                this.f1648g.moveTo(f9, f10);
                this.f1648g.lineTo(f9 + fM2378e, f10);
                canvas.drawPath(this.f1648g, this.f1645d);
                break;
            default:
                throw new C2280l();
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: d */
    protected void m1828d(Canvas canvas, float f9, float f10, String str) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(str, "label");
        canvas.drawText(str, f9, f10, this.f1644c);
    }

    /* JADX INFO: renamed from: e */
    public final Paint m1829e() {
        return this.f1644c;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x025e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0264  */
    /* JADX WARN: Code duplicated, block: B:105:0x0270  */
    /* JADX WARN: Code duplicated, block: B:106:0x0276  */
    /* JADX WARN: Code duplicated, block: B:108:0x0287 A[LOOP:1: B:71:0x01ee->B:108:0x0287, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0292  */
    /* JADX WARN: Code duplicated, block: B:111:0x0298  */
    /* JADX WARN: Code duplicated, block: B:113:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:120:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:125:0x030a  */
    /* JADX WARN: Code duplicated, block: B:126:0x030c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0318  */
    /* JADX WARN: Code duplicated, block: B:130:0x031c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0352  */
    /* JADX WARN: Code duplicated, block: B:145:0x035b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0376  */
    /* JADX WARN: Code duplicated, block: B:150:0x0379  */
    /* JADX WARN: Code duplicated, block: B:152:0x037d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0381  */
    /* JADX WARN: Code duplicated, block: B:157:0x039d  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:161:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:162:0x03af  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:165:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:169:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:172:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:176:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:182:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:184:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:186:0x0404  */
    /* JADX WARN: Code duplicated, block: B:187:0x0406  */
    /* JADX WARN: Code duplicated, block: B:194:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0181  */
    /* JADX WARN: Code duplicated, block: B:51:0x0184  */
    /* JADX WARN: Code duplicated, block: B:53:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0190  */
    /* JADX WARN: Code duplicated, block: B:56:0x0193  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01da  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x0203  */
    /* JADX WARN: Code duplicated, block: B:76:0x0206  */
    /* JADX WARN: Code duplicated, block: B:79:0x0212  */
    /* JADX WARN: Code duplicated, block: B:80:0x0215  */
    /* JADX WARN: Code duplicated, block: B:82:0x0223  */
    /* JADX WARN: Code duplicated, block: B:84:0x0227  */
    /* JADX WARN: Code duplicated, block: B:85:0x022a  */
    /* JADX WARN: Code duplicated, block: B:88:0x023e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x025c A[DONT_INVERT] */
    /* JADX INFO: renamed from: f */
    public final void m1830f(Canvas canvas) {
        float f9;
        float fM35508C;
        int i8;
        float f10;
        List listM35525o;
        List listM35524n;
        List listM35523m;
        int i9;
        int size;
        int i10;
        int i11;
        float f11;
        C7721f c7721f;
        List list;
        boolean z8;
        float fM2378e;
        float f12;
        boolean z9;
        Canvas canvas2;
        List list2;
        int i12;
        C7721f c7721f2;
        List list3;
        List list4;
        float f13;
        float f14;
        String strM35547f;
        List list5;
        float fM2377d;
        C7720e.a aVar;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        int i13;
        float fM2430n;
        float fM35507B;
        float f22;
        boolean z10;
        float f23;
        boolean z11;
        float fM2378e2;
        Canvas canvas3;
        float f24;
        float f25;
        float fM2377d2;
        String strM35547f2;
        C7720e.a aVar2;
        float fM2424h;
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1643b.m35497f()) {
            Typeface typefaceM35494c = this.f1643b.m35494c();
            if (typefaceM35494c != null) {
                this.f1644c.setTypeface(typefaceM35494c);
            }
            Paint paint = this.f1644c;
            C0487f c0487f = C0487f.f2093a;
            paint.setTextSize(c0487f.m2378e(this.f1643b.m35493b()));
            this.f1644c.setColor(this.f1643b.m35492a());
            float fM2384k = c0487f.m2384k(this.f1644c, this.f1647f);
            float fM2385m = c0487f.m2385m(this.f1644c, this.f1647f) + c0487f.m2378e(this.f1643b.m35513H());
            float fM2374a = fM2384k - (c0487f.m2374a(this.f1644c, "ABC") / 2.0f);
            List<C7721f> listM35527q = this.f1643b.m35527q();
            float fM2378e3 = c0487f.m2378e(this.f1643b.m35533w());
            float fM2378e4 = c0487f.m2378e(this.f1643b.m35512G());
            C7720e.d dVarM35509D = this.f1643b.m35509D();
            C7720e.c cVarM35534x = this.f1643b.m35534x();
            C7720e.e eVarM35511F = this.f1643b.m35511F();
            C7720e.a aVarM35526p = this.f1643b.m35526p();
            float fM2378e5 = c0487f.m2378e(this.f1643b.m35532v());
            float fM2378e6 = c0487f.m2378e(this.f1643b.m35510E());
            float fM2378e7 = c0487f.m2378e(this.f1643b.m35496e());
            float fM2378e8 = c0487f.m2378e(this.f1643b.m35495d());
            int i14 = a.f1649a[cVarM35534x.ordinal()];
            float f26 = fM2378e6;
            if (i14 == 1) {
                if (dVarM35509D != C7720e.d.VERTICAL) {
                    fM2378e8 += m1863a().m2427k();
                }
                if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                    fM35508C = fM2378e8 + this.f1643b.m35508C();
                } else {
                    f9 = fM2378e8;
                }
                i8 = a.f1651c[dVarM35509D.ordinal()];
                if (i8 != 1) {
                    if (i8 == 2) {
                        throw new C2280l();
                    }
                    i13 = a.f1650b[eVarM35511F.ordinal()];
                    if (i13 != 1) {
                        if (cVarM35534x == C7720e.c.CENTER) {
                            fM2430n = 0.0f;
                        } else {
                            fM2430n = m1863a().m2430n();
                        }
                        fM35507B = fM2430n + fM2378e7;
                    } else if (i13 != 2) {
                        if (cVarM35534x == C7720e.c.CENTER) {
                            fM2424h = m1863a().m2422f();
                        } else {
                            fM2424h = m1863a().m2424h();
                        }
                        fM35507B = fM2424h - (this.f1643b.m35507B() + fM2378e7);
                    } else {
                        if (i13 == 3) {
                            throw new C2280l();
                        }
                        fM35507B = ((m1863a().m2422f() / 2.0f) - (this.f1643b.m35507B() / 2.0f)) + c0487f.m2378e(this.f1643b.m35496e());
                    }
                    f22 = fM35507B;
                    z10 = false;
                    while (true) {
                        f23 = 0.0f;
                        for (C7721f c7721f3 : listM35527q) {
                            if (c7721f3.m35542a() != C7720e.b.NONE) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (Float.isNaN(c7721f3.m35546e())) {
                                fM2378e2 = fM2378e5;
                            } else {
                                fM2378e2 = C0487f.f2093a.m2378e(c7721f3.m35546e());
                            }
                            if (z11) {
                                aVar2 = C7720e.a.LEFT_TO_RIGHT;
                                if (aVarM35526p == aVar2) {
                                    fM2377d2 = f9 + f23;
                                } else {
                                    fM2377d2 = f9 - (fM2378e2 - f23);
                                }
                                f24 = f9;
                                f25 = f26;
                                canvas3 = canvas;
                                m1827c(canvas3, fM2377d2, f22 + fM2374a, c7721f3, this.f1643b);
                                if (aVarM35526p == aVar2) {
                                    fM2377d2 += fM2378e2;
                                }
                            } else {
                                canvas3 = canvas;
                                f24 = f9;
                                f25 = f26;
                                fM2377d2 = f24;
                            }
                            strM35547f2 = c7721f3.m35547f();
                            if (strM35547f2 != null) {
                                if (!z11 && !z10) {
                                    fM2377d2 += aVarM35526p == C7720e.a.LEFT_TO_RIGHT ? fM2378e3 : -fM2378e3;
                                } else if (z10) {
                                    fM2377d2 = f24;
                                }
                                if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                                    fM2377d2 -= C0487f.f2093a.m2377d(this.f1644c, strM35547f2);
                                }
                                if (z10) {
                                    f22 += fM2384k + fM2385m;
                                    m1828d(canvas3, fM2377d2, f22 + fM2384k, strM35547f2);
                                } else {
                                    m1828d(canvas3, fM2377d2, f22 + fM2384k, strM35547f2);
                                }
                                f22 += fM2384k + fM2385m;
                                f26 = f25;
                                f9 = f24;
                            } else {
                                f23 += fM2378e2 + f25;
                                f26 = f25;
                                f9 = f24;
                                z10 = true;
                            }
                        }
                        return;
                    }
                }
                f10 = f9;
                listM35525o = this.f1643b.m35525o();
                listM35524n = this.f1643b.m35524n();
                listM35523m = this.f1643b.m35523m();
                i9 = a.f1650b[eVarM35511F.ordinal()];
                if (i9 != 1) {
                    if (i9 != 2) {
                        fM2378e7 = (m1863a().m2422f() - fM2378e7) - this.f1643b.m35507B();
                    } else {
                        if (i9 == 3) {
                            throw new C2280l();
                        }
                        fM2378e7 += (m1863a().m2422f() - this.f1643b.m35507B()) / 2.0f;
                    }
                }
                size = listM35527q.size();
                i10 = 0;
                i11 = 0;
                f11 = f10;
                while (i11 < size) {
                    c7721f = (C7721f) listM35527q.get(i11);
                    list = listM35524n;
                    int i15 = size;
                    if (c7721f.m35542a() != C7720e.b.NONE) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (Float.isNaN(c7721f.m35546e())) {
                        fM2378e = fM2378e5;
                    } else {
                        fM2378e = C0487f.f2093a.m2378e(c7721f.m35546e());
                    }
                    if (i11 < listM35523m.size() && ((Boolean) listM35523m.get(i11)).booleanValue()) {
                        fM2378e7 += fM2384k + fM2385m;
                        f11 = f10;
                    }
                    if (f11 == f10 && cVarM35534x == C7720e.c.CENTER && i10 < listM35525o.size()) {
                        if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                            f21 = ((C0482a) listM35525o.get(i10)).f2066p;
                        } else {
                            f21 = -((C0482a) listM35525o.get(i10)).f2066p;
                        }
                        f11 += f21 / 2.0f;
                        i10++;
                    }
                    float f27 = f11;
                    int i16 = i10;
                    f12 = f27;
                    if (c7721f.m35547f() == null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (z8 != 0) {
                        if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                            f12 -= fM2378e;
                        }
                        f19 = fM2378e;
                        i12 = i11;
                        list2 = listM35523m;
                        c7721f2 = c7721f;
                        list3 = listM35525o;
                        f20 = f12;
                        m1827c(canvas, f20, fM2378e7 + fM2374a, c7721f2, this.f1643b);
                        canvas2 = canvas;
                        if (aVarM35526p == C7720e.a.LEFT_TO_RIGHT) {
                            f12 = f20 + f19;
                        } else {
                            f12 = f20;
                        }
                    } else {
                        canvas2 = canvas;
                        list2 = listM35523m;
                        i12 = i11;
                        c7721f2 = c7721f;
                        list3 = listM35525o;
                    }
                    if (z9) {
                        list4 = list;
                        if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                            f13 = -f26;
                        } else {
                            f13 = f26;
                        }
                        f14 = f12 + f13;
                    } else {
                        if (z8) {
                            if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                                f18 = -fM2378e3;
                            } else {
                                f18 = fM2378e3;
                            }
                            f12 += f18;
                        }
                        strM35547f = c7721f2.m35547f();
                        if (strM35547f == null) {
                            strM35547f = "";
                        }
                        if (i12 < list.size()) {
                            list5 = list;
                            fM2377d = ((C0482a) list5.get(i12)).f2066p;
                        } else {
                            list5 = list;
                            fM2377d = C0487f.f2093a.m2377d(this.f1644c, strM35547f);
                        }
                        aVar = C7720e.a.RIGHT_TO_LEFT;
                        if (aVarM35526p == aVar) {
                            f12 -= fM2377d;
                        }
                        list4 = list5;
                        f15 = f12;
                        f16 = fM2377d;
                        m1828d(canvas2, f15, fM2378e7 + fM2384k, strM35547f);
                        if (aVarM35526p == C7720e.a.LEFT_TO_RIGHT) {
                            f15 += f16;
                        }
                        if (aVarM35526p == aVar) {
                            f17 = -fM2378e4;
                        } else {
                            f17 = fM2378e4;
                        }
                        f14 = f15 + f17;
                    }
                    i11 = i12 + 1;
                    f11 = f14;
                    i10 = i16;
                    listM35525o = list3;
                    size = i15;
                    listM35524n = list4;
                    listM35523m = list2;
                }
            }
            if (i14 == 2) {
                fM35508C = (dVarM35509D == C7720e.d.VERTICAL ? m1863a().m2423g() : m1863a().m2429m()) - fM2378e8;
                if (aVarM35526p == C7720e.a.LEFT_TO_RIGHT) {
                    fM35508C -= this.f1643b.m35508C();
                }
            } else {
                if (i14 != 3) {
                    throw new C2280l();
                }
                C7720e.d dVar = C7720e.d.VERTICAL;
                C0488g c0488gM1863a = m1863a();
                float fM2423g = dVarM35509D == dVar ? c0488gM1863a.m2423g() / 2.0f : c0488gM1863a.m2427k() + (m1863a().m2431o() / 2.0f);
                C7720e.a aVar3 = C7720e.a.LEFT_TO_RIGHT;
                fM35508C = fM2423g + (aVarM35526p == aVar3 ? fM2378e8 : -fM2378e8);
                if (dVarM35509D == dVar) {
                    fM35508C += (float) (aVarM35526p == aVar3 ? (((double) (-this.f1643b.m35508C())) / 2.0d) + ((double) fM2378e8) : (((double) this.f1643b.m35508C()) / 2.0d) - ((double) fM2378e8));
                }
            }
            f9 = fM35508C;
            i8 = a.f1651c[dVarM35509D.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    throw new C2280l();
                }
                i13 = a.f1650b[eVarM35511F.ordinal()];
                if (i13 != 1) {
                    if (cVarM35534x == C7720e.c.CENTER) {
                        fM2430n = 0.0f;
                    } else {
                        fM2430n = m1863a().m2430n();
                    }
                    fM35507B = fM2430n + fM2378e7;
                } else if (i13 != 2) {
                    if (cVarM35534x == C7720e.c.CENTER) {
                        fM2424h = m1863a().m2422f();
                    } else {
                        fM2424h = m1863a().m2424h();
                    }
                    fM35507B = fM2424h - (this.f1643b.m35507B() + fM2378e7);
                } else {
                    if (i13 == 3) {
                        throw new C2280l();
                    }
                    fM35507B = ((m1863a().m2422f() / 2.0f) - (this.f1643b.m35507B() / 2.0f)) + c0487f.m2378e(this.f1643b.m35496e());
                }
                f22 = fM35507B;
                z10 = false;
                while (true) {
                    f23 = 0.0f;
                    while (r8.hasNext()) {
                        if (c7721f3.m35542a() != C7720e.b.NONE) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (Float.isNaN(c7721f3.m35546e())) {
                            fM2378e2 = fM2378e5;
                        } else {
                            fM2378e2 = C0487f.f2093a.m2378e(c7721f3.m35546e());
                        }
                        if (z11) {
                            aVar2 = C7720e.a.LEFT_TO_RIGHT;
                            if (aVarM35526p == aVar2) {
                                fM2377d2 = f9 + f23;
                            } else {
                                fM2377d2 = f9 - (fM2378e2 - f23);
                            }
                            f24 = f9;
                            f25 = f26;
                            canvas3 = canvas;
                            m1827c(canvas3, fM2377d2, f22 + fM2374a, c7721f3, this.f1643b);
                            if (aVarM35526p == aVar2) {
                                fM2377d2 += fM2378e2;
                            }
                        } else {
                            canvas3 = canvas;
                            f24 = f9;
                            f25 = f26;
                            fM2377d2 = f24;
                        }
                        strM35547f2 = c7721f3.m35547f();
                        if (strM35547f2 != null) {
                            if (!z11) {
                                if (z10) {
                                    fM2377d2 = f24;
                                }
                            } else if (z10) {
                                fM2377d2 = f24;
                            }
                            if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                                fM2377d2 -= C0487f.f2093a.m2377d(this.f1644c, strM35547f2);
                            }
                            if (z10) {
                                m1828d(canvas3, fM2377d2, f22 + fM2384k, strM35547f2);
                            } else {
                                f22 += fM2384k + fM2385m;
                                m1828d(canvas3, fM2377d2, f22 + fM2384k, strM35547f2);
                            }
                            f22 += fM2384k + fM2385m;
                            f26 = f25;
                            f9 = f24;
                        } else {
                            f23 += fM2378e2 + f25;
                            f26 = f25;
                            f9 = f24;
                            z10 = true;
                        }
                    }
                    return;
                }
            }
            f10 = f9;
            listM35525o = this.f1643b.m35525o();
            listM35524n = this.f1643b.m35524n();
            listM35523m = this.f1643b.m35523m();
            i9 = a.f1650b[eVarM35511F.ordinal()];
            if (i9 != 1) {
                if (i9 != 2) {
                    fM2378e7 = (m1863a().m2422f() - fM2378e7) - this.f1643b.m35507B();
                } else {
                    if (i9 == 3) {
                        throw new C2280l();
                    }
                    fM2378e7 += (m1863a().m2422f() - this.f1643b.m35507B()) / 2.0f;
                }
            }
            size = listM35527q.size();
            i10 = 0;
            i11 = 0;
            f11 = f10;
            while (i11 < size) {
                c7721f = (C7721f) listM35527q.get(i11);
                list = listM35524n;
                int i17 = size;
                if (c7721f.m35542a() != C7720e.b.NONE) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (Float.isNaN(c7721f.m35546e())) {
                    fM2378e = fM2378e5;
                } else {
                    fM2378e = C0487f.f2093a.m2378e(c7721f.m35546e());
                }
                if (i11 < listM35523m.size()) {
                    fM2378e7 += fM2384k + fM2385m;
                    f11 = f10;
                }
                if (f11 == f10) {
                    if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                        f21 = ((C0482a) listM35525o.get(i10)).f2066p;
                    } else {
                        f21 = -((C0482a) listM35525o.get(i10)).f2066p;
                    }
                    f11 += f21 / 2.0f;
                    i10++;
                }
                float f28 = f11;
                int i18 = i10;
                f12 = f28;
                if (c7721f.m35547f() == null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z8 != 0) {
                    if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                        f12 -= fM2378e;
                    }
                    f19 = fM2378e;
                    i12 = i11;
                    list2 = listM35523m;
                    c7721f2 = c7721f;
                    list3 = listM35525o;
                    f20 = f12;
                    m1827c(canvas, f20, fM2378e7 + fM2374a, c7721f2, this.f1643b);
                    canvas2 = canvas;
                    if (aVarM35526p == C7720e.a.LEFT_TO_RIGHT) {
                        f12 = f20 + f19;
                    } else {
                        f12 = f20;
                    }
                } else {
                    canvas2 = canvas;
                    list2 = listM35523m;
                    i12 = i11;
                    c7721f2 = c7721f;
                    list3 = listM35525o;
                }
                if (z9) {
                    if (z8) {
                        if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                            f18 = -fM2378e3;
                        } else {
                            f18 = fM2378e3;
                        }
                        f12 += f18;
                    }
                    strM35547f = c7721f2.m35547f();
                    if (strM35547f == null) {
                        strM35547f = "";
                    }
                    if (i12 < list.size()) {
                        list5 = list;
                        fM2377d = ((C0482a) list5.get(i12)).f2066p;
                    } else {
                        list5 = list;
                        fM2377d = C0487f.f2093a.m2377d(this.f1644c, strM35547f);
                    }
                    aVar = C7720e.a.RIGHT_TO_LEFT;
                    if (aVarM35526p == aVar) {
                        f12 -= fM2377d;
                    }
                    list4 = list5;
                    f15 = f12;
                    f16 = fM2377d;
                    m1828d(canvas2, f15, fM2378e7 + fM2384k, strM35547f);
                    if (aVarM35526p == C7720e.a.LEFT_TO_RIGHT) {
                        f15 += f16;
                    }
                    if (aVarM35526p == aVar) {
                        f17 = -fM2378e4;
                    } else {
                        f17 = fM2378e4;
                    }
                    f14 = f15 + f17;
                } else {
                    list4 = list;
                    if (aVarM35526p == C7720e.a.RIGHT_TO_LEFT) {
                        f13 = -f26;
                    } else {
                        f13 = f26;
                    }
                    f14 = f12 + f13;
                }
                i11 = i12 + 1;
                f11 = f14;
                i10 = i18;
                listM35525o = list3;
                size = i17;
                listM35524n = list4;
                listM35523m = list2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m1831g(Paint paint) {
        AbstractC6232n.m31003e(paint, "<set-?>");
        this.f1644c = paint;
    }
}
