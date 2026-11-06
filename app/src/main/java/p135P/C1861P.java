package p135P;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: renamed from: P.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1861P {

    /* JADX INFO: renamed from: a */
    private final d f8142a;

    /* JADX INFO: renamed from: P.P$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements d {

        /* JADX INFO: renamed from: a */
        private final ScrollFeedbackProvider f8143a;

        b(View view) {
            this.f8143a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // p135P.C1861P.d
        public void onScrollLimit(int i8, int i9, int i10, boolean z8) {
            this.f8143a.onScrollLimit(i8, i9, i10, z8);
        }

        @Override // p135P.C1861P.d
        public void onScrollProgress(int i8, int i9, int i10, int i11) {
            this.f8143a.onScrollProgress(i8, i9, i10, i11);
        }
    }

    /* JADX INFO: renamed from: P.P$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface d {
        void onScrollLimit(int i8, int i9, int i10, boolean z8);

        void onScrollProgress(int i8, int i9, int i10, int i11);
    }

    private C1861P(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f8142a = new b(view);
        } else {
            this.f8142a = new c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1861P m8914a(View view) {
        return new C1861P(view);
    }

    /* JADX INFO: renamed from: b */
    public void m8915b(int i8, int i9, int i10, boolean z8) {
        this.f8142a.onScrollLimit(i8, i9, i10, z8);
    }

    /* JADX INFO: renamed from: c */
    public void m8916c(int i8, int i9, int i10, int i11) {
        this.f8142a.onScrollProgress(i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: P.P$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements d {
        private c() {
        }

        @Override // p135P.C1861P.d
        public void onScrollLimit(int i8, int i9, int i10, boolean z8) {
        }

        @Override // p135P.C1861P.d
        public void onScrollProgress(int i8, int i9, int i10, int i11) {
        }
    }
}
