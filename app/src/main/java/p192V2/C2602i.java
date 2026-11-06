package p192V2;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: renamed from: V2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2602i {

    /* JADX INFO: renamed from: a */
    private final int f11027a;

    /* JADX INFO: renamed from: b */
    private final int f11028b;

    /* JADX INFO: renamed from: c */
    private final Context f11029c;

    /* JADX INFO: renamed from: d */
    private final int f11030d;

    /* JADX INFO: renamed from: V2.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: i */
        static final int f11031i;

        /* JADX INFO: renamed from: a */
        final Context f11032a;

        /* JADX INFO: renamed from: b */
        ActivityManager f11033b;

        /* JADX INFO: renamed from: c */
        c f11034c;

        /* JADX INFO: renamed from: e */
        float f11036e;

        /* JADX INFO: renamed from: d */
        float f11035d = 2.0f;

        /* JADX INFO: renamed from: f */
        float f11037f = 0.4f;

        /* JADX INFO: renamed from: g */
        float f11038g = 0.33f;

        /* JADX INFO: renamed from: h */
        int f11039h = 4194304;

        static {
            f11031i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f11036e = f11031i;
            this.f11032a = context;
            this.f11033b = (ActivityManager) context.getSystemService("activity");
            this.f11034c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !C2602i.m12285e(this.f11033b)) {
                return;
            }
            this.f11036e = 0.0f;
        }

        /* JADX INFO: renamed from: a */
        public C2602i m12290a() {
            return new C2602i(this);
        }
    }

    /* JADX INFO: renamed from: V2.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements c {

        /* JADX INFO: renamed from: a */
        private final DisplayMetrics f11040a;

        b(DisplayMetrics displayMetrics) {
            this.f11040a = displayMetrics;
        }

        @Override // p192V2.C2602i.c
        /* JADX INFO: renamed from: a */
        public int mo12291a() {
            return this.f11040a.heightPixels;
        }

        @Override // p192V2.C2602i.c
        /* JADX INFO: renamed from: b */
        public int mo12292b() {
            return this.f11040a.widthPixels;
        }
    }

    /* JADX INFO: renamed from: V2.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface c {
        /* JADX INFO: renamed from: a */
        int mo12291a();

        /* JADX INFO: renamed from: b */
        int mo12292b();
    }

    C2602i(a aVar) {
        this.f11029c = aVar.f11032a;
        int i8 = m12285e(aVar.f11033b) ? aVar.f11039h / 2 : aVar.f11039h;
        this.f11030d = i8;
        int iM12284c = m12284c(aVar.f11033b, aVar.f11037f, aVar.f11038g);
        float fMo12292b = aVar.f11034c.mo12292b() * aVar.f11034c.mo12291a() * 4;
        int iRound = Math.round(aVar.f11036e * fMo12292b);
        int iRound2 = Math.round(fMo12292b * aVar.f11035d);
        int i9 = iM12284c - i8;
        int i10 = iRound2 + iRound;
        if (i10 <= i9) {
            this.f11028b = iRound2;
            this.f11027a = iRound;
        } else {
            float f9 = i9;
            float f10 = aVar.f11036e;
            float f11 = aVar.f11035d;
            float f12 = f9 / (f10 + f11);
            this.f11028b = Math.round(f11 * f12);
            this.f11027a = Math.round(f12 * aVar.f11036e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m12286f(this.f11028b));
            sb.append(", pool size: ");
            sb.append(m12286f(this.f11027a));
            sb.append(", byte array size: ");
            sb.append(m12286f(i8));
            sb.append(", memory class limited? ");
            sb.append(i10 > iM12284c);
            sb.append(", max size: ");
            sb.append(m12286f(iM12284c));
            sb.append(", memoryClass: ");
            sb.append(aVar.f11033b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m12285e(aVar.f11033b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m12284c(ActivityManager activityManager, float f9, float f10) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (m12285e(activityManager)) {
            f9 = f10;
        }
        return Math.round(memoryClass * f9);
    }

    /* JADX INFO: renamed from: e */
    static boolean m12285e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    /* JADX INFO: renamed from: f */
    private String m12286f(int i8) {
        return Formatter.formatFileSize(this.f11029c, i8);
    }

    /* JADX INFO: renamed from: a */
    public int m12287a() {
        return this.f11030d;
    }

    /* JADX INFO: renamed from: b */
    public int m12288b() {
        return this.f11027a;
    }

    /* JADX INFO: renamed from: d */
    public int m12289d() {
        return this.f11028b;
    }
}
