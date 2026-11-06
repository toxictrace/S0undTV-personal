package p306g8;

import android.os.Looper;
import p296f8.C6137c;
import p296f8.HandlerC6140f;
import p296f8.InterfaceC6142h;
import p296f8.InterfaceC6146l;

/* JADX INFO: renamed from: g8.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6248d implements InterfaceC6142h {
    @Override // p296f8.InterfaceC6142h
    /* JADX INFO: renamed from: a */
    public InterfaceC6146l mo30741a(C6137c c6137c) {
        return new HandlerC6140f(c6137c, Looper.getMainLooper(), 10);
    }

    @Override // p296f8.InterfaceC6142h
    /* JADX INFO: renamed from: b */
    public boolean mo30742b() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
