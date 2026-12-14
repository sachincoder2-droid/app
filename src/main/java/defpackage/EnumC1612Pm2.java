package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Pm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC1612Pm2 {
    public static final EnumC1612Pm2 O;
    public static final EnumC1612Pm2 P;
    public static final EnumC1612Pm2 Q;
    public static final /* synthetic */ EnumC1612Pm2[] R;
    public static final /* synthetic */ C5954m70 S;

    static {
        EnumC1612Pm2 enumC1612Pm2 = new EnumC1612Pm2("FACEBOOK", 0);
        O = enumC1612Pm2;
        EnumC1612Pm2 enumC1612Pm3 = new EnumC1612Pm2("INSTAGRAM", 1);
        P = enumC1612Pm3;
        EnumC1612Pm2 enumC1612Pm4 = new EnumC1612Pm2("WHATSAPP", 2);
        Q = enumC1612Pm4;
        EnumC1612Pm2[] enumC1612Pm2Arr = {enumC1612Pm2, enumC1612Pm3, enumC1612Pm4};
        R = enumC1612Pm2Arr;
        S = new C5954m70(enumC1612Pm2Arr);
    }

    public static EnumC1612Pm2 valueOf(String str) {
        return (EnumC1612Pm2) Enum.valueOf(EnumC1612Pm2.class, str);
    }

    public static EnumC1612Pm2[] values() {
        return (EnumC1612Pm2[]) R.clone();
    }
}
