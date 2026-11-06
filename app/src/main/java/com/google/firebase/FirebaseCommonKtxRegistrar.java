package com.google.firebase;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import p169S6.AbstractC2370p;
import p185U4.InterfaceC2546a;
import p185U4.InterfaceC2547b;
import p185U4.InterfaceC2548c;
import p185U4.InterfaceC2549d;
import p194V4.C2610F;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7073u0;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C5577a implements InterfaceC2619h {

        /* JADX INFO: renamed from: a */
        public static final C5577a f24164a = new C5577a();

        @Override // p194V4.InterfaceC2619h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC6993K mo74a(InterfaceC2616e interfaceC2616e) {
            Object objMo12321h = interfaceC2616e.mo12321h(C2610F.m12312a(InterfaceC2546a.class, Executor.class));
            AbstractC6232n.m31002d(objMo12321h, "get(...)");
            return AbstractC7073u0.m33390b((Executor) objMo12321h);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C5578b implements InterfaceC2619h {

        /* JADX INFO: renamed from: a */
        public static final C5578b f24165a = new C5578b();

        @Override // p194V4.InterfaceC2619h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC6993K mo74a(InterfaceC2616e interfaceC2616e) {
            Object objMo12321h = interfaceC2616e.mo12321h(C2610F.m12312a(InterfaceC2548c.class, Executor.class));
            AbstractC6232n.m31002d(objMo12321h, "get(...)");
            return AbstractC7073u0.m33390b((Executor) objMo12321h);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C5579c implements InterfaceC2619h {

        /* JADX INFO: renamed from: a */
        public static final C5579c f24166a = new C5579c();

        @Override // p194V4.InterfaceC2619h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC6993K mo74a(InterfaceC2616e interfaceC2616e) {
            Object objMo12321h = interfaceC2616e.mo12321h(C2610F.m12312a(InterfaceC2547b.class, Executor.class));
            AbstractC6232n.m31002d(objMo12321h, "get(...)");
            return AbstractC7073u0.m33390b((Executor) objMo12321h);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C5580d implements InterfaceC2619h {

        /* JADX INFO: renamed from: a */
        public static final C5580d f24167a = new C5580d();

        @Override // p194V4.InterfaceC2619h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC6993K mo74a(InterfaceC2616e interfaceC2616e) {
            Object objMo12321h = interfaceC2616e.mo12321h(C2610F.m12312a(InterfaceC2549d.class, Executor.class));
            AbstractC6232n.m31002d(objMo12321h, "get(...)");
            return AbstractC7073u0.m33390b((Executor) objMo12321h);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2614c> getComponents() {
        C2614c c2614cM12346c = C2614c.m12325c(C2610F.m12312a(InterfaceC2546a.class, AbstractC6993K.class)).m12345b(C2629r.m12395i(C2610F.m12312a(InterfaceC2546a.class, Executor.class))).m12348e(C5577a.f24164a).m12346c();
        AbstractC6232n.m31002d(c2614cM12346c, "build(...)");
        C2614c c2614cM12346c2 = C2614c.m12325c(C2610F.m12312a(InterfaceC2548c.class, AbstractC6993K.class)).m12345b(C2629r.m12395i(C2610F.m12312a(InterfaceC2548c.class, Executor.class))).m12348e(C5578b.f24165a).m12346c();
        AbstractC6232n.m31002d(c2614cM12346c2, "build(...)");
        C2614c c2614cM12346c3 = C2614c.m12325c(C2610F.m12312a(InterfaceC2547b.class, AbstractC6993K.class)).m12345b(C2629r.m12395i(C2610F.m12312a(InterfaceC2547b.class, Executor.class))).m12348e(C5579c.f24166a).m12346c();
        AbstractC6232n.m31002d(c2614cM12346c3, "build(...)");
        C2614c c2614cM12346c4 = C2614c.m12325c(C2610F.m12312a(InterfaceC2549d.class, AbstractC6993K.class)).m12345b(C2629r.m12395i(C2610F.m12312a(InterfaceC2549d.class, Executor.class))).m12348e(C5580d.f24167a).m12346c();
        AbstractC6232n.m31002d(c2614cM12346c4, "build(...)");
        return AbstractC2370p.m11039m(c2614cM12346c, c2614cM12346c2, c2614cM12346c3, c2614cM12346c4);
    }
}
