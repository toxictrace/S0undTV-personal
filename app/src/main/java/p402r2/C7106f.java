package p402r2;

import android.database.Cursor;
import java.util.Collections;
import java.util.List;
import p155R1.AbstractC2231j;
import p155R1.AbstractC2246y;
import p155R1.C2209H;
import p200W1.AbstractC2666b;
import p237a2.InterfaceC3149h;

/* JADX INFO: renamed from: r2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7106f implements InterfaceC7105e {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f30985a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2231j f30986b;

    /* JADX INFO: renamed from: r2.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2231j {
        a(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        protected String mo10417e() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2231j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10517j(InterfaceC3149h interfaceC3149h, C7104d c7104d) {
            interfaceC3149h.mo10398C(1, c7104d.m33520a());
            if (c7104d.m33521b() == null) {
                interfaceC3149h.mo10403h(2);
            } else {
                interfaceC3149h.mo10402g(2, c7104d.m33521b().longValue());
            }
        }
    }

    public C7106f(AbstractC2246y abstractC2246y) {
        this.f30985a = abstractC2246y;
        this.f30986b = new a(abstractC2246y);
    }

    /* JADX INFO: renamed from: c */
    public static List m33524c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p402r2.InterfaceC7105e
    /* JADX INFO: renamed from: a */
    public Long mo33522a(String str) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT long_value FROM Preference where `key`=?", 1);
        c2209hM10397c.mo10398C(1, str);
        this.f30985a.m10580h();
        Long lValueOf = null;
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30985a, c2209hM10397c, false, null);
        try {
            if (cursorM12588f.moveToFirst() && !cursorM12588f.isNull(0)) {
                lValueOf = Long.valueOf(cursorM12588f.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM12588f.close();
            c2209hM10397c.m10407n();
        }
    }

    @Override // p402r2.InterfaceC7105e
    /* JADX INFO: renamed from: b */
    public void mo33523b(C7104d c7104d) {
        this.f30985a.m10580h();
        this.f30985a.m10581i();
        try {
            this.f30986b.m10518k(c7104d);
            this.f30985a.m10576Y();
        } finally {
            this.f30985a.m10588q();
        }
    }
}
