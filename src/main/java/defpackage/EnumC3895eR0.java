package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: eR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3895eR0 {
    public static final EnumC3895eR0 O;
    public static final EnumC3895eR0 P;
    public static final /* synthetic */ EnumC3895eR0[] Q;

    static {
        EnumC3895eR0 enumC3895eR0 = new EnumC3895eR0("NORMAL", 0);
        O = enumC3895eR0;
        EnumC3895eR0 enumC3895eR1 = new EnumC3895eR0("SOS_ONLY", 1);
        P = enumC3895eR1;
        Q = new EnumC3895eR0[]{enumC3895eR0, enumC3895eR1};
    }

    public static EnumC3895eR0 valueOf(String str) {
        return (EnumC3895eR0) Enum.valueOf(EnumC3895eR0.class, str);
    }

    public static EnumC3895eR0[] values() {
        return (EnumC3895eR0[]) Q.clone();
    }
}
