package com.google.gson.internal.sql;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.C5679n;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.sql.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5671a extends AbstractC5685t {

    /* JADX INFO: renamed from: b */
    static final InterfaceC5686u f24694b = new a();

    /* JADX INFO: renamed from: a */
    private final DateFormat f24695a;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5686u {
        a() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() == Date.class) {
                return new C5671a(aVar);
            }
            return null;
        }
    }

    /* synthetic */ C5671a(a aVar) {
        this();
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date mo7334b(C1803a c1803a) throws IOException {
        Date date;
        if (c1803a.mo8611S0() == EnumC1804b.NULL) {
            c1803a.mo8609H0();
            return null;
        }
        String strMo8610M0 = c1803a.mo8610M0();
        synchronized (this) {
            TimeZone timeZone = this.f24695a.getTimeZone();
            try {
                try {
                    date = new Date(this.f24695a.parse(strMo8610M0).getTime());
                    this.f24695a.setTimeZone(timeZone);
                } catch (ParseException e9) {
                    throw new C5679n("Failed parsing '" + strMo8610M0 + "' as SQL Date; at path " + c1803a.mo8612V(), e9);
                }
            } catch (Throwable th) {
                this.f24695a.setTimeZone(timeZone);
                throw th;
            }
        }
        return date;
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo7335d(C1805c c1805c, Date date) throws IOException {
        String str;
        if (date == null) {
            c1805c.mo8647Y();
            return;
        }
        synchronized (this) {
            str = this.f24695a.format((java.util.Date) date);
        }
        c1805c.mo8644M0(str);
    }

    private C5671a() {
        this.f24695a = new SimpleDateFormat("MMM d, yyyy");
    }
}
