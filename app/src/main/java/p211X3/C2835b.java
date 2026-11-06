package p211X3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.s0und.s0undtv.model.AppRelease;
import org.joda.time.DateTimeConstants;
import p239a4.AbstractC3259m;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: renamed from: X3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2835b extends AbstractC4252a {

    /* JADX INFO: renamed from: n */
    final int f11872n;

    /* JADX INFO: renamed from: o */
    private final int f11873o;

    /* JADX INFO: renamed from: p */
    private final PendingIntent f11874p;

    /* JADX INFO: renamed from: q */
    private final String f11875q;

    /* JADX INFO: renamed from: r */
    public static final C2835b f11871r = new C2835b(0);
    public static final Parcelable.Creator<C2835b> CREATOR = new C2852s();

    C2835b(int i8, int i9, PendingIntent pendingIntent, String str) {
        this.f11872n = i8;
        this.f11873o = i9;
        this.f11874p = pendingIntent;
        this.f11875q = str;
    }

    /* JADX INFO: renamed from: o */
    static String m13337o(int i8) {
        if (i8 == 99) {
            return "UNFINISHED";
        }
        if (i8 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i8) {
            case AppRelease.NO_UPDATE /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return "SERVICE_INVALID";
            case DateTimeConstants.OCTOBER /* 10 */:
                return "DEVELOPER_ERROR";
            case DateTimeConstants.NOVEMBER /* 11 */:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i8) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i8 + ")";
                }
        }
    }

    /* JADX INFO: renamed from: d */
    public int m13338d() {
        return this.f11873o;
    }

    /* JADX INFO: renamed from: e */
    public String m13339e() {
        return this.f11875q;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2835b)) {
            return false;
        }
        C2835b c2835b = (C2835b) obj;
        return this.f11873o == c2835b.f11873o && AbstractC3259m.m14630a(this.f11874p, c2835b.f11874p) && AbstractC3259m.m14630a(this.f11875q, c2835b.f11875q);
    }

    public int hashCode() {
        return AbstractC3259m.m14631b(Integer.valueOf(this.f11873o), this.f11874p, this.f11875q);
    }

    /* JADX INFO: renamed from: l */
    public PendingIntent m13340l() {
        return this.f11874p;
    }

    /* JADX INFO: renamed from: m */
    public boolean m13341m() {
        return (this.f11873o == 0 || this.f11874p == null) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m13342n() {
        return this.f11873o == 0;
    }

    public String toString() {
        AbstractC3259m.a aVarM14632c = AbstractC3259m.m14632c(this);
        aVarM14632c.m14633a("statusCode", m13337o(this.f11873o));
        aVarM14632c.m14633a("resolution", this.f11874p);
        aVarM14632c.m14633a("message", this.f11875q);
        return aVarM14632c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int i9 = this.f11872n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, i9);
        AbstractC4254c.m22328j(parcel, 2, m13338d());
        AbstractC4254c.m22333o(parcel, 3, m13340l(), i8, false);
        AbstractC4254c.m22334p(parcel, 4, m13339e(), false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    public C2835b(int i8) {
        this(i8, null, null);
    }

    public C2835b(int i8, PendingIntent pendingIntent) {
        this(i8, pendingIntent, null);
    }

    public C2835b(int i8, PendingIntent pendingIntent, String str) {
        this(1, i8, pendingIntent, str);
    }
}
