package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CM2 {
    public static final CM2 O;
    public static final CM2 P;
    public static final CM2 Q;
    public static final CM2 R;
    public static final CM2 S;
    public static final /* synthetic */ CM2[] T;

    static {
        CM2 cm2 = new CM2("READY", 0);
        O = cm2;
        CM2 cm3 = new CM2("NO_MIC_PERMISSION", 1);
        P = cm3;
        CM2 cm4 = new CM2("NO_OWNER_VOICE", 2);
        Q = cm4;
        CM2 cm5 = new CM2("NO_SPEAKER_MODEL", 3);
        R = cm5;
        CM2 cm6 = new CM2("NO_EAR", 4);
        S = cm6;
        T = new CM2[]{cm2, cm3, cm4, cm5, cm6};
    }

    public static CM2 valueOf(String str) {
        return (CM2) Enum.valueOf(CM2.class, str);
    }

    public static CM2[] values() {
        return (CM2[]) T.clone();
    }
}
