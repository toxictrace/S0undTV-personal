package p115M6;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.C4032f;
import com.s0und.s0undtv.AbstractC5840l;
import com.s0und.s0undtv.AbstractC5845q;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: M6.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1635Z {

    /* JADX INFO: renamed from: a */
    private Context f7021a;

    /* JADX INFO: renamed from: M6.Z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f7022a;

        static {
            int[] iArr = new int[AbstractC1641d.p.values().length];
            f7022a = iArr;
            try {
                iArr[AbstractC1641d.p.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7022a[AbstractC1641d.p.BRIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7022a[AbstractC1641d.p.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7022a[AbstractC1641d.p.MAIN_BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C1635Z(Context context) {
        this.f7021a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m7688a(Activity activity) {
        SharedPreferences sharedPreferencesM20542c;
        int i8 = AbstractC1640c.f7064N;
        if ((i8 == 8 || i8 == 9) && (sharedPreferencesM20542c = C4032f.m20542c(activity.getApplicationContext())) != null) {
            int i9 = Integer.parseInt(sharedPreferencesM20542c.getString("prefs_accent_color", "0"));
            if (AbstractC1640c.f7064N == 8) {
                switch (i9) {
                    case 0:
                        activity.getTheme().applyStyle(AbstractC5845q.f26222g0, true);
                        break;
                    case 1:
                        activity.getTheme().applyStyle(AbstractC5845q.f26212b0, true);
                        break;
                    case 2:
                        activity.getTheme().applyStyle(AbstractC5845q.f26220f0, true);
                        break;
                    case 3:
                        activity.getTheme().applyStyle(AbstractC5845q.f26214c0, true);
                        break;
                    case 4:
                        activity.getTheme().applyStyle(AbstractC5845q.f26218e0, true);
                        break;
                    case 5:
                        activity.getTheme().applyStyle(AbstractC5845q.f26216d0, true);
                        break;
                    case 6:
                        activity.getTheme().applyStyle(AbstractC5845q.f26224h0, true);
                        break;
                }
            }
            if (AbstractC1640c.f7064N == 9) {
                switch (i9) {
                    case 0:
                        activity.getTheme().applyStyle(AbstractC5845q.f26236n0, true);
                        break;
                    case 1:
                        activity.getTheme().applyStyle(AbstractC5845q.f26226i0, true);
                        break;
                    case 2:
                        activity.getTheme().applyStyle(AbstractC5845q.f26234m0, true);
                        break;
                    case 3:
                        activity.getTheme().applyStyle(AbstractC5845q.f26228j0, true);
                        break;
                    case 4:
                        activity.getTheme().applyStyle(AbstractC5845q.f26232l0, true);
                        break;
                    case 5:
                        activity.getTheme().applyStyle(AbstractC5845q.f26230k0, true);
                        break;
                    case 6:
                        activity.getTheme().applyStyle(AbstractC5845q.f26238o0, true);
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7689b(Activity activity) {
        SharedPreferences sharedPreferencesM20542c;
        int i8 = AbstractC1640c.f7064N;
        if ((i8 == 8 || i8 == 9) && (sharedPreferencesM20542c = C4032f.m20542c(activity.getApplicationContext())) != null) {
            int i9 = Integer.parseInt(sharedPreferencesM20542c.getString("prefs_accent_color", "0"));
            if (AbstractC1640c.f7064N == 8) {
                switch (i9) {
                    case 0:
                        activity.getTheme().applyStyle(AbstractC5845q.f26183A, true);
                        break;
                    case 1:
                        activity.getTheme().applyStyle(AbstractC5845q.f26245v, true);
                        break;
                    case 2:
                        activity.getTheme().applyStyle(AbstractC5845q.f26249z, true);
                        break;
                    case 3:
                        activity.getTheme().applyStyle(AbstractC5845q.f26246w, true);
                        break;
                    case 4:
                        activity.getTheme().applyStyle(AbstractC5845q.f26248y, true);
                        break;
                    case 5:
                        activity.getTheme().applyStyle(AbstractC5845q.f26247x, true);
                        break;
                    case 6:
                        activity.getTheme().applyStyle(AbstractC5845q.f26184B, true);
                        break;
                }
            }
            if (AbstractC1640c.f7064N == 9) {
                switch (i9) {
                    case 0:
                        activity.getTheme().applyStyle(AbstractC5845q.f26193K, true);
                        break;
                    case 1:
                        activity.getTheme().applyStyle(AbstractC5845q.f26188F, true);
                        break;
                    case 2:
                        activity.getTheme().applyStyle(AbstractC5845q.f26192J, true);
                        break;
                    case 3:
                        activity.getTheme().applyStyle(AbstractC5845q.f26189G, true);
                        break;
                    case 4:
                        activity.getTheme().applyStyle(AbstractC5845q.f26191I, true);
                        break;
                    case 5:
                        activity.getTheme().applyStyle(AbstractC5845q.f26190H, true);
                        break;
                    case 6:
                        activity.getTheme().applyStyle(AbstractC5845q.f26194L, true);
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private int m7690c() {
        switch (AbstractC1640c.f7064N) {
            case 0:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25694W);
            case 1:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25725v);
            case 2:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25690S);
            case 3:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25673B);
            case 4:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25686O);
            case 5:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25682K);
            case 6:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25699a0);
            case 7:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25677F);
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return m7696g();
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m7691d() {
        switch (AbstractC1640c.f7064N) {
            case 0:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25695X);
            case 1:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25726w);
            case 2:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25691T);
            case 3:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25674C);
            case 4:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25687P);
            case 5:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25683L);
            case 6:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25701b0);
            case 7:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25678G);
            case 8:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25728y);
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25680I);
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    private int m7692e() {
        switch (AbstractC1640c.f7064N) {
            case 0:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25696Y);
            case 1:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25727x);
            case 2:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25692U);
            case 3:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25675D);
            case 4:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25688Q);
            case 5:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25684M);
            case 6:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25703c0);
            case 7:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25679H);
            case 8:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25729z);
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25680I);
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    private int m7693f() {
        switch (AbstractC1640c.f7064N) {
            case 0:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25693V);
            case 1:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25724u);
            case 2:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25689R);
            case 3:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25672A);
            case 4:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25685N);
            case 5:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25681J);
            case 6:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25697Z);
            case 7:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25676E);
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return m7696g();
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m7694h() {
        switch (AbstractC1640c.f7064N) {
            case 0:
                return AbstractC5845q.f26198P;
            case 1:
                return AbstractC5845q.f26243t;
            case 2:
                return AbstractC5845q.f26197O;
            case 3:
                return AbstractC5845q.f26185C;
            case 4:
                return AbstractC5845q.f26196N;
            case 5:
                return AbstractC5845q.f26195M;
            case 6:
                return AbstractC5845q.f26199Q;
            case 7:
                return AbstractC5845q.f26186D;
            case 8:
                return AbstractC5845q.f26244u;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return AbstractC5845q.f26187E;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m7695i() {
        switch (AbstractC1640c.f7064N) {
            case 0:
                return AbstractC5845q.f26225i;
            case 1:
                return AbstractC5845q.f26209a;
            case 2:
                return AbstractC5845q.f26223h;
            case 3:
                return AbstractC5845q.f26213c;
            case 4:
                return AbstractC5845q.f26221g;
            case 5:
                return AbstractC5845q.f26219f;
            case 6:
                return AbstractC5845q.f26227j;
            case 7:
                return AbstractC5845q.f26215d;
            case 8:
                return AbstractC5845q.f26211b;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return AbstractC5845q.f26217e;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m7696g() {
        switch (AbstractC1640c.f7065O) {
            case 0:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25694W);
            case 1:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25725v);
            case 2:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25720q);
            case 3:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25673B);
            case 4:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25722s);
            case 5:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25682K);
            case 6:
                return this.f7021a.getResources().getColor(AbstractC5840l.f25721r);
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    public int m7697j(AbstractC1641d.p pVar) {
        int i8 = a.f7022a[pVar.ordinal()];
        if (i8 == 1) {
            return m7693f();
        }
        if (i8 == 2) {
            return m7690c();
        }
        if (i8 == 3) {
            return m7691d();
        }
        if (i8 != 4) {
            return 0;
        }
        return m7692e();
    }
}
