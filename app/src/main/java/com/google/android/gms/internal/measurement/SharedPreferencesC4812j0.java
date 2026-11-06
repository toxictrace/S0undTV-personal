package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesC4812j0 implements SharedPreferences {

    /* JADX INFO: renamed from: a */
    private final Map f21412a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Set f21413b = new HashSet();

    /* JADX INFO: renamed from: c */
    private final Object m24648c(String str, Object obj) {
        Object obj2 = this.f21412a.get(str);
        return obj2 != null ? obj2 : obj;
    }

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Map m24649a() {
        return this.f21412a;
    }

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Set m24650b() {
        return this.f21413b;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.f21412a.containsKey(str);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC4803i0(this, null);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        return this.f21412a;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z8) {
        return ((Boolean) m24648c(str, Boolean.valueOf(z8))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f9) {
        return ((Float) m24648c(str, Float.valueOf(f9))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i8) {
        return ((Integer) m24648c(str, Integer.valueOf(i8))).intValue();
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j8) {
        return ((Long) m24648c(str, Long.valueOf(j8))).longValue();
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return (String) m24648c(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        return (Set) m24648c(str, set);
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f21413b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f21413b.remove(onSharedPreferenceChangeListener);
    }
}
