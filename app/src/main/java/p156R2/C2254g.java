package p156R2;

import android.content.Context;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import p174T2.InterfaceC2453x;

/* JADX INFO: renamed from: R2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2254g implements InterfaceC2260m {

    /* JADX INFO: renamed from: b */
    private final Collection f9566b;

    public C2254g(InterfaceC2260m... interfaceC2260mArr) {
        if (interfaceC2260mArr.length == 0) {
            throw new IllegalArgumentException("MultiTransformation must contain at least one Transformation");
        }
        this.f9566b = Arrays.asList(interfaceC2260mArr);
    }

    @Override // p156R2.InterfaceC2260m
    /* JADX INFO: renamed from: a */
    public InterfaceC2453x mo9453a(Context context, InterfaceC2453x interfaceC2453x, int i8, int i9) {
        Iterator it = this.f9566b.iterator();
        InterfaceC2453x interfaceC2453x2 = interfaceC2453x;
        while (it.hasNext()) {
            InterfaceC2453x interfaceC2453xMo9453a = ((InterfaceC2260m) it.next()).mo9453a(context, interfaceC2453x2, i8, i9);
            if (interfaceC2453x2 != null && !interfaceC2453x2.equals(interfaceC2453x) && !interfaceC2453x2.equals(interfaceC2453xMo9453a)) {
                interfaceC2453x2.mo10139b();
            }
            interfaceC2453x2 = interfaceC2453xMo9453a;
        }
        return interfaceC2453x2;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        Iterator it = this.f9566b.iterator();
        while (it.hasNext()) {
            ((InterfaceC2260m) it.next()).mo9456b(messageDigest);
        }
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C2254g) {
            return this.f9566b.equals(((C2254g) obj).f9566b);
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return this.f9566b.hashCode();
    }
}
