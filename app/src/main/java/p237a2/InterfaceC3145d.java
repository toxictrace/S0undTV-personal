package p237a2;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: renamed from: a2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3145d extends Closeable {
    /* JADX INFO: renamed from: A */
    void mo12224A();

    /* JADX INFO: renamed from: B */
    void mo12225B(String str);

    /* JADX INFO: renamed from: E */
    Cursor mo12226E(InterfaceC3148g interfaceC3148g, CancellationSignal cancellationSignal);

    /* JADX INFO: renamed from: H */
    InterfaceC3149h mo12227H(String str);

    /* JADX INFO: renamed from: L */
    void mo12228L();

    /* JADX INFO: renamed from: Q0 */
    boolean mo12229Q0();

    /* JADX INFO: renamed from: b0 */
    boolean mo12230b0();

    /* JADX INFO: renamed from: e0 */
    void mo12231e0();

    /* JADX INFO: renamed from: f0 */
    void mo12232f0(String str, Object[] objArr);

    /* JADX INFO: renamed from: h0 */
    void mo12233h0();

    /* JADX INFO: renamed from: i */
    String mo12234i();

    /* JADX INFO: renamed from: i0 */
    int mo12235i0(String str, int i8, ContentValues contentValues, String str2, Object[] objArr);

    boolean isOpen();

    /* JADX INFO: renamed from: j */
    boolean mo12236j();

    /* JADX INFO: renamed from: o */
    void mo12237o();

    /* JADX INFO: renamed from: r0 */
    Cursor mo12239r0(String str);

    /* JADX INFO: renamed from: t0 */
    void mo12240t0();

    /* JADX INFO: renamed from: w */
    List mo12241w();

    /* JADX INFO: renamed from: z0 */
    Cursor mo12242z0(InterfaceC3148g interfaceC3148g);
}
