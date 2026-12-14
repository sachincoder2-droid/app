package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ga2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4469ga2 {
    public static final EnumC4469ga2 O;
    public static final EnumC4469ga2 P;
    public static final EnumC4469ga2 Q;
    public static final /* synthetic */ EnumC4469ga2[] R;

    static {
        EnumC4469ga2 enumC4469ga2 = new EnumC4469ga2("START", 0);
        O = enumC4469ga2;
        EnumC4469ga2 enumC4469ga3 = new EnumC4469ga2("STOP", 1);
        P = enumC4469ga3;
        EnumC4469ga2 enumC4469ga4 = new EnumC4469ga2("STOP_AND_RESET_REPLAY_CACHE", 2);
        Q = enumC4469ga4;
        R = new EnumC4469ga2[]{enumC4469ga2, enumC4469ga3, enumC4469ga4};
    }

    public static EnumC4469ga2 valueOf(String str) {
        return (EnumC4469ga2) Enum.valueOf(EnumC4469ga2.class, str);
    }

    public static EnumC4469ga2[] values() {
        return (EnumC4469ga2[]) R.clone();
    }
}
