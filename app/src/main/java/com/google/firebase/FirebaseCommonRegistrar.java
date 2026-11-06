package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p006A5.AbstractC0027e;
import p006A5.AbstractC0030h;
import p006A5.C0025c;
import p423t5.C7340f;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m27776a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? m27780e(installerPackageName) : "";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m27777b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m27778c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ String m27779d(Context context) {
        int i8 = Build.VERSION.SDK_INT;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return (i8 < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
    }

    /* JADX INFO: renamed from: e */
    private static String m27780e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0025c.m76c());
        arrayList.add(C7340f.m34579f());
        arrayList.add(AbstractC0030h.m84b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC0030h.m84b("fire-core", "22.0.0"));
        arrayList.add(AbstractC0030h.m84b("device-name", m27780e(Build.PRODUCT)));
        arrayList.add(AbstractC0030h.m84b("device-model", m27780e(Build.DEVICE)));
        arrayList.add(AbstractC0030h.m84b("device-brand", m27780e(Build.BRAND)));
        arrayList.add(AbstractC0030h.m85c("android-target-sdk", new AbstractC0030h.a() { // from class: Q4.i
            @Override // p006A5.AbstractC0030h.a
            /* JADX INFO: renamed from: a */
            public final String mo86a(Object obj) {
                return FirebaseCommonRegistrar.m27778c((Context) obj);
            }
        }));
        arrayList.add(AbstractC0030h.m85c("android-min-sdk", new AbstractC0030h.a() { // from class: Q4.j
            @Override // p006A5.AbstractC0030h.a
            /* JADX INFO: renamed from: a */
            public final String mo86a(Object obj) {
                return FirebaseCommonRegistrar.m27777b((Context) obj);
            }
        }));
        arrayList.add(AbstractC0030h.m85c("android-platform", new AbstractC0030h.a() { // from class: Q4.k
            @Override // p006A5.AbstractC0030h.a
            /* JADX INFO: renamed from: a */
            public final String mo86a(Object obj) {
                return FirebaseCommonRegistrar.m27779d((Context) obj);
            }
        }));
        arrayList.add(AbstractC0030h.m85c("android-installer", new AbstractC0030h.a() { // from class: Q4.l
            @Override // p006A5.AbstractC0030h.a
            /* JADX INFO: renamed from: a */
            public final String mo86a(Object obj) {
                return FirebaseCommonRegistrar.m27776a((Context) obj);
            }
        }));
        String strM81a = AbstractC0027e.m81a();
        if (strM81a != null) {
            arrayList.add(AbstractC0030h.m84b("kotlin", strM81a));
        }
        return arrayList;
    }
}
