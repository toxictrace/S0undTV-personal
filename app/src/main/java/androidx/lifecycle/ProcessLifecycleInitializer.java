package androidx.lifecycle;

import android.content.Context;
import androidx.startup.C4135a;
import java.util.List;
import p169S6.AbstractC2370p;
import p280e2.InterfaceC5969a;
import p305g7.AbstractC6232n;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC5969a {
    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: a */
    public List mo16821a() {
        return AbstractC2370p.m11036j();
    }

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC3820q mo16822b(Context context) {
        AbstractC6232n.m31003e(context, "context");
        C4135a c4135aM21706e = C4135a.m21706e(context);
        AbstractC6232n.m31002d(c4135aM21706e, "getInstance(...)");
        if (!c4135aM21706e.m21711g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C3817n.m19026a(context);
        C3780E.b bVar = C3780E.f17210v;
        bVar.m18913b(context);
        return bVar.m18912a();
    }
}
