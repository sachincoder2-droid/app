package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: nC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6246nC1 {
    public static final EnumC6246nC1 O;
    public static final EnumC6246nC1 P;
    public static final EnumC6246nC1 Q;
    public static final EnumC6246nC1 R;
    public static final EnumC6246nC1 S;
    public static final EnumC6246nC1 T;
    public static final /* synthetic */ EnumC6246nC1[] U;

    static {
        EnumC6246nC1 enumC6246nC1 = new EnumC6246nC1("COACHING", 0);
        O = enumC6246nC1;
        EnumC6246nC1 enumC6246nC2 = new EnumC6246nC1("COUNTDOWN", 1);
        P = enumC6246nC2;
        EnumC6246nC1 enumC6246nC3 = new EnumC6246nC1("CAPTURING", 2);
        Q = enumC6246nC3;
        EnumC6246nC1 enumC6246nC4 = new EnumC6246nC1("SHOT", 3);
        R = enumC6246nC4;
        EnumC6246nC1 enumC6246nC5 = new EnumC6246nC1("TIMEOUT", 4);
        S = enumC6246nC5;
        EnumC6246nC1 enumC6246nC6 = new EnumC6246nC1("FAILED", 5);
        T = enumC6246nC6;
        U = new EnumC6246nC1[]{enumC6246nC1, enumC6246nC2, enumC6246nC3, enumC6246nC4, enumC6246nC5, enumC6246nC6};
    }

    public static EnumC6246nC1 valueOf(String str) {
        return (EnumC6246nC1) Enum.valueOf(EnumC6246nC1.class, str);
    }

    public static EnumC6246nC1[] values() {
        return (EnumC6246nC1[]) U.clone();
    }
}
