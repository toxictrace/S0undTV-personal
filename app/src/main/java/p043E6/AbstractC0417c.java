package p043E6;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.WindowManager;
import com.s0und.s0undtv.AbstractC5844p;
import java.lang.ref.WeakReference;
import p034D6.C0358h;
import p115M6.AbstractC1639b0;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: E6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0417c {

    /* JADX INFO: renamed from: i */
    public static final a f1747i = new a(null);

    /* JADX INFO: renamed from: a */
    public View f1748a;

    /* JADX INFO: renamed from: b */
    public WeakReference f1749b;

    /* JADX INFO: renamed from: c */
    public C0358h f1750c;

    /* JADX INFO: renamed from: d */
    public C0428n f1751d;

    /* JADX INFO: renamed from: e */
    private int f1752e = -1;

    /* JADX INFO: renamed from: f */
    public String f1753f;

    /* JADX INFO: renamed from: g */
    public WindowManager f1754g;

    /* JADX INFO: renamed from: h */
    public WindowManager.LayoutParams f1755h;

    /* JADX INFO: renamed from: E6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1915a() {
        new b(m1922h().m1940a()).start();
    }

    /* JADX INFO: renamed from: b */
    public final SpannableStringBuilder m1916b(String str) {
        String string;
        AbstractC6232n.m31003e(str, "message");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            int iM7697j = new C1635Z((Context) m1920f().get()).m7697j(AbstractC1641d.p.BRIGHT);
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(iM7697j), 0, spannableStringBuilder.length(), 33);
            Context context = (Context) m1920f().get();
            if (context == null || (string = context.getString(AbstractC5844p.f26060S)) == null) {
                string = "";
            }
            SpannableString spannableString = new SpannableString(" " + string);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#ffffff")), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            return spannableStringBuilder;
        } catch (Exception e9) {
            e9.printStackTrace();
            return spannableStringBuilder;
        }
    }

    /* JADX INFO: renamed from: c */
    public final WindowManager.LayoutParams m1917c() {
        WindowManager.LayoutParams layoutParams = this.f1755h;
        if (layoutParams != null) {
            return layoutParams;
        }
        AbstractC6232n.m31013o("params");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final WindowManager m1918d() {
        WindowManager windowManager = this.f1754g;
        if (windowManager != null) {
            return windowManager;
        }
        AbstractC6232n.m31013o("_WindowManager");
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final C0358h m1919e() {
        C0358h c0358h = this.f1750c;
        if (c0358h != null) {
            return c0358h;
        }
        AbstractC6232n.m31013o("_channelInfo");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final WeakReference m1920f() {
        WeakReference weakReference = this.f1749b;
        if (weakReference != null) {
            return weakReference;
        }
        AbstractC6232n.m31013o("_context");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final String m1921g() {
        String str = this.f1753f;
        if (str != null) {
            return str;
        }
        AbstractC6232n.m31013o("_message");
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final C0428n m1922h() {
        C0428n c0428n = this.f1751d;
        if (c0428n != null) {
            return c0428n;
        }
        AbstractC6232n.m31013o("_settings");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final View m1923i() {
        View view = this.f1748a;
        if (view != null) {
            return view;
        }
        AbstractC6232n.m31013o("_view");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m1924j() {
        try {
            int iM7723d = AbstractC1639b0.m7723d(30, (Context) m1920f().get());
            m1925k(new WindowManager.LayoutParams(-2, -2, 2038, 8, -3));
            int iM1939d = m1922h().m1939d();
            if (iM1939d == EnumC0415a.FADE_IN.ordinal()) {
                m1917c().windowAnimations = R.style.Animation.Toast;
            } else if (iM1939d == EnumC0415a.ZOOM_IN.ordinal()) {
                m1917c().windowAnimations = R.style.Animation.Dialog;
            } else if (iM1939d == EnumC0415a.SLIDE_IN.ordinal()) {
                m1917c().windowAnimations = R.style.Animation.Translucent;
            } else if (iM1939d == EnumC0415a.SLIDE_UP.ordinal()) {
                m1917c().windowAnimations = R.style.Animation.InputMethod;
            }
            switch (m1922h().m1941b()) {
                case 0:
                    m1917c().gravity = 8388659;
                    m1917c().x = iM7723d;
                    m1917c().y = iM7723d;
                    break;
                case 1:
                    m1917c().gravity = 48;
                    m1917c().x = 0;
                    m1917c().y = iM7723d;
                    break;
                case 2:
                    m1917c().gravity = 8388661;
                    m1917c().x = iM7723d;
                    m1917c().y = iM7723d;
                    break;
                case 3:
                    m1917c().gravity = 17;
                    m1917c().x = 0;
                    m1917c().y = 0;
                    break;
                case 4:
                    m1917c().gravity = 8388691;
                    m1917c().x = iM7723d;
                    m1917c().y = iM7723d;
                    break;
                case 5:
                    m1917c().gravity = 80;
                    m1917c().x = 0;
                    m1917c().y = iM7723d;
                    break;
                case 6:
                    m1917c().gravity = 8388693;
                    m1917c().x = iM7723d;
                    m1917c().y = iM7723d;
                    break;
            }
            Context context = (Context) m1920f().get();
            Object systemService = context != null ? context.getSystemService("window") : null;
            AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            m1926l((WindowManager) systemService);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1925k(WindowManager.LayoutParams layoutParams) {
        AbstractC6232n.m31003e(layoutParams, "<set-?>");
        this.f1755h = layoutParams;
    }

    /* JADX INFO: renamed from: l */
    public final void m1926l(WindowManager windowManager) {
        AbstractC6232n.m31003e(windowManager, "<set-?>");
        this.f1754g = windowManager;
    }

    /* JADX INFO: renamed from: m */
    public final void m1927m(C0358h c0358h) {
        AbstractC6232n.m31003e(c0358h, "<set-?>");
        this.f1750c = c0358h;
    }

    /* JADX INFO: renamed from: n */
    public final void m1928n(WeakReference weakReference) {
        AbstractC6232n.m31003e(weakReference, "<set-?>");
        this.f1749b = weakReference;
    }

    /* JADX INFO: renamed from: o */
    public final void m1929o(String str) {
        AbstractC6232n.m31003e(str, "<set-?>");
        this.f1753f = str;
    }

    /* JADX INFO: renamed from: p */
    public final void m1930p(int i8) {
        this.f1752e = i8;
    }

    /* JADX INFO: renamed from: q */
    public final void m1931q(C0428n c0428n) {
        AbstractC6232n.m31003e(c0428n, "<set-?>");
        this.f1751d = c0428n;
    }

    /* JADX INFO: renamed from: r */
    public final void m1932r(View view) {
        AbstractC6232n.m31003e(view, "<set-?>");
        this.f1748a = view;
    }

    /* JADX INFO: renamed from: s */
    public final void m1933s() {
        m1918d().addView(m1923i(), m1917c());
    }

    /* JADX INFO: renamed from: E6.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends CountDownTimer {
        b(long j8) {
            super(j8, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            AbstractC0417c.this.m1918d().removeView(AbstractC0417c.this.m1923i());
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j8) {
        }
    }
}
