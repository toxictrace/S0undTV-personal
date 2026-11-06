package p239a4;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import p211X3.C2843j;
import p220Y3.AbstractC2959f;
import p220Y3.C2954a;
import p229Z3.InterfaceC3090d;
import p229Z3.InterfaceC3097k;

/* JADX INFO: renamed from: a4.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3247g extends AbstractC3239c implements C2954a.f {

    /* JADX INFO: renamed from: F */
    private final C3241d f13180F;

    /* JADX INFO: renamed from: G */
    private final Set f13181G;

    /* JADX INFO: renamed from: H */
    private final Account f13182H;

    protected AbstractC3247g(Context context, Looper looper, int i8, C3241d c3241d, AbstractC2959f.a aVar, AbstractC2959f.b bVar) {
        this(context, looper, i8, c3241d, (InterfaceC3090d) aVar, (InterfaceC3097k) bVar);
    }

    /* JADX INFO: renamed from: k0 */
    private final Set m14603k0(Set set) {
        Set setM14604j0 = m14604j0(set);
        Iterator it = setM14604j0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setM14604j0;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: C */
    protected final Set mo14541C() {
        return this.f13181G;
    }

    @Override // p220Y3.C2954a.f
    /* JADX INFO: renamed from: a */
    public Set mo13704a() {
        return mo13717o() ? this.f13181G : Collections.EMPTY_SET;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: u */
    public final Account mo14575u() {
        return this.f13182H;
    }

    @Override // p239a4.AbstractC3239c
    /* JADX INFO: renamed from: w */
    protected Executor mo14577w() {
        return null;
    }

    protected AbstractC3247g(Context context, Looper looper, int i8, C3241d c3241d, InterfaceC3090d interfaceC3090d, InterfaceC3097k interfaceC3097k) {
        this(context, looper, AbstractC3249h.m14608a(context), C2843j.m13351m(), i8, c3241d, (InterfaceC3090d) AbstractC3261n.m14643j(interfaceC3090d), (InterfaceC3097k) AbstractC3261n.m14643j(interfaceC3097k));
    }

    protected AbstractC3247g(Context context, Looper looper, AbstractC3249h abstractC3249h, C2843j c2843j, int i8, C3241d c3241d, InterfaceC3090d interfaceC3090d, InterfaceC3097k interfaceC3097k) {
        super(context, looper, abstractC3249h, c2843j, i8, interfaceC3090d == null ? null : new C3212C(interfaceC3090d), interfaceC3097k != null ? new C3213D(interfaceC3097k) : null, c3241d.m14588h());
        this.f13180F = c3241d;
        this.f13182H = c3241d.m14581a();
        this.f13181G = m14603k0(c3241d.m14583c());
    }

    /* JADX INFO: renamed from: j0 */
    protected Set m14604j0(Set set) {
        return set;
    }
}
