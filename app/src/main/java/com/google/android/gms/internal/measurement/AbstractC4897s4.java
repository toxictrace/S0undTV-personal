package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4897s4 implements InterfaceC4519B5 {
    protected int zza = 0;

    /* JADX INFO: renamed from: g */
    protected static void m24769g(Iterable iterable, List list) {
        AbstractC4888r4.m24760i(iterable, list);
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m24770e() {
        try {
            int iMo23559a = mo23559a();
            byte[] bArr = new byte[iMo23559a];
            int i8 = AbstractC4608L4.f21020d;
            C4590J4 c4590j4 = new C4590J4(bArr, 0, iMo23559a);
            mo23561c(c4590j4);
            c4590j4.m23778e();
            return bArr;
        } catch (IOException e9) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e9);
        }
    }

    /* JADX INFO: renamed from: f */
    abstract int mo24403f(InterfaceC4618M5 interfaceC4618M5);
}
