package p210X2;

import android.util.Log;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p357m3.C6626b;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: X2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2797d implements InterfaceC2807n {

    /* JADX INFO: renamed from: X2.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b implements InterfaceC2808o {
        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2797d();
        }
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(File file, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(file), new a(file));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(File file) {
        return true;
    }

    /* JADX INFO: renamed from: X2.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC4438d {

        /* JADX INFO: renamed from: n */
        private final File f11738n;

        a(File file) {
            this.f11738n = file;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: d */
        public EnumC2248a mo10857d() {
            return EnumC2248a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: e */
        public void mo10858e(EnumC4429j enumC4429j, InterfaceC4438d.a aVar) {
            try {
                aVar.mo11393f(AbstractC6715a.m32264a(this.f11738n));
            } catch (IOException e9) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e9);
                }
                aVar.mo11392c(e9);
            }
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
