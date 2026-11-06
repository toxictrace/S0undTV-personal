package p250b3;

import com.bumptech.glide.load.data.InterfaceC4439e;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: b3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4250a implements InterfaceC4439e {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f19939a;

    /* JADX INFO: renamed from: b3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC4439e.a {
        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: a */
        public Class mo22290a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4439e mo22291b(ByteBuffer byteBuffer) {
            return new C4250a(byteBuffer);
        }
    }

    public C4250a(ByteBuffer byteBuffer) {
        this.f19939a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4439e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo22287a() {
        this.f19939a.position(0);
        return this.f19939a;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4439e
    /* JADX INFO: renamed from: b */
    public void mo22288b() {
    }
}
