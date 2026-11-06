package p147Q2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p156R2.C2256i;
import p156R2.EnumC2250c;
import p156R2.InterfaceC2259l;
import p174T2.InterfaceC2453x;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: Q2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2120n implements InterfaceC2259l {
    @Override // p156R2.InterfaceC2259l
    /* JADX INFO: renamed from: b */
    public EnumC2250c mo10136b(C2256i c2256i) {
        return EnumC2250c.SOURCE;
    }

    @Override // p156R2.InterfaceC2251d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo10135a(InterfaceC2453x interfaceC2453x, File file, C2256i c2256i) throws Throwable {
        try {
            AbstractC6715a.m32271h(((C2119m) interfaceC2453x.get()).m10127c(), file);
            return true;
        } catch (IOException e9) {
            if (!Log.isLoggable("WebpEncoder", 5)) {
                return false;
            }
            Log.w("WebpEncoder", "Failed to encode WebP drawable data", e9);
            return false;
        }
    }
}
