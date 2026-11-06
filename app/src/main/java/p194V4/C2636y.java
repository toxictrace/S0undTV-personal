package p194V4;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: V4.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2636y implements InterfaceC7433b {

    /* JADX INFO: renamed from: b */
    private volatile Set f11125b = null;

    /* JADX INFO: renamed from: a */
    private volatile Set f11124a = Collections.newSetFromMap(new ConcurrentHashMap());

    C2636y(Collection collection) {
        this.f11124a.addAll(collection);
    }

    /* JADX INFO: renamed from: b */
    static C2636y m12410b(Collection collection) {
        return new C2636y((Set) collection);
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m12411d() {
        try {
            Iterator it = this.f11124a.iterator();
            while (it.hasNext()) {
                this.f11125b.add(((InterfaceC7433b) it.next()).get());
            }
            this.f11124a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    synchronized void m12412a(InterfaceC7433b interfaceC7433b) {
        try {
            if (this.f11125b == null) {
                this.f11124a.add(interfaceC7433b);
            } else {
                this.f11125b.add(interfaceC7433b.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p432u5.InterfaceC7433b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f11125b == null) {
            synchronized (this) {
                try {
                    if (this.f11125b == null) {
                        this.f11125b = Collections.newSetFromMap(new ConcurrentHashMap());
                        m12411d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f11125b);
    }
}
