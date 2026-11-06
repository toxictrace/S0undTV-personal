package com.google.gson.internal.sql;

import com.google.gson.InterfaceC5686u;
import com.google.gson.internal.bind.C5660c;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: renamed from: com.google.gson.internal.sql.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5674d {

    /* JADX INFO: renamed from: a */
    public static final boolean f24700a;

    /* JADX INFO: renamed from: b */
    public static final C5660c.b f24701b;

    /* JADX INFO: renamed from: c */
    public static final C5660c.b f24702c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC5686u f24703d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC5686u f24704e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC5686u f24705f;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C5660c.b {
        a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.C5660c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Date mo28194a(java.util.Date date) {
            return new Date(date.getTime());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.sql.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends C5660c.b {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.C5660c.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timestamp mo28194a(java.util.Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z8;
        try {
            Class.forName("java.sql.Date");
            z8 = true;
        } catch (ClassNotFoundException unused) {
            z8 = false;
        }
        f24700a = z8;
        if (z8) {
            f24701b = new a(Date.class);
            f24702c = new b(Timestamp.class);
            f24703d = C5671a.f24694b;
            f24704e = C5672b.f24696b;
            f24705f = C5673c.f24698b;
            return;
        }
        f24701b = null;
        f24702c = null;
        f24703d = null;
        f24704e = null;
        f24705f = null;
    }
}
