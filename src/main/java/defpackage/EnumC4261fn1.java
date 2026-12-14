package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4261fn1 {
    public static final SparseArray O;
    public static final /* synthetic */ EnumC4261fn1[] P;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4261fn1 EF15;

    static {
        EnumC4261fn1 enumC4261fn1 = new EnumC4261fn1("UNKNOWN_MOBILE_SUBTYPE", 0);
        EnumC4261fn1 enumC4261fn2 = new EnumC4261fn1("GPRS", 1);
        EnumC4261fn1 enumC4261fn3 = new EnumC4261fn1("EDGE", 2);
        EnumC4261fn1 enumC4261fn4 = new EnumC4261fn1("UMTS", 3);
        EnumC4261fn1 enumC4261fn5 = new EnumC4261fn1("CDMA", 4);
        EnumC4261fn1 enumC4261fn6 = new EnumC4261fn1("EVDO_0", 5);
        EnumC4261fn1 enumC4261fn7 = new EnumC4261fn1("EVDO_A", 6);
        EnumC4261fn1 enumC4261fn8 = new EnumC4261fn1("RTT", 7);
        EnumC4261fn1 enumC4261fn9 = new EnumC4261fn1("HSDPA", 8);
        EnumC4261fn1 enumC4261fn10 = new EnumC4261fn1("HSUPA", 9);
        EnumC4261fn1 enumC4261fn11 = new EnumC4261fn1("HSPA", 10);
        EnumC4261fn1 enumC4261fn12 = new EnumC4261fn1("IDEN", 11);
        EnumC4261fn1 enumC4261fn13 = new EnumC4261fn1("EVDO_B", 12);
        EnumC4261fn1 enumC4261fn14 = new EnumC4261fn1("LTE", 13);
        EnumC4261fn1 enumC4261fn15 = new EnumC4261fn1("EHRPD", 14);
        EnumC4261fn1 enumC4261fn16 = new EnumC4261fn1("HSPAP", 15);
        EnumC4261fn1 enumC4261fn17 = new EnumC4261fn1("GSM", 16);
        EnumC4261fn1 enumC4261fn18 = new EnumC4261fn1("TD_SCDMA", 17);
        EnumC4261fn1 enumC4261fn19 = new EnumC4261fn1("IWLAN", 18);
        EnumC4261fn1 enumC4261fn20 = new EnumC4261fn1("LTE_CA", 19);
        P = new EnumC4261fn1[]{enumC4261fn1, enumC4261fn2, enumC4261fn3, enumC4261fn4, enumC4261fn5, enumC4261fn6, enumC4261fn7, enumC4261fn8, enumC4261fn9, enumC4261fn10, enumC4261fn11, enumC4261fn12, enumC4261fn13, enumC4261fn14, enumC4261fn15, enumC4261fn16, enumC4261fn17, enumC4261fn18, enumC4261fn19, enumC4261fn20, new EnumC4261fn1("COMBINED", 20)};
        SparseArray sparseArray = new SparseArray();
        O = sparseArray;
        sparseArray.put(0, enumC4261fn1);
        sparseArray.put(1, enumC4261fn2);
        sparseArray.put(2, enumC4261fn3);
        sparseArray.put(3, enumC4261fn4);
        sparseArray.put(4, enumC4261fn5);
        sparseArray.put(5, enumC4261fn6);
        sparseArray.put(6, enumC4261fn7);
        sparseArray.put(7, enumC4261fn8);
        sparseArray.put(8, enumC4261fn9);
        sparseArray.put(9, enumC4261fn10);
        sparseArray.put(10, enumC4261fn11);
        sparseArray.put(11, enumC4261fn12);
        sparseArray.put(12, enumC4261fn13);
        sparseArray.put(13, enumC4261fn14);
        sparseArray.put(14, enumC4261fn15);
        sparseArray.put(15, enumC4261fn16);
        sparseArray.put(16, enumC4261fn17);
        sparseArray.put(17, enumC4261fn18);
        sparseArray.put(18, enumC4261fn19);
        sparseArray.put(19, enumC4261fn20);
    }

    public static EnumC4261fn1 valueOf(String str) {
        return (EnumC4261fn1) Enum.valueOf(EnumC4261fn1.class, str);
    }

    public static EnumC4261fn1[] values() {
        return (EnumC4261fn1[]) P.clone();
    }
}
