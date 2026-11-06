package p385p3;

import android.os.Handler;
import p394q3.InterfaceC6948b;

/* JADX INFO: renamed from: p3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6863a implements InterfaceC6948b {

    /* JADX INFO: renamed from: a */
    private final Handler f29827a = new Handler();

    @Override // p394q3.InterfaceC6948b
    /* JADX INFO: renamed from: a */
    public void mo32730a(Runnable runnable) {
        this.f29827a.post(runnable);
    }
}
