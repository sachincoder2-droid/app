package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: iy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC5105iy {
    public static final EnumC5105iy O;
    public static final EnumC5105iy P;
    public static final EnumC5105iy Q;
    public static final EnumC5105iy R;
    public static final EnumC5105iy S;
    public static final EnumC5105iy T;
    public static final /* synthetic */ EnumC5105iy[] U;

    static {
        EnumC5105iy enumC5105iy = new EnumC5105iy("UNKNOWN", 0);
        O = enumC5105iy;
        EnumC5105iy enumC5105iy2 = new EnumC5105iy("INACTIVE", 1);
        P = enumC5105iy2;
        EnumC5105iy enumC5105iy3 = new EnumC5105iy("SEARCHING", 2);
        Q = enumC5105iy3;
        EnumC5105iy enumC5105iy4 = new EnumC5105iy("FLASH_REQUIRED", 3);
        R = enumC5105iy4;
        EnumC5105iy enumC5105iy5 = new EnumC5105iy("CONVERGED", 4);
        S = enumC5105iy5;
        EnumC5105iy enumC5105iy6 = new EnumC5105iy("LOCKED", 5);
        T = enumC5105iy6;
        U = new EnumC5105iy[]{enumC5105iy, enumC5105iy2, enumC5105iy3, enumC5105iy4, enumC5105iy5, enumC5105iy6};
    }

    public static EnumC5105iy valueOf(String str) {
        return (EnumC5105iy) Enum.valueOf(EnumC5105iy.class, str);
    }

    public static EnumC5105iy[] values() {
        return (EnumC5105iy[]) U.clone();
    }
}
