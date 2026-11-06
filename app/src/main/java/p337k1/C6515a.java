package p337k1;

import java.util.Arrays;
import java.util.Objects;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: k1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6515a implements C7847E.a {

    /* JADX INFO: renamed from: g */
    private static final C7889x f28725g = new C7889x.b().m37095G0("application/id3").m37104U();

    /* JADX INFO: renamed from: h */
    private static final C7889x f28726h = new C7889x.b().m37095G0("application/x-scte35").m37104U();

    /* JADX INFO: renamed from: a */
    public final String f28727a;

    /* JADX INFO: renamed from: b */
    public final String f28728b;

    /* JADX INFO: renamed from: c */
    public final long f28729c;

    /* JADX INFO: renamed from: d */
    public final long f28730d;

    /* JADX INFO: renamed from: e */
    public final byte[] f28731e;

    /* JADX INFO: renamed from: f */
    private int f28732f;

    public C6515a(String str, String str2, long j8, long j9, byte[] bArr) {
        this.f28727a = str;
        this.f28728b = str2;
        this.f28729c = j8;
        this.f28730d = j9;
        this.f28731e = bArr;
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public C7889x mo863a() {
        String str = this.f28727a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f28726h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f28725g;
            default:
                return null;
        }
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo864b(C7845C.b bVar) {
        AbstractC7846D.m36738c(this, bVar);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public byte[] mo865c() {
        if (mo863a() != null) {
            return this.f28731e;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6515a.class == obj.getClass()) {
            C6515a c6515a = (C6515a) obj;
            if (this.f28729c == c6515a.f28729c && this.f28730d == c6515a.f28730d && Objects.equals(this.f28727a, c6515a.f28727a) && Objects.equals(this.f28728b, c6515a.f28728b) && Arrays.equals(this.f28731e, c6515a.f28731e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f28732f == 0) {
            String str = this.f28727a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f28728b;
            int iHashCode2 = str2 != null ? str2.hashCode() : 0;
            long j8 = this.f28729c;
            int i8 = (((iHashCode + iHashCode2) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
            long j9 = this.f28730d;
            this.f28732f = ((i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31) + Arrays.hashCode(this.f28731e);
        }
        return this.f28732f;
    }

    public String toString() {
        return "EMSG: scheme=" + this.f28727a + ", id=" + this.f28730d + ", durationMs=" + this.f28729c + ", value=" + this.f28728b;
    }
}
