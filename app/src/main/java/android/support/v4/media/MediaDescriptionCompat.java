package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@Deprecated
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C3293a();

    /* JADX INFO: renamed from: n */
    private final String f13289n;

    /* JADX INFO: renamed from: o */
    private final CharSequence f13290o;

    /* JADX INFO: renamed from: p */
    private final CharSequence f13291p;

    /* JADX INFO: renamed from: q */
    private final CharSequence f13292q;

    /* JADX INFO: renamed from: r */
    private final Bitmap f13293r;

    /* JADX INFO: renamed from: s */
    private final Uri f13294s;

    /* JADX INFO: renamed from: t */
    private final Bundle f13295t;

    /* JADX INFO: renamed from: u */
    private final Uri f13296u;

    /* JADX INFO: renamed from: v */
    private MediaDescription f13297v;

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3293a implements Parcelable.Creator {
        C3293a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.m14734a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i8) {
            return new MediaDescriptionCompat[i8];
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C3294b {
        /* JADX INFO: renamed from: a */
        static MediaDescription m14738a(MediaDescription.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: b */
        static MediaDescription.Builder m14739b() {
            return new MediaDescription.Builder();
        }

        /* JADX INFO: renamed from: c */
        static CharSequence m14740c(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        /* JADX INFO: renamed from: d */
        static Bundle m14741d(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        /* JADX INFO: renamed from: e */
        static Bitmap m14742e(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        /* JADX INFO: renamed from: f */
        static Uri m14743f(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        /* JADX INFO: renamed from: g */
        static String m14744g(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        /* JADX INFO: renamed from: h */
        static CharSequence m14745h(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        /* JADX INFO: renamed from: i */
        static CharSequence m14746i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        /* JADX INFO: renamed from: j */
        static void m14747j(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }

        /* JADX INFO: renamed from: k */
        static void m14748k(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        /* JADX INFO: renamed from: l */
        static void m14749l(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        /* JADX INFO: renamed from: m */
        static void m14750m(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        /* JADX INFO: renamed from: n */
        static void m14751n(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        /* JADX INFO: renamed from: o */
        static void m14752o(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        /* JADX INFO: renamed from: p */
        static void m14753p(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C3295c {
        /* JADX INFO: renamed from: a */
        static Uri m14754a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }

        /* JADX INFO: renamed from: b */
        static void m14755b(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.MediaDescriptionCompat$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C3296d {

        /* JADX INFO: renamed from: a */
        private String f13298a;

        /* JADX INFO: renamed from: b */
        private CharSequence f13299b;

        /* JADX INFO: renamed from: c */
        private CharSequence f13300c;

        /* JADX INFO: renamed from: d */
        private CharSequence f13301d;

        /* JADX INFO: renamed from: e */
        private Bitmap f13302e;

        /* JADX INFO: renamed from: f */
        private Uri f13303f;

        /* JADX INFO: renamed from: g */
        private Bundle f13304g;

        /* JADX INFO: renamed from: h */
        private Uri f13305h;

        /* JADX INFO: renamed from: a */
        public MediaDescriptionCompat m14756a() {
            return new MediaDescriptionCompat(this.f13298a, this.f13299b, this.f13300c, this.f13301d, this.f13302e, this.f13303f, this.f13304g, this.f13305h);
        }

        /* JADX INFO: renamed from: b */
        public C3296d m14757b(CharSequence charSequence) {
            this.f13301d = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C3296d m14758c(Bundle bundle) {
            this.f13304g = bundle;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public C3296d m14759d(Bitmap bitmap) {
            this.f13302e = bitmap;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C3296d m14760e(Uri uri) {
            this.f13303f = uri;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public C3296d m14761f(String str) {
            this.f13298a = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C3296d m14762g(Uri uri) {
            this.f13305h = uri;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public C3296d m14763h(CharSequence charSequence) {
            this.f13300c = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C3296d m14764i(CharSequence charSequence) {
            this.f13299b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f13289n = str;
        this.f13290o = charSequence;
        this.f13291p = charSequence2;
        this.f13292q = charSequence3;
        this.f13293r = bitmap;
        this.f13294s = uri;
        this.f13295t = bundle;
        this.f13296u = uri2;
    }

    /* JADX INFO: renamed from: a */
    public static MediaDescriptionCompat m14734a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        C3296d c3296d = new C3296d();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c3296d.m14761f(C3294b.m14744g(mediaDescription));
        c3296d.m14764i(C3294b.m14746i(mediaDescription));
        c3296d.m14763h(C3294b.m14745h(mediaDescription));
        c3296d.m14757b(C3294b.m14740c(mediaDescription));
        c3296d.m14759d(C3294b.m14742e(mediaDescription));
        c3296d.m14760e(C3294b.m14743f(mediaDescription));
        Bundle bundleM14770b = MediaSessionCompat.m14770b(C3294b.m14741d(mediaDescription));
        if (bundleM14770b != null) {
            bundleM14770b = new Bundle(bundleM14770b);
        }
        Uri uri = bundleM14770b != null ? (Uri) bundleM14770b.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleM14770b;
        } else if (!bundleM14770b.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleM14770b.size() != 2) {
            bundleM14770b.remove("android.support.v4.media.description.MEDIA_URI");
            bundleM14770b.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleM14770b;
        }
        c3296d.m14758c(bundle);
        if (uri != null) {
            c3296d.m14762g(uri);
        } else {
            c3296d.m14762g(C3295c.m14754a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatM14756a = c3296d.m14756a();
        mediaDescriptionCompatM14756a.f13297v = mediaDescription;
        return mediaDescriptionCompatM14756a;
    }

    /* JADX INFO: renamed from: c */
    public Object m14735c() {
        MediaDescription mediaDescription = this.f13297v;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderM14739b = C3294b.m14739b();
        C3294b.m14751n(builderM14739b, this.f13289n);
        C3294b.m14753p(builderM14739b, this.f13290o);
        C3294b.m14752o(builderM14739b, this.f13291p);
        C3294b.m14747j(builderM14739b, this.f13292q);
        C3294b.m14749l(builderM14739b, this.f13293r);
        C3294b.m14750m(builderM14739b, this.f13294s);
        C3294b.m14748k(builderM14739b, this.f13295t);
        C3295c.m14755b(builderM14739b, this.f13296u);
        MediaDescription mediaDescriptionM14738a = C3294b.m14738a(builderM14739b);
        this.f13297v = mediaDescriptionM14738a;
        return mediaDescriptionM14738a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f13290o) + ", " + ((Object) this.f13291p) + ", " + ((Object) this.f13292q);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        ((MediaDescription) m14735c()).writeToParcel(parcel, i8);
    }
}
