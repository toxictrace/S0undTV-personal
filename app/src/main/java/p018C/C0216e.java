package p018C;

import android.content.res.Configuration;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: C.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0216e {

    /* JADX INFO: renamed from: a */
    private final boolean f658a;

    /* JADX INFO: renamed from: b */
    private Configuration f659b;

    public C0216e(boolean z8) {
        this.f658a = z8;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m780a() {
        return this.f658a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0216e(boolean z8, Configuration configuration) {
        this(z8);
        AbstractC6232n.m31003e(configuration, "newConfig");
        this.f659b = configuration;
    }
}
