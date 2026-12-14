package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RT0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ZR0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RT0(ZR0 zr0, int i) {
        super(1);
        this.P = i;
        this.Q = zr0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                int iOrdinal = this.Q.ordinal();
                if (iOrdinal == 0) {
                    str = "laal";
                } else if (iOrdinal == 1) {
                    str = "hari";
                } else if (iOrdinal == 2) {
                    str = "peeli";
                } else {
                    if (iOrdinal != 3) {
                        throw new C6288nN();
                    }
                    str = "neeli";
                }
                return AbstractC6494o8.k(str, iIntValue + 1, " goti ");
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                int iOrdinal2 = this.Q.ordinal();
                if (iOrdinal2 == 0) {
                    str2 = "laal";
                } else if (iOrdinal2 == 1) {
                    str2 = "hari";
                } else if (iOrdinal2 == 2) {
                    str2 = "peeli";
                } else {
                    if (iOrdinal2 != 3) {
                        throw new C6288nN();
                    }
                    str2 = "neeli";
                }
                return AbstractC6494o8.k(str2, iIntValue2 + 1, " goti ");
            case 2:
                int iIntValue3 = ((Number) obj).intValue();
                int iOrdinal3 = this.Q.ordinal();
                if (iOrdinal3 == 0) {
                    str3 = "laal";
                } else if (iOrdinal3 == 1) {
                    str3 = "hari";
                } else if (iOrdinal3 == 2) {
                    str3 = "peeli";
                } else {
                    if (iOrdinal3 != 3) {
                        throw new C6288nN();
                    }
                    str3 = "neeli";
                }
                return AbstractC6494o8.k(str3, iIntValue3 + 1, " goti ");
            case 3:
                int iIntValue4 = ((Number) obj).intValue();
                int iOrdinal4 = this.Q.ordinal();
                if (iOrdinal4 == 0) {
                    str4 = "laal";
                } else if (iOrdinal4 == 1) {
                    str4 = "hari";
                } else if (iOrdinal4 == 2) {
                    str4 = "peeli";
                } else {
                    if (iOrdinal4 != 3) {
                        throw new C6288nN();
                    }
                    str4 = "neeli";
                }
                return AbstractC6494o8.k(str4, iIntValue4 + 1, " goti ");
            default:
                int iIntValue5 = ((Number) obj).intValue();
                int iOrdinal5 = this.Q.ordinal();
                if (iOrdinal5 == 0) {
                    str5 = "laal";
                } else if (iOrdinal5 == 1) {
                    str5 = "hari";
                } else if (iOrdinal5 == 2) {
                    str5 = "peeli";
                } else {
                    if (iOrdinal5 != 3) {
                        throw new C6288nN();
                    }
                    str5 = "neeli";
                }
                return AbstractC6494o8.k(str5, iIntValue5 + 1, " goti ");
        }
    }
}
