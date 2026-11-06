package androidx.work;

import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p205W6.InterfaceC2721i;
import p320i2.AbstractC6313S;
import p320i2.InterfaceC6302G;
import p320i2.InterfaceC6330l;
import p420t2.InterfaceC7330c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    private UUID f19626a;

    /* JADX INFO: renamed from: b */
    private C4193b f19627b;

    /* JADX INFO: renamed from: c */
    private Set f19628c;

    /* JADX INFO: renamed from: d */
    private C4191a f19629d;

    /* JADX INFO: renamed from: e */
    private int f19630e;

    /* JADX INFO: renamed from: f */
    private Executor f19631f;

    /* JADX INFO: renamed from: g */
    private InterfaceC2721i f19632g;

    /* JADX INFO: renamed from: h */
    private InterfaceC7330c f19633h;

    /* JADX INFO: renamed from: i */
    private AbstractC6313S f19634i;

    /* JADX INFO: renamed from: j */
    private InterfaceC6302G f19635j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6330l f19636k;

    /* JADX INFO: renamed from: l */
    private int f19637l;

    /* JADX INFO: renamed from: androidx.work.WorkerParameters$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4191a {

        /* JADX INFO: renamed from: a */
        public List f19638a;

        /* JADX INFO: renamed from: b */
        public List f19639b;

        /* JADX INFO: renamed from: c */
        public Network f19640c;

        public C4191a() {
            List list = Collections.EMPTY_LIST;
            this.f19638a = list;
            this.f19639b = list;
        }
    }

    public WorkerParameters(UUID uuid, C4193b c4193b, Collection collection, C4191a c4191a, int i8, int i9, Executor executor, InterfaceC2721i interfaceC2721i, InterfaceC7330c interfaceC7330c, AbstractC6313S abstractC6313S, InterfaceC6302G interfaceC6302G, InterfaceC6330l interfaceC6330l) {
        this.f19626a = uuid;
        this.f19627b = c4193b;
        this.f19628c = new HashSet(collection);
        this.f19629d = c4191a;
        this.f19630e = i8;
        this.f19637l = i9;
        this.f19631f = executor;
        this.f19632g = interfaceC2721i;
        this.f19633h = interfaceC7330c;
        this.f19634i = abstractC6313S;
        this.f19635j = interfaceC6302G;
        this.f19636k = interfaceC6330l;
    }

    /* JADX INFO: renamed from: a */
    public Executor m22000a() {
        return this.f19631f;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC6330l m22001b() {
        return this.f19636k;
    }

    /* JADX INFO: renamed from: c */
    public UUID m22002c() {
        return this.f19626a;
    }

    /* JADX INFO: renamed from: d */
    public C4193b m22003d() {
        return this.f19627b;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC7330c m22004e() {
        return this.f19633h;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC2721i m22005f() {
        return this.f19632g;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC6313S m22006g() {
        return this.f19634i;
    }
}
