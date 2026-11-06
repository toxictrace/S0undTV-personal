package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3547v extends IOException {

    /* JADX INFO: renamed from: n */
    private InterfaceC3498J f15419n;

    /* JADX INFO: renamed from: o */
    private boolean f15420o;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends C3547v {
        public a(String str) {
            super(str);
        }
    }

    public C3547v(String str) {
        super(str);
        this.f15419n = null;
    }

    /* JADX INFO: renamed from: b */
    static C3547v m16802b() {
        return new C3547v("Protocol message end-group tag did not match expected tag.");
    }

    /* JADX INFO: renamed from: c */
    static C3547v m16803c() {
        return new C3547v("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: d */
    static C3547v m16804d() {
        return new C3547v("Protocol message had invalid UTF-8.");
    }

    /* JADX INFO: renamed from: e */
    static a m16805e() {
        return new a("Protocol message tag had invalid wire type.");
    }

    /* JADX INFO: renamed from: f */
    static C3547v m16806f() {
        return new C3547v("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: g */
    static C3547v m16807g() {
        return new C3547v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX INFO: renamed from: h */
    static C3547v m16808h() {
        return new C3547v("Failed to parse the message.");
    }

    /* JADX INFO: renamed from: i */
    static C3547v m16809i() {
        return new C3547v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    /* JADX INFO: renamed from: l */
    static C3547v m16810l() {
        return new C3547v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    /* JADX INFO: renamed from: m */
    static C3547v m16811m() {
        return new C3547v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    /* JADX INFO: renamed from: a */
    boolean m16812a() {
        return this.f15420o;
    }

    /* JADX INFO: renamed from: j */
    void m16813j() {
        this.f15420o = true;
    }

    /* JADX INFO: renamed from: k */
    public C3547v m16814k(InterfaceC3498J interfaceC3498J) {
        this.f15419n = interfaceC3498J;
        return this;
    }

    public C3547v(IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f15419n = null;
    }
}
