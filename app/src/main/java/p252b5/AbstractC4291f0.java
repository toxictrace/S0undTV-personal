package p252b5;

import android.os.Looper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p386p4.AbstractC6895l;
import p386p4.InterfaceC6886c;

/* JADX INFO: renamed from: b5.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4291f0 {

    /* JADX INFO: renamed from: a */
    private static final ExecutorService f20040a = AbstractC4263I.m22417c("awaitEvenIfOnMainThread task continuation executor");

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m22494a(CountDownLatch countDownLatch, AbstractC6895l abstractC6895l) {
        countDownLatch.countDown();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Object m22495b(AbstractC6895l abstractC6895l) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        abstractC6895l.mo32764g(f20040a, new InterfaceC6886c() { // from class: b5.e0
            @Override // p386p4.InterfaceC6886c
            /* JADX INFO: renamed from: a */
            public final Object mo736a(AbstractC6895l abstractC6895l2) {
                return AbstractC4291f0.m22494a(countDownLatch, abstractC6895l2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(3000L, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000L, TimeUnit.MILLISECONDS);
        }
        if (abstractC6895l.mo32770m()) {
            return abstractC6895l.mo32767j();
        }
        if (abstractC6895l.mo32768k()) {
            throw new CancellationException("Task is already canceled");
        }
        if (abstractC6895l.mo32769l()) {
            throw new IllegalStateException(abstractC6895l.mo32766i());
        }
        throw new TimeoutException();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m22496c(CountDownLatch countDownLatch, long j8, TimeUnit timeUnit) {
        boolean zAwait;
        boolean z8 = false;
        try {
            long nanos = timeUnit.toNanos(j8);
            long jNanoTime = System.nanoTime() + nanos;
            while (true) {
                try {
                    zAwait = countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                    break;
                } catch (InterruptedException unused) {
                    z8 = true;
                    nanos = jNanoTime - System.nanoTime();
                }
            }
            if (z8) {
                Thread.currentThread().interrupt();
            }
            return zAwait;
        } catch (Throwable th) {
            if (z8) {
                Thread.currentThread().interrupt();
            }
            throw th;
        }
    }
}
