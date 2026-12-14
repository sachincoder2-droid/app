package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class VK1 {
    public static final VK1 O;
    public static final VK1 P;
    public static final /* synthetic */ VK1[] Q;

    static {
        VK1 vk1 = new VK1("IDLE", 0);
        O = vk1;
        VK1 vk2 = new VK1("STREAMING", 1);
        P = vk2;
        Q = new VK1[]{vk1, vk2};
    }

    public static VK1 valueOf(String str) {
        return (VK1) Enum.valueOf(VK1.class, str);
    }

    public static VK1[] values() {
        return (VK1[]) Q.clone();
    }
}
