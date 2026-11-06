package com.google.gson.internal.bind;

import com.google.gson.AbstractC5655g;
import com.google.gson.C5654f;
import com.google.gson.C5657i;
import com.google.gson.C5675j;
import com.google.gson.C5678m;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p132O5.C1805c;

/* JADX INFO: renamed from: com.google.gson.internal.bind.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5663f extends C1805c {

    /* JADX INFO: renamed from: E */
    private static final Writer f24578E = new a();

    /* JADX INFO: renamed from: F */
    private static final C5678m f24579F = new C5678m("closed");

    /* JADX INFO: renamed from: B */
    private final List f24580B;

    /* JADX INFO: renamed from: C */
    private String f24581C;

    /* JADX INFO: renamed from: D */
    private AbstractC5655g f24582D;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i8, int i9) {
            throw new AssertionError();
        }
    }

    public C5663f() {
        super(f24578E);
        this.f24580B = new ArrayList();
        this.f24582D = C5657i.f24555n;
    }

    /* JADX INFO: renamed from: d1 */
    private AbstractC5655g m28209d1() {
        List list = this.f24580B;
        return (AbstractC5655g) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: e1 */
    private void m28210e1(AbstractC5655g abstractC5655g) {
        if (this.f24581C != null) {
            if (!abstractC5655g.m28186v() || m8653v()) {
                ((C5675j) m28209d1()).m28322y(this.f24581C, abstractC5655g);
            }
            this.f24581C = null;
            return;
        }
        if (this.f24580B.isEmpty()) {
            this.f24582D = abstractC5655g;
            return;
        }
        AbstractC5655g abstractC5655gM28209d1 = m28209d1();
        if (!(abstractC5655gM28209d1 instanceof C5654f)) {
            throw new IllegalStateException();
        }
        ((C5654f) abstractC5655gM28209d1).m28180y(abstractC5655g);
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: D0 */
    public C1805c mo8639D0(double d9) {
        if (m8642J() || !(Double.isNaN(d9) || Double.isInfinite(d9))) {
            m28210e1(new C5678m(Double.valueOf(d9)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d9);
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: F0 */
    public C1805c mo8640F0(long j8) {
        m28210e1(new C5678m(Long.valueOf(j8)));
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: H0 */
    public C1805c mo8641H0(Boolean bool) {
        if (bool == null) {
            return mo8647Y();
        }
        m28210e1(new C5678m(bool));
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: L0 */
    public C1805c mo8643L0(Number number) {
        if (number == null) {
            return mo8647Y();
        }
        if (!m8642J()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m28210e1(new C5678m(number));
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: M0 */
    public C1805c mo8644M0(String str) {
        if (str == null) {
            return mo8647Y();
        }
        m28210e1(new C5678m(str));
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: P0 */
    public C1805c mo8645P0(boolean z8) {
        m28210e1(new C5678m(Boolean.valueOf(z8)));
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: V */
    public C1805c mo8646V(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f24580B.isEmpty() || this.f24581C != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(m28209d1() instanceof C5675j)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f24581C = str;
        return this;
    }

    /* JADX INFO: renamed from: W0 */
    public AbstractC5655g m28211W0() {
        if (this.f24580B.isEmpty()) {
            return this.f24582D;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f24580B);
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: Y */
    public C1805c mo8647Y() {
        m28210e1(C5657i.f24555n);
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: c */
    public C1805c mo8648c() {
        C5654f c5654f = new C5654f();
        m28210e1(c5654f);
        this.f24580B.add(c5654f);
        return this;
    }

    @Override // p132O5.C1805c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f24580B.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f24580B.add(f24579F);
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: k */
    public C1805c mo8649k() {
        C5675j c5675j = new C5675j();
        m28210e1(c5675j);
        this.f24580B.add(c5675j);
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: n */
    public C1805c mo8650n() {
        if (this.f24580B.isEmpty() || this.f24581C != null) {
            throw new IllegalStateException();
        }
        if (!(m28209d1() instanceof C5654f)) {
            throw new IllegalStateException();
        }
        List list = this.f24580B;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p132O5.C1805c
    /* JADX INFO: renamed from: r */
    public C1805c mo8652r() {
        if (this.f24580B.isEmpty() || this.f24581C != null) {
            throw new IllegalStateException();
        }
        if (!(m28209d1() instanceof C5675j)) {
            throw new IllegalStateException();
        }
        List list = this.f24580B;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p132O5.C1805c, java.io.Flushable
    public void flush() {
    }
}
