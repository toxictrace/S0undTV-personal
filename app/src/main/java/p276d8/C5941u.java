package p276d8;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5941u extends AbstractC5932l {
    /* JADX INFO: renamed from: A0 */
    private final List m29857A0(C5906U c5906u, boolean z8) throws IOException {
        File file = c5906u.toFile();
        String[] list = file.list();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                AbstractC6232n.m31000b(str);
                arrayList.add(c5906u.m29608r(str));
            }
            AbstractC2370p.m11049w(arrayList);
            return arrayList;
        }
        if (!z8) {
            return null;
        }
        if (file.exists()) {
            throw new IOException("failed to list " + c5906u);
        }
        throw new FileNotFoundException("no such file: " + c5906u);
    }

    /* JADX INFO: renamed from: D0 */
    private final void m29858D0(C5906U c5906u) throws IOException {
        if (m29837O(c5906u)) {
            throw new IOException(c5906u + " already exists.");
        }
    }

    /* JADX INFO: renamed from: F0 */
    private final void m29859F0(C5906U c5906u) throws IOException {
        if (m29837O(c5906u)) {
            return;
        }
        throw new IOException(c5906u + " doesn't exist.");
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: J */
    public void mo29803J(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = c5906u.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            throw new IOException("failed to delete " + c5906u);
        }
        if (z8) {
            throw new FileNotFoundException("no such file: " + c5906u);
        }
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: V */
    public List mo29804V(C5906U c5906u) throws IOException {
        AbstractC6232n.m31003e(c5906u, "dir");
        List listM29857A0 = m29857A0(c5906u, true);
        AbstractC6232n.m31000b(listM29857A0);
        return listM29857A0;
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Y */
    public C5931k mo29559Y(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "path");
        File file = c5906u.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (zIsFile || zIsDirectory || jLastModified != 0 || length != 0 || file.exists()) {
            return new C5931k(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
        }
        return null;
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Z */
    public AbstractC5930j mo29805Z(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return new C5940t(false, new RandomAccessFile(c5906u.toFile(), "r"));
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: b */
    public InterfaceC5917c0 mo29806b(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "file");
        if (z8) {
            m29859F0(c5906u);
        }
        return AbstractC5900N.m29567g(c5906u.toFile(), true);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: c */
    public void mo29560c(C5906U c5906u, C5906U c5906u2) throws IOException {
        AbstractC6232n.m31003e(c5906u, "source");
        AbstractC6232n.m31003e(c5906u2, "target");
        if (c5906u.toFile().renameTo(c5906u2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + c5906u + " to " + c5906u2);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: d0 */
    public AbstractC5930j mo29807d0(C5906U c5906u, boolean z8, boolean z9) throws IOException {
        AbstractC6232n.m31003e(c5906u, "file");
        if (z8 && z9) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z8) {
            m29858D0(c5906u);
        }
        if (z9) {
            m29859F0(c5906u);
        }
        return new C5940t(true, new RandomAccessFile(c5906u.toFile(), "rw"));
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: n */
    public void mo29808n(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "dir");
        if (c5906u.toFile().mkdir()) {
            return;
        }
        C5931k c5931kMo29559Y = mo29559Y(c5906u);
        if (c5931kMo29559Y == null || !c5931kMo29559Y.m29835e()) {
            throw new IOException("failed to create directory: " + c5906u);
        }
        if (z8) {
            throw new IOException(c5906u + " already exists.");
        }
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: n0 */
    public InterfaceC5917c0 mo7942n0(C5906U c5906u, boolean z8) throws IOException {
        AbstractC6232n.m31003e(c5906u, "file");
        if (z8) {
            m29858D0(c5906u);
        }
        return AbstractC5901O.m29576d(c5906u.toFile(), false, 1, null);
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: y0 */
    public InterfaceC5921e0 mo29809y0(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return AbstractC5900N.m29571k(c5906u.toFile());
    }
}
