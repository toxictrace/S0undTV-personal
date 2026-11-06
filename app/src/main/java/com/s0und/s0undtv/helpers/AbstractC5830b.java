package com.s0und.s0undtv.helpers;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import p027D.AbstractC0275c;

/* JADX INFO: renamed from: com.s0und.s0undtv.helpers.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5830b {
    /* JADX INFO: renamed from: a */
    public static File m29333a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.getCacheDir();
        }
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null && externalCacheDir.canWrite()) {
            return externalCacheDir;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return (externalStorageDirectory == null || !externalStorageDirectory.canWrite()) ? context.getCacheDir() : externalStorageDirectory;
    }

    /* JADX INFO: renamed from: b */
    public static Uri m29334b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(new File(m29333a(context), "update.apk"));
        }
        return AbstractC0275c.m1202h(context, context.getApplicationContext().getPackageName() + ".provider", new File(context.getCacheDir(), "update.apk"));
    }
}
