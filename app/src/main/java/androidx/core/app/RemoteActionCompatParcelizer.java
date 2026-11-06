package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.AbstractC4184a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC4184a abstractC4184a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f15002a = (IconCompat) abstractC4184a.m21980v(remoteActionCompat.f15002a, 1);
        remoteActionCompat.f15003b = abstractC4184a.m21970l(remoteActionCompat.f15003b, 2);
        remoteActionCompat.f15004c = abstractC4184a.m21970l(remoteActionCompat.f15004c, 3);
        remoteActionCompat.f15005d = (PendingIntent) abstractC4184a.m21976r(remoteActionCompat.f15005d, 4);
        remoteActionCompat.f15006e = abstractC4184a.m21966h(remoteActionCompat.f15006e, 5);
        remoteActionCompat.f15007f = abstractC4184a.m21966h(remoteActionCompat.f15007f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC4184a abstractC4184a) {
        abstractC4184a.m21982x(false, false);
        abstractC4184a.m21961M(remoteActionCompat.f15002a, 1);
        abstractC4184a.m21952D(remoteActionCompat.f15003b, 2);
        abstractC4184a.m21952D(remoteActionCompat.f15004c, 3);
        abstractC4184a.m21956H(remoteActionCompat.f15005d, 4);
        abstractC4184a.m21984z(remoteActionCompat.f15006e, 5);
        abstractC4184a.m21984z(remoteActionCompat.f15007f, 6);
    }
}
