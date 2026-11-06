package p238a3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.AbstractC4433a;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C4445k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p183U2.InterfaceC2529b;
import p366n3.AbstractC6715a;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: a3.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
interface InterfaceC3171W {

    /* JADX INFO: renamed from: a3.W$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC3171W {

        /* JADX INFO: renamed from: a */
        private final C4445k f12976a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC2529b f12977b;

        /* JADX INFO: renamed from: c */
        private final List f12978c;

        b(InputStream inputStream, List list, InterfaceC2529b interfaceC2529b) {
            this.f12977b = (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b);
            this.f12978c = (List) AbstractC6725k.m32302e(list);
            this.f12976a = new C4445k(inputStream, interfaceC2529b);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: a */
        public int mo14342a() {
            return AbstractC4433a.m23257b(this.f12978c, this.f12976a.mo22287a(), this.f12977b);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: b */
        public Bitmap mo14343b(BitmapFactory.Options options) {
            return AbstractC3168T.m14322d(this.f12976a.mo22287a(), options, this);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: c */
        public boolean mo14344c() {
            return AbstractC4433a.m23265j(this.f12978c, this.f12976a.mo22287a(), this.f12977b);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: d */
        public void mo14345d() {
            this.f12976a.m23296c();
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: e */
        public ImageHeaderParser.ImageType mo14346e() {
            return AbstractC4433a.m23261f(this.f12978c, this.f12976a.mo22287a(), this.f12977b);
        }
    }

    /* JADX INFO: renamed from: a */
    int mo14342a();

    /* JADX INFO: renamed from: b */
    Bitmap mo14343b(BitmapFactory.Options options);

    /* JADX INFO: renamed from: c */
    boolean mo14344c();

    /* JADX INFO: renamed from: d */
    void mo14345d();

    /* JADX INFO: renamed from: e */
    ImageHeaderParser.ImageType mo14346e();

    /* JADX INFO: renamed from: a3.W$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC3171W {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f12972a;

        /* JADX INFO: renamed from: b */
        private final List f12973b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC2529b f12974c;

        /* JADX INFO: renamed from: d */
        private final boolean f12975d;

        a(ByteBuffer byteBuffer, List list, InterfaceC2529b interfaceC2529b, boolean z8) {
            this.f12972a = byteBuffer;
            this.f12973b = list;
            this.f12974c = interfaceC2529b;
            this.f12975d = z8;
        }

        /* JADX INFO: renamed from: f */
        private InputStream m14347f() {
            return AbstractC6715a.m32272i(AbstractC6715a.m32269f(this.f12972a));
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: a */
        public int mo14342a() {
            return AbstractC4433a.m23258c(this.f12973b, AbstractC6715a.m32269f(this.f12972a), this.f12974c);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: b */
        public Bitmap mo14343b(BitmapFactory.Options options) {
            return this.f12975d ? AbstractC3168T.m14320b(this.f12972a, options, this) : AbstractC3168T.m14322d(m14347f(), options, this);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: c */
        public boolean mo14344c() {
            return AbstractC4433a.m23266k(this.f12973b, AbstractC6715a.m32269f(this.f12972a), this.f12974c);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: e */
        public ImageHeaderParser.ImageType mo14346e() {
            return AbstractC4433a.m23262g(this.f12973b, AbstractC6715a.m32269f(this.f12972a));
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: d */
        public void mo14345d() {
        }
    }

    /* JADX INFO: renamed from: a3.W$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements InterfaceC3171W {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2529b f12979a;

        /* JADX INFO: renamed from: b */
        private final List f12980b;

        /* JADX INFO: renamed from: c */
        private final ParcelFileDescriptorRewinder f12981c;

        c(ParcelFileDescriptor parcelFileDescriptor, List list, InterfaceC2529b interfaceC2529b) {
            this.f12979a = (InterfaceC2529b) AbstractC6725k.m32302e(interfaceC2529b);
            this.f12980b = (List) AbstractC6725k.m32302e(list);
            this.f12981c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: a */
        public int mo14342a() {
            return AbstractC4433a.m23256a(this.f12980b, this.f12981c, this.f12979a);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: b */
        public Bitmap mo14343b(BitmapFactory.Options options) {
            return AbstractC3168T.m14321c(this.f12981c.mo22287a().getFileDescriptor(), options, this);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: c */
        public boolean mo14344c() {
            return AbstractC4433a.m23264i(this.f12980b, this.f12981c, this.f12979a);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: e */
        public ImageHeaderParser.ImageType mo14346e() {
            return AbstractC4433a.m23260e(this.f12980b, this.f12981c, this.f12979a);
        }

        @Override // p238a3.InterfaceC3171W
        /* JADX INFO: renamed from: d */
        public void mo14345d() {
        }
    }
}
