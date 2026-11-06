package p261c4;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import p211X3.C2837d;
import p229Z3.InterfaceC3090d;
import p229Z3.InterfaceC3097k;
import p239a4.AbstractC3247g;
import p239a4.C3241d;
import p239a4.C3272u;
import p322i4.AbstractC6354d;

/* JADX INFO: renamed from: c4.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4346e extends AbstractC3247g {

    /* JADX INFO: renamed from: I */
    private final C3272u f20240I;

    public C4346e(Context context, Looper looper, C3241d c3241d, C3272u c3272u, InterfaceC3090d interfaceC3090d, InterfaceC3097k interfaceC3097k) {
        super(context, looper, 270, c3241d, interfaceC3090d, interfaceC3097k);
        this.f20240I = c3272u;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: A */
    protected final Bundle mo14539A() {
        return this.f20240I.m14668b();
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: E */
    protected final String mo14543E() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: F */
    protected final String mo14544F() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: I */
    protected final boolean mo14547I() {
        return true;
    }

    @Override // p239a4.AbstractC3239c, p220Y3.C2954a.f
    /* JADX INFO: renamed from: l */
    public final int mo13714l() {
        return 203400000;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: s */
    protected final /* synthetic */ IInterface mo14573s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof C4342a ? (C4342a) iInterfaceQueryLocalInterface : new C4342a(iBinder);
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: v */
    public final C2837d[] mo14576v() {
        return AbstractC6354d.f28208b;
    }
}
