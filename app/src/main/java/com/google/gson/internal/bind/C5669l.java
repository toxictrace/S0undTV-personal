package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p132O5.C1803a;
import p132O5.C1805c;

/* JADX INFO: renamed from: com.google.gson.internal.bind.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5669l extends AbstractC5685t {

    /* JADX INFO: renamed from: a */
    private final C5653e f24623a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5685t f24624b;

    /* JADX INFO: renamed from: c */
    private final Type f24625c;

    C5669l(C5653e c5653e, AbstractC5685t abstractC5685t, Type type) {
        this.f24623a = c5653e;
        this.f24624b = abstractC5685t;
        this.f24625c = type;
    }

    /* JADX INFO: renamed from: e */
    private static Type m28241e(Type type, Object obj) {
        if (obj != null) {
            return ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type;
        }
        return type;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m28242f(AbstractC5685t abstractC5685t) {
        AbstractC5685t abstractC5685tMo28171e;
        while ((abstractC5685t instanceof AbstractC5668k) && (abstractC5685tMo28171e = ((AbstractC5668k) abstractC5685t).mo28171e()) != abstractC5685t) {
            abstractC5685t = abstractC5685tMo28171e;
        }
        return abstractC5685t instanceof C5667j.c;
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: b */
    public Object mo7334b(C1803a c1803a) {
        return this.f24624b.mo7334b(c1803a);
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: d */
    public void mo7335d(C1805c c1805c, Object obj) {
        AbstractC5685t abstractC5685tM28156n = this.f24624b;
        Type typeM28241e = m28241e(this.f24625c, obj);
        if (typeM28241e != this.f24625c) {
            abstractC5685tM28156n = this.f24623a.m28156n(TypeToken.get(typeM28241e));
            if ((abstractC5685tM28156n instanceof C5667j.c) && !m28242f(this.f24624b)) {
                abstractC5685tM28156n = this.f24624b;
            }
        }
        abstractC5685tM28156n.mo7335d(c1805c, obj);
    }
}
