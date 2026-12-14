package defpackage;

/* JADX INFO: renamed from: tB2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC7850tB2 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[NQ1.values().length];
        try {
            iArr[NQ1.SOLO.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NQ1.CONVERSATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NQ1.MEDIA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NQ1.MAYA_SPEAKING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
