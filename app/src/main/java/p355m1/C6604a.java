package p355m1;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p086J4.AbstractC1303c;
import p319i1.AbstractC6294f;
import p319i1.C6292d;
import p463y0.C7847E;

/* JADX INFO: renamed from: m1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6604a extends AbstractC6294f {

    /* JADX INFO: renamed from: c */
    private static final Pattern f29281c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    private final CharsetDecoder f29282a = StandardCharsets.UTF_8.newDecoder();

    /* JADX INFO: renamed from: b */
    private final CharsetDecoder f29283b = StandardCharsets.ISO_8859_1.newDecoder();

    /* JADX INFO: renamed from: c */
    private String m32120c(ByteBuffer byteBuffer) {
        try {
            String string = this.f29282a.decode(byteBuffer).toString();
            this.f29282a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f29282a.reset();
            byteBuffer.rewind();
            try {
                return this.f29283b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f29283b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f29282a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // p319i1.AbstractC6294f
    /* JADX INFO: renamed from: b */
    protected C7847E mo31217b(C6292d c6292d, ByteBuffer byteBuffer) {
        String strM32120c = m32120c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM32120c == null) {
            return new C7847E(new C6606c(bArr, null, null));
        }
        Matcher matcher = f29281c.matcher(strM32120c);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM5596f = AbstractC1303c.m5596f(strGroup);
                strM5596f.getClass();
                if (strM5596f.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM5596f.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new C7847E(new C6606c(bArr, str, str2));
    }
}
