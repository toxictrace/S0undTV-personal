package p210X2;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p156R2.C2256i;
import p156R2.InterfaceC2251d;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: X2.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2814u implements InterfaceC2251d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2529b f11822a;

    public C2814u(InterfaceC2529b interfaceC2529b) {
        this.f11822a = interfaceC2529b;
    }

    @Override // p156R2.InterfaceC2251d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo10135a(InputStream inputStream, File file, C2256i c2256i) throws Throwable {
        byte[] bArr = (byte[]) this.f11822a.mo12055e(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i8 = inputStream.read(bArr);
                        if (i8 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i8);
                    } catch (IOException e9) {
                        e = e9;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        this.f11822a.put(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.f11822a.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                this.f11822a.put(bArr);
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e10) {
            e = e10;
        }
    }
}
