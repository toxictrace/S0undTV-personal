package p174T2;

import android.util.Log;
import com.bumptech.glide.load.data.InterfaceC4439e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p126O.InterfaceC1767e;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p291f3.InterfaceC6068e;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: T2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2440k {

    /* JADX INFO: renamed from: a */
    private final Class f10260a;

    /* JADX INFO: renamed from: b */
    private final List f10261b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6068e f10262c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1767e f10263d;

    /* JADX INFO: renamed from: e */
    private final String f10264e;

    /* JADX INFO: renamed from: T2.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC2453x mo11460a(InterfaceC2453x interfaceC2453x);
    }

    public C2440k(Class cls, Class cls2, Class cls3, List list, InterfaceC6068e interfaceC6068e, InterfaceC1767e interfaceC1767e) {
        this.f10260a = cls;
        this.f10261b = list;
        this.f10262c = interfaceC6068e;
        this.f10263d = interfaceC1767e;
        this.f10264e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: b */
    private InterfaceC2453x m11473b(InterfaceC4439e interfaceC4439e, int i8, int i9, C2256i c2256i) {
        List list = (List) AbstractC6725k.m32302e((List) this.f10263d.mo8435b());
        try {
            return m11474c(interfaceC4439e, i8, i9, c2256i, list);
        } finally {
            this.f10263d.mo8434a(list);
        }
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC2453x m11474c(InterfaceC4439e interfaceC4439e, int i8, int i9, C2256i c2256i, List list) throws C2448s {
        int size = this.f10261b.size();
        InterfaceC2453x interfaceC2453xMo10067b = null;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC2258k interfaceC2258k = (InterfaceC2258k) this.f10261b.get(i10);
            try {
                if (interfaceC2258k.mo10066a(interfaceC4439e.mo22287a(), c2256i)) {
                    interfaceC2453xMo10067b = interfaceC2258k.mo10067b(interfaceC4439e.mo22287a(), i8, i9, c2256i);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e9) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + interfaceC2258k, e9);
                }
                list.add(e9);
            }
            if (interfaceC2453xMo10067b != null) {
                break;
            }
        }
        if (interfaceC2453xMo10067b != null) {
            return interfaceC2453xMo10067b;
        }
        throw new C2448s(this.f10264e, new ArrayList(list));
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC2453x m11475a(InterfaceC4439e interfaceC4439e, int i8, int i9, C2256i c2256i, a aVar) {
        return this.f10262c.mo30580a(aVar.mo11460a(m11473b(interfaceC4439e, i8, i9, c2256i)), c2256i);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f10260a + ", decoders=" + this.f10261b + ", transcoder=" + this.f10262c + '}';
    }
}
