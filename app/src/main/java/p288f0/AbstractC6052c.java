package p288f0;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: f0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6052c {

    /* JADX INFO: renamed from: a */
    protected int f27158a;

    /* JADX INFO: renamed from: b */
    protected ByteBuffer f27159b;

    /* JADX INFO: renamed from: c */
    private int f27160c;

    /* JADX INFO: renamed from: d */
    private int f27161d;

    /* JADX INFO: renamed from: e */
    AbstractC6053d f27162e = AbstractC6053d.m30541a();

    /* JADX INFO: renamed from: a */
    protected int m30536a(int i8) {
        return i8 + this.f27159b.getInt(i8);
    }

    /* JADX INFO: renamed from: b */
    protected int m30537b(int i8) {
        if (i8 < this.f27161d) {
            return this.f27159b.getShort(this.f27160c + i8);
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    protected void m30538c(int i8, ByteBuffer byteBuffer) {
        this.f27159b = byteBuffer;
        if (byteBuffer == null) {
            this.f27158a = 0;
            this.f27160c = 0;
            this.f27161d = 0;
        } else {
            this.f27158a = i8;
            int i9 = i8 - byteBuffer.getInt(i8);
            this.f27160c = i9;
            this.f27161d = this.f27159b.getShort(i9);
        }
    }

    /* JADX INFO: renamed from: d */
    protected int m30539d(int i8) {
        int i9 = i8 + this.f27158a;
        return i9 + this.f27159b.getInt(i9) + 4;
    }

    /* JADX INFO: renamed from: e */
    protected int m30540e(int i8) {
        int i9 = i8 + this.f27158a;
        return this.f27159b.getInt(i9 + this.f27159b.getInt(i9));
    }
}
