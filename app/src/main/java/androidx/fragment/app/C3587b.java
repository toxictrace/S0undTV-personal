package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.AbstractC3816m;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3587b implements Parcelable {
    public static final Parcelable.Creator<C3587b> CREATOR = new a();

    /* JADX INFO: renamed from: A */
    final boolean f15591A;

    /* JADX INFO: renamed from: n */
    final int[] f15592n;

    /* JADX INFO: renamed from: o */
    final ArrayList f15593o;

    /* JADX INFO: renamed from: p */
    final int[] f15594p;

    /* JADX INFO: renamed from: q */
    final int[] f15595q;

    /* JADX INFO: renamed from: r */
    final int f15596r;

    /* JADX INFO: renamed from: s */
    final String f15597s;

    /* JADX INFO: renamed from: t */
    final int f15598t;

    /* JADX INFO: renamed from: u */
    final int f15599u;

    /* JADX INFO: renamed from: v */
    final CharSequence f15600v;

    /* JADX INFO: renamed from: w */
    final int f15601w;

    /* JADX INFO: renamed from: x */
    final CharSequence f15602x;

    /* JADX INFO: renamed from: y */
    final ArrayList f15603y;

    /* JADX INFO: renamed from: z */
    final ArrayList f15604z;

    /* JADX INFO: renamed from: androidx.fragment.app.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3587b createFromParcel(Parcel parcel) {
            return new C3587b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C3587b[] newArray(int i8) {
            return new C3587b[i8];
        }
    }

    C3587b(C3586a c3586a) {
        int size = c3586a.f15877c.size();
        this.f15592n = new int[size * 6];
        if (!c3586a.f15883i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f15593o = new ArrayList(size);
        this.f15594p = new int[size];
        this.f15595q = new int[size];
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            AbstractC3609x.a aVar = (AbstractC3609x.a) c3586a.f15877c.get(i9);
            int i10 = i8 + 1;
            this.f15592n[i8] = aVar.f15894a;
            ArrayList arrayList = this.f15593o;
            ComponentCallbacksC3594i componentCallbacksC3594i = aVar.f15895b;
            arrayList.add(componentCallbacksC3594i != null ? componentCallbacksC3594i.f15703s : null);
            int[] iArr = this.f15592n;
            iArr[i10] = aVar.f15896c ? 1 : 0;
            iArr[i8 + 2] = aVar.f15897d;
            iArr[i8 + 3] = aVar.f15898e;
            int i11 = i8 + 5;
            iArr[i8 + 4] = aVar.f15899f;
            i8 += 6;
            iArr[i11] = aVar.f15900g;
            this.f15594p[i9] = aVar.f15901h.ordinal();
            this.f15595q[i9] = aVar.f15902i.ordinal();
        }
        this.f15596r = c3586a.f15882h;
        this.f15597s = c3586a.f15885k;
        this.f15598t = c3586a.f15589v;
        this.f15599u = c3586a.f15886l;
        this.f15600v = c3586a.f15887m;
        this.f15601w = c3586a.f15888n;
        this.f15602x = c3586a.f15889o;
        this.f15603y = c3586a.f15890p;
        this.f15604z = c3586a.f15891q;
        this.f15591A = c3586a.f15892r;
    }

    /* JADX INFO: renamed from: a */
    private void m17066a(C3586a c3586a) {
        int i8 = 0;
        int i9 = 0;
        while (true) {
            boolean z8 = true;
            if (i8 >= this.f15592n.length) {
                c3586a.f15882h = this.f15596r;
                c3586a.f15885k = this.f15597s;
                c3586a.f15883i = true;
                c3586a.f15886l = this.f15599u;
                c3586a.f15887m = this.f15600v;
                c3586a.f15888n = this.f15601w;
                c3586a.f15889o = this.f15602x;
                c3586a.f15890p = this.f15603y;
                c3586a.f15891q = this.f15604z;
                c3586a.f15892r = this.f15591A;
                return;
            }
            AbstractC3609x.a aVar = new AbstractC3609x.a();
            int i10 = i8 + 1;
            aVar.f15894a = this.f15592n[i8];
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "Instantiate " + c3586a + " op #" + i9 + " base fragment #" + this.f15592n[i10]);
            }
            aVar.f15901h = AbstractC3816m.b.values()[this.f15594p[i9]];
            aVar.f15902i = AbstractC3816m.b.values()[this.f15595q[i9]];
            int[] iArr = this.f15592n;
            int i11 = i8 + 2;
            if (iArr[i10] == 0) {
                z8 = false;
            }
            aVar.f15896c = z8;
            int i12 = iArr[i11];
            aVar.f15897d = i12;
            int i13 = iArr[i8 + 3];
            aVar.f15898e = i13;
            int i14 = i8 + 5;
            int i15 = iArr[i8 + 4];
            aVar.f15899f = i15;
            i8 += 6;
            int i16 = iArr[i14];
            aVar.f15900g = i16;
            c3586a.f15878d = i12;
            c3586a.f15879e = i13;
            c3586a.f15880f = i15;
            c3586a.f15881g = i16;
            c3586a.m17521e(aVar);
            i9++;
        }
    }

    /* JADX INFO: renamed from: c */
    public C3586a m17067c(AbstractC3602q abstractC3602q) {
        C3586a c3586a = new C3586a(abstractC3602q);
        m17066a(c3586a);
        c3586a.f15589v = this.f15598t;
        for (int i8 = 0; i8 < this.f15593o.size(); i8++) {
            String str = (String) this.f15593o.get(i8);
            if (str != null) {
                ((AbstractC3609x.a) c3586a.f15877c.get(i8)).f15895b = abstractC3602q.m17399d0(str);
            }
        }
        c3586a.m17057q(1);
        return c3586a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeIntArray(this.f15592n);
        parcel.writeStringList(this.f15593o);
        parcel.writeIntArray(this.f15594p);
        parcel.writeIntArray(this.f15595q);
        parcel.writeInt(this.f15596r);
        parcel.writeString(this.f15597s);
        parcel.writeInt(this.f15598t);
        parcel.writeInt(this.f15599u);
        TextUtils.writeToParcel(this.f15600v, parcel, 0);
        parcel.writeInt(this.f15601w);
        TextUtils.writeToParcel(this.f15602x, parcel, 0);
        parcel.writeStringList(this.f15603y);
        parcel.writeStringList(this.f15604z);
        parcel.writeInt(this.f15591A ? 1 : 0);
    }

    C3587b(Parcel parcel) {
        this.f15592n = parcel.createIntArray();
        this.f15593o = parcel.createStringArrayList();
        this.f15594p = parcel.createIntArray();
        this.f15595q = parcel.createIntArray();
        this.f15596r = parcel.readInt();
        this.f15597s = parcel.readString();
        this.f15598t = parcel.readInt();
        this.f15599u = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f15600v = (CharSequence) creator.createFromParcel(parcel);
        this.f15601w = parcel.readInt();
        this.f15602x = (CharSequence) creator.createFromParcel(parcel);
        this.f15603y = parcel.createStringArrayList();
        this.f15604z = parcel.createStringArrayList();
        this.f15591A = parcel.readInt() != 0;
    }
}
