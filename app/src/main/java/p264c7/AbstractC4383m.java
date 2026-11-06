package p264c7;

import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4383m {
    /* JADX INFO: renamed from: a */
    public static final long m22956a(Reader reader, Writer writer, int i8) throws IOException {
        AbstractC6232n.m31003e(reader, "<this>");
        AbstractC6232n.m31003e(writer, "out");
        char[] cArr = new char[i8];
        int i9 = reader.read(cArr);
        long j8 = 0;
        while (i9 >= 0) {
            writer.write(cArr, 0, i9);
            j8 += (long) i9;
            i9 = reader.read(cArr);
        }
        return j8;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m22957b(Reader reader, Writer writer, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 8192;
        }
        return m22956a(reader, writer, i8);
    }

    /* JADX INFO: renamed from: c */
    public static final String m22958c(Reader reader) {
        AbstractC6232n.m31003e(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        m22957b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }
}
