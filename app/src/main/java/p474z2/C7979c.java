package p474z2;

import android.graphics.Color;
import android.graphics.Matrix;
import p048F2.AbstractC0474b;
import p066H2.C0911j;
import p084J2.C1265d;
import p093K2.C1388b;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7979c implements AbstractC7977a.b {

    /* JADX INFO: renamed from: a */
    private final AbstractC0474b f35364a;

    /* JADX INFO: renamed from: b */
    private final AbstractC7977a.b f35365b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7977a f35366c;

    /* JADX INFO: renamed from: d */
    private final C7980d f35367d;

    /* JADX INFO: renamed from: e */
    private final C7980d f35368e;

    /* JADX INFO: renamed from: f */
    private final C7980d f35369f;

    /* JADX INFO: renamed from: g */
    private final C7980d f35370g;

    /* JADX INFO: renamed from: h */
    private Matrix f35371h;

    /* JADX INFO: renamed from: z2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C1389c {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1389c f35372d;

        a(C1389c c1389c) {
            this.f35372d = c1389c;
        }

        @Override // p093K2.C1389c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo6330a(C1388b c1388b) {
            Float f9 = (Float) this.f35372d.mo6330a(c1388b);
            if (f9 == null) {
                return null;
            }
            return Float.valueOf(f9.floatValue() * 2.55f);
        }
    }

    public C7979c(AbstractC7977a.b bVar, AbstractC0474b abstractC0474b, C0911j c0911j) {
        this.f35365b = bVar;
        this.f35364a = abstractC0474b;
        AbstractC7977a abstractC7977aMo1297a = c0911j.m4002a().mo1297a();
        this.f35366c = abstractC7977aMo1297a;
        abstractC7977aMo1297a.m37424a(this);
        abstractC0474b.m2280k(abstractC7977aMo1297a);
        C7980d c7980dMo1297a = c0911j.m4005d().mo1297a();
        this.f35367d = c7980dMo1297a;
        c7980dMo1297a.m37424a(this);
        abstractC0474b.m2280k(c7980dMo1297a);
        C7980d c7980dMo1297a2 = c0911j.m4003b().mo1297a();
        this.f35368e = c7980dMo1297a2;
        c7980dMo1297a2.m37424a(this);
        abstractC0474b.m2280k(c7980dMo1297a2);
        C7980d c7980dMo1297a3 = c0911j.m4004c().mo1297a();
        this.f35369f = c7980dMo1297a3;
        c7980dMo1297a3.m37424a(this);
        abstractC0474b.m2280k(c7980dMo1297a3);
        C7980d c7980dMo1297a4 = c0911j.m4006e().mo1297a();
        this.f35370g = c7980dMo1297a4;
        c7980dMo1297a4.m37424a(this);
        abstractC0474b.m2280k(c7980dMo1297a4);
    }

    @Override // p474z2.AbstractC7977a.b
    /* JADX INFO: renamed from: a */
    public void mo2248a() {
        this.f35365b.mo2248a();
    }

    /* JADX INFO: renamed from: b */
    public C1265d m37448b(Matrix matrix, int i8) {
        float fM37455r = this.f35368e.m37455r() * 0.017453292f;
        float fFloatValue = ((Float) this.f35369f.mo37430h()).floatValue();
        double d9 = fM37455r;
        float fSin = ((float) Math.sin(d9)) * fFloatValue;
        float fCos = ((float) Math.cos(d9 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.f35370g.mo37430h()).floatValue();
        int iIntValue = ((Integer) this.f35366c.mo37430h()).intValue();
        C1265d c1265d = new C1265d(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((((Float) this.f35367d.mo37430h()).floatValue() * i8) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        c1265d.m5450k(matrix);
        if (this.f35371h == null) {
            this.f35371h = new Matrix();
        }
        this.f35364a.f1953x.m37487i().invert(this.f35371h);
        c1265d.m5450k(this.f35371h);
        return c1265d;
    }

    /* JADX INFO: renamed from: c */
    public void m37449c(C1389c c1389c) {
        this.f35366c.m37437o(c1389c);
    }

    /* JADX INFO: renamed from: d */
    public void m37450d(C1389c c1389c) {
        this.f35368e.m37437o(c1389c);
    }

    /* JADX INFO: renamed from: e */
    public void m37451e(C1389c c1389c) {
        this.f35369f.m37437o(c1389c);
    }

    /* JADX INFO: renamed from: f */
    public void m37452f(C1389c c1389c) {
        if (c1389c == null) {
            this.f35367d.m37437o(null);
        } else {
            this.f35367d.m37437o(new a(c1389c));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m37453g(C1389c c1389c) {
        this.f35370g.m37437o(c1389c);
    }
}
