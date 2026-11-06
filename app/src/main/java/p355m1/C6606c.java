package p355m1;

import java.util.Arrays;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: m1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6606c implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final byte[] f29290a;

    /* JADX INFO: renamed from: b */
    public final String f29291b;

    /* JADX INFO: renamed from: c */
    public final String f29292c;

    public C6606c(byte[] bArr, String str, String str2) {
        this.f29290a = bArr;
        this.f29291b = str;
        this.f29292c = str2;
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public void mo864b(C7845C.b bVar) {
        String str = this.f29291b;
        if (str != null) {
            bVar.m36731t0(str);
        }
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6606c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f29290a, ((C6606c) obj).f29290a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f29290a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f29291b, this.f29292c, Integer.valueOf(this.f29290a.length));
    }
}
