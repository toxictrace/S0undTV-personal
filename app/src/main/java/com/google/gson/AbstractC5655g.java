package com.google.gson;

import java.io.IOException;
import java.io.StringWriter;
import p105L5.AbstractC1563n;
import p132O5.C1805c;

/* JADX INFO: renamed from: com.google.gson.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5655g {
    /* JADX INFO: renamed from: b */
    public boolean mo28174b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: d */
    public double mo28175d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: e */
    public float mo28176e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: f */
    public int mo28177f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: l */
    public C5654f m28182l() {
        if (m28185u()) {
            return (C5654f) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* JADX INFO: renamed from: m */
    public C5675j m28183m() {
        if (m28187w()) {
            return (C5675j) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* JADX INFO: renamed from: n */
    public C5678m m28184n() {
        if (m28188x()) {
            return (C5678m) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* JADX INFO: renamed from: o */
    public long mo28178o() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: r */
    public String mo28179r() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C1805c c1805c = new C1805c(stringWriter);
            c1805c.m8654y0(EnumC5682q.LENIENT);
            AbstractC1563n.m7370b(this, c1805c);
            return stringWriter.toString();
        } catch (IOException e9) {
            throw new AssertionError(e9);
        }
    }

    /* JADX INFO: renamed from: u */
    public boolean m28185u() {
        return this instanceof C5654f;
    }

    /* JADX INFO: renamed from: v */
    public boolean m28186v() {
        return this instanceof C5657i;
    }

    /* JADX INFO: renamed from: w */
    public boolean m28187w() {
        return this instanceof C5675j;
    }

    /* JADX INFO: renamed from: x */
    public boolean m28188x() {
        return this instanceof C5678m;
    }
}
