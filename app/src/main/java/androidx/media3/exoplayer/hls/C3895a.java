package androidx.media3.exoplayer.hls;

import android.net.Uri;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p028D0.C0289i;
import p028D0.C0291k;
import p028D0.InterfaceC0279A;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: androidx.media3.exoplayer.hls.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3895a implements InterfaceC0287g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0287g f17777a;

    /* JADX INFO: renamed from: b */
    private final byte[] f17778b;

    /* JADX INFO: renamed from: c */
    private final byte[] f17779c;

    /* JADX INFO: renamed from: d */
    private CipherInputStream f17780d;

    public C3895a(InterfaceC0287g interfaceC0287g, byte[] bArr, byte[] bArr2) {
        this.f17777a = interfaceC0287g;
        this.f17778b = bArr;
        this.f17779c = bArr2;
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        if (this.f17780d != null) {
            this.f17780d = null;
            this.f17777a.close();
        }
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: i */
    public final Map mo1222i() {
        return this.f17777a.mo1222i();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public final Uri mo1220m() {
        return this.f17777a.mo1220m();
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: n */
    public final void mo1223n(InterfaceC0279A interfaceC0279A) {
        AbstractC1315o.m5662p(interfaceC0279A);
        this.f17777a.mo1223n(interfaceC0279A);
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public final long mo1221o(C0291k c0291k) {
        try {
            Cipher cipherM19557q = m19557q();
            try {
                cipherM19557q.init(2, new SecretKeySpec(this.f17778b, "AES"), new IvParameterSpec(this.f17779c));
                C0289i c0289i = new C0289i(this.f17777a, c0291k);
                this.f17780d = new CipherInputStream(c0289i, cipherM19557q);
                c0289i.m1232b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e9) {
                throw new RuntimeException(e9);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: q */
    protected Cipher m19557q() {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // p463y0.InterfaceC7880o
    public final int read(byte[] bArr, int i8, int i9) throws IOException {
        AbstractC1315o.m5662p(this.f17780d);
        int i10 = this.f17780d.read(bArr, i8, i9);
        if (i10 < 0) {
            return -1;
        }
        return i10;
    }
}
