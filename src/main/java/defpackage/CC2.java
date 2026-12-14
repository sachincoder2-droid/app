package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class CC2 {
    public static final Set a = B52.i("sos_alert", "cancel_sos");

    public static boolean a(GB2 gb2, EnumC3872eL1 enumC3872eL1) {
        return gb2.a(c(enumC3872eL1));
    }

    public static GB2 b(String str) {
        String str2;
        String string;
        String lowerCase = (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
        GB2 gb2 = GB2.Q;
        if (lowerCase == null || lowerCase.length() == 0) {
            return gb2;
        }
        switch (lowerCase.hashCode()) {
            case -979806313:
                str2 = "promax";
                break;
            case -309630766:
                str2 = "pro_max";
                break;
            case 3151468:
                return !lowerCase.equals("free") ? gb2 : GB2.O;
            case 874513475:
                return !lowerCase.equals("licensed") ? gb2 : GB2.P;
            default:
                return gb2;
        }
        lowerCase.equals(str2);
        return gb2;
    }

    public static GB2 c(EnumC3872eL1 enumC3872eL1) {
        int iOrdinal = enumC3872eL1.ordinal();
        GB2 gb2 = GB2.P;
        GB2 gb3 = GB2.Q;
        switch (iOrdinal) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 7:
                return gb3;
            case 5:
            case 6:
            case 8:
                return gb2;
            default:
                throw new C6288nN();
        }
    }
}
