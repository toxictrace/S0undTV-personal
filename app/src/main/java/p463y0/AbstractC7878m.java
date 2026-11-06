package p463y0;

import android.os.Build;
import android.os.IBinder;
import java.util.UUID;

/* JADX INFO: renamed from: y0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7878m {

    /* JADX INFO: renamed from: a */
    public static final int f34759a;

    /* JADX INFO: renamed from: b */
    public static final UUID f34760b;

    /* JADX INFO: renamed from: c */
    public static final UUID f34761c;

    /* JADX INFO: renamed from: d */
    public static final UUID f34762d;

    /* JADX INFO: renamed from: e */
    public static final UUID f34763e;

    /* JADX INFO: renamed from: f */
    public static final UUID f34764f;

    static {
        f34759a = Build.VERSION.SDK_INT >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
        f34760b = new UUID(0L, 0L);
        f34761c = new UUID(1186680826959645954L, -5988876978535335093L);
        f34762d = new UUID(-2129748144642739255L, 8654423357094679310L);
        f34763e = new UUID(-1301668207276963122L, -6645017420763422227L);
        f34764f = new UUID(-7348484286925749626L, -6083546864340672619L);
    }
}
