package defpackage;

/* JADX INFO: renamed from: kj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5583kj1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[TW1.values().length];
        try {
            iArr[TW1.FORWARD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TW1.ABSTAIN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TW1.SUPPRESS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
