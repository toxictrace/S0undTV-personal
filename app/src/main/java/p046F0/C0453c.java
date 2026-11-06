package p046F0;

import android.media.MediaCodec;
import android.os.Build;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: F0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0453c {

    /* JADX INFO: renamed from: a */
    public byte[] f1827a;

    /* JADX INFO: renamed from: b */
    public byte[] f1828b;

    /* JADX INFO: renamed from: c */
    public int f1829c;

    /* JADX INFO: renamed from: d */
    public int[] f1830d;

    /* JADX INFO: renamed from: e */
    public int[] f1831e;

    /* JADX INFO: renamed from: f */
    public int f1832f;

    /* JADX INFO: renamed from: g */
    public int f1833g;

    /* JADX INFO: renamed from: h */
    public int f1834h;

    /* JADX INFO: renamed from: i */
    private final MediaCodec.CryptoInfo f1835i;

    /* JADX INFO: renamed from: j */
    private final b f1836j;

    /* JADX INFO: renamed from: F0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final MediaCodec.CryptoInfo f1837a;

        /* JADX INFO: renamed from: b */
        private final MediaCodec.CryptoInfo.Pattern f1838b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m2124b(int i8, int i9) {
            this.f1838b.set(i8, i9);
            this.f1837a.setPattern(this.f1838b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f1837a = cryptoInfo;
            this.f1838b = AbstractC0454d.m2125a(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0453c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f1835i = cryptoInfo;
        this.f1836j = Build.VERSION.SDK_INT >= 24 ? new b(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public MediaCodec.CryptoInfo m2120a() {
        return this.f1835i;
    }

    /* JADX INFO: renamed from: b */
    public void m2121b(int i8) {
        if (i8 == 0) {
            return;
        }
        if (this.f1830d == null) {
            int[] iArr = new int[1];
            this.f1830d = iArr;
            this.f1835i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f1830d;
        iArr2[0] = iArr2[0] + i8;
    }

    /* JADX INFO: renamed from: c */
    public void m2122c(int i8, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i9, int i10, int i11) {
        this.f1832f = i8;
        this.f1830d = iArr;
        this.f1831e = iArr2;
        this.f1828b = bArr;
        this.f1827a = bArr2;
        this.f1829c = i9;
        this.f1833g = i10;
        this.f1834h = i11;
        MediaCodec.CryptoInfo cryptoInfo = this.f1835i;
        cryptoInfo.numSubSamples = i8;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i9;
        if (Build.VERSION.SDK_INT >= 24) {
            ((b) AbstractC1315o.m5662p(this.f1836j)).m2124b(i10, i11);
        }
    }
}
