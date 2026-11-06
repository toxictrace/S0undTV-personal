package p103L3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p076I3.AbstractC1126m;

/* JADX INFO: renamed from: L3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1542a {

    /* JADX INFO: renamed from: e */
    private static final C1542a f6651e = new a().m7244b();

    /* JADX INFO: renamed from: a */
    private final C1547f f6652a;

    /* JADX INFO: renamed from: b */
    private final List f6653b;

    /* JADX INFO: renamed from: c */
    private final C1543b f6654c;

    /* JADX INFO: renamed from: d */
    private final String f6655d;

    /* JADX INFO: renamed from: L3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private C1547f f6656a = null;

        /* JADX INFO: renamed from: b */
        private List f6657b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private C1543b f6658c = null;

        /* JADX INFO: renamed from: d */
        private String f6659d = "";

        a() {
        }

        /* JADX INFO: renamed from: a */
        public a m7243a(C1545d c1545d) {
            this.f6657b.add(c1545d);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C1542a m7244b() {
            return new C1542a(this.f6656a, Collections.unmodifiableList(this.f6657b), this.f6658c, this.f6659d);
        }

        /* JADX INFO: renamed from: c */
        public a m7245c(String str) {
            this.f6659d = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m7246d(C1543b c1543b) {
            this.f6658c = c1543b;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m7247e(C1547f c1547f) {
            this.f6656a = c1547f;
            return this;
        }
    }

    C1542a(C1547f c1547f, List list, C1543b c1543b, String str) {
        this.f6652a = c1547f;
        this.f6653b = list;
        this.f6654c = c1543b;
        this.f6655d = str;
    }

    /* JADX INFO: renamed from: e */
    public static a m7237e() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public String m7238a() {
        return this.f6655d;
    }

    /* JADX INFO: renamed from: b */
    public C1543b m7239b() {
        return this.f6654c;
    }

    /* JADX INFO: renamed from: c */
    public List m7240c() {
        return this.f6653b;
    }

    /* JADX INFO: renamed from: d */
    public C1547f m7241d() {
        return this.f6652a;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m7242f() {
        return AbstractC1126m.m5062a(this);
    }
}
