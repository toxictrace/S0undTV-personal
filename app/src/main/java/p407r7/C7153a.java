package p407r7;

import android.os.Looper;
import java.util.List;
import p398q7.AbstractC6996L0;
import p443v7.InterfaceC7648s;

/* JADX INFO: renamed from: r7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7153a implements InterfaceC7648s {
    @Override // p443v7.InterfaceC7648s
    /* JADX INFO: renamed from: a */
    public String mo33777a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // p443v7.InterfaceC7648s
    /* JADX INFO: renamed from: b */
    public AbstractC6996L0 mo33778b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C7158f(AbstractC7160h.m33789a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // p443v7.InterfaceC7648s
    /* JADX INFO: renamed from: c */
    public int mo33779c() {
        return 1073741823;
    }
}
