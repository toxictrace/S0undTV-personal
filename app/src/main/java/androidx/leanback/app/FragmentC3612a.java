package androidx.leanback.app;

import android.app.Fragment;

/* JADX INFO: renamed from: androidx.leanback.app.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentC3612a extends Fragment {

    /* JADX INFO: renamed from: n */
    private C3613b f15924n;

    /* JADX INFO: renamed from: a */
    C3613b m17535a() {
        return this.f15924n;
    }

    /* JADX INFO: renamed from: b */
    void m17536b(C3613b c3613b) {
        this.f15924n = c3613b;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C3613b c3613b = this.f15924n;
        if (c3613b != null) {
            c3613b.m17549f();
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        C3613b c3613b = this.f15924n;
        if (c3613b != null) {
            c3613b.m17555p();
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        C3613b c3613b = this.f15924n;
        if (c3613b != null) {
            c3613b.m17554o();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        C3613b c3613b = this.f15924n;
        if (c3613b != null) {
            c3613b.m17556q();
        }
        super.onStop();
    }
}
