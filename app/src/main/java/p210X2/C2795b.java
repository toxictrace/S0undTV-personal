package p210X2;

import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2795b implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final b f11733a;

    /* JADX INFO: renamed from: X2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: X2.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8068a implements b {
            C8068a() {
            }

            @Override // p210X2.C2795b.b
            /* JADX INFO: renamed from: a */
            public Class mo13214a() {
                return ByteBuffer.class;
            }

            @Override // p210X2.C2795b.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer mo13215b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2795b(new C8068a());
        }
    }

    /* JADX INFO: renamed from: X2.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        Class mo13214a();

        /* JADX INFO: renamed from: b */
        Object mo13215b(byte[] bArr);
    }

    /* JADX INFO: renamed from: X2.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d implements InterfaceC2808o {

        /* JADX INFO: renamed from: X2.b$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements b {
            a() {
            }

            @Override // p210X2.C2795b.b
            /* JADX INFO: renamed from: a */
            public Class mo13214a() {
                return InputStream.class;
            }

            @Override // p210X2.C2795b.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream mo13215b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2795b(new a());
        }
    }

    public C2795b(b bVar) {
        this.f11733a = bVar;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(byte[] bArr, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(bArr), new c(bArr, this.f11733a));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(byte[] bArr) {
        return true;
    }

    /* JADX INFO: renamed from: X2.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements InterfaceC4438d {

        /* JADX INFO: renamed from: n */
        private final byte[] f11735n;

        /* JADX INFO: renamed from: o */
        private final b f11736o;

        c(byte[] bArr, b bVar) {
            this.f11735n = bArr;
            this.f11736o = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return this.f11736o.mo13214a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: d */
        public EnumC2248a mo10857d() {
            return EnumC2248a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: e */
        public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
            aVar.mo11393f(this.f11736o.mo13215b(this.f11735n));
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
        }
    }
}
