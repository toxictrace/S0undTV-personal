package p084J2;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import p447w2.AbstractC7694e;
import p447w2.InterfaceC7713x;

/* JADX INFO: renamed from: J2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1267f implements InterfaceC7713x {

    /* JADX INFO: renamed from: a */
    private static final Set f5058a = new HashSet();

    @Override // p447w2.InterfaceC7713x
    /* JADX INFO: renamed from: a */
    public void mo5454a(String str, Throwable th) {
        if (AbstractC7694e.f33026a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // p447w2.InterfaceC7713x
    /* JADX INFO: renamed from: b */
    public void mo5455b(String str) {
        m5458e(str, null);
    }

    @Override // p447w2.InterfaceC7713x
    /* JADX INFO: renamed from: c */
    public void mo5456c(String str, Throwable th) {
        Set set = f5058a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        set.add(str);
    }

    @Override // p447w2.InterfaceC7713x
    /* JADX INFO: renamed from: d */
    public void mo5457d(String str) {
        mo5456c(str, null);
    }

    /* JADX INFO: renamed from: e */
    public void m5458e(String str, Throwable th) {
        if (AbstractC7694e.f33026a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
