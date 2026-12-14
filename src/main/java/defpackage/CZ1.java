package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class CZ1 {
    public static final CZ1 O;
    public static final CZ1 P;
    public static final CZ1 Q;
    public static final /* synthetic */ CZ1[] R;

    static {
        CZ1 cz1 = new CZ1("NETWORK_UNMETERED", 0);
        O = cz1;
        CZ1 cz2 = new CZ1("DEVICE_IDLE", 1);
        P = cz2;
        CZ1 cz3 = new CZ1("DEVICE_CHARGING", 2);
        Q = cz3;
        R = new CZ1[]{cz1, cz2, cz3};
    }

    public static CZ1 valueOf(String str) {
        return (CZ1) Enum.valueOf(CZ1.class, str);
    }

    public static CZ1[] values() {
        return (CZ1[]) R.clone();
    }
}
