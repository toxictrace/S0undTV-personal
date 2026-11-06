package p108M;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p054G.AbstractC0595u;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: M.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1592j {

    /* JADX INFO: renamed from: M.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {
        /* JADX INFO: renamed from: a */
        public abstract void mo2772a(int i8);

        /* JADX INFO: renamed from: b */
        public abstract void mo2773b(Typeface typeface);
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m7448a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return AbstractC0595u.m2763b(context, cancellationSignal, bVarArr, 0);
    }

    /* JADX INFO: renamed from: b */
    public static a m7449b(Context context, CancellationSignal cancellationSignal, C1588f c1588f) {
        return AbstractC1587e.m7423e(context, AbstractC1590h.m7437a(new Object[]{c1588f}), cancellationSignal);
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m7450c(Context context, List list, int i8, boolean z8, int i9, Handler handler, c cVar) {
        C1583a c1583a = new C1583a(cVar, AbstractC1593k.m7466b(handler));
        if (!z8) {
            return AbstractC1591i.m7441d(context, list, i8, null, c1583a);
        }
        if (list.size() <= 1) {
            return AbstractC1591i.m7442e(context, (C1588f) list.get(0), c1583a, i8, i9);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    /* JADX INFO: renamed from: M.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final int f6862a;

        /* JADX INFO: renamed from: b */
        private final List f6863b;

        public a(int i8, b[] bVarArr) {
            this.f6862a = i8;
            this.f6863b = Collections.singletonList(bVarArr);
        }

        /* JADX INFO: renamed from: a */
        static a m7451a(int i8, List list) {
            return new a(i8, list);
        }

        /* JADX INFO: renamed from: b */
        static a m7452b(int i8, b[] bVarArr) {
            return new a(i8, bVarArr);
        }

        /* JADX INFO: renamed from: c */
        public b[] m7453c() {
            return (b[]) this.f6863b.get(0);
        }

        /* JADX INFO: renamed from: d */
        public List m7454d() {
            return this.f6863b;
        }

        /* JADX INFO: renamed from: e */
        public int m7455e() {
            return this.f6862a;
        }

        /* JADX INFO: renamed from: f */
        boolean m7456f() {
            return this.f6863b.size() > 1;
        }

        a(int i8, List list) {
            this.f6862a = i8;
            this.f6863b = list;
        }
    }

    /* JADX INFO: renamed from: M.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private final Uri f6864a;

        /* JADX INFO: renamed from: b */
        private final int f6865b;

        /* JADX INFO: renamed from: c */
        private final int f6866c;

        /* JADX INFO: renamed from: d */
        private final boolean f6867d;

        /* JADX INFO: renamed from: e */
        private final String f6868e;

        /* JADX INFO: renamed from: f */
        private final int f6869f;

        public b(Uri uri, int i8, int i9, boolean z8, String str, int i10) {
            this.f6864a = (Uri) AbstractC1770h.m8443g(uri);
            this.f6865b = i8;
            this.f6866c = i9;
            this.f6867d = z8;
            this.f6868e = str;
            this.f6869f = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m7457a() {
            return this.f6869f;
        }

        /* JADX INFO: renamed from: b */
        public String m7458b() {
            if (m7464h()) {
                return this.f6864a.getAuthority();
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public int m7459c() {
            return this.f6865b;
        }

        /* JADX INFO: renamed from: d */
        public Uri m7460d() {
            return this.f6864a;
        }

        /* JADX INFO: renamed from: e */
        public String m7461e() {
            return this.f6868e;
        }

        /* JADX INFO: renamed from: f */
        public int m7462f() {
            return this.f6866c;
        }

        /* JADX INFO: renamed from: g */
        public boolean m7463g() {
            return this.f6867d;
        }

        /* JADX INFO: renamed from: h */
        public boolean m7464h() {
            return Objects.equals(this.f6864a.getScheme(), "systemfont");
        }

        public b(String str, String str2) {
            this.f6864a = new Uri.Builder().scheme("systemfont").authority(str).build();
            this.f6865b = 0;
            this.f6866c = 400;
            this.f6867d = false;
            this.f6868e = str2;
            this.f6869f = 0;
        }
    }
}
