package p164S1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import p160R6.C2272d;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: S1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2322b {

    /* JADX INFO: renamed from: c */
    public static final a f9716c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final Map f9717d = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    private final ReentrantLock f9718a;

    /* JADX INFO: renamed from: b */
    private final C2323c f9719b;

    /* JADX INFO: renamed from: S1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final C2323c m10833c(String str) {
            return new C2323c(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final ReentrantLock m10834d(String str) {
            ReentrantLock reentrantLock;
            synchronized (this) {
                try {
                    Map map = C2322b.f9717d;
                    Object reentrantLock2 = map.get(str);
                    if (reentrantLock2 == null) {
                        reentrantLock2 = new ReentrantLock();
                        map.put(str, reentrantLock2);
                    }
                    reentrantLock = (ReentrantLock) reentrantLock2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return reentrantLock;
        }

        private a() {
        }
    }

    public C2322b(String str, boolean z8) {
        AbstractC6232n.m31003e(str, "filename");
        a aVar = f9716c;
        this.f9718a = aVar.m10834d(str);
        this.f9719b = z8 ? aVar.m10833c(str) : null;
    }

    /* JADX INFO: renamed from: b */
    public final Object m10830b(InterfaceC6112a interfaceC6112a, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6112a, "onLocked");
        AbstractC6232n.m31003e(interfaceC6123l, "onLockError");
        this.f9718a.lock();
        boolean z8 = false;
        try {
            C2323c c2323c = this.f9719b;
            if (c2323c != null) {
                c2323c.m10835a();
            }
            z8 = true;
            try {
                Object objMo1354c = interfaceC6112a.mo1354c();
                C2323c c2323c2 = this.f9719b;
                if (c2323c2 != null) {
                    c2323c2.m10836b();
                }
                this.f9718a.unlock();
                return objMo1354c;
            } catch (Throwable th) {
                C2323c c2323c3 = this.f9719b;
                if (c2323c3 != null) {
                    c2323c3.m10836b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (z8) {
                    throw th2;
                }
                interfaceC6123l.mo103a(th2);
                throw new C2272d();
            } catch (Throwable th3) {
                this.f9718a.unlock();
                throw th3;
            }
        }
    }
}
