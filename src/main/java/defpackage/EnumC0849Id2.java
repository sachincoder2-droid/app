package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Id2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0849Id2 {
    public static final EnumC0849Id2 O;
    public static final EnumC0849Id2 P;
    public static final /* synthetic */ EnumC0849Id2[] Q;

    static {
        EnumC0849Id2 enumC0849Id2 = new EnumC0849Id2("BLUETOOTH_OFF", 0);
        O = enumC0849Id2;
        EnumC0849Id2 enumC0849Id3 = new EnumC0849Id2("NO_PERMISSION", 1);
        P = enumC0849Id3;
        Q = new EnumC0849Id2[]{enumC0849Id2, enumC0849Id3};
    }

    public static EnumC0849Id2 valueOf(String str) {
        return (EnumC0849Id2) Enum.valueOf(EnumC0849Id2.class, str);
    }

    public static EnumC0849Id2[] values() {
        return (EnumC0849Id2[]) Q.clone();
    }
}
