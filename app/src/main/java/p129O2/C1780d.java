package p129O2;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: O2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1780d {

    /* JADX INFO: renamed from: b */
    private ByteBuffer f7867b;

    /* JADX INFO: renamed from: c */
    private C1779c f7868c;

    /* JADX INFO: renamed from: a */
    private final byte[] f7866a = new byte[256];

    /* JADX INFO: renamed from: d */
    private int f7869d = 0;

    /* JADX INFO: renamed from: b */
    private boolean m8484b() {
        return this.f7868c.f7854b != 0;
    }

    /* JADX INFO: renamed from: d */
    private int m8485d() {
        try {
            return this.f7867b.get() & 255;
        } catch (Exception unused) {
            this.f7868c.f7854b = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m8486e() {
        this.f7868c.f7856d.f7842a = m8495n();
        this.f7868c.f7856d.f7843b = m8495n();
        this.f7868c.f7856d.f7844c = m8495n();
        this.f7868c.f7856d.f7845d = m8495n();
        int iM8485d = m8485d();
        boolean z8 = (iM8485d & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM8485d & 7) + 1);
        C1778b c1778b = this.f7868c.f7856d;
        c1778b.f7846e = (iM8485d & 64) != 0;
        if (z8) {
            c1778b.f7852k = m8488g(iPow);
        } else {
            c1778b.f7852k = null;
        }
        this.f7868c.f7856d.f7851j = this.f7867b.position();
        m8498r();
        if (m8484b()) {
            return;
        }
        C1779c c1779c = this.f7868c;
        c1779c.f7855c++;
        c1779c.f7857e.add(c1779c.f7856d);
    }

    /* JADX INFO: renamed from: f */
    private void m8487f() {
        int iM8485d = m8485d();
        this.f7869d = iM8485d;
        if (iM8485d <= 0) {
            return;
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            try {
                int i10 = this.f7869d;
                if (i8 >= i10) {
                    return;
                }
                i9 = i10 - i8;
                this.f7867b.get(this.f7866a, i8, i9);
                i8 += i9;
            } catch (Exception e9) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i8 + " count: " + i9 + " blockSize: " + this.f7869d, e9);
                }
                this.f7868c.f7854b = 1;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private int[] m8488g(int i8) {
        byte[] bArr = new byte[i8 * 3];
        int[] iArr = null;
        try {
            this.f7867b.get(bArr);
            iArr = new int[256];
            int i9 = 0;
            int i10 = 0;
            while (i9 < i8) {
                int i11 = bArr[i10] & 255;
                int i12 = i10 + 2;
                int i13 = bArr[i10 + 1] & 255;
                i10 += 3;
                int i14 = i9 + 1;
                iArr[i9] = (i13 << 8) | (i11 << 16) | (-16777216) | (bArr[i12] & 255);
                i9 = i14;
            }
            return iArr;
        } catch (BufferUnderflowException e9) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e9);
            }
            this.f7868c.f7854b = 1;
            return iArr;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m8489h() {
        m8490i(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: i */
    private void m8490i(int i8) {
        boolean z8 = false;
        while (!z8 && !m8484b() && this.f7868c.f7855c <= i8) {
            int iM8485d = m8485d();
            if (iM8485d == 33) {
                int iM8485d2 = m8485d();
                if (iM8485d2 == 1) {
                    m8497q();
                } else if (iM8485d2 == 249) {
                    this.f7868c.f7856d = new C1778b();
                    m8491j();
                } else if (iM8485d2 == 254) {
                    m8497q();
                } else if (iM8485d2 != 255) {
                    m8497q();
                } else {
                    m8487f();
                    StringBuilder sb = new StringBuilder();
                    for (int i9 = 0; i9 < 11; i9++) {
                        sb.append((char) this.f7866a[i9]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m8494m();
                    } else {
                        m8497q();
                    }
                }
            } else if (iM8485d == 44) {
                C1779c c1779c = this.f7868c;
                if (c1779c.f7856d == null) {
                    c1779c.f7856d = new C1778b();
                }
                m8486e();
            } else if (iM8485d != 59) {
                this.f7868c.f7854b = 1;
            } else {
                z8 = true;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m8491j() {
        m8485d();
        int iM8485d = m8485d();
        C1778b c1778b = this.f7868c.f7856d;
        int i8 = (iM8485d & 28) >> 2;
        c1778b.f7848g = i8;
        if (i8 == 0) {
            c1778b.f7848g = 1;
        }
        c1778b.f7847f = (iM8485d & 1) != 0;
        int iM8495n = m8495n();
        if (iM8495n < 2) {
            iM8495n = 10;
        }
        C1778b c1778b2 = this.f7868c.f7856d;
        c1778b2.f7850i = iM8495n * 10;
        c1778b2.f7849h = m8485d();
        m8485d();
    }

    /* JADX INFO: renamed from: k */
    private void m8492k() {
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < 6; i8++) {
            sb.append((char) m8485d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f7868c.f7854b = 1;
            return;
        }
        m8493l();
        if (!this.f7868c.f7860h || m8484b()) {
            return;
        }
        C1779c c1779c = this.f7868c;
        c1779c.f7853a = m8488g(c1779c.f7861i);
        C1779c c1779c2 = this.f7868c;
        c1779c2.f7864l = c1779c2.f7853a[c1779c2.f7862j];
    }

    /* JADX INFO: renamed from: l */
    private void m8493l() {
        this.f7868c.f7858f = m8495n();
        this.f7868c.f7859g = m8495n();
        int iM8485d = m8485d();
        C1779c c1779c = this.f7868c;
        c1779c.f7860h = (iM8485d & 128) != 0;
        c1779c.f7861i = (int) Math.pow(2.0d, (iM8485d & 7) + 1);
        this.f7868c.f7862j = m8485d();
        this.f7868c.f7863k = m8485d();
    }

    /* JADX INFO: renamed from: m */
    private void m8494m() {
        do {
            m8487f();
            byte[] bArr = this.f7866a;
            if (bArr[0] == 1) {
                this.f7868c.f7865m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f7869d <= 0) {
                return;
            }
        } while (!m8484b());
    }

    /* JADX INFO: renamed from: n */
    private int m8495n() {
        return this.f7867b.getShort();
    }

    /* JADX INFO: renamed from: o */
    private void m8496o() {
        this.f7867b = null;
        Arrays.fill(this.f7866a, (byte) 0);
        this.f7868c = new C1779c();
        this.f7869d = 0;
    }

    /* JADX INFO: renamed from: q */
    private void m8497q() {
        int iM8485d;
        do {
            iM8485d = m8485d();
            this.f7867b.position(Math.min(this.f7867b.position() + iM8485d, this.f7867b.limit()));
        } while (iM8485d > 0);
    }

    /* JADX INFO: renamed from: r */
    private void m8498r() {
        m8485d();
        m8497q();
    }

    /* JADX INFO: renamed from: a */
    public void m8499a() {
        this.f7867b = null;
        this.f7868c = null;
    }

    /* JADX INFO: renamed from: c */
    public C1779c m8500c() {
        if (this.f7867b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m8484b()) {
            return this.f7868c;
        }
        m8492k();
        if (!m8484b()) {
            m8489h();
            C1779c c1779c = this.f7868c;
            if (c1779c.f7855c < 0) {
                c1779c.f7854b = 1;
            }
        }
        return this.f7868c;
    }

    /* JADX INFO: renamed from: p */
    public C1780d m8501p(ByteBuffer byteBuffer) {
        m8496o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f7867b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f7867b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
