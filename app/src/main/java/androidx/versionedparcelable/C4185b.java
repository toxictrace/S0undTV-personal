package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.versionedparcelable.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4185b extends AbstractC4184a {

    /* JADX INFO: renamed from: d */
    private final SparseIntArray f19607d;

    /* JADX INFO: renamed from: e */
    private final Parcel f19608e;

    /* JADX INFO: renamed from: f */
    private final int f19609f;

    /* JADX INFO: renamed from: g */
    private final int f19610g;

    /* JADX INFO: renamed from: h */
    private final String f19611h;

    /* JADX INFO: renamed from: i */
    private int f19612i;

    /* JADX INFO: renamed from: j */
    private int f19613j;

    /* JADX INFO: renamed from: k */
    private int f19614k;

    C4185b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C7161a(), new C7161a(), new C7161a());
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: A */
    public void mo21949A(byte[] bArr) {
        if (bArr == null) {
            this.f19608e.writeInt(-1);
        } else {
            this.f19608e.writeInt(bArr.length);
            this.f19608e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: C */
    protected void mo21951C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f19608e, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: E */
    public void mo21953E(int i8) {
        this.f19608e.writeInt(i8);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: G */
    public void mo21955G(Parcelable parcelable) {
        this.f19608e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: I */
    public void mo21957I(String str) {
        this.f19608e.writeString(str);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: a */
    public void mo21962a() {
        int i8 = this.f19612i;
        if (i8 >= 0) {
            int i9 = this.f19607d.get(i8);
            int iDataPosition = this.f19608e.dataPosition();
            this.f19608e.setDataPosition(i9);
            this.f19608e.writeInt(iDataPosition - i9);
            this.f19608e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: b */
    protected AbstractC4184a mo21963b() {
        Parcel parcel = this.f19608e;
        int iDataPosition = parcel.dataPosition();
        int i8 = this.f19613j;
        if (i8 == this.f19609f) {
            i8 = this.f19610g;
        }
        return new C4185b(parcel, iDataPosition, i8, this.f19611h + "  ", this.f19604a, this.f19605b, this.f19606c);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: g */
    public boolean mo21965g() {
        return this.f19608e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: i */
    public byte[] mo21967i() {
        int i8 = this.f19608e.readInt();
        if (i8 < 0) {
            return null;
        }
        byte[] bArr = new byte[i8];
        this.f19608e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: k */
    protected CharSequence mo21969k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f19608e);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: m */
    public boolean mo21971m(int i8) {
        while (this.f19613j < this.f19610g) {
            int i9 = this.f19614k;
            if (i9 == i8) {
                return true;
            }
            if (String.valueOf(i9).compareTo(String.valueOf(i8)) > 0) {
                return false;
            }
            this.f19608e.setDataPosition(this.f19613j);
            int i10 = this.f19608e.readInt();
            this.f19614k = this.f19608e.readInt();
            this.f19613j += i10;
        }
        return this.f19614k == i8;
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: o */
    public int mo21973o() {
        return this.f19608e.readInt();
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: q */
    public Parcelable mo21975q() {
        return this.f19608e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: s */
    public String mo21977s() {
        return this.f19608e.readString();
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: w */
    public void mo21981w(int i8) {
        mo21962a();
        this.f19612i = i8;
        this.f19607d.put(i8, this.f19608e.dataPosition());
        mo21953E(0);
        mo21953E(i8);
    }

    @Override // androidx.versionedparcelable.AbstractC4184a
    /* JADX INFO: renamed from: y */
    public void mo21983y(boolean z8) {
        this.f19608e.writeInt(z8 ? 1 : 0);
    }

    private C4185b(Parcel parcel, int i8, int i9, String str, C7161a c7161a, C7161a c7161a2, C7161a c7161a3) {
        super(c7161a, c7161a2, c7161a3);
        this.f19607d = new SparseIntArray();
        this.f19612i = -1;
        this.f19614k = -1;
        this.f19608e = parcel;
        this.f19609f = i8;
        this.f19610g = i9;
        this.f19613j = i8;
        this.f19611h = str;
    }
}
