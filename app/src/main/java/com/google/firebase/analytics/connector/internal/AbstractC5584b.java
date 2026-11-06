package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import p095K4.AbstractC1397C;
import p095K4.AbstractC1451w;
import p358m4.AbstractC6667y;

/* JADX INFO: renamed from: com.google.firebase.analytics.connector.internal.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5584b {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1397C f24175a = AbstractC1397C.m6367H("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");

    /* JADX INFO: renamed from: b */
    private static final AbstractC1451w f24176b = AbstractC1451w.m6721H("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c */
    private static final AbstractC1451w f24177c = AbstractC1451w.m6718E("auto", "app", "am");

    /* JADX INFO: renamed from: d */
    private static final AbstractC1451w f24178d = AbstractC1451w.m6717D("_r", "_dbg");

    /* JADX INFO: renamed from: e */
    private static final AbstractC1451w f24179e = new AbstractC1451w.a().m6736i(AbstractC6667y.f29349a).m6736i(AbstractC6667y.f29350b).m6738k();

    /* JADX INFO: renamed from: f */
    private static final AbstractC1451w f24180f = AbstractC1451w.m6717D("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f24181g = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m27786a(String str) {
        return !f24177c.contains(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m27787b(String str, Bundle bundle) {
        if (f24176b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        AbstractC1451w abstractC1451w = f24178d;
        int size = abstractC1451w.size();
        int i8 = 0;
        while (i8 < size) {
            boolean zContainsKey = bundle.containsKey((String) abstractC1451w.get(i8));
            i8++;
            if (zContainsKey) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m27788c(String str) {
        return !f24175a.contains(str);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m27789d(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (f24179e.contains(str2)) {
            return false;
        }
        AbstractC1451w abstractC1451w = f24180f;
        int size = abstractC1451w.size();
        int i8 = 0;
        while (i8 < size) {
            boolean zMatches = str2.matches((String) abstractC1451w.get(i8));
            i8++;
            if (zMatches) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27790e(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!m27786a(str) || bundle == null) {
            return false;
        }
        AbstractC1451w abstractC1451w = f24178d;
        int size = abstractC1451w.size();
        int i8 = 0;
        while (i8 < size) {
            boolean zContainsKey = bundle.containsKey((String) abstractC1451w.get(i8));
            i8++;
            if (zContainsKey) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    bundle.putString("_cis", "fiam_integration");
                    return true;
                }
            } else if (str.equals("fdl")) {
                bundle.putString("_cis", "fdl_integration");
                return true;
            }
        } else if (str.equals("fcm")) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        return false;
    }
}
