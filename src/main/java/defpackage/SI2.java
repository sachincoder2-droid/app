package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class SI2 {
    public static final SI2 O;
    public static final SI2 P;
    public static final SI2 Q;
    public static final SI2 R;
    public static final SI2 S;
    public static final SI2 T;
    public static final /* synthetic */ SI2[] U;

    static {
        SI2 si2 = new SI2("IMAGE_CAPTURE", 0);
        O = si2;
        SI2 si3 = new SI2("PREVIEW", 1);
        P = si3;
        SI2 si4 = new SI2("IMAGE_ANALYSIS", 2);
        Q = si4;
        SI2 si5 = new SI2("VIDEO_CAPTURE", 3);
        R = si5;
        SI2 si6 = new SI2("STREAM_SHARING", 4);
        S = si6;
        SI2 si7 = new SI2("METERING_REPEATING", 5);
        T = si7;
        U = new SI2[]{si2, si3, si4, si5, si6, si7};
    }

    public static SI2 valueOf(String str) {
        return (SI2) Enum.valueOf(SI2.class, str);
    }

    public static SI2[] values() {
        return (SI2[]) U.clone();
    }
}
