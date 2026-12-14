package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: jp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5338jp0 {
    public static final EnumC5338jp0 O;
    public static final EnumC5338jp0 P;
    public static final EnumC5338jp0 Q;
    public static final /* synthetic */ EnumC5338jp0[] R;

    static {
        EnumC5338jp0 enumC5338jp0 = new EnumC5338jp0("Cursor", 0);
        O = enumC5338jp0;
        EnumC5338jp0 enumC5338jp1 = new EnumC5338jp0("SelectionStart", 1);
        P = enumC5338jp1;
        EnumC5338jp0 enumC5338jp2 = new EnumC5338jp0("SelectionEnd", 2);
        Q = enumC5338jp2;
        R = new EnumC5338jp0[]{enumC5338jp0, enumC5338jp1, enumC5338jp2};
    }

    public static EnumC5338jp0 valueOf(String str) {
        return (EnumC5338jp0) Enum.valueOf(EnumC5338jp0.class, str);
    }

    public static EnumC5338jp0[] values() {
        return (EnumC5338jp0[]) R.clone();
    }
}
