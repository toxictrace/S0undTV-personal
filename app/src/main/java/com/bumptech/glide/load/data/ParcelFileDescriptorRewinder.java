package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC4439e {

    /* JADX INFO: renamed from: a */
    private final InternalRewinder f20671a;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class InternalRewinder {

        /* JADX INFO: renamed from: a */
        private final ParcelFileDescriptor f20672a;

        InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f20672a = parcelFileDescriptor;
        }

        ParcelFileDescriptor rewind() throws IOException {
            try {
                Os.lseek(this.f20672a.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return this.f20672a;
            } catch (ErrnoException e9) {
                throw new IOException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C4434a implements InterfaceC4439e.a {
        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: a */
        public Class mo22290a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4439e mo22291b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f20671a = new InternalRewinder(parcelFileDescriptor);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m23271c() {
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4439e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo22287a() {
        return this.f20671a.rewind();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4439e
    /* JADX INFO: renamed from: b */
    public void mo22288b() {
    }
}
