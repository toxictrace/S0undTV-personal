package p267d;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5851a {

    /* JADX INFO: renamed from: a */
    private final Set f26268a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    private volatile Context f26269b;

    /* JADX INFO: renamed from: a */
    public final void m29381a(InterfaceC5852b interfaceC5852b) {
        AbstractC6232n.m31003e(interfaceC5852b, "listener");
        Context context = this.f26269b;
        if (context != null) {
            interfaceC5852b.mo14789a(context);
        }
        this.f26268a.add(interfaceC5852b);
    }

    /* JADX INFO: renamed from: b */
    public final void m29382b() {
        this.f26269b = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m29383c(Context context) {
        AbstractC6232n.m31003e(context, "context");
        this.f26269b = context;
        Iterator it = this.f26268a.iterator();
        while (it.hasNext()) {
            ((InterfaceC5852b) it.next()).mo14789a(context);
        }
    }
}
