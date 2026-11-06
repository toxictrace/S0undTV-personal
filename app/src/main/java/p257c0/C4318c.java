package p257c0;

import android.content.Context;
import java.io.File;
import java.util.List;
import p216Y.InterfaceC2913i;
import p225Z.C2985b;
import p268d0.C5857e;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p325i7.InterfaceC6384a;
import p361m7.InterfaceC6683h;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: c0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4318c implements InterfaceC6384a {

    /* JADX INFO: renamed from: a */
    private final String f20169a;

    /* JADX INFO: renamed from: b */
    private final C2985b f20170b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6123l f20171c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7001O f20172d;

    /* JADX INFO: renamed from: e */
    private final Object f20173e;

    /* JADX INFO: renamed from: f */
    private volatile InterfaceC2913i f20174f;

    /* JADX INFO: renamed from: c0.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6112a {

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Context f20175o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C4318c f20176p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, C4318c c4318c) {
            super(0);
            this.f20175o = context;
            this.f20176p = c4318c;
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File mo1354c() {
            Context context = this.f20175o;
            AbstractC6232n.m31002d(context, "applicationContext");
            return AbstractC4317b.m22647a(context, this.f20176p.f20169a);
        }
    }

    public C4318c(String str, C2985b c2985b, InterfaceC6123l interfaceC6123l, InterfaceC7001O interfaceC7001O) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(interfaceC6123l, "produceMigrations");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        this.f20169a = str;
        this.f20170b = c2985b;
        this.f20171c = interfaceC6123l;
        this.f20172d = interfaceC7001O;
        this.f20173e = new Object();
    }

    @Override // p325i7.InterfaceC6384a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2913i mo22649a(Context context, InterfaceC6683h interfaceC6683h) {
        InterfaceC2913i interfaceC2913i;
        AbstractC6232n.m31003e(context, "thisRef");
        AbstractC6232n.m31003e(interfaceC6683h, "property");
        InterfaceC2913i interfaceC2913i2 = this.f20174f;
        if (interfaceC2913i2 != null) {
            return interfaceC2913i2;
        }
        synchronized (this.f20173e) {
            try {
                if (this.f20174f == null) {
                    Context applicationContext = context.getApplicationContext();
                    C5857e c5857e = C5857e.f26278a;
                    C2985b c2985b = this.f20170b;
                    InterfaceC6123l interfaceC6123l = this.f20171c;
                    AbstractC6232n.m31002d(applicationContext, "applicationContext");
                    this.f20174f = c5857e.m29399b(c2985b, (List) interfaceC6123l.mo103a(applicationContext), this.f20172d, new a(applicationContext, this));
                }
                interfaceC2913i = this.f20174f;
                AbstractC6232n.m31000b(interfaceC2913i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC2913i;
    }
}
