package p337k1;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: k1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6517c {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f28733a;

    /* JADX INFO: renamed from: b */
    private final DataOutputStream f28734b;

    public C6517c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f28733a = byteArrayOutputStream;
        this.f28734b = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: b */
    private static void m31868b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m31869a(C6515a c6515a) {
        this.f28733a.reset();
        try {
            m31868b(this.f28734b, c6515a.f28727a);
            String str = c6515a.f28728b;
            if (str == null) {
                str = "";
            }
            m31868b(this.f28734b, str);
            this.f28734b.writeLong(c6515a.f28729c);
            this.f28734b.writeLong(c6515a.f28730d);
            this.f28734b.write(c6515a.f28731e);
            this.f28734b.flush();
            return this.f28733a.toByteArray();
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        }
    }
}
