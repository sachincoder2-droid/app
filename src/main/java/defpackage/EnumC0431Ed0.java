package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ed0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0431Ed0 {
    public static final EnumC0431Ed0 O;
    public static final EnumC0431Ed0 P;
    public static final EnumC0431Ed0 Q;
    public static final /* synthetic */ EnumC0431Ed0[] R;

    static {
        EnumC0431Ed0 enumC0431Ed0 = new EnumC0431Ed0("READY", 0);
        O = enumC0431Ed0;
        EnumC0431Ed0 enumC0431Ed1 = new EnumC0431Ed0("NONE_ENROLLED", 1);
        P = enumC0431Ed1;
        EnumC0431Ed0 enumC0431Ed2 = new EnumC0431Ed0("NO_HARDWARE", 2);
        Q = enumC0431Ed2;
        R = new EnumC0431Ed0[]{enumC0431Ed0, enumC0431Ed1, enumC0431Ed2};
    }

    public static EnumC0431Ed0 valueOf(String str) {
        return (EnumC0431Ed0) Enum.valueOf(EnumC0431Ed0.class, str);
    }

    public static EnumC0431Ed0[] values() {
        return (EnumC0431Ed0[]) R.clone();
    }
}
