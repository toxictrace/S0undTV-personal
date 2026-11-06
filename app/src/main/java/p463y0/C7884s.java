package p463y0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7884s implements Comparator, Parcelable {
    public static final Parcelable.Creator<C7884s> CREATOR = new a();

    /* JADX INFO: renamed from: n */
    private final b[] f34800n;

    /* JADX INFO: renamed from: o */
    private int f34801o;

    /* JADX INFO: renamed from: p */
    public final String f34802p;

    /* JADX INFO: renamed from: q */
    public final int f34803q;

    /* JADX INFO: renamed from: y0.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C7884s createFromParcel(Parcel parcel) {
            return new C7884s(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7884s[] newArray(int i8) {
            return new C7884s[i8];
        }
    }

    /* JADX INFO: renamed from: y0.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        private int f34804n;

        /* JADX INFO: renamed from: o */
        public final UUID f34805o;

        /* JADX INFO: renamed from: p */
        public final String f34806p;

        /* JADX INFO: renamed from: q */
        public final String f34807q;

        /* JADX INFO: renamed from: r */
        public final byte[] f34808r;

        /* JADX INFO: renamed from: y0.s$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i8) {
                return new b[i8];
            }
        }

        public b(UUID uuid, String str, byte[] bArr) {
            this(uuid, null, str, bArr);
        }

        /* JADX INFO: renamed from: a */
        public b m37017a(byte[] bArr) {
            return new b(this.f34805o, this.f34806p, this.f34807q, bArr);
        }

        /* JADX INFO: renamed from: c */
        public boolean m37018c() {
            return this.f34808r != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m37019d(UUID uuid) {
            return AbstractC7878m.f34760b.equals(this.f34805o) || uuid.equals(this.f34805o);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f34806p, bVar.f34806p) && Objects.equals(this.f34807q, bVar.f34807q) && Objects.equals(this.f34805o, bVar.f34805o) && Arrays.equals(this.f34808r, bVar.f34808r);
        }

        public int hashCode() {
            if (this.f34804n == 0) {
                int iHashCode = this.f34805o.hashCode() * 31;
                String str = this.f34806p;
                this.f34804n = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f34807q.hashCode()) * 31) + Arrays.hashCode(this.f34808r);
            }
            return this.f34804n;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeLong(this.f34805o.getMostSignificantBits());
            parcel.writeLong(this.f34805o.getLeastSignificantBits());
            parcel.writeString(this.f34806p);
            parcel.writeString(this.f34807q);
            parcel.writeByteArray(this.f34808r);
        }

        public b(UUID uuid, String str, String str2, byte[] bArr) {
            this.f34805o = (UUID) AbstractC1315o.m5662p(uuid);
            this.f34806p = str;
            this.f34807q = AbstractC7848F.m36768t((String) AbstractC1315o.m5662p(str2));
            this.f34808r = bArr;
        }

        b(Parcel parcel) {
            this.f34805o = new UUID(parcel.readLong(), parcel.readLong());
            this.f34806p = parcel.readString();
            this.f34807q = (String) AbstractC0144e0.m396i(parcel.readString());
            this.f34808r = parcel.createByteArray();
        }
    }

    public C7884s(List list) {
        this(null, false, (b[]) list.toArray(new b[0]));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m37009c(ArrayList arrayList, int i8, UUID uuid) {
        for (int i9 = 0; i9 < i8; i9++) {
            if (((b) arrayList.get(i9)).f34805o.equals(uuid)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static C7884s m37010e(C7884s c7884s, C7884s c7884s2) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (c7884s != null) {
            str = c7884s.f34802p;
            for (b bVar : c7884s.f34800n) {
                if (bVar.m37018c()) {
                    arrayList.add(bVar);
                }
            }
        } else {
            str = null;
        }
        if (c7884s2 != null) {
            if (str == null) {
                str = c7884s2.f34802p;
            }
            int size = arrayList.size();
            for (b bVar2 : c7884s2.f34800n) {
                if (bVar2.m37018c() && !m37009c(arrayList, size, bVar2.f34805o)) {
                    arrayList.add(bVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C7884s(str, arrayList);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(b bVar, b bVar2) {
        UUID uuid = AbstractC7878m.f34760b;
        if (uuid.equals(bVar.f34805o)) {
            return uuid.equals(bVar2.f34805o) ? 0 : 1;
        }
        return bVar.f34805o.compareTo(bVar2.f34805o);
    }

    /* JADX INFO: renamed from: d */
    public C7884s m37012d(String str) {
        return Objects.equals(this.f34802p, str) ? this : new C7884s(str, false, this.f34800n);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7884s.class == obj.getClass()) {
            C7884s c7884s = (C7884s) obj;
            if (Objects.equals(this.f34802p, c7884s.f34802p) && Arrays.equals(this.f34800n, c7884s.f34800n)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public b m37013g(int i8) {
        return this.f34800n[i8];
    }

    /* JADX INFO: renamed from: h */
    public C7884s m37014h(C7884s c7884s) {
        String str;
        String str2 = this.f34802p;
        AbstractC1315o.m5667u(str2 == null || (str = c7884s.f34802p) == null || TextUtils.equals(str2, str));
        String str3 = this.f34802p;
        if (str3 == null) {
            str3 = c7884s.f34802p;
        }
        return new C7884s(str3, (b[]) AbstractC0144e0.m380c1(this.f34800n, c7884s.f34800n));
    }

    public int hashCode() {
        if (this.f34801o == 0) {
            String str = this.f34802p;
            this.f34801o = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f34800n);
        }
        return this.f34801o;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f34802p);
        parcel.writeTypedArray(this.f34800n, 0);
    }

    public C7884s(String str, List list) {
        this(str, false, (b[]) list.toArray(new b[0]));
    }

    public C7884s(b... bVarArr) {
        this((String) null, bVarArr);
    }

    public C7884s(String str, b... bVarArr) {
        this(str, true, bVarArr);
    }

    private C7884s(String str, boolean z8, b... bVarArr) {
        this.f34802p = str;
        bVarArr = z8 ? (b[]) bVarArr.clone() : bVarArr;
        this.f34800n = bVarArr;
        this.f34803q = bVarArr.length;
        Arrays.sort(bVarArr, this);
    }

    C7884s(Parcel parcel) {
        this.f34802p = parcel.readString();
        b[] bVarArr = (b[]) AbstractC0144e0.m396i((b[]) parcel.createTypedArray(b.CREATOR));
        this.f34800n = bVarArr;
        this.f34803q = bVarArr.length;
    }
}
