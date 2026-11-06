package p320i2;

import android.util.Log;

/* JADX INFO: renamed from: i2.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6340v {

    /* JADX INFO: renamed from: a */
    private static final Object f28171a = new Object();

    /* JADX INFO: renamed from: b */
    private static volatile AbstractC6340v f28172b = null;

    /* JADX INFO: renamed from: c */
    private static final int f28173c = 20;

    /* JADX INFO: renamed from: i2.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends AbstractC6340v {

        /* JADX INFO: renamed from: d */
        private final int f28174d;

        public a(int i8) {
            super(i8);
            this.f28174d = i8;
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: a */
        public void mo31332a(String str, String str2) {
            if (this.f28174d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: b */
        public void mo31333b(String str, String str2, Throwable th) {
            if (this.f28174d <= 3) {
                Log.d(str, str2, th);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: c */
        public void mo31334c(String str, String str2) {
            if (this.f28174d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: d */
        public void mo31335d(String str, String str2, Throwable th) {
            if (this.f28174d <= 6) {
                Log.e(str, str2, th);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: f */
        public void mo31336f(String str, String str2) {
            if (this.f28174d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: g */
        public void mo31337g(String str, String str2, Throwable th) {
            if (this.f28174d <= 4) {
                Log.i(str, str2, th);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: j */
        public void mo31338j(String str, String str2) {
            if (this.f28174d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: k */
        public void mo31339k(String str, String str2) {
            if (this.f28174d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // p320i2.AbstractC6340v
        /* JADX INFO: renamed from: l */
        public void mo31340l(String str, String str2, Throwable th) {
            if (this.f28174d <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public AbstractC6340v(int i8) {
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC6340v m31329e() {
        AbstractC6340v abstractC6340v;
        synchronized (f28171a) {
            try {
                if (f28172b == null) {
                    f28172b = new a(3);
                }
                abstractC6340v = f28172b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC6340v;
    }

    /* JADX INFO: renamed from: h */
    public static void m31330h(AbstractC6340v abstractC6340v) {
        synchronized (f28171a) {
            try {
                if (f28172b == null) {
                    f28172b = abstractC6340v;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m31331i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i8 = f28173c;
        if (length >= i8) {
            sb.append(str.substring(0, i8));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo31332a(String str, String str2);

    /* JADX INFO: renamed from: b */
    public abstract void mo31333b(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: c */
    public abstract void mo31334c(String str, String str2);

    /* JADX INFO: renamed from: d */
    public abstract void mo31335d(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: f */
    public abstract void mo31336f(String str, String str2);

    /* JADX INFO: renamed from: g */
    public abstract void mo31337g(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: j */
    public abstract void mo31338j(String str, String str2);

    /* JADX INFO: renamed from: k */
    public abstract void mo31339k(String str, String str2);

    /* JADX INFO: renamed from: l */
    public abstract void mo31340l(String str, String str2, Throwable th);
}
