package p376o4;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import p193V3.C2604a;
import p211X3.C2835b;
import p220Y3.AbstractC2959f;
import p239a4.AbstractC3239c;
import p239a4.AbstractC3247g;
import p239a4.AbstractC3261n;
import p239a4.C3216G;
import p239a4.C3241d;
import p367n4.InterfaceC6731e;

/* JADX INFO: renamed from: o4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6777a extends AbstractC3247g implements InterfaceC6731e {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f29647M = 0;

    /* JADX INFO: renamed from: I */
    private final boolean f29648I;

    /* JADX INFO: renamed from: J */
    private final C3241d f29649J;

    /* JADX INFO: renamed from: K */
    private final Bundle f29650K;

    /* JADX INFO: renamed from: L */
    private final Integer f29651L;

    public C6777a(Context context, Looper looper, boolean z8, C3241d c3241d, Bundle bundle, AbstractC2959f.a aVar, AbstractC2959f.b bVar) {
        super(context, looper, 44, c3241d, aVar, bVar);
        this.f29648I = true;
        this.f29649J = c3241d;
        this.f29650K = bundle;
        this.f29651L = c3241d.m14587g();
    }

    /* JADX INFO: renamed from: l0 */
    public static Bundle m32476l0(C3241d c3241d) {
        c3241d.m14586f();
        Integer numM14587g = c3241d.m14587g();
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", c3241d.m14581a());
        if (numM14587g != null) {
            bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", numM14587g.intValue());
        }
        bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
        bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return bundle;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: A */
    protected final Bundle mo14539A() {
        if (!m14579y().getPackageName().equals(this.f29649J.m14584d())) {
            this.f29650K.putString("com.google.android.gms.signin.internal.realClientPackageName", this.f29649J.m14584d());
        }
        return this.f29650K;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: E */
    protected final String mo14543E() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: F */
    protected final String mo14544F() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p367n4.InterfaceC6731e
    /* JADX INFO: renamed from: j */
    public final void mo32330j(InterfaceC6782f interfaceC6782f) {
        AbstractC3261n.m14644k(interfaceC6782f, "Expecting a valid ISignInCallbacks");
        try {
            Account accountM14582b = this.f29649J.m14582b();
            ((C6783g) m14542D()).m32477c0(new C6786j(1, new C3216G(accountM14582b, ((Integer) AbstractC3261n.m14643j(this.f29651L)).intValue(), "<<default account>>".equals(accountM14582b.name) ? C2604a.m12296a(m14579y()).m12298b() : null)), interfaceC6782f);
        } catch (RemoteException e9) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                interfaceC6782f.mo14067m(new C6788l(1, new C2835b(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e9);
            }
        }
    }

    @Override // p239a4.AbstractC3239c, p220Y3.C2954a.f
    /* JADX INFO: renamed from: l */
    public final int mo13714l() {
        return 12451000;
    }

    @Override // p239a4.AbstractC3239c, p220Y3.C2954a.f
    /* JADX INFO: renamed from: o */
    public final boolean mo13717o() {
        return this.f29648I;
    }

    @Override // p367n4.InterfaceC6731e
    /* JADX INFO: renamed from: p */
    public final void mo32331p() {
        m14560c(new AbstractC3239c.d());
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: s */
    protected final /* synthetic */ IInterface mo14573s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C6783g ? (C6783g) iInterfaceQueryLocalInterface : new C6783g(iBinder);
    }
}
