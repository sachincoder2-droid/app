package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class XU {
    public static final XU O;
    public static final XU P;
    public static final XU Q;
    public static final /* synthetic */ XU[] R;

    static {
        XU xu = new XU("COROUTINE_SUSPENDED", 0);
        O = xu;
        XU xu2 = new XU("UNDECIDED", 1);
        P = xu2;
        XU xu3 = new XU("RESUMED", 2);
        Q = xu3;
        R = new XU[]{xu, xu2, xu3};
    }

    public static XU valueOf(String str) {
        return (XU) Enum.valueOf(XU.class, str);
    }

    public static XU[] values() {
        return (XU[]) R.clone();
    }
}
