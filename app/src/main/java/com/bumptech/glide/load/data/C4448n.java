package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.provider.ContactsContract;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p165S2.AbstractC2327c;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4448n extends AbstractC4446l {

    /* JADX INFO: renamed from: r */
    private static final UriMatcher f20701r;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f20701r = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    public C4448n(ContentResolver contentResolver, Uri uri, boolean z8) {
        super(contentResolver, uri, z8);
    }

    /* JADX INFO: renamed from: j */
    private InputStream m23302j(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f20701r.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m23303k(contentResolver, uri);
            }
            if (iMatch != 5) {
                return (this.f20697n && AbstractC2327c.m10846d(uri) && AbstractC2327c.m10845c()) ? m23304l(uri, contentResolver) : contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m23303k(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    /* JADX INFO: renamed from: k */
    private InputStream m23303k(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    /* JADX INFO: renamed from: l */
    private InputStream m23304l(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorM10850h = AbstractC2327c.m10850h(uri, contentResolver);
        if (assetFileDescriptorM10850h != null) {
            try {
                return assetFileDescriptorM10850h.createInputStream();
            } catch (IOException e9) {
                try {
                    assetFileDescriptorM10850h.close();
                } catch (Exception unused) {
                }
                throw ((FileNotFoundException) new FileNotFoundException("Unable to create stream").initCause(e9));
            }
        }
        throw new FileNotFoundException("FileDescriptor is null for: " + uri);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d
    /* JADX INFO: renamed from: a */
    public Class mo10855a() {
        return InputStream.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC4446l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo23274c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.load.data.AbstractC4446l
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public InputStream mo23275f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM23302j = m23302j(uri, contentResolver);
        if (inputStreamM23302j != null) {
            return inputStreamM23302j;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }
}
