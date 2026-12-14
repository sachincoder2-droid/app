package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: eL1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3872eL1 {
    public static final EnumC3872eL1 O;
    public static final EnumC3872eL1 P;
    public static final EnumC3872eL1 Q;
    public static final EnumC3872eL1 R;
    public static final EnumC3872eL1 S;
    public static final EnumC3872eL1 T;
    public static final /* synthetic */ EnumC3872eL1[] U;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC3872eL1 EF0;

    static {
        EnumC3872eL1 enumC3872eL1 = new EnumC3872eL1("EXTRA_CHARACTERS", 0);
        EnumC3872eL1 enumC3872eL2 = new EnumC3872eL1("LIVE_WALLPAPER", 1);
        EnumC3872eL1 enumC3872eL3 = new EnumC3872eL1("CONVERSATION_MODE", 2);
        O = enumC3872eL3;
        EnumC3872eL1 enumC3872eL4 = new EnumC3872eL1("CUSTOM_ASSISTANT_NAME", 3);
        P = enumC3872eL4;
        EnumC3872eL1 enumC3872eL5 = new EnumC3872eL1("AUTO_REPLY_SIGNATURE", 4);
        EnumC3872eL1 enumC3872eL6 = new EnumC3872eL1("APPEARANCE", 5);
        Q = enumC3872eL6;
        EnumC3872eL1 enumC3872eL7 = new EnumC3872eL1("AGENTIC_MODE", 6);
        R = enumC3872eL7;
        EnumC3872eL1 enumC3872eL8 = new EnumC3872eL1("HUNTER_TTS", 7);
        S = enumC3872eL8;
        EnumC3872eL1 enumC3872eL9 = new EnumC3872eL1("HUNTER_TTS_ANNOUNCE", 8);
        T = enumC3872eL9;
        U = new EnumC3872eL1[]{enumC3872eL1, enumC3872eL2, enumC3872eL3, enumC3872eL4, enumC3872eL5, enumC3872eL6, enumC3872eL7, enumC3872eL8, enumC3872eL9};
    }

    public static EnumC3872eL1 valueOf(String str) {
        return (EnumC3872eL1) Enum.valueOf(EnumC3872eL1.class, str);
    }

    public static EnumC3872eL1[] values() {
        return (EnumC3872eL1[]) U.clone();
    }
}
