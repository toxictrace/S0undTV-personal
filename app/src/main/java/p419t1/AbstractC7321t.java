package p419t1;

import java.nio.ByteBuffer;
import java.util.UUID;
import p010B0.AbstractC0172u;
import p010B0.C0118I;

/* JADX INFO: renamed from: t1.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7321t {

    /* JADX INFO: renamed from: t1.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final UUID f31721a;

        /* JADX INFO: renamed from: b */
        public final int f31722b;

        /* JADX INFO: renamed from: c */
        public final byte[] f31723c;

        /* JADX INFO: renamed from: d */
        public final UUID[] f31724d;

        a(UUID uuid, int i8, byte[] bArr, UUID[] uuidArr) {
            this.f31721a = uuid;
            this.f31722b = i8;
            this.f31723c = bArr;
            this.f31724d = uuidArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m34500a(UUID uuid, byte[] bArr) {
        return m34501b(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m34501b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m34502c(byte[] bArr) {
        return m34503d(bArr) != null;
    }

    /* JADX INFO: renamed from: d */
    public static a m34503d(byte[] bArr) {
        UUID[] uuidArr;
        C0118I c0118i = new C0118I(bArr);
        if (c0118i.m182l() < 32) {
            return null;
        }
        c0118i.m179i0(0);
        int iM167b = c0118i.m167b();
        int iM142C = c0118i.m142C();
        if (iM142C != iM167b) {
            AbstractC0172u.m613h("PsshAtomUtil", "Advertised atom size (" + iM142C + ") does not match buffer size: " + iM167b);
            return null;
        }
        int iM142C2 = c0118i.m142C();
        if (iM142C2 != 1886614376) {
            AbstractC0172u.m613h("PsshAtomUtil", "Atom type is not pssh: " + iM142C2);
            return null;
        }
        int iM34347q = AbstractC7303b.m34347q(c0118i.m142C());
        if (iM34347q > 1) {
            AbstractC0172u.m613h("PsshAtomUtil", "Unsupported pssh version: " + iM34347q);
            return null;
        }
        UUID uuid = new UUID(c0118i.m152M(), c0118i.m152M());
        if (iM34347q == 1) {
            int iM163X = c0118i.m163X();
            uuidArr = new UUID[iM163X];
            for (int i8 = 0; i8 < iM163X; i8++) {
                uuidArr[i8] = new UUID(c0118i.m152M(), c0118i.m152M());
            }
        } else {
            uuidArr = null;
        }
        int iM163X2 = c0118i.m163X();
        int iM167b2 = c0118i.m167b();
        if (iM163X2 == iM167b2) {
            byte[] bArr2 = new byte[iM163X2];
            c0118i.m189x(bArr2, 0, iM163X2);
            return new a(uuid, iM34347q, bArr2, uuidArr);
        }
        AbstractC0172u.m613h("PsshAtomUtil", "Atom data size (" + iM163X2 + ") does not match the bytes left: " + iM167b2);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m34504e(byte[] bArr, UUID uuid) {
        a aVarM34503d = m34503d(bArr);
        if (aVarM34503d == null) {
            return null;
        }
        if (uuid.equals(aVarM34503d.f31721a)) {
            return aVarM34503d.f31723c;
        }
        AbstractC0172u.m613h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarM34503d.f31721a + ".");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static UUID m34505f(byte[] bArr) {
        a aVarM34503d = m34503d(bArr);
        if (aVarM34503d == null) {
            return null;
        }
        return aVarM34503d.f31721a;
    }

    /* JADX INFO: renamed from: g */
    public static int m34506g(byte[] bArr) {
        a aVarM34503d = m34503d(bArr);
        if (aVarM34503d == null) {
            return -1;
        }
        return aVarM34503d.f31722b;
    }
}
