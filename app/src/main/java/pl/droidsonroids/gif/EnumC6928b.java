package pl.droidsonroids.gif;

import java.util.Locale;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: pl.droidsonroids.gif.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6928b {
    NO_ERROR(0, "No error"),
    OPEN_FAILED(101, "Failed to open given input"),
    READ_FAILED(102, "Failed to read from given input"),
    NOT_GIF_FILE(103, "Data is not in GIF format"),
    NO_SCRN_DSCR(104, "No screen descriptor detected"),
    NO_IMAG_DSCR(105, "No image descriptor detected"),
    NO_COLOR_MAP(106, "Neither global nor local color map found"),
    WRONG_RECORD(107, "Wrong record type detected"),
    DATA_TOO_BIG(108, "Number of pixels bigger than width * height"),
    NOT_ENOUGH_MEM(109, "Failed to allocate required memory"),
    CLOSE_FAILED(110, "Failed to close given input"),
    NOT_READABLE(111, "Given file was not opened for read"),
    IMAGE_DEFECT(112, "Image is defective, decoding aborted"),
    EOF_TOO_SOON(113, "Image EOF detected before image complete"),
    NO_FRAMES(DateTimeConstants.MILLIS_PER_SECOND, "No frames found, at least one frame required"),
    INVALID_SCR_DIMS(1001, "Invalid screen size, dimensions must be positive"),
    INVALID_IMG_DIMS(1002, "Invalid image size, dimensions must be positive"),
    IMG_NOT_CONFINED(1003, "Image size exceeds screen size"),
    REWIND_FAILED(1004, "Input source rewind failed, animation stopped"),
    INVALID_BYTE_BUFFER(1005, "Invalid and/or indirect byte buffer specified"),
    UNKNOWN(-1, "Unknown error");


    /* JADX INFO: renamed from: n */
    public final String f30015n;

    /* JADX INFO: renamed from: o */
    int f30016o;

    EnumC6928b(int i8, String str) {
        this.f30016o = i8;
        this.f30015n = str;
    }

    /* JADX INFO: renamed from: f */
    static EnumC6928b m32944f(int i8) {
        for (EnumC6928b enumC6928b : values()) {
            if (enumC6928b.f30016o == i8) {
                return enumC6928b;
            }
        }
        EnumC6928b enumC6928b2 = UNKNOWN;
        enumC6928b2.f30016o = i8;
        return enumC6928b2;
    }

    /* JADX INFO: renamed from: i */
    String m32945i() {
        return String.format(Locale.ENGLISH, "GifError %d: %s", Integer.valueOf(this.f30016o), this.f30015n);
    }
}
