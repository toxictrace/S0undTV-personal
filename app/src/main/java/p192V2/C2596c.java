package p192V2;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: V2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2596c {

    /* JADX INFO: renamed from: a */
    private final Map f11011a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final b f11012b = new b();

    /* JADX INFO: renamed from: V2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        final Lock f11013a = new ReentrantLock();

        /* JADX INFO: renamed from: b */
        int f11014b;

        a() {
        }
    }

    /* JADX INFO: renamed from: V2.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b {

        /* JADX INFO: renamed from: a */
        private final Queue f11015a = new ArrayDeque();

        b() {
        }

        /* JADX INFO: renamed from: a */
        a m12269a() {
            a aVar;
            synchronized (this.f11015a) {
                aVar = (a) this.f11015a.poll();
            }
            return aVar == null ? new a() : aVar;
        }

        /* JADX INFO: renamed from: b */
        void m12270b(a aVar) {
            synchronized (this.f11015a) {
                try {
                    if (this.f11015a.size() < 10) {
                        this.f11015a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    C2596c() {
    }

    /* JADX INFO: renamed from: a */
    void m12267a(String str) {
        a aVarM12269a;
        synchronized (this) {
            try {
                aVarM12269a = (a) this.f11011a.get(str);
                if (aVarM12269a == null) {
                    aVarM12269a = this.f11012b.m12269a();
                    this.f11011a.put(str, aVarM12269a);
                }
                aVarM12269a.f11014b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarM12269a.f11013a.lock();
    }

    /* JADX INFO: renamed from: b */
    void m12268b(String str) {
        a aVar;
        synchronized (this) {
            try {
                aVar = (a) AbstractC6725k.m32302e((a) this.f11011a.get(str));
                int i8 = aVar.f11014b;
                if (i8 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f11014b);
                }
                int i9 = i8 - 1;
                aVar.f11014b = i9;
                if (i9 == 0) {
                    a aVar2 = (a) this.f11011a.remove(str);
                    if (!aVar2.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVar2 + ", safeKey: " + str);
                    }
                    this.f11012b.m12270b(aVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f11013a.unlock();
    }
}
