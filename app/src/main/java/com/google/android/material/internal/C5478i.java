package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import p032D4.AbstractC0346g;
import p032D4.C0344e;

/* JADX INFO: renamed from: com.google.android.material.internal.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5478i {

    /* JADX INFO: renamed from: c */
    private float f23749c;

    /* JADX INFO: renamed from: d */
    private float f23750d;

    /* JADX INFO: renamed from: g */
    private C0344e f23753g;

    /* JADX INFO: renamed from: a */
    private final TextPaint f23747a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    private final AbstractC0346g f23748b = new a();

    /* JADX INFO: renamed from: e */
    private boolean f23751e = true;

    /* JADX INFO: renamed from: f */
    private WeakReference f23752f = new WeakReference(null);

    /* JADX INFO: renamed from: com.google.android.material.internal.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC0346g {
        a() {
        }

        @Override // p032D4.AbstractC0346g
        /* JADX INFO: renamed from: a */
        public void mo1382a(int i8) {
            C5478i.this.f23751e = true;
            b bVar = (b) C5478i.this.f23752f.get();
            if (bVar != null) {
                bVar.mo26779a();
            }
        }

        @Override // p032D4.AbstractC0346g
        /* JADX INFO: renamed from: b */
        public void mo1383b(Typeface typeface, boolean z8) {
            if (z8) {
                return;
            }
            C5478i.this.f23751e = true;
            b bVar = (b) C5478i.this.f23752f.get();
            if (bVar != null) {
                bVar.mo26779a();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo26779a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C5478i(b bVar) {
        m27222i(bVar);
    }

    /* JADX INFO: renamed from: c */
    private float m27216c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f23747a.getFontMetrics().ascent);
    }

    /* JADX INFO: renamed from: d */
    private float m27217d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f23747a.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: h */
    private void m27218h(String str) {
        this.f23749c = m27217d(str);
        this.f23750d = m27216c(str);
        this.f23751e = false;
    }

    /* JADX INFO: renamed from: e */
    public C0344e m27219e() {
        return this.f23753g;
    }

    /* JADX INFO: renamed from: f */
    public TextPaint m27220f() {
        return this.f23747a;
    }

    /* JADX INFO: renamed from: g */
    public float m27221g(String str) {
        if (!this.f23751e) {
            return this.f23749c;
        }
        m27218h(str);
        return this.f23749c;
    }

    /* JADX INFO: renamed from: i */
    public void m27222i(b bVar) {
        this.f23752f = new WeakReference(bVar);
    }

    /* JADX INFO: renamed from: j */
    public void m27223j(C0344e c0344e, Context context) {
        if (this.f23753g != c0344e) {
            this.f23753g = c0344e;
            if (c0344e != null) {
                c0344e.m1425s(context, this.f23747a, this.f23748b);
                b bVar = (b) this.f23752f.get();
                if (bVar != null) {
                    this.f23747a.drawableState = bVar.getState();
                }
                c0344e.m1424r(context, this.f23747a, this.f23748b);
                this.f23751e = true;
            }
            b bVar2 = (b) this.f23752f.get();
            if (bVar2 != null) {
                bVar2.mo26779a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m27224k(boolean z8) {
        this.f23751e = z8;
    }

    /* JADX INFO: renamed from: l */
    public void m27225l(Context context) {
        this.f23753g.m1424r(context, this.f23747a, this.f23748b);
    }
}
