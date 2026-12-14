package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Gc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0635Gc0 {
    IMAGE(1),
    VIDEO(2),
    AUDIO(4),
    DOCUMENT(8),
    APK(16),
    OTHER(32);

    public static final Set P = B52.i("jpg", "jpeg", "png", "gif", "webp", "heic", "heif", "bmp");
    public static final Set Q = B52.i("mp4", "mkv", "3gp", "webm", "mov", "avi");
    public static final Set R = B52.i("mp3", "m4a", "aac", "ogg", "opus", "wav", "flac", "amr");
    public static final Set S = B52.i("pdf", "txt", "doc", "docx", "xls", "xlsx", "ppt", "pptx", "csv", "odt", "rtf");
    public final int O;

    EnumC0635Gc0(int i) {
        this.O = i;
    }
}
