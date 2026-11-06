package com.google.android.gms.measurement.internal;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4967A extends AbstractC4979B3 {

    /* JADX INFO: renamed from: c */
    private long f21711c;

    /* JADX INFO: renamed from: d */
    private String f21712d;

    C4967A(C5140X2 c5140x2) {
        super(c5140x2);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4979B3
    /* JADX INFO: renamed from: i */
    protected final boolean mo25148i() {
        Calendar calendar = Calendar.getInstance();
        this.f21711c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f21712d = sb.toString();
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final long m25149o() {
        m25171l();
        return this.f21711c;
    }

    /* JADX INFO: renamed from: p */
    public final String m25150p() {
        m25171l();
        return this.f21712d;
    }
}
