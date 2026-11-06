package androidx.media;

import android.util.SparseIntArray;
import org.joda.time.DateTimeConstants;
import p310h2.InterfaceC6256a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AudioAttributesCompat implements InterfaceC6256a {

    /* JADX INFO: renamed from: b */
    private static final SparseIntArray f17347b;

    /* JADX INFO: renamed from: c */
    private static final int[] f17348c;

    /* JADX INFO: renamed from: a */
    public AudioAttributesImpl f17349a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17347b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        f17348c = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    /* JADX INFO: renamed from: a */
    static int m19072a(boolean z8, int i8, int i9) {
        if ((i8 & 1) == 1) {
            return z8 ? 1 : 7;
        }
        if ((i8 & 4) == 4) {
            return z8 ? 0 : 6;
        }
        switch (i9) {
            case 0:
            case 1:
            case DateTimeConstants.DECEMBER /* 12 */:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z8 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case DateTimeConstants.SEPTEMBER /* 9 */:
            case DateTimeConstants.OCTOBER /* 10 */:
                return 5;
            case 6:
                return 2;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (!z8) {
                    return 3;
                }
                throw new IllegalArgumentException("Unknown usage value " + i9 + " in audio attributes");
        }
    }

    /* JADX INFO: renamed from: b */
    static String m19073b(int i8) {
        switch (i8) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case DateTimeConstants.OCTOBER /* 10 */:
                return "USAGE_NOTIFICATION_EVENT";
            case DateTimeConstants.NOVEMBER /* 11 */:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case DateTimeConstants.DECEMBER /* 12 */:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return "unknown usage " + i8;
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f17349a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f17349a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f17349a);
    }

    public int hashCode() {
        return this.f17349a.hashCode();
    }

    public String toString() {
        return this.f17349a.toString();
    }
}
