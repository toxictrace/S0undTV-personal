package com.google.gson;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p105L5.AbstractC1563n;
import p132O5.C1803a;
import p132O5.C1806d;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5677l {
    /* JADX INFO: renamed from: b */
    public static AbstractC5655g m28324b(C1803a c1803a) {
        EnumC5682q enumC5682qM8613X = c1803a.m8613X();
        if (enumC5682qM8613X == EnumC5682q.LEGACY_STRICT) {
            c1803a.m8619g1(EnumC5682q.LENIENT);
        }
        try {
            try {
                AbstractC5655g abstractC5655gM7369a = AbstractC1563n.m7369a(c1803a);
                c1803a.m8619g1(enumC5682qM8613X);
                return abstractC5655gM7369a;
            } catch (OutOfMemoryError e9) {
                throw new C5676k("Failed parsing JSON source: " + c1803a + " to Json", e9);
            } catch (StackOverflowError e10) {
                throw new C5676k("Failed parsing JSON source: " + c1803a + " to Json", e10);
            }
        } catch (Throwable th) {
            c1803a.m8619g1(enumC5682qM8613X);
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5655g m28325c(Reader reader) {
        try {
            C1803a c1803a = new C1803a(reader);
            AbstractC5655g abstractC5655gM28324b = m28324b(c1803a);
            if (!abstractC5655gM28324b.m28186v() && c1803a.mo8611S0() != EnumC1804b.END_DOCUMENT) {
                throw new C5679n("Did not consume the entire document.");
            }
            return abstractC5655gM28324b;
        } catch (C1806d e9) {
            throw new C5679n(e9);
        } catch (IOException e10) {
            throw new C5656h(e10);
        } catch (NumberFormatException e11) {
            throw new C5679n(e11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC5655g m28326d(String str) {
        return m28325c(new StringReader(str));
    }

    /* JADX INFO: renamed from: a */
    public AbstractC5655g m28327a(String str) {
        return m28326d(str);
    }
}
