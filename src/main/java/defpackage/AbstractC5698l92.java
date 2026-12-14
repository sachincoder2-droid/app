package defpackage;

/* JADX INFO: renamed from: l92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5698l92 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[EnumC3077bN0.values().length];
        try {
            iArr[EnumC3077bN0.ON_STOP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EnumC3077bN0.ON_START.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        a = iArr;
    }
}
