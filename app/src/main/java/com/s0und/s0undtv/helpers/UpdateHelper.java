package com.s0und.s0undtv.helpers;

import android.content.Context;
import android.content.Intent;
import com.google.gson.reflect.TypeToken;
import com.s0und.s0undtv.activities.UpdateActivity;
import com.s0und.s0undtv.model.AppRelease;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p115M6.AbstractC1642e;
import p115M6.C1612B;
import p115M6.InterfaceC1613C;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UpdateHelper {

    /* JADX INFO: renamed from: d */
    public static List f25644d = new ArrayList();

    /* JADX INFO: renamed from: a */
    WeakReference f25645a;

    /* JADX INFO: renamed from: b */
    AppRelease f25646b;

    /* JADX INFO: renamed from: c */
    AppRelease f25647c;

    public UpdateHelper(Context context) {
        WeakReference weakReference = new WeakReference(context);
        this.f25645a = weakReference;
        C1612B.m7560h((Context) weakReference.get(), "https://raw.githubusercontent.com/S0und/S0undTV/master/update.json").m7593I().m7601x(new TypeToken<List<AppRelease>>() { // from class: com.s0und.s0undtv.helpers.UpdateHelper.1
        }.getType(), new InterfaceC1613C() { // from class: com.s0und.s0undtv.helpers.h
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                UpdateHelper.m29325a(this.f25656a, exc, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29325a(UpdateHelper updateHelper, Exception exc, List list) {
        updateHelper.getClass();
        if (exc != null) {
            exc.printStackTrace();
            AbstractC1642e.m7753b(exc);
        }
        if (list == null || list.size() <= 0) {
            return;
        }
        updateHelper.m29327e(list);
        f25644d = list;
    }

    /* JADX INFO: renamed from: c */
    public static String m29326c(AppRelease appRelease) {
        int i8 = appRelease.ReleaseType;
        if (i8 != 0) {
            if (i8 != 1) {
                return null;
            }
            return "https://github.com/S0und/S0undTV/releases/download/beta/changelog.html";
        }
        return "https://github.com/S0und/S0undTV/releases/download/" + appRelease.VersionName + "/changelog.html";
    }

    /* JADX INFO: renamed from: e */
    private void m29327e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AppRelease appRelease = (AppRelease) it.next();
            int i8 = appRelease.ReleaseType;
            if (i8 == 0) {
                this.f25646b = appRelease;
            } else if (i8 == 1) {
                this.f25647c = appRelease;
            }
        }
        mo29328b();
    }

    /* JADX INFO: renamed from: b */
    abstract void mo29328b();

    /* JADX INFO: renamed from: d */
    protected void m29329d(AppRelease appRelease) {
        if (appRelease == null) {
            return;
        }
        try {
            Intent intent = new Intent((Context) this.f25645a.get(), (Class<?>) UpdateActivity.class);
            intent.putExtra("version", appRelease);
            intent.setFlags(268435456);
            ((Context) this.f25645a.get()).startActivity(intent);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
