package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Iu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0914Iu {
    public static final EnumC0914Iu O;
    public static final EnumC0914Iu P;
    public static final /* synthetic */ EnumC0914Iu[] Q;

    static {
        EnumC0914Iu enumC0914Iu = new EnumC0914Iu("NUDGE", 0);
        O = enumC0914Iu;
        EnumC0914Iu enumC0914Iu2 = new EnumC0914Iu("TOOL_CALL", 1);
        P = enumC0914Iu2;
        Q = new EnumC0914Iu[]{enumC0914Iu, enumC0914Iu2};
    }

    public static EnumC0914Iu valueOf(String str) {
        return (EnumC0914Iu) Enum.valueOf(EnumC0914Iu.class, str);
    }

    public static EnumC0914Iu[] values() {
        return (EnumC0914Iu[]) Q.clone();
    }
}
