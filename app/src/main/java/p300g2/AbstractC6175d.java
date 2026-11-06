package p300g2;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.media.tv.TvContract;
import android.util.Log;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: g2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6175d {
    /* JADX INFO: renamed from: a */
    public static boolean m30857a(Context context, long j8, Bitmap bitmap) {
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(TvContract.buildChannelLogoUri(j8));
            try {
                boolean zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                outputStreamOpenOutputStream.flush();
                outputStreamOpenOutputStream.close();
                return zCompress;
            } catch (Throwable th) {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (SQLiteException | IOException e9) {
            Log.i("ChannelLogoUtils", "Failed to store the logo to the system content provider.\n", e9);
            return false;
        }
    }
}
