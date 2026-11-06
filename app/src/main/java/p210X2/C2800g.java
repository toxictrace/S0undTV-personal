package p210X2;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2800g implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final d f11755a;

    /* JADX INFO: renamed from: X2.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final d f11756a;

        public a(d dVar) {
            this.f11756a = dVar;
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public final InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2800g(this.f11756a);
        }
    }

    /* JADX INFO: renamed from: X2.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b extends a {

        /* JADX INFO: renamed from: X2.g$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements d {
            a() {
            }

            @Override // p210X2.C2800g.d
            /* JADX INFO: renamed from: a */
            public Class mo13242a() {
                return ParcelFileDescriptor.class;
            }

            @Override // p210X2.C2800g.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo13243b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // p210X2.C2800g.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo13244c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* JADX INFO: renamed from: X2.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        Class mo13242a();

        /* JADX INFO: renamed from: b */
        void mo13243b(Object obj);

        /* JADX INFO: renamed from: c */
        Object mo13244c(File file);
    }

    /* JADX INFO: renamed from: X2.g$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e extends a {

        /* JADX INFO: renamed from: X2.g$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements d {
            a() {
            }

            @Override // p210X2.C2800g.d
            /* JADX INFO: renamed from: a */
            public Class mo13242a() {
                return InputStream.class;
            }

            @Override // p210X2.C2800g.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo13243b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p210X2.C2800g.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo13244c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public C2800g(d dVar) {
        this.f11755a = dVar;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2807n.a mo13207b(File file, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(file), new c(file, this.f11755a));
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo13206a(File file) {
        return true;
    }

    /* JADX INFO: renamed from: X2.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements InterfaceC4438d {

        /* JADX INFO: renamed from: n */
        private final File f11757n;

        /* JADX INFO: renamed from: o */
        private final d f11758o;

        /* JADX INFO: renamed from: p */
        private Object f11759p;

        c(File file, d dVar) {
            this.f11757n = file;
            this.f11758o = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return this.f11758o.mo13242a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
            Object obj = this.f11759p;
            if (obj != null) {
                try {
                    this.f11758o.mo13243b(obj);
                } catch (IOException unused) {
                }
            }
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
                Object objMo13244c = this.f11758o.mo13244c(this.f11757n);
                this.f11759p = objMo13244c;
                aVar.mo11393f(objMo13244c);
            } catch (FileNotFoundException e9) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e9);
                }
                aVar.mo11392c(e9);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
        }
    }
}
