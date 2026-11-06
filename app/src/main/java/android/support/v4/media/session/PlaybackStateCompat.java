package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@Deprecated
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C3305a();

    /* JADX INFO: renamed from: n */
    final int f13326n;

    /* JADX INFO: renamed from: o */
    final long f13327o;

    /* JADX INFO: renamed from: p */
    final long f13328p;

    /* JADX INFO: renamed from: q */
    final float f13329q;

    /* JADX INFO: renamed from: r */
    final long f13330r;

    /* JADX INFO: renamed from: s */
    final int f13331s;

    /* JADX INFO: renamed from: t */
    final CharSequence f13332t;

    /* JADX INFO: renamed from: u */
    final long f13333u;

    /* JADX INFO: renamed from: v */
    List f13334v;

    /* JADX INFO: renamed from: w */
    final long f13335w;

    /* JADX INFO: renamed from: x */
    final Bundle f13336x;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    @Deprecated
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C3304a();

        /* JADX INFO: renamed from: n */
        private final String f13337n;

        /* JADX INFO: renamed from: o */
        private final CharSequence f13338o;

        /* JADX INFO: renamed from: p */
        private final int f13339p;

        /* JADX INFO: renamed from: q */
        private final Bundle f13340q;

        /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C3304a implements Parcelable.Creator {
            C3304a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i8) {
                return new CustomAction[i8];
            }
        }

        CustomAction(Parcel parcel) {
            this.f13337n = parcel.readString();
            this.f13338o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f13339p = parcel.readInt();
            this.f13340q = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f13338o) + ", mIcon=" + this.f13339p + ", mExtras=" + this.f13340q;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f13337n);
            TextUtils.writeToParcel(this.f13338o, parcel, i8);
            parcel.writeInt(this.f13339p);
            parcel.writeBundle(this.f13340q);
        }
    }

    /* JADX INFO: renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3305a implements Parcelable.Creator {
        C3305a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i8) {
            return new PlaybackStateCompat[i8];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f13326n = parcel.readInt();
        this.f13327o = parcel.readLong();
        this.f13329q = parcel.readFloat();
        this.f13333u = parcel.readLong();
        this.f13328p = parcel.readLong();
        this.f13330r = parcel.readLong();
        this.f13332t = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f13334v = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f13335w = parcel.readLong();
        this.f13336x = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f13331s = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f13326n + ", position=" + this.f13327o + ", buffered position=" + this.f13328p + ", speed=" + this.f13329q + ", updated=" + this.f13333u + ", actions=" + this.f13330r + ", error code=" + this.f13331s + ", error message=" + this.f13332t + ", custom actions=" + this.f13334v + ", active item id=" + this.f13335w + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f13326n);
        parcel.writeLong(this.f13327o);
        parcel.writeFloat(this.f13329q);
        parcel.writeLong(this.f13333u);
        parcel.writeLong(this.f13328p);
        parcel.writeLong(this.f13330r);
        TextUtils.writeToParcel(this.f13332t, parcel, i8);
        parcel.writeTypedList(this.f13334v);
        parcel.writeLong(this.f13335w);
        parcel.writeBundle(this.f13336x);
        parcel.writeInt(this.f13331s);
    }
}
