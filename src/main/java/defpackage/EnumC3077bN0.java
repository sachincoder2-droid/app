package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: bN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3077bN0 {
    private static final /* synthetic */ EnumC3077bN0[] $VALUES;
    public static final ZM0 Companion;
    public static final EnumC3077bN0 ON_ANY;
    public static final EnumC3077bN0 ON_CREATE;
    public static final EnumC3077bN0 ON_DESTROY;
    public static final EnumC3077bN0 ON_PAUSE;
    public static final EnumC3077bN0 ON_RESUME;
    public static final EnumC3077bN0 ON_START;
    public static final EnumC3077bN0 ON_STOP;

    static {
        EnumC3077bN0 enumC3077bN0 = new EnumC3077bN0("ON_CREATE", 0);
        ON_CREATE = enumC3077bN0;
        EnumC3077bN0 enumC3077bN1 = new EnumC3077bN0("ON_START", 1);
        ON_START = enumC3077bN1;
        EnumC3077bN0 enumC3077bN2 = new EnumC3077bN0("ON_RESUME", 2);
        ON_RESUME = enumC3077bN2;
        EnumC3077bN0 enumC3077bN3 = new EnumC3077bN0("ON_PAUSE", 3);
        ON_PAUSE = enumC3077bN3;
        EnumC3077bN0 enumC3077bN4 = new EnumC3077bN0("ON_STOP", 4);
        ON_STOP = enumC3077bN4;
        EnumC3077bN0 enumC3077bN5 = new EnumC3077bN0("ON_DESTROY", 5);
        ON_DESTROY = enumC3077bN5;
        EnumC3077bN0 enumC3077bN6 = new EnumC3077bN0("ON_ANY", 6);
        ON_ANY = enumC3077bN6;
        $VALUES = new EnumC3077bN0[]{enumC3077bN0, enumC3077bN1, enumC3077bN2, enumC3077bN3, enumC3077bN4, enumC3077bN5, enumC3077bN6};
        Companion = new ZM0();
    }

    public static EnumC3077bN0 valueOf(String str) {
        return (EnumC3077bN0) Enum.valueOf(EnumC3077bN0.class, str);
    }

    public static EnumC3077bN0[] values() {
        return (EnumC3077bN0[]) $VALUES.clone();
    }

    public final EnumC3344cN0 a() {
        switch (AbstractC2809aN0.a[ordinal()]) {
            case 1:
            case 2:
                return EnumC3344cN0.Q;
            case 3:
            case 4:
                return EnumC3344cN0.R;
            case 5:
                return EnumC3344cN0.S;
            case 6:
                return EnumC3344cN0.O;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
