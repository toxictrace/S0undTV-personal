package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4443i extends AbstractC4446l {
    public C4443i(ContentResolver contentResolver, Uri uri, boolean z8) {
        super(contentResolver, uri, z8);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: a */
    public Class mo10855a() {
        return ParcelFileDescriptor.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC4446l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo23274c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC4446l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo23275f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorM23299g = m23299g(uri);
        if (assetFileDescriptorM23299g != null) {
            return assetFileDescriptorM23299g.getParcelFileDescriptor();
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }
}
