package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.G4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4563G4 implements Iterable, Serializable {

    /* JADX INFO: renamed from: o */
    public static final AbstractC4563G4 f20962o = new C4554F4(AbstractC4808i5.f21381b);

    /* JADX INFO: renamed from: n */
    private int f20963n = 0;

    static {
        int i8 = AbstractC4915u4.f21595a;
    }

    AbstractC4563G4() {
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC4563G4 m23677n(byte[] bArr, int i8, int i9) {
        m23678r(i8, i8 + i9, bArr.length);
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        return new C4554F4(bArr2);
    }

    /* JADX INFO: renamed from: r */
    static int m23678r(int i8, int i9, int i10) {
        int i11 = i9 - i8;
        if ((i8 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i8 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i8);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i9 < i8) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i8).length() + 44 + String.valueOf(i9).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i8);
            sb2.append(", ");
            sb2.append(i9);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i9).length() + 15 + String.valueOf(i10).length());
        sb3.append("End index: ");
        sb3.append(i9);
        sb3.append(" >= ");
        sb3.append(i10);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    /* JADX INFO: renamed from: b */
    public abstract byte mo23555b(int i8);

    /* JADX INFO: renamed from: d */
    abstract byte mo23556d(int i8);

    /* JADX INFO: renamed from: e */
    public abstract int mo23557e();

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract AbstractC4563G4 mo23650f(int i8, int i9);

    public final int hashCode() {
        int iMo23652m = this.f20963n;
        if (iMo23652m == 0) {
            int iMo23557e = mo23557e();
            iMo23652m = mo23652m(iMo23557e, 0, iMo23557e);
            if (iMo23652m == 0) {
                iMo23652m = 1;
            }
            this.f20963n = iMo23652m;
        }
        return iMo23652m;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C4960z4(this);
    }

    /* JADX INFO: renamed from: l */
    abstract void mo23651l(AbstractC4942x4 abstractC4942x4);

    /* JADX INFO: renamed from: m */
    protected abstract int mo23652m(int i8, int i9, int i10);

    /* JADX INFO: renamed from: o */
    protected final int m23679o() {
        return this.f20963n;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(mo23557e()), mo23557e() <= 50 ? AbstractC4696V5.m24046a(this) : AbstractC4696V5.m24046a(mo23650f(0, 47)).concat("..."));
    }
}
