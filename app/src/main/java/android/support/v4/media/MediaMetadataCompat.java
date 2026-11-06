package android.support.v4.media;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import p408s.C7161a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@Deprecated
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;

    /* JADX INFO: renamed from: o */
    static final C7161a f13306o;

    /* JADX INFO: renamed from: p */
    private static final String[] f13307p;

    /* JADX INFO: renamed from: q */
    private static final String[] f13308q;

    /* JADX INFO: renamed from: r */
    private static final String[] f13309r;

    /* JADX INFO: renamed from: n */
    final Bundle f13310n;

    /* JADX INFO: renamed from: android.support.v4.media.MediaMetadataCompat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3297a implements Parcelable.Creator {
        C3297a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat[] newArray(int i8) {
            return new MediaMetadataCompat[i8];
        }
    }

    static {
        C7161a c7161a = new C7161a();
        f13306o = c7161a;
        c7161a.put("android.media.metadata.TITLE", 1);
        c7161a.put("android.media.metadata.ARTIST", 1);
        c7161a.put("android.media.metadata.DURATION", 0);
        c7161a.put("android.media.metadata.ALBUM", 1);
        c7161a.put("android.media.metadata.AUTHOR", 1);
        c7161a.put("android.media.metadata.WRITER", 1);
        c7161a.put("android.media.metadata.COMPOSER", 1);
        c7161a.put("android.media.metadata.COMPILATION", 1);
        c7161a.put("android.media.metadata.DATE", 1);
        c7161a.put("android.media.metadata.YEAR", 0);
        c7161a.put("android.media.metadata.GENRE", 1);
        c7161a.put("android.media.metadata.TRACK_NUMBER", 0);
        c7161a.put("android.media.metadata.NUM_TRACKS", 0);
        c7161a.put("android.media.metadata.DISC_NUMBER", 0);
        c7161a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c7161a.put("android.media.metadata.ART", 2);
        c7161a.put("android.media.metadata.ART_URI", 1);
        c7161a.put("android.media.metadata.ALBUM_ART", 2);
        c7161a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c7161a.put("android.media.metadata.USER_RATING", 3);
        c7161a.put("android.media.metadata.RATING", 3);
        c7161a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c7161a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c7161a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c7161a.put("android.media.metadata.DISPLAY_ICON", 2);
        c7161a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c7161a.put("android.media.metadata.MEDIA_ID", 1);
        c7161a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c7161a.put("android.media.metadata.MEDIA_URI", 1);
        c7161a.put("android.media.metadata.ADVERTISEMENT", 0);
        c7161a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f13307p = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f13308q = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f13309r = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new C3297a();
    }

    MediaMetadataCompat(Parcel parcel) {
        this.f13310n = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeBundle(this.f13310n);
    }
}
