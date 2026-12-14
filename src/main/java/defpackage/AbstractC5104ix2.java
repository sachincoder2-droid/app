package defpackage;

/* JADX INFO: renamed from: ix2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5104ix2 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EnumC3077bN0.values().length];
        try {
            iArr[EnumC3077bN0.ON_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC3077bN0.ON_PAUSE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
