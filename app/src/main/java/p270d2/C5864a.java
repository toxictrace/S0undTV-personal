package p270d2;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5864a {

    /* JADX INFO: renamed from: e */
    private static final a f26287e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Map f26288f = new HashMap();

    /* JADX INFO: renamed from: a */
    private final boolean f26289a;

    /* JADX INFO: renamed from: b */
    private final File f26290b;

    /* JADX INFO: renamed from: c */
    private final Lock f26291c;

    /* JADX INFO: renamed from: d */
    private FileChannel f26292d;

    /* JADX INFO: renamed from: d2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Lock m29425b(String str) {
            Lock lock;
            synchronized (C5864a.f26288f) {
                try {
                    Map map = C5864a.f26288f;
                    Object reentrantLock = map.get(str);
                    if (reentrantLock == null) {
                        reentrantLock = new ReentrantLock();
                        map.put(str, reentrantLock);
                    }
                    lock = (Lock) reentrantLock;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private a() {
        }
    }

    public C5864a(String str, File file, boolean z8) {
        File file2;
        AbstractC6232n.m31003e(str, "name");
        this.f26289a = z8;
        if (file != null) {
            file2 = new File(file, str + ".lck");
        } else {
            file2 = null;
        }
        this.f26290b = file2;
        this.f26291c = f26287e.m29425b(str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m29421c(C5864a c5864a, boolean z8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = c5864a.f26289a;
        }
        c5864a.m29422b(z8);
    }

    /* JADX INFO: renamed from: b */
    public final void m29422b(boolean z8) {
        this.f26291c.lock();
        if (z8) {
            try {
                File file = this.f26290b;
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(this.f26290b).getChannel();
                channel.lock();
                this.f26292d = channel;
            } catch (IOException e9) {
                this.f26292d = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e9);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m29423d() {
        try {
            FileChannel fileChannel = this.f26292d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f26291c.unlock();
    }
}
