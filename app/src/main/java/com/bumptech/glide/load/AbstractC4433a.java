package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p183U2.InterfaceC2529b;
import p238a3.C3176a0;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: com.bumptech.glide.load.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4433a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InputStream f20655a;

        a(InputStream inputStream) {
            this.f20655a = inputStream;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.l
        /* JADX INFO: renamed from: a */
        public ImageHeaderParser.ImageType mo23268a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14442e(this.f20655a);
            } finally {
                this.f20655a.reset();
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ByteBuffer f20656a;

        b(ByteBuffer byteBuffer) {
            this.f20656a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.l
        /* JADX INFO: renamed from: a */
        public ImageHeaderParser.ImageType mo23268a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo14438a(this.f20656a);
            } finally {
                AbstractC6715a.m32269f(this.f20656a);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f20657a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20658b;

        c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2529b interfaceC2529b) {
            this.f20657a = parcelFileDescriptorRewinder;
            this.f20658b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.l
        /* JADX INFO: renamed from: a */
        public ImageHeaderParser.ImageType mo23268a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C3176a0 c3176a0 = null;
            try {
                C3176a0 c3176a1 = new C3176a0(new FileInputStream(this.f20657a.mo22287a().getFileDescriptor()), this.f20658b);
                try {
                    ImageHeaderParser.ImageType imageTypeMo14442e = imageHeaderParser.mo14442e(c3176a1);
                    c3176a1.m14358c();
                    this.f20657a.mo22287a();
                    return imageTypeMo14442e;
                } catch (Throwable th) {
                    th = th;
                    c3176a0 = c3176a1;
                    if (c3176a0 != null) {
                        c3176a0.m14358c();
                    }
                    this.f20657a.mo22287a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements k {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ByteBuffer f20659a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20660b;

        d(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
            this.f20659a = byteBuffer;
            this.f20660b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.k
        /* JADX INFO: renamed from: a */
        public int mo23269a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo14441d(this.f20659a, this.f20660b);
            } finally {
                AbstractC6715a.m32269f(this.f20659a);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e implements k {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InputStream f20661a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20662b;

        e(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
            this.f20661a = inputStream;
            this.f20662b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.k
        /* JADX INFO: renamed from: a */
        public int mo23269a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14440c(this.f20661a, this.f20662b);
            } finally {
                this.f20661a.reset();
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements k {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f20663a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20664b;

        f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2529b interfaceC2529b) {
            this.f20663a = parcelFileDescriptorRewinder;
            this.f20664b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.k
        /* JADX INFO: renamed from: a */
        public int mo23269a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C3176a0 c3176a0 = null;
            try {
                C3176a0 c3176a1 = new C3176a0(new FileInputStream(this.f20663a.mo22287a().getFileDescriptor()), this.f20664b);
                try {
                    int iMo14440c = imageHeaderParser.mo14440c(c3176a1, this.f20664b);
                    c3176a1.m14358c();
                    this.f20663a.mo22287a();
                    return iMo14440c;
                } catch (Throwable th) {
                    th = th;
                    c3176a0 = c3176a1;
                    if (c3176a0 != null) {
                        c3176a0.m14358c();
                    }
                    this.f20663a.mo22287a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g implements j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ByteBuffer f20665a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20666b;

        g(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
            this.f20665a = byteBuffer;
            this.f20666b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.j
        /* JADX INFO: renamed from: a */
        public boolean mo23270a(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo14439b(this.f20665a, this.f20666b);
            } finally {
                AbstractC6715a.m32269f(this.f20665a);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h implements j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InputStream f20667a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20668b;

        h(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
            this.f20667a = inputStream;
            this.f20668b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.j
        /* JADX INFO: renamed from: a */
        public boolean mo23270a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo14443f(this.f20667a, this.f20668b);
            } finally {
                this.f20667a.reset();
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i implements j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ParcelFileDescriptorRewinder f20669a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2529b f20670b;

        i(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2529b interfaceC2529b) {
            this.f20669a = parcelFileDescriptorRewinder;
            this.f20670b = interfaceC2529b;
        }

        @Override // com.bumptech.glide.load.AbstractC4433a.j
        /* JADX INFO: renamed from: a */
        public boolean mo23270a(ImageHeaderParser imageHeaderParser) throws Throwable {
            C3176a0 c3176a0 = null;
            try {
                C3176a0 c3176a1 = new C3176a0(new FileInputStream(this.f20669a.mo22287a().getFileDescriptor()), this.f20670b);
                try {
                    boolean zMo14443f = imageHeaderParser.mo14443f(c3176a1, this.f20670b);
                    c3176a1.m14358c();
                    this.f20669a.mo22287a();
                    return zMo14443f;
                } catch (Throwable th) {
                    th = th;
                    c3176a0 = c3176a1;
                    if (c3176a0 != null) {
                        c3176a0.m14358c();
                    }
                    this.f20669a.mo22287a();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface j {
        /* JADX INFO: renamed from: a */
        boolean mo23270a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface k {
        /* JADX INFO: renamed from: a */
        int mo23269a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface l {
        /* JADX INFO: renamed from: a */
        ImageHeaderParser.ImageType mo23268a(ImageHeaderParser imageHeaderParser);
    }

    /* JADX INFO: renamed from: a */
    public static int m23256a(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2529b interfaceC2529b) {
        return m23259d(list, new f(parcelFileDescriptorRewinder, interfaceC2529b));
    }

    /* JADX INFO: renamed from: b */
    public static int m23257b(List list, InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3176a0(inputStream, interfaceC2529b);
        }
        inputStream.mark(5242880);
        return m23259d(list, new e(inputStream, interfaceC2529b));
    }

    /* JADX INFO: renamed from: c */
    public static int m23258c(List list, ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
        if (byteBuffer == null) {
            return -1;
        }
        return m23259d(list, new d(byteBuffer, interfaceC2529b));
    }

    /* JADX INFO: renamed from: d */
    private static int m23259d(List list, k kVar) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            int iMo23269a = kVar.mo23269a((ImageHeaderParser) list.get(i8));
            if (iMo23269a != -1) {
                return iMo23269a;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static ImageHeaderParser.ImageType m23260e(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2529b interfaceC2529b) {
        return m23263h(list, new c(parcelFileDescriptorRewinder, interfaceC2529b));
    }

    /* JADX INFO: renamed from: f */
    public static ImageHeaderParser.ImageType m23261f(List list, InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3176a0(inputStream, interfaceC2529b);
        }
        inputStream.mark(5242880);
        return m23263h(list, new a(inputStream));
    }

    /* JADX INFO: renamed from: g */
    public static ImageHeaderParser.ImageType m23262g(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m23263h(list, new b(byteBuffer));
    }

    /* JADX INFO: renamed from: h */
    private static ImageHeaderParser.ImageType m23263h(List list, l lVar) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            ImageHeaderParser.ImageType imageTypeMo23268a = lVar.mo23268a((ImageHeaderParser) list.get(i8));
            if (imageTypeMo23268a != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo23268a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m23264i(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC2529b interfaceC2529b) {
        return m23267l(list, new i(parcelFileDescriptorRewinder, interfaceC2529b));
    }

    /* JADX INFO: renamed from: j */
    public static boolean m23265j(List list, InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        if (inputStream == null) {
            return false;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C3176a0(inputStream, interfaceC2529b);
        }
        inputStream.mark(5242880);
        return m23267l(list, new h(inputStream, interfaceC2529b));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m23266k(List list, ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
        if (byteBuffer == null) {
            return false;
        }
        return m23267l(list, new g(byteBuffer, interfaceC2529b));
    }

    /* JADX INFO: renamed from: l */
    private static boolean m23267l(List list, j jVar) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (jVar.mo23270a((ImageHeaderParser) list.get(i8))) {
                return true;
            }
        }
        return false;
    }
}
