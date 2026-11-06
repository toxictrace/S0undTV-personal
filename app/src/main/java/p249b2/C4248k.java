package p249b2;

import android.database.sqlite.SQLiteProgram;
import p237a2.InterfaceC3147f;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: b2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4248k implements InterfaceC3147f {

    /* JADX INFO: renamed from: n */
    private final SQLiteProgram f19937n;

    public C4248k(SQLiteProgram sQLiteProgram) {
        AbstractC6232n.m31003e(sQLiteProgram, "delegate");
        this.f19937n = sQLiteProgram;
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: C */
    public void mo10398C(int i8, String str) {
        AbstractC6232n.m31003e(str, "value");
        this.f19937n.bindString(i8, str);
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: K */
    public void mo10399K(int i8, double d9) {
        this.f19937n.bindDouble(i8, d9);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19937n.close();
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: g */
    public void mo10402g(int i8, long j8) {
        this.f19937n.bindLong(i8, j8);
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: h */
    public void mo10403h(int i8) {
        this.f19937n.bindNull(i8);
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: j0 */
    public void mo10404j0(int i8, byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "value");
        this.f19937n.bindBlob(i8, bArr);
    }

    @Override // p237a2.InterfaceC3147f
    /* JADX INFO: renamed from: l */
    public void mo12258l() {
        this.f19937n.clearBindings();
    }
}
