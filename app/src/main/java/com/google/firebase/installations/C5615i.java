package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p450w5.AbstractC7730d;
import p468y5.C7923b;
import p468y5.InterfaceC7922a;

/* JADX INFO: renamed from: com.google.firebase.installations.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5615i {

    /* JADX INFO: renamed from: b */
    public static final long f24281b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c */
    private static final Pattern f24282c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d */
    private static C5615i f24283d;

    /* JADX INFO: renamed from: a */
    private final InterfaceC7922a f24284a;

    private C5615i(InterfaceC7922a interfaceC7922a) {
        this.f24284a = interfaceC7922a;
    }

    /* JADX INFO: renamed from: c */
    public static C5615i m27879c() {
        return m27880d(C7923b.m37206b());
    }

    /* JADX INFO: renamed from: d */
    public static C5615i m27880d(InterfaceC7922a interfaceC7922a) {
        if (f24283d == null) {
            f24283d = new C5615i(interfaceC7922a);
        }
        return f24283d;
    }

    /* JADX INFO: renamed from: g */
    static boolean m27881g(String str) {
        return f24282c.matcher(str).matches();
    }

    /* JADX INFO: renamed from: h */
    static boolean m27882h(String str) {
        return str.contains(":");
    }

    /* JADX INFO: renamed from: a */
    public long m27883a() {
        return this.f24284a.mo37205a();
    }

    /* JADX INFO: renamed from: b */
    public long m27884b() {
        return TimeUnit.MILLISECONDS.toSeconds(m27883a());
    }

    /* JADX INFO: renamed from: e */
    public long m27885e() {
        return (long) (Math.random() * 1000.0d);
    }

    /* JADX INFO: renamed from: f */
    public boolean m27886f(AbstractC7730d abstractC7730d) {
        return TextUtils.isEmpty(abstractC7730d.mo35577b()) || abstractC7730d.mo35583h() + abstractC7730d.mo35578c() < m27884b() + f24281b;
    }
}
