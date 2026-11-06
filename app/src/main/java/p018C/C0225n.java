package p018C;

import android.content.res.Configuration;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: C.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0225n {

    /* JADX INFO: renamed from: a */
    private final boolean f740a;

    /* JADX INFO: renamed from: b */
    private Configuration f741b;

    public C0225n(boolean z8) {
        this.f740a = z8;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m855a() {
        return this.f740a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0225n(boolean z8, Configuration configuration) {
        this(z8);
        AbstractC6232n.m31003e(configuration, "newConfig");
        this.f741b = configuration;
    }
}
