package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3546u {

    /* JADX INFO: renamed from: a */
    static final Charset f15413a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    static final Charset f15414b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c */
    static final Charset f15415c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d */
    public static final byte[] f15416d;

    /* JADX INFO: renamed from: e */
    public static final ByteBuffer f15417e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC3526g f15418f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean m16801a(int i8);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b extends List, RandomAccess {
        /* JADX INFO: renamed from: h */
        void mo16282h();

        /* JADX INFO: renamed from: k */
        b mo16148k(int i8);

        /* JADX INFO: renamed from: t */
        boolean mo16283t();
    }

    static {
        byte[] bArr = new byte[0];
        f15416d = bArr;
        f15417e = ByteBuffer.wrap(bArr);
        f15418f = AbstractC3526g.m16342i(bArr);
    }

    /* JADX INFO: renamed from: a */
    static Object m16794a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: b */
    static Object m16795b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: c */
    public static int m16796c(boolean z8) {
        return z8 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: d */
    public static int m16797d(byte[] bArr) {
        return m16798e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    static int m16798e(byte[] bArr, int i8, int i9) {
        int iM16800g = m16800g(i9, bArr, i8, i9);
        if (iM16800g == 0) {
            return 1;
        }
        return iM16800g;
    }

    /* JADX INFO: renamed from: f */
    public static int m16799f(long j8) {
        return (int) (j8 ^ (j8 >>> 32));
    }

    /* JADX INFO: renamed from: g */
    static int m16800g(int i8, byte[] bArr, int i9, int i10) {
        for (int i11 = i9; i11 < i9 + i10; i11++) {
            i8 = (i8 * 31) + bArr[i11];
        }
        return i8;
    }
}
