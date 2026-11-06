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

/* JADX INFO: renamed from: r2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7103c implements InterfaceC7102b {

    /* JADX INFO: renamed from: a */
    private final AbstractC2246y f30980a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2231j f30981b;

    /* JADX INFO: renamed from: r2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2231j {
        a(AbstractC2246y abstractC2246y) {
            super(abstractC2246y);
        }

        @Override // p155R1.AbstractC2211J
        /* JADX INFO: renamed from: e */
        protected String mo10417e() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p155R1.AbstractC2231j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo10517j(InterfaceC3149h interfaceC3149h, C7101a c7101a) {
            interfaceC3149h.mo10398C(1, c7101a.m33513b());
            interfaceC3149h.mo10398C(2, c7101a.m33512a());
        }
    }

    public C7103c(AbstractC2246y abstractC2246y) {
        this.f30980a = abstractC2246y;
        this.f30981b = new a(abstractC2246y);
    }

    /* JADX INFO: renamed from: e */
    public static List m33518e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p402r2.InterfaceC7102b
    /* JADX INFO: renamed from: a */
    public void mo33514a(C7101a c7101a) {
        this.f30980a.m10580h();
        this.f30980a.m10581i();
        try {
            this.f30981b.m10518k(c7101a);
            this.f30980a.m10576Y();
        } finally {
            this.f30980a.m10588q();
        }
    }

    @Override // p402r2.InterfaceC7102b
    /* JADX INFO: renamed from: b */
    public List mo33515b(String str) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        c2209hM10397c.mo10398C(1, str);
        this.f30980a.m10580h();
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30980a, c2209hM10397c, false, null);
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

    @Override // p402r2.InterfaceC7102b
    /* JADX INFO: renamed from: c */
    public boolean mo33516c(String str) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        c2209hM10397c.mo10398C(1, str);
        this.f30980a.m10580h();
        boolean z8 = false;
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30980a, c2209hM10397c, false, null);
        try {
            if (cursorM12588f.moveToFirst()) {
                z8 = cursorM12588f.getInt(0) != 0;
            }
            return z8;
        } finally {
            cursorM12588f.close();
            c2209hM10397c.m10407n();
        }
    }

    @Override // p402r2.InterfaceC7102b
    /* JADX INFO: renamed from: d */
    public boolean mo33517d(String str) {
        C2209H c2209hM10397c = C2209H.m10397c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        c2209hM10397c.mo10398C(1, str);
        this.f30980a.m10580h();
        boolean z8 = false;
        Cursor cursorM12588f = AbstractC2666b.m12588f(this.f30980a, c2209hM10397c, false, null);
        try {
            if (cursorM12588f.moveToFirst()) {
                z8 = cursorM12588f.getInt(0) != 0;
            }
            return z8;
        } finally {
            cursorM12588f.close();
            c2209hM10397c.m10407n();
        }
    }
}
