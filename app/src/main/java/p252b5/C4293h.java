package p252b5;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import p283e5.AbstractC5992F;

/* JADX INFO: renamed from: b5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4293h implements InterfaceC4269O {

    /* JADX INFO: renamed from: a */
    private final byte[] f20044a;

    /* JADX INFO: renamed from: b */
    private final String f20045b;

    /* JADX INFO: renamed from: c */
    private final String f20046c;

    C4293h(String str, String str2, byte[] bArr) {
        this.f20045b = str;
        this.f20046c = str2;
        this.f20044a = bArr;
    }

    /* JADX INFO: renamed from: c */
    private byte[] m22500c() {
        if (m22501d()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f20044a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m22501d() {
        byte[] bArr = this.f20044a;
        return bArr == null || bArr.length == 0;
    }

    @Override // p252b5.InterfaceC4269O
    /* JADX INFO: renamed from: a */
    public String mo22422a() {
        return this.f20046c;
    }

    @Override // p252b5.InterfaceC4269O
    /* JADX INFO: renamed from: b */
    public AbstractC5992F.d.b mo22423b() {
        byte[] bArrM22500c = m22500c();
        if (bArrM22500c == null) {
            return null;
        }
        return AbstractC5992F.d.b.m30139a().mo30143b(bArrM22500c).mo30144c(this.f20045b).mo30142a();
    }

    @Override // p252b5.InterfaceC4269O
    /* JADX INFO: renamed from: h */
    public InputStream mo22424h() {
        if (m22501d()) {
            return null;
        }
        return new ByteArrayInputStream(this.f20044a);
    }
}
