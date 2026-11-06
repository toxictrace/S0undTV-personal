package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p095K4.AbstractC1427d0;
import p095K4.AbstractC1435h0;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class SharedPreferencesEditorC4803i0 implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a */
    boolean f21367a;

    /* JADX INFO: renamed from: b */
    final Set f21368b;

    /* JADX INFO: renamed from: c */
    final Map f21369c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ SharedPreferencesC4812j0 f21370d;

    /* synthetic */ SharedPreferencesEditorC4803i0(SharedPreferencesC4812j0 sharedPreferencesC4812j0, byte[] bArr) {
        Objects.requireNonNull(sharedPreferencesC4812j0);
        this.f21370d = sharedPreferencesC4812j0;
        this.f21367a = false;
        this.f21368b = new HashSet();
        this.f21369c = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    private final void m24641a(String str, Object obj) {
        if (obj != null) {
            this.f21369c.put(str, obj);
        } else {
            remove(str);
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        this.f21367a = true;
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        if (this.f21367a) {
            this.f21370d.m24649a().clear();
        }
        SharedPreferencesC4812j0 sharedPreferencesC4812j0 = this.f21370d;
        Set set = this.f21368b;
        sharedPreferencesC4812j0.m24649a().keySet().removeAll(set);
        Map map = this.f21369c;
        for (Map.Entry entry : map.entrySet()) {
            sharedPreferencesC4812j0.m24649a().put((String) entry.getKey(), entry.getValue());
        }
        for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : sharedPreferencesC4812j0.m24650b()) {
            AbstractC1435h0 it = AbstractC1427d0.m6611k(set, map.keySet()).iterator();
            while (it.hasNext()) {
                onSharedPreferenceChangeListener.onSharedPreferenceChanged(sharedPreferencesC4812j0, (String) it.next());
            }
        }
        return (!this.f21367a && set.isEmpty() && map.isEmpty()) ? false : true;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z8) {
        m24641a(str, Boolean.valueOf(z8));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f9) {
        m24641a(str, Float.valueOf(f9));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i8) {
        m24641a(str, Integer.valueOf(i8));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j8) {
        m24641a(str, Long.valueOf(j8));
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        m24641a(str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        m24641a(str, set);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.f21368b.add(str);
        return this;
    }
}
