package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4567gx {
    public static final EnumC4567gx O;
    public static final EnumC4567gx P;
    public static final EnumC4567gx Q;
    public static final /* synthetic */ EnumC4567gx[] R;

    static {
        EnumC4567gx enumC4567gx = new EnumC4567gx("Info", 0);
        O = enumC4567gx;
        EnumC4567gx enumC4567gx2 = new EnumC4567gx("Warn", 1);
        P = enumC4567gx2;
        EnumC4567gx enumC4567gx3 = new EnumC4567gx("Danger", 2);
        Q = enumC4567gx3;
        R = new EnumC4567gx[]{enumC4567gx, enumC4567gx2, enumC4567gx3};
    }

    public static EnumC4567gx valueOf(String str) {
        return (EnumC4567gx) Enum.valueOf(EnumC4567gx.class, str);
    }

    public static EnumC4567gx[] values() {
        return (EnumC4567gx[]) R.clone();
    }
}
