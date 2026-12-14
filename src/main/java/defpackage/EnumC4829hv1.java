package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4829hv1 {
    public static final EnumC4829hv1 O;
    public static final EnumC4829hv1 P;
    public static final EnumC4829hv1 Q;
    public static final /* synthetic */ EnumC4829hv1[] R;

    static {
        EnumC4829hv1 enumC4829hv1 = new EnumC4829hv1("SENT", 0);
        O = enumC4829hv1;
        EnumC4829hv1 enumC4829hv2 = new EnumC4829hv1("RETRY", 1);
        P = enumC4829hv2;
        EnumC4829hv1 enumC4829hv3 = new EnumC4829hv1("REJECTED", 2);
        Q = enumC4829hv3;
        R = new EnumC4829hv1[]{enumC4829hv1, enumC4829hv2, enumC4829hv3};
    }

    public static EnumC4829hv1 valueOf(String str) {
        return (EnumC4829hv1) Enum.valueOf(EnumC4829hv1.class, str);
    }

    public static EnumC4829hv1[] values() {
        return (EnumC4829hv1[]) R.clone();
    }
}
