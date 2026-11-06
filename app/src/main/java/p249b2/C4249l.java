package p249b2;

import android.database.sqlite.SQLiteStatement;
import p237a2.InterfaceC3149h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: b2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4249l extends C4248k implements InterfaceC3149h {

    /* JADX INFO: renamed from: o */
    private final SQLiteStatement f19938o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4249l(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        AbstractC6232n.m31003e(sQLiteStatement, "delegate");
        this.f19938o = sQLiteStatement;
    }

    @Override // p237a2.InterfaceC3149h
    /* JADX INFO: renamed from: G */
    public int mo12255G() {
        return this.f19938o.executeUpdateDelete();
    }

    @Override // p237a2.InterfaceC3149h
    /* JADX INFO: renamed from: Y0 */
    public long mo12256Y0() {
        return this.f19938o.executeInsert();
    }

    @Override // p237a2.InterfaceC3149h
    /* JADX INFO: renamed from: f */
    public void mo12257f() {
        this.f19938o.execute();
    }
}
