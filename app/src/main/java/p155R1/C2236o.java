package p155R1;

import java.util.concurrent.locks.ReentrantLock;
import p160R6.C2267A;
import p169S6.AbstractC2364j;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2236o {

    /* JADX INFO: renamed from: b */
    private final long[] f9473b;

    /* JADX INFO: renamed from: c */
    private final boolean[] f9474c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f9475d;

    /* JADX INFO: renamed from: f */
    private volatile boolean f9477f;

    /* JADX INFO: renamed from: a */
    private final ReentrantLock f9472a = new ReentrantLock();

    /* JADX INFO: renamed from: e */
    private final ReentrantLock f9476e = new ReentrantLock();

    /* JADX INFO: renamed from: R1.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        NO_OP,
        ADD,
        REMOVE;


        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ InterfaceC2980a f9482r = AbstractC2981b.m13799a(m10530b());
    }

    public C2236o(int i8) {
        this.f9473b = new long[i8];
        this.f9474c = new boolean[i8];
    }

    /* JADX INFO: renamed from: h */
    public final void m10526h() {
        ReentrantLock reentrantLock = this.f9472a;
        reentrantLock.lock();
        try {
            this.f9475d = true;
            C2267A c2267a = C2267A.f9604a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m10527i(int[] iArr) {
        AbstractC6232n.m31003e(iArr, "tableIds");
        ReentrantLock reentrantLock = this.f9472a;
        reentrantLock.lock();
        try {
            boolean z8 = false;
            for (int i8 : iArr) {
                long[] jArr = this.f9473b;
                long j8 = jArr[i8];
                jArr[i8] = 1 + j8;
                if (j8 == 0) {
                    this.f9475d = true;
                    z8 = true;
                }
            }
            return z8 || this.f9475d || this.f9477f;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10528j(int[] iArr) {
        AbstractC6232n.m31003e(iArr, "tableIds");
        ReentrantLock reentrantLock = this.f9472a;
        reentrantLock.lock();
        try {
            boolean z8 = false;
            for (int i8 : iArr) {
                long[] jArr = this.f9473b;
                long j8 = jArr[i8];
                jArr[i8] = j8 - 1;
                if (j8 == 1) {
                    this.f9475d = true;
                    z8 = true;
                }
            }
            return z8 || this.f9475d || this.f9477f;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m10529k() {
        ReentrantLock reentrantLock = this.f9472a;
        reentrantLock.lock();
        try {
            AbstractC2364j.m10998u(this.f9474c, false, 0, 0, 6, null);
            this.f9475d = true;
            C2267A c2267a = C2267A.f9604a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
