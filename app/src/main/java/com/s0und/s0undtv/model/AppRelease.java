package com.s0und.s0undtv.model;

import androidx.annotation.Keep;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AppRelease implements Serializable {
    public static final int NO_UPDATE = -1;
    public static final int TYPE_BETA = 1;
    public static final int TYPE_EXPERIMENTAL = 2;
    public static final int TYPE_GOOGLE_PLAY = 3;
    public static final int TYPE_STABLE = 0;
    public String APK;
    public String ReleaseDate;
    public int ReleaseType;
    public int VersionCode;
    public String VersionName;
    public boolean hasChangeLog;
}
