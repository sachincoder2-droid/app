package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4762hf2 {
    public static final EnumC4762hf2 O;
    public static final EnumC4762hf2 P;
    public static final /* synthetic */ EnumC4762hf2[] Q;

    static {
        EnumC4762hf2 enumC4762hf2 = new EnumC4762hf2("BOARD", 0);
        O = enumC4762hf2;
        EnumC4762hf2 enumC4762hf3 = new EnumC4762hf2("VOICE", 1);
        P = enumC4762hf3;
        Q = new EnumC4762hf2[]{enumC4762hf2, enumC4762hf3};
    }

    public static EnumC4762hf2 valueOf(String str) {
        return (EnumC4762hf2) Enum.valueOf(EnumC4762hf2.class, str);
    }

    public static EnumC4762hf2[] values() {
        return (EnumC4762hf2[]) Q.clone();
    }
}
