package p392q1;

import p086J4.AbstractC1303c;
import p131O4.AbstractC1798h;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: q1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6945a implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final String f30057a;

    /* JADX INFO: renamed from: b */
    public final String f30058b;

    public C6945a(String str, String str2) {
        this.f30057a = AbstractC1303c.m5597g(str);
        this.f30058b = str2;
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public void mo864b(C7845C.b bVar) {
        String str = this.f30057a;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numM8574q = AbstractC1798h.m8574q(this.f30058b);
                if (numM8574q != null) {
                    bVar.m36733v0(numM8574q);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numM8574q2 = AbstractC1798h.m8574q(this.f30058b);
                if (numM8574q2 != null) {
                    bVar.m36732u0(numM8574q2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numM8574q3 = AbstractC1798h.m8574q(this.f30058b);
                if (numM8574q3 != null) {
                    bVar.m36734w0(numM8574q3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.m36704S(this.f30058b);
                break;
            case "GENRE":
                bVar.m36718g0(this.f30058b);
                break;
            case "TITLE":
                bVar.m36731t0(this.f30058b);
                break;
            case "DESCRIPTION":
                bVar.m36711Z(this.f30058b);
                break;
            case "DISCSUBTITLE":
                bVar.m36713b0(this.f30058b);
                break;
            case "DISCNUMBER":
                Integer numM8574q4 = AbstractC1798h.m8574q(this.f30058b);
                if (numM8574q4 != null) {
                    bVar.m36712a0(numM8574q4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.m36703R(this.f30058b);
                break;
            case "ARTIST":
                bVar.m36705T(this.f30058b);
                break;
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
        if (obj != null && C6945a.class == obj.getClass()) {
            C6945a c6945a = (C6945a) obj;
            if (this.f30057a.equals(c6945a.f30057a) && this.f30058b.equals(c6945a.f30058b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f30057a.hashCode()) * 31) + this.f30058b.hashCode();
    }

    public String toString() {
        return "VC: " + this.f30057a + "=" + this.f30058b;
    }
}
