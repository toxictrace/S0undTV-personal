package p476z4;

import android.content.Context;
import android.graphics.Color;
import p032D4.AbstractC0341b;
import p054G.AbstractC0577c;
import p395q4.AbstractC6951a;
import p458x4.AbstractC7778a;

/* JADX INFO: renamed from: z4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C8001a {

    /* JADX INFO: renamed from: f */
    private static final int f35447f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    private final boolean f35448a;

    /* JADX INFO: renamed from: b */
    private final int f35449b;

    /* JADX INFO: renamed from: c */
    private final int f35450c;

    /* JADX INFO: renamed from: d */
    private final int f35451d;

    /* JADX INFO: renamed from: e */
    private final float f35452e;

    public C8001a(Context context) {
        this(AbstractC0341b.m1388c(context, AbstractC6951a.f30078i, false), AbstractC7778a.m36082b(context, AbstractC6951a.f30077h, 0), AbstractC7778a.m36082b(context, AbstractC6951a.f30076g, 0), AbstractC7778a.m36082b(context, AbstractC6951a.f30074e, 0), context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: e */
    private boolean m37511e(int i8) {
        return AbstractC0577c.m2717p(i8, 255) == this.f35451d;
    }

    /* JADX INFO: renamed from: a */
    public float m37512a(float f9) {
        float f10 = this.f35452e;
        if (f10 <= 0.0f || f9 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f9 / f10)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public int m37513b(int i8, float f9) {
        int i9;
        float fM37512a = m37512a(f9);
        int iAlpha = Color.alpha(i8);
        int iM36090j = AbstractC7778a.m36090j(AbstractC0577c.m2717p(i8, 255), this.f35449b, fM37512a);
        if (fM37512a > 0.0f && (i9 = this.f35450c) != 0) {
            iM36090j = AbstractC7778a.m36089i(iM36090j, AbstractC0577c.m2717p(i9, f35447f));
        }
        return AbstractC0577c.m2717p(iM36090j, iAlpha);
    }

    /* JADX INFO: renamed from: c */
    public int m37514c(int i8, float f9) {
        return (this.f35448a && m37511e(i8)) ? m37513b(i8, f9) : i8;
    }

    /* JADX INFO: renamed from: d */
    public boolean m37515d() {
        return this.f35448a;
    }

    public C8001a(boolean z8, int i8, int i9, int i10, float f9) {
        this.f35448a = z8;
        this.f35449b = i8;
        this.f35450c = i9;
        this.f35451d = i10;
        this.f35452e = f9;
    }
}
