package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.C5679n;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import p105L5.AbstractC1554e;
import p105L5.AbstractC1560k;
import p114M5.AbstractC1610a;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5660c extends AbstractC5685t {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC5686u f24562c = new a();

    /* JADX INFO: renamed from: a */
    private final b f24563a;

    /* JADX INFO: renamed from: b */
    private final List f24564b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5686u {
        a() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            a aVar = null;
            if (typeToken.getRawType() != Date.class) {
                return null;
            }
            int i8 = 2;
            return new C5660c(b.f24565b, i8, i8, aVar);
        }

        public String toString() {
            return "DefaultDateTypeAdapter#DEFAULT_STYLE_FACTORY";
        }
    }

    /* synthetic */ C5660c(b bVar, int i8, int i9, a aVar) {
        this(bVar, i8, i9);
    }

    /* JADX INFO: renamed from: e */
    private Date m28191e(C1803a c1803a) throws IOException {
        String strMo8610M0 = c1803a.mo8610M0();
        synchronized (this.f24564b) {
            try {
                for (DateFormat dateFormat : this.f24564b) {
                    TimeZone timeZone = dateFormat.getTimeZone();
                    try {
                        try {
                            Date date = dateFormat.parse(strMo8610M0);
                            dateFormat.setTimeZone(timeZone);
                            return date;
                        } catch (Throwable th) {
                            dateFormat.setTimeZone(timeZone);
                            throw th;
                        }
                    } catch (ParseException unused) {
                        dateFormat.setTimeZone(timeZone);
                    }
                }
                try {
                    return AbstractC1610a.m7551c(strMo8610M0, new ParsePosition(0));
                } catch (ParseException e9) {
                    throw new C5679n("Failed parsing '" + strMo8610M0 + "' as Date; at path " + c1803a.mo8612V(), e9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date mo7334b(C1803a c1803a) throws IOException {
        if (c1803a.mo8611S0() == EnumC1804b.NULL) {
            c1803a.mo8609H0();
            return null;
        }
        return this.f24563a.mo28194a(m28191e(c1803a));
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo7335d(C1805c c1805c, Date date) throws IOException {
        String str;
        if (date == null) {
            c1805c.mo8647Y();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f24564b.get(0);
        synchronized (this.f24564b) {
            str = dateFormat.format(date);
        }
        c1805c.mo8644M0(str);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f24564b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private C5660c(b bVar, int i8, int i9) {
        ArrayList arrayList = new ArrayList();
        this.f24564b = arrayList;
        Objects.requireNonNull(bVar);
        this.f24563a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i8, i9, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i8, i9));
        }
        if (AbstractC1554e.m7338c()) {
            arrayList.add(AbstractC1560k.m7363c(i8, i9));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: b */
        public static final b f24565b = new a(Date.class);

        /* JADX INFO: renamed from: a */
        private final Class f24566a;

        protected b(Class cls) {
            this.f24566a = cls;
        }

        /* JADX INFO: renamed from: a */
        protected abstract Date mo28194a(Date date);

        /* JADX INFO: renamed from: com.google.gson.internal.bind.c$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends b {
            a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.C5660c.b
            /* JADX INFO: renamed from: a */
            protected Date mo28194a(Date date) {
                return date;
            }
        }
    }
}
