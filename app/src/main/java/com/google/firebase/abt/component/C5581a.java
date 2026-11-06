package com.google.firebase.abt.component;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import p158R4.C2265c;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: com.google.firebase.abt.component.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5581a {

    /* JADX INFO: renamed from: a */
    private final Map f24168a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Context f24169b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7433b f24170c;

    protected C5581a(Context context, InterfaceC7433b interfaceC7433b) {
        this.f24169b = context;
        this.f24170c = interfaceC7433b;
    }

    /* JADX INFO: renamed from: a */
    protected C2265c m27782a(String str) {
        return new C2265c(this.f24169b, this.f24170c, str);
    }

    /* JADX INFO: renamed from: b */
    public synchronized C2265c m27783b(String str) {
        try {
            if (!this.f24168a.containsKey(str)) {
                this.f24168a.put(str, m27782a(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C2265c) this.f24168a.get(str);
    }
}
