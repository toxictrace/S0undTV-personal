package p276d8;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5899M extends C5941u {
    /* JADX INFO: renamed from: L0 */
    private final Long m29557L0(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    protected final C5931k m29558H0(Path path) {
        AbstractC6232n.m31003e(path, "nioPath");
        try {
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) AbstractC5943w.m29861a(), LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            C5906U c5906uM29613f = symbolicLink != null ? C5906U.a.m29613f(C5906U.f26374o, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM29557L0 = fileTimeCreationTime != null ? m29557L0(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM29557L1 = fileTimeLastModifiedTime != null ? m29557L0(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C5931k(zIsRegularFile, zIsDirectory, c5906uM29613f, lValueOf, lM29557L0, lM29557L1, fileTimeLastAccessTime != null ? m29557L0(fileTimeLastAccessTime) : null, null, 128, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // p276d8.C5941u, p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Y */
    public C5931k mo29559Y(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "path");
        return m29558H0(c5906u.m29609t());
    }

    @Override // p276d8.C5941u, p276d8.AbstractC5932l
    /* JADX INFO: renamed from: c */
    public void mo29560c(C5906U c5906u, C5906U c5906u2) throws IOException {
        AbstractC6232n.m31003e(c5906u, "source");
        AbstractC6232n.m31003e(c5906u2, "target");
        try {
            Files.move(c5906u.m29609t(), c5906u2.m29609t(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e9) {
            throw new FileNotFoundException(e9.getMessage());
        }
    }

    @Override // p276d8.C5941u
    public String toString() {
        return "NioSystemFileSystem";
    }
}
