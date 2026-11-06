package p216Y;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2894F {

    /* JADX INFO: renamed from: b */
    public static final a f11983b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final NativeSharedCounter f11984c = new NativeSharedCounter();

    /* JADX INFO: renamed from: a */
    private final long f11985a;

    /* JADX INFO: renamed from: Y.F$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final C2894F m13482b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            int fd = parcelFileDescriptor.getFd();
            if (m13484c().nativeTruncateFile(fd) != 0) {
                throw new IOException("Failed to truncate counter file");
            }
            long jNativeCreateSharedCounter = m13484c().nativeCreateSharedCounter(fd);
            if (jNativeCreateSharedCounter >= 0) {
                return new C2894F(jNativeCreateSharedCounter, null);
            }
            throw new IOException("Failed to mmap counter file");
        }

        /* JADX INFO: renamed from: a */
        public final C2894F m13483a(InterfaceC6112a interfaceC6112a) throws Throwable {
            ParcelFileDescriptor parcelFileDescriptorOpen;
            AbstractC6232n.m31003e(interfaceC6112a, "produceFile");
            try {
                parcelFileDescriptorOpen = ParcelFileDescriptor.open((File) interfaceC6112a.mo1354c(), 939524096);
                try {
                    C2894F c2894fM13482b = m13482b(parcelFileDescriptorOpen);
                    if (parcelFileDescriptorOpen != null) {
                        parcelFileDescriptorOpen.close();
                    }
                    return c2894fM13482b;
                } catch (Throwable th) {
                    th = th;
                    if (parcelFileDescriptorOpen != null) {
                        parcelFileDescriptorOpen.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                parcelFileDescriptorOpen = null;
            }
        }

        /* JADX INFO: renamed from: c */
        public final NativeSharedCounter m13484c() {
            return C2894F.f11984c;
        }

        /* JADX INFO: renamed from: d */
        public final void m13485d() {
            System.loadLibrary("datastore_shared_counter");
        }

        private a() {
        }
    }

    public /* synthetic */ C2894F(long j8, AbstractC6226h abstractC6226h) {
        this(j8);
    }

    /* JADX INFO: renamed from: b */
    public final int m13480b() {
        return f11984c.nativeGetCounterValue(this.f11985a);
    }

    /* JADX INFO: renamed from: c */
    public final int m13481c() {
        return f11984c.nativeIncrementAndGetCounterValue(this.f11985a);
    }

    private C2894F(long j8) {
        this.f11985a = j8;
    }
}
