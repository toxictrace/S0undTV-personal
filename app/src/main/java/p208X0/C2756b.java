package p208X0;

import java.nio.ByteBuffer;
import java.util.List;
import p019C0.AbstractC0236i;

/* JADX INFO: renamed from: X0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2756b {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f11513a = ByteBuffer.allocateDirect(500);

    /* JADX INFO: renamed from: b */
    private AbstractC0236i.f f11514b;

    /* JADX INFO: renamed from: a */
    private boolean m12963a(AbstractC0236i.e eVar, boolean z8) {
        AbstractC0236i.f fVar;
        AbstractC0236i.b bVarM918b;
        int i8 = eVar.f845a;
        if (i8 == 2 || i8 == 15) {
            return true;
        }
        if (i8 != 3 || z8) {
            return ((i8 != 6 && i8 != 3) || (fVar = this.f11514b) == null || (bVarM918b = AbstractC0236i.b.m918b(fVar, eVar)) == null || bVarM918b.m919a()) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m12964b() {
        ByteBuffer byteBuffer = this.f11513a;
        byteBuffer.position(byteBuffer.limit());
    }

    /* JADX INFO: renamed from: f */
    private void m12965f(List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (((AbstractC0236i.e) list.get(i8)).f845a == 1) {
                this.f11514b = AbstractC0236i.f.m921a((AbstractC0236i.e) list.get(i8));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12966c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, iPosition + 500));
        this.f11513a.clear();
        this.f11513a.put(byteBuffer);
        this.f11513a.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: d */
    public void m12967d() {
        this.f11514b = null;
        m12964b();
    }

    /* JADX INFO: renamed from: e */
    public int m12968e(ByteBuffer byteBuffer, boolean z8) {
        if (this.f11513a.hasRemaining()) {
            m12965f(AbstractC0236i.m916f(this.f11513a));
            m12964b();
        }
        List listM916f = AbstractC0236i.m916f(byteBuffer);
        m12965f(listM916f);
        int size = listM916f.size() - 1;
        int i8 = 0;
        while (size >= 0 && m12963a((AbstractC0236i.e) listM916f.get(size), z8)) {
            if (((AbstractC0236i.e) listM916f.get(size)).f845a == 6 || ((AbstractC0236i.e) listM916f.get(size)).f845a == 3) {
                i8++;
            }
            size--;
        }
        if (i8 > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? ((AbstractC0236i.e) listM916f.get(size)).f847c.limit() : byteBuffer.position();
    }
}
