package p210X2;

import android.util.Base64;
import com.bumptech.glide.EnumC4429j;
import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p357m3.C6626b;

/* JADX INFO: renamed from: X2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2798e implements InterfaceC2807n {

    /* JADX INFO: renamed from: a */
    private final a f11739a;

    /* JADX INFO: renamed from: X2.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        Class mo13221a();

        /* JADX INFO: renamed from: b */
        void mo13222b(Object obj);

        /* JADX INFO: renamed from: c */
        Object mo13223c(String str);
    }

    /* JADX INFO: renamed from: X2.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements InterfaceC2808o {

        /* JADX INFO: renamed from: a */
        private final a f11743a = new a();

        /* JADX INFO: renamed from: X2.e$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements a {
            a() {
            }

            @Override // p210X2.C2798e.a
            /* JADX INFO: renamed from: a */
            public Class mo13221a() {
                return InputStream.class;
            }

            @Override // p210X2.C2798e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo13222b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p210X2.C2798e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo13223c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // p210X2.InterfaceC2808o
        /* JADX INFO: renamed from: c */
        public InterfaceC2807n mo13211c(C2811r c2811r) {
            return new C2798e(this.f11743a);
        }
    }

    public C2798e(a aVar) {
        this.f11739a = aVar;
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: a */
    public boolean mo13206a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // p210X2.InterfaceC2807n
    /* JADX INFO: renamed from: b */
    public InterfaceC2807n.a mo13207b(Object obj, int i8, int i9, C2256i c2256i) {
        return new InterfaceC2807n.a(new C6626b(obj), new b(obj.toString(), this.f11739a));
    }

    /* JADX INFO: renamed from: X2.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC4438d {

        /* JADX INFO: renamed from: n */
        private final String f11740n;

        /* JADX INFO: renamed from: o */
        private final a f11741o;

        /* JADX INFO: renamed from: p */
        private Object f11742p;

        b(String str, a aVar) {
            this.f11740n = str;
            this.f11741o = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: a */
        public Class mo10855a() {
            return this.f11741o.mo13221a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        /* JADX INFO: renamed from: b */
        public void mo10856b() {
            try {
                this.f11741o.mo13222b(this.f11742p);
            } catch (IOException unused) {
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
                Object objMo13223c = this.f11741o.mo13223c(this.f11740n);
                this.f11742p = objMo13223c;
                aVar.mo11393f(objMo13223c);
            } catch (IllegalArgumentException e9) {
                aVar.mo11392c(e9);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d
        public void cancel() {
        }
    }
}
