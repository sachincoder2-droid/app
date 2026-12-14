package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: gn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4529gn1 {
    public static final SparseArray O;
    public static final /* synthetic */ EnumC4529gn1[] P;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC4529gn1 EF15;

    static {
        EnumC4529gn1 enumC4529gn1 = new EnumC4529gn1("MOBILE", 0);
        EnumC4529gn1 enumC4529gn2 = new EnumC4529gn1("WIFI", 1);
        EnumC4529gn1 enumC4529gn3 = new EnumC4529gn1("MOBILE_MMS", 2);
        EnumC4529gn1 enumC4529gn4 = new EnumC4529gn1("MOBILE_SUPL", 3);
        EnumC4529gn1 enumC4529gn5 = new EnumC4529gn1("MOBILE_DUN", 4);
        EnumC4529gn1 enumC4529gn6 = new EnumC4529gn1("MOBILE_HIPRI", 5);
        EnumC4529gn1 enumC4529gn7 = new EnumC4529gn1("WIMAX", 6);
        EnumC4529gn1 enumC4529gn8 = new EnumC4529gn1("BLUETOOTH", 7);
        EnumC4529gn1 enumC4529gn9 = new EnumC4529gn1("DUMMY", 8);
        EnumC4529gn1 enumC4529gn10 = new EnumC4529gn1("ETHERNET", 9);
        EnumC4529gn1 enumC4529gn11 = new EnumC4529gn1("MOBILE_FOTA", 10);
        EnumC4529gn1 enumC4529gn12 = new EnumC4529gn1("MOBILE_IMS", 11);
        EnumC4529gn1 enumC4529gn13 = new EnumC4529gn1("MOBILE_CBS", 12);
        EnumC4529gn1 enumC4529gn14 = new EnumC4529gn1("WIFI_P2P", 13);
        EnumC4529gn1 enumC4529gn15 = new EnumC4529gn1("MOBILE_IA", 14);
        EnumC4529gn1 enumC4529gn16 = new EnumC4529gn1("MOBILE_EMERGENCY", 15);
        EnumC4529gn1 enumC4529gn17 = new EnumC4529gn1("PROXY", 16);
        EnumC4529gn1 enumC4529gn18 = new EnumC4529gn1("VPN", 17);
        EnumC4529gn1 enumC4529gn19 = new EnumC4529gn1("NONE", 18);
        P = new EnumC4529gn1[]{enumC4529gn1, enumC4529gn2, enumC4529gn3, enumC4529gn4, enumC4529gn5, enumC4529gn6, enumC4529gn7, enumC4529gn8, enumC4529gn9, enumC4529gn10, enumC4529gn11, enumC4529gn12, enumC4529gn13, enumC4529gn14, enumC4529gn15, enumC4529gn16, enumC4529gn17, enumC4529gn18, enumC4529gn19};
        SparseArray sparseArray = new SparseArray();
        O = sparseArray;
        sparseArray.put(0, enumC4529gn1);
        sparseArray.put(1, enumC4529gn2);
        sparseArray.put(2, enumC4529gn3);
        sparseArray.put(3, enumC4529gn4);
        sparseArray.put(4, enumC4529gn5);
        sparseArray.put(5, enumC4529gn6);
        sparseArray.put(6, enumC4529gn7);
        sparseArray.put(7, enumC4529gn8);
        sparseArray.put(8, enumC4529gn9);
        sparseArray.put(9, enumC4529gn10);
        sparseArray.put(10, enumC4529gn11);
        sparseArray.put(11, enumC4529gn12);
        sparseArray.put(12, enumC4529gn13);
        sparseArray.put(13, enumC4529gn14);
        sparseArray.put(14, enumC4529gn15);
        sparseArray.put(15, enumC4529gn16);
        sparseArray.put(16, enumC4529gn17);
        sparseArray.put(17, enumC4529gn18);
        sparseArray.put(-1, enumC4529gn19);
    }

    public static EnumC4529gn1 valueOf(String str) {
        return (EnumC4529gn1) Enum.valueOf(EnumC4529gn1.class, str);
    }

    public static EnumC4529gn1[] values() {
        return (EnumC4529gn1[]) P.clone();
    }
}
