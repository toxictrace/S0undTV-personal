package com.s0und.s0undtv;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import androidx.lifecycle.C3780E;
import androidx.lifecycle.InterfaceC3819p;
import androidx.preference.C4032f;
import com.google.firebase.remoteconfig.C5616a;
import com.s0und.s0undtv.channels.RecommendationWorker;
import com.s0und.s0undtv.database.AppDatabase;
import com.s0und.s0undtv.helpers.C5834f;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.joda.time.ReadableInstant;
import p015B5.C0199m;
import p061G6.C0737e;
import p102L2.AbstractC1541a;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1622L;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.C1612B;
import p115M6.C1623M;
import p115M6.C1632W;
import p115M6.C1637a0;
import p211X3.AbstractC2842i;
import p320i2.AbstractC6310O;
import p320i2.C6301F;
import p320i2.EnumC6327i;
import p469y6.C7933j;
import p469y6.EnumC7932i;
import p478z6.C8004b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class MainApp extends Application {

    /* JADX INFO: renamed from: n */
    private InterfaceC3819p f24814n;

    /* JADX INFO: renamed from: o */
    private Runnable f24815o;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m28431a(MainApp mainApp, Handler handler) {
        mainApp.getClass();
        AbstractC1640c.f7059I = DateTime.now();
        handler.postDelayed(mainApp.f24815o, 300000L);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m28432b(MainApp mainApp, int i8) {
        List listMo37261g = AppDatabase.m28918c0(mainApp.getApplicationContext()).mo28920b0().mo37261g();
        if (listMo37261g.size() > i8) {
            try {
                Collections.sort(listMo37261g, new Comparator() { // from class: com.s0und.s0undtv.g
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((C7933j) obj2).m37236h().compareTo((ReadableInstant) ((C7933j) obj).m37236h());
                    }
                });
                List<C7933j> listSubList = listMo37261g.subList(i8, listMo37261g.size());
                if (listSubList.size() > 0) {
                    for (C7933j c7933j : listSubList) {
                        Log.d("MainApp", "CleanupVODHistory: " + c7933j.m37232d());
                        AppDatabase.m28918c0(mainApp.getApplicationContext()).mo28920b0().mo37259e(c7933j);
                    }
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
        List all = AppDatabase.m28918c0(mainApp.getApplicationContext()).mo28920b0().getAll();
        if (all.size() > i8) {
            try {
                Collections.sort(all, new Comparator() { // from class: com.s0und.s0undtv.h
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return MainApp.m28434d((C7933j) obj, (C7933j) obj2);
                    }
                });
                List<C7933j> listSubList2 = all.subList(i8, all.size());
                if (listSubList2.size() > 0) {
                    for (C7933j c7933j2 : listSubList2) {
                        Log.d("MainApp", "CleanupVODHistory: " + c7933j2.m37232d());
                        AppDatabase.m28918c0(mainApp.getApplicationContext()).mo28920b0().mo37259e(c7933j2);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                AbstractC1642e.m7753b(e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m28434d(C7933j c7933j, C7933j c7933j2) {
        return c7933j2.m37235g() - c7933j.m37235g();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m28435e(MainApp mainApp) {
        mainApp.getClass();
        AbstractC1640c.f7061K = AppDatabase.m28918c0(mainApp).mo28919a0().mo37210d(EnumC7932i.CHANNEL.name());
        AbstractC1640c.f7062L = AppDatabase.m28918c0(mainApp).mo28919a0().mo37210d(EnumC7932i.GAME.name());
    }

    /* JADX INFO: renamed from: f */
    private void m28436f() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
        if (sharedPreferencesM20542c == null || !"standalone".equals(AbstractC1641d.a.standalone.toString()) || sharedPreferencesM20542c.contains("pref_show_token_view")) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
        editorEdit.putBoolean("pref_show_token_view", true);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: g */
    private void m28437g() {
        final int i8 = 200;
        AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: com.s0und.s0undtv.d
            @Override // p102L2.AbstractC1541a.c
            /* JADX INFO: renamed from: a */
            public final void mo96a() {
                MainApp.m28432b(this.f25371a, i8);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    private void m28438h() {
        String lowerCase = Build.MODEL.toLowerCase();
        String lowerCase2 = Build.MANUFACTURER.toLowerCase();
        if (lowerCase.contains("mibox3") || lowerCase.contains("mibox4")) {
            m28443m();
        }
        if (lowerCase2.equals("philips") || lowerCase2.equals("amazon")) {
            m28449s();
        }
        if (lowerCase2.equals("amazon")) {
            m28444n();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m28439i(Context context) {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
        if (sharedPreferencesM20542c != null) {
            AbstractC1640c.f7060J = sharedPreferencesM20542c.getBoolean("pref_favorites_in_front_of_followed", true);
            AbstractC1541a.m7235a(new AbstractC1541a.c() { // from class: com.s0und.s0undtv.f
                @Override // p102L2.AbstractC1541a.c
                /* JADX INFO: renamed from: a */
                public final void mo96a() {
                    MainApp.m28435e(this.f25386a);
                }
            });
            C0737e.m3473q(sharedPreferencesM20542c);
            AbstractC1622L.m7630f(sharedPreferencesM20542c);
        }
        SharedPreferences sharedPreferences = getSharedPreferences("User", 0);
        if (sharedPreferences != null) {
            AbstractC1640c.f7087h = sharedPreferences.getBoolean("USER_LOGGED_OUT", false);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m28440j() {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(getApplicationContext());
        if (sharedPreferencesM20542c != null) {
            int i8 = Integer.parseInt(sharedPreferencesM20542c.getString("prefs_theme_color", "8"));
            int i9 = Integer.parseInt(sharedPreferencesM20542c.getString("prefs_accent_color", "0"));
            AbstractC1640c.f7064N = i8;
            AbstractC1640c.f7065O = i9;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m28441k() {
        if (AbstractC1640c.f7059I == null) {
            AbstractC1640c.f7059I = DateTime.now();
        }
        final Handler handler = new Handler();
        Runnable runnable = new Runnable() { // from class: com.s0und.s0undtv.e
            @Override // java.lang.Runnable
            public final void run() {
                MainApp.m28431a(this.f25380n, handler);
            }
        };
        this.f24815o = runnable;
        handler.post(runnable);
    }

    /* JADX INFO: renamed from: l */
    private void m28442l() {
        if (AbstractC1640c.f7067Q == null) {
            C1623M.m7632a(this);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m28443m() {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
            if (sharedPreferencesM20542c == null || sharedPreferencesM20542c.getBoolean("pref_dss_mibox_audio_sync_auto_on", false)) {
                return;
            }
            SharedPreferences.Editor editorEdit = C4032f.m20542c(getApplicationContext()).edit();
            editorEdit.putBoolean("pref_dss_mibox_audio_sync_auto_on", true);
            editorEdit.putBoolean("pref_dss_mibox_audio_sync", true);
            editorEdit.apply();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m28444n() {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
            if (sharedPreferencesM20542c == null || sharedPreferencesM20542c.contains("pref_peekview_no_card_animation") || sharedPreferencesM20542c.getBoolean("pref_peekview_no_card_animation", false)) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
            editorEdit.putBoolean("pref_peekview_no_card_animation", true);
            editorEdit.apply();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m28445o() {
        String string;
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
        if (sharedPreferencesM20542c == null || (string = sharedPreferencesM20542c.getString("pref_check_for_update_date", null)) == null || string.length() <= 0) {
            return;
        }
        try {
            if (Days.daysBetween(DateTime.parse(string), DateTime.now()).getDays() > 30) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
                editorEdit.putString("pref_check_for_update_date", null);
                editorEdit.putBoolean("pref_check_for_updates", true);
                editorEdit.apply();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: p */
    private void m28446p() {
        if (AbstractC5768b.f25359a) {
            try {
                SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
                if (sharedPreferencesM20542c != null && !sharedPreferencesM20542c.contains("pref_update_channel")) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
                    editorEdit.putString("pref_update_channel", "1");
                    editorEdit.apply();
                }
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m28447q() {
        C5616a.m27896i().m27906o(new C0199m.b().m744d(5L).m743c());
    }

    /* JADX INFO: renamed from: r */
    private void m28448r() {
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC6310O.m31238d(getApplicationContext()).mo31242c("Recommendations", EnumC6327i.REPLACE, (C6301F) new C6301F.a(RecommendationWorker.class, 30L, TimeUnit.MINUTES).m31250a());
        }
    }

    /* JADX INFO: renamed from: s */
    private void m28449s() {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
            if (sharedPreferencesM20542c == null || sharedPreferencesM20542c.getBoolean("pref_use_texture_view_auto_on", false)) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
            editorEdit.putBoolean("pref_use_texture_view_auto_on", true);
            editorEdit.putBoolean("pref_MV_texture_view", true);
            editorEdit.putBoolean("pref_preview_peek", true);
            editorEdit.apply();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m28450t() {
        if (AbstractC1640c.f7089j) {
            SharedPreferences.Editor editorEdit = getSharedPreferences("User", 0).edit();
            editorEdit.putString("TOKEN", "");
            editorEdit.putBoolean("IS_TURBO", false);
            editorEdit.commit();
        }
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(this);
        SharedPreferences sharedPreferences = getSharedPreferences("User", 0);
        if (sharedPreferencesM20542c != null && sharedPreferences != null && sharedPreferencesM20542c.getBoolean("reset_token_beta_113", true)) {
            AbstractC1640c.f7079b = "";
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putString("TOKEN", "");
            editorEdit2.apply();
            SharedPreferences.Editor editorEdit3 = sharedPreferencesM20542c.edit();
            editorEdit3.putBoolean("reset_token_beta_113", false);
            editorEdit3.apply();
        }
        SharedPreferences sharedPreferencesM20542c2 = C4032f.m20542c(this);
        if (sharedPreferencesM20542c2 == null || !sharedPreferencesM20542c2.getBoolean("reset_chat_delay_146", true)) {
            return;
        }
        sharedPreferencesM20542c2.edit().putString("prefs_chat_delay", "0").putBoolean("reset_chat_delay_146", false).apply();
    }

    /* JADX INFO: renamed from: u */
    private void m28451u() {
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC5769c.m28893a();
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(AbstractC2842i.m13350a("S0undTVNotification", getString(AbstractC5844p.f26057R), 3));
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m28452v(Context context) {
        SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
        if (sharedPreferencesM20542c != null) {
            int i8 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_stream_preview_quality", "0"));
            int i9 = Integer.parseInt(sharedPreferencesM20542c.getString("pref_peekview_preview_quality", "0"));
            AbstractC1641d.j jVar = AbstractC1641d.j.values()[i8];
            AbstractC1641d.j jVar2 = AbstractC1641d.j.values()[i9];
            AbstractC1640c.f7072V = AbstractC1641d.m7732c(jVar);
            AbstractC1640c.f7073W = AbstractC1641d.m7732c(jVar2);
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        C8004b.m37527i();
        C1612B.m7562j(this);
        m28440j();
        m28439i(this);
        AbstractC1640c.m7727c(getApplicationContext());
        C1637a0.m7709m(this);
        m28442l();
        m28452v(this);
        C5834f.m29338a(this);
        m28450t();
        m28436f();
        this.f24814n = new C5697a(this);
        C3780E.m18903n().mo14807s().mo19017a(this.f24814n);
        m28451u();
        m28441k();
        m28437g();
        C1632W.m7682j(this);
        m28448r();
        m28438h();
        m28446p();
        m28445o();
        m28447q();
    }
}
