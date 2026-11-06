package p301g3;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import p330j3.InterfaceC6467d;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: g3.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6196q {

    /* JADX INFO: renamed from: a */
    private final Set f27788a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    private final Set f27789b = new HashSet();

    /* JADX INFO: renamed from: c */
    private boolean f27790c;

    /* JADX INFO: renamed from: a */
    public boolean m30889a(InterfaceC6467d interfaceC6467d) {
        boolean z8 = true;
        if (interfaceC6467d == null) {
            return true;
        }
        boolean zRemove = this.f27788a.remove(interfaceC6467d);
        if (!this.f27789b.remove(interfaceC6467d) && !zRemove) {
            z8 = false;
        }
        if (z8) {
            interfaceC6467d.clear();
        }
        return z8;
    }

    /* JADX INFO: renamed from: b */
    public void m30890b() {
        Iterator it = AbstractC6726l.m32314k(this.f27788a).iterator();
        while (it.hasNext()) {
            m30889a((InterfaceC6467d) it.next());
        }
        this.f27789b.clear();
    }

    /* JADX INFO: renamed from: c */
    public void m30891c() {
        this.f27790c = true;
        for (InterfaceC6467d interfaceC6467d : AbstractC6726l.m32314k(this.f27788a)) {
            if (interfaceC6467d.isRunning() || interfaceC6467d.mo31723i()) {
                interfaceC6467d.clear();
                this.f27789b.add(interfaceC6467d);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m30892d() {
        this.f27790c = true;
        for (InterfaceC6467d interfaceC6467d : AbstractC6726l.m32314k(this.f27788a)) {
            if (interfaceC6467d.isRunning()) {
                interfaceC6467d.pause();
                this.f27789b.add(interfaceC6467d);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m30893e() {
        for (InterfaceC6467d interfaceC6467d : AbstractC6726l.m32314k(this.f27788a)) {
            if (!interfaceC6467d.mo31723i() && !interfaceC6467d.mo31720f()) {
                interfaceC6467d.clear();
                if (this.f27790c) {
                    this.f27789b.add(interfaceC6467d);
                } else {
                    interfaceC6467d.mo31722h();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m30894f() {
        this.f27790c = false;
        for (InterfaceC6467d interfaceC6467d : AbstractC6726l.m32314k(this.f27788a)) {
            if (!interfaceC6467d.mo31723i() && !interfaceC6467d.isRunning()) {
                interfaceC6467d.mo31722h();
            }
        }
        this.f27789b.clear();
    }

    /* JADX INFO: renamed from: g */
    public void m30895g(InterfaceC6467d interfaceC6467d) {
        this.f27788a.add(interfaceC6467d);
        if (!this.f27790c) {
            interfaceC6467d.mo31722h();
            return;
        }
        interfaceC6467d.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f27789b.add(interfaceC6467d);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f27788a.size() + ", isPaused=" + this.f27790c + "}";
    }
}
