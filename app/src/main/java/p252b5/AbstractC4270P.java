package p252b5;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: b5.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4270P {
    /* JADX INFO: renamed from: a */
    private static void m22448a(InputStream inputStream, File file) throws Throwable {
        if (inputStream == null) {
            return;
        }
        byte[] bArr = new byte[8192];
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(new FileOutputStream(file));
            while (true) {
                try {
                    int i8 = inputStream.read(bArr);
                    if (i8 <= 0) {
                        gZIPOutputStream2.finish();
                        AbstractC4295j.m22516g(gZIPOutputStream2);
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, i8);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    AbstractC4295j.m22516g(gZIPOutputStream);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b */
    static void m22449b(File file, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC4269O interfaceC4269O = (InterfaceC4269O) it.next();
            InputStream inputStreamMo22424h = null;
            try {
                inputStreamMo22424h = interfaceC4269O.mo22424h();
                if (inputStreamMo22424h != null) {
                    m22448a(inputStreamMo22424h, new File(file, interfaceC4269O.mo22422a()));
                }
            } catch (IOException unused) {
            } finally {
                AbstractC4295j.m22516g(null);
            }
        }
    }
}
