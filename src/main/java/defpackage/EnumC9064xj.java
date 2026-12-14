package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9064xj {
    public static final EnumC9064xj O;
    public static final EnumC9064xj P;
    public static final EnumC9064xj Q;
    public static final EnumC9064xj R;
    public static final /* synthetic */ EnumC9064xj[] S;

    static {
        EnumC9064xj enumC9064xj = new EnumC9064xj("BLUETOOTH", 0);
        O = enumC9064xj;
        EnumC9064xj enumC9064xj2 = new EnumC9064xj("WIRED", 1);
        P = enumC9064xj2;
        EnumC9064xj enumC9064xj3 = new EnumC9064xj("SPEAKER", 2);
        Q = enumC9064xj3;
        EnumC9064xj enumC9064xj4 = new EnumC9064xj("EARPIECE", 3);
        R = enumC9064xj4;
        S = new EnumC9064xj[]{enumC9064xj, enumC9064xj2, enumC9064xj3, enumC9064xj4};
    }

    public static EnumC9064xj valueOf(String str) {
        return (EnumC9064xj) Enum.valueOf(EnumC9064xj.class, str);
    }

    public static EnumC9064xj[] values() {
        return (EnumC9064xj[]) S.clone();
    }
}
