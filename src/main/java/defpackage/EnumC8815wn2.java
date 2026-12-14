package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8815wn2 {
    public static final EnumC8815wn2 O;
    public static final /* synthetic */ EnumC8815wn2[] P;

    static {
        EnumC8815wn2 enumC8815wn2 = new EnumC8815wn2("NONE", 0);
        O = enumC8815wn2;
        P = new EnumC8815wn2[]{enumC8815wn2, new EnumC8815wn2("NEEDS_DEEPGRAM", 1)};
    }

    public static EnumC8815wn2 valueOf(String str) {
        return (EnumC8815wn2) Enum.valueOf(EnumC8815wn2.class, str);
    }

    public static EnumC8815wn2[] values() {
        return (EnumC8815wn2[]) P.clone();
    }
}
