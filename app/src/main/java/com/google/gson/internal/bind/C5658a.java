package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p105L5.AbstractC1551b;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5658a extends AbstractC5685t {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC5686u f24556c = new a();

    /* JADX INFO: renamed from: a */
    private final Class f24557a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5685t f24558b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC5686u {
        a() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            Type type = typeToken.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeM7302g = AbstractC1551b.m7302g(type);
            return new C5658a(c5653e, c5653e.m28156n(TypeToken.get(typeM7302g)), AbstractC1551b.m7306k(typeM7302g));
        }
    }

    public C5658a(C5653e c5653e, AbstractC5685t abstractC5685t, Class cls) {
        this.f24558b = new C5669l(c5653e, abstractC5685t, cls);
        this.f24557a = cls;
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: b */
    public Object mo7334b(C1803a c1803a) throws IOException {
        if (c1803a.mo8611S0() == EnumC1804b.NULL) {
            c1803a.mo8609H0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c1803a.mo8616b();
        while (c1803a.mo8614Y()) {
            arrayList.add(this.f24558b.mo7334b(c1803a));
        }
        c1803a.mo8625r();
        int size = arrayList.size();
        if (!this.f24557a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f24557a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f24557a, size);
        for (int i8 = 0; i8 < size; i8++) {
            Array.set(objNewInstance, i8, arrayList.get(i8));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.AbstractC5685t
    /* JADX INFO: renamed from: d */
    public void mo7335d(C1805c c1805c, Object obj) throws IOException {
        if (obj == null) {
            c1805c.mo8647Y();
            return;
        }
        c1805c.mo8648c();
        int length = Array.getLength(obj);
        for (int i8 = 0; i8 < length; i8++) {
            this.f24558b.mo7335d(c1805c, Array.get(obj, i8));
        }
        c1805c.mo8650n();
    }
}
