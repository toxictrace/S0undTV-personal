package p164S1;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2323c {

    /* JADX INFO: renamed from: a */
    private final String f9720a;

    /* JADX INFO: renamed from: b */
    private FileChannel f9721b;

    public C2323c(String str) {
        AbstractC6232n.m31003e(str, "filename");
        this.f9720a = str + ".lck";
    }

    /* JADX INFO: renamed from: a */
    public final void m10835a() throws IOException {
        if (this.f9721b != null) {
            return;
        }
        try {
            File file = new File(this.f9720a);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f9721b = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = this.f9721b;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f9721b = null;
            throw new IllegalStateException("Unable to lock file: '" + this.f9720a + "'.", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10836b() {
        FileChannel fileChannel = this.f9721b;
        if (fileChannel == null) {
            return;
        }
        try {
            fileChannel.close();
        } finally {
            this.f9721b = null;
        }
    }
}
