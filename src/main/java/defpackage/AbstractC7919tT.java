package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: tT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7919tT {
    public static final Set a = B52.i("KIND", "PLATFORM", "PILLAR", "DAY", "TITLE", "HOOK", "CAPTION", "HASHTAGS", "CTA", "SLIDE", "SCENE", "BODY");

    public static String a(String str) {
        return AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', 8220, 8221, '*')).toString();
    }

    public static String b(String str, String str2, String str3) {
        return str.length() == 0 ? str2 : NK.g(str, str3, str2);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static C5911ly1 c(String str) {
        String strX0 = AbstractC5868ln2.x0(AbstractC5868ln2.s0(str).toString(), '-', '*', '#', 8226, ' ');
        int iK = AbstractC5868ln2.K(strX0, ':', 0, false, 6);
        if (iK <= 0 || iK > 24) {
            return null;
        }
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.t0(strX0.substring(0, iK), '*', '_', ' ').toUpperCase(Locale.ROOT), '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ' ', '.', '#');
        switch (strV0.hashCode()) {
            case -1854739097:
                if (strV0.equals("SCENES")) {
                    strV0 = "SCENE";
                }
                break;
            case -1846317854:
                if (strV0.equals("SLIDES")) {
                    strV0 = "SLIDE";
                }
                break;
            case 2090926:
                if (strV0.equals("DATE")) {
                    strV0 = "DAY";
                }
                break;
            case 2544378:
                if (strV0.equals("SHOT")) {
                    strV0 = "SCENE";
                }
                break;
            case 2567193:
                if (strV0.equals("TAGS")) {
                    strV0 = "HASHTAGS";
                }
                break;
            case 2590522:
                if (strV0.equals("TYPE")) {
                    strV0 = "KIND";
                }
                break;
            case 1415530412:
                if (strV0.equals("HASHTAG")) {
                    strV0 = "HASHTAGS";
                }
                break;
            case 1989924921:
                if (strV0.equals("CALL TO ACTION")) {
                    strV0 = "CTA";
                }
                break;
            case 2079517687:
                if (strV0.equals("FORMAT")) {
                    strV0 = "KIND";
                }
                break;
        }
        if (a.contains(strV0)) {
            return new C5911ly1(strV0, AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(strX0.substring(iK + 1)).toString(), '*')).toString());
        }
        return null;
    }
}
