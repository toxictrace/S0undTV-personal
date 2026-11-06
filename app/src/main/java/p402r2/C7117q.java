package p402r2;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155R1.AbstractC2231j;
import p155R1.AbstractC2246y;
import p155R1.C2209H;
import p200W1.AbstractC2666b;
import p237a2.InterfaceC3149h;

/* JADX INFO: renamed from: r2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7117q implements InterfaceC7116p {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f31002a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2231j f31003b;

    /* JADX INFO: renamed from: r2.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2231j {
        a(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        protected String mo10417e() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2231j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10517j(InterfaceC3149h interfaceC3149h, C7115o c7115o) {
            interfaceC3149h.mo10398C(1, c7115o.m33542a());
            interfaceC3149h.mo10398C(2, c7115o.m33543b());
        }
    }

    public C7117q(AbstractC2246y abstractC2246y) {
        this.f31002a = abstractC2246y;
        this.f31003b = new a(abstractC2246y);
    }

    /* JADX INFO: renamed from: c */
    public static List m33546c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p402r2.InterfaceC7116p
    /* JADX INFO: renamed from: a */
    public void mo33544a(C7115o c7115o) {
        this.f31002a.m10580h();
        this.f31002a.m10581i();
        try {
            this.f31003b.m10518k(c7115o);
            this.f31002a.m10576Y();
        } finally {
            this.f31002a.m10588q();
        }
    }

    @Override // p402r2.InterfaceC7116p
    /* JADX INFO: renamed from: b */
    public List mo33545b(String str) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT name FROM workname WHERE work_spec_id=?", 1);
        c2209hM10397c.mo10398C(1, str);
        this.f31002a.m10580h();
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f31002a, c2209hM10397c, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM12588f.getCount());
            while (cursorM12588f.moveToNext()) {
                arrayList.add(cursorM12588f.getString(0));
            }
            cursorM12588f.close();
            c2209hM10397c.m10407n();
            return arrayList;
        } catch (Throwable th) {
            cursorM12588f.close();
            c2209hM10397c.m10407n();
            throw th;
        }
    }
}
