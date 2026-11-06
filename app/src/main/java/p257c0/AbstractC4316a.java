package p257c0;

import android.content.Context;
import java.util.List;
import p169S6.AbstractC2370p;
import p225Z.C2985b;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p325i7.InterfaceC6384a;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7015V0;
import p398q7.C7040f0;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4316a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: c0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        public static final a f20168o = new a();

        a() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List mo103a(Context context) {
            AbstractC6232n.m31003e(context, "it");
            return AbstractC2370p.m11036j();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6384a m22644a(String str, C2985b c2985b, InterfaceC6123l interfaceC6123l, InterfaceC7001O interfaceC7001O) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(interfaceC6123l, "produceMigrations");
        AbstractC6232n.m31003e(interfaceC7001O, "scope");
        return new C4318c(str, c2985b, interfaceC6123l, interfaceC7001O);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC6384a m22645b(String str, C2985b c2985b, InterfaceC6123l interfaceC6123l, InterfaceC7001O interfaceC7001O, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            c2985b = null;
        }
        if ((i8 & 4) != 0) {
            interfaceC6123l = a.f20168o;
        }
        if ((i8 & 8) != 0) {
            interfaceC7001O = AbstractC7003P.m33195a(C7040f0.m33278b().mo10364W0(AbstractC7015V0.m33220b(null, 1, null)));
        }
        return m22644a(str, c2985b, interfaceC6123l, interfaceC7001O);
    }
}
