package defpackage;

import android.content.Context;
import java.text.Normalizer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class X93 {
    public static C6986pz0 a;

    public static final IY a(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        InterfaceC1067Kg0 interfaceC1067Kg0A = AbstractC1171Lg0.a(f);
        if (interfaceC1067Kg0A == null) {
            interfaceC1067Kg0A = new DN0(f);
        }
        return new IY(f2, f, interfaceC1067Kg0A);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    public static String b(String str) {
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        StringBuilder sb = new StringBuilder(strNormalize.length());
        int length = strNormalize.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = strNormalize.charAt(i);
            if (cCharAt != 173 && cCharAt != 65279) {
                switch (cCharAt) {
                    case 8203:
                    case 8204:
                    case 8205:
                        break;
                    default:
                        if (!Qg3.j(cCharAt) && cCharAt != 160 && cCharAt != 8239) {
                            if (z) {
                                sb.append(' ');
                                z = false;
                            }
                            if (cCharAt != 8216 && cCharAt != 8217) {
                                if (cCharAt != 8223) {
                                    if (cCharAt == 8230) {
                                        sb.append("...");
                                        break;
                                    } else if (cCharAt != 8242) {
                                        if (cCharAt == 8243) {
                                            sb.append('\"');
                                            break;
                                        } else {
                                            switch (cCharAt) {
                                                case 8208:
                                                case 8209:
                                                case 8210:
                                                case 8211:
                                                case 8212:
                                                    sb.append('-');
                                                    break;
                                                default:
                                                    switch (cCharAt) {
                                                        case 8219:
                                                            sb.append('\'');
                                                            break;
                                                        case 8220:
                                                        case 8221:
                                                            sb.append('\"');
                                                            break;
                                                        default:
                                                            sb.append(Character.toLowerCase(cCharAt));
                                                            break;
                                                    }
                                                    break;
                                            }
                                        }
                                    } else {
                                        sb.append('\'');
                                        break;
                                    }
                                } else {
                                    sb.append('\"');
                                    break;
                                }
                            } else {
                                sb.append('\'');
                                break;
                            }
                        } else {
                            if (sb.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            break;
                        }
                        break;
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0019  */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static EnumC0400Dv1 c(String str) {
        for (EnumC0400Dv1 enumC0400Dv1 : EnumC0400Dv1.values()) {
            if (AbstractC2894ag3.b(enumC0400Dv1.O, str)) {
                if (enumC0400Dv1 == null) {
                    return EnumC0400Dv1.T;
                }
                return enumC0400Dv1;
            }
        }
        enumC0400Dv1 = null;
        if (enumC0400Dv1 == null) {
            return EnumC0400Dv1.T;
        }
        return enumC0400Dv1;
    }

    public static boolean d(String str, String str2, boolean z) {
        int i;
        int length;
        String strB = b(str2);
        if (strB.length() == 0) {
            return true;
        }
        String str3 = str == null ? "" : str;
        String strB2 = b(str3);
        if (z) {
            if (strB2.equals(strB)) {
                return true;
            }
            return str3.length() > 0 && str3.codePointCount(0, str3.length()) == str2.codePointCount(0, str2.length());
        }
        if (strB2.length() == 0) {
            return false;
        }
        if (strB2.equals(strB) || AbstractC5868ln2.x(strB2, strB, false)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strB2.length(); i2++) {
            char cCharAt = strB2.charAt(i2);
            if (cCharAt != ' ') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        for (int i3 = 0; i3 < strB.length(); i3++) {
            char cCharAt2 = strB.charAt(i3);
            if (cCharAt2 != ' ') {
                sb2.append(cCharAt2);
            }
        }
        String string2 = sb2.toString();
        if (string2.length() > 0 && AbstractC5868ln2.x(string, string2, false)) {
            return true;
        }
        int length2 = str2.length();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= length2) {
                if (i5 < 4) {
                    break;
                }
                StringBuilder sb3 = new StringBuilder();
                int length3 = strB2.length();
                for (int i6 = 0; i6 < length3; i6++) {
                    char cCharAt3 = strB2.charAt(i6);
                    if (Character.isDigit(cCharAt3)) {
                        sb3.append(cCharAt3);
                    }
                }
                String string3 = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                int length4 = strB.length();
                for (int i7 = 0; i7 < length4; i7++) {
                    char cCharAt4 = strB.charAt(i7);
                    if (Character.isDigit(cCharAt4)) {
                        sb4.append(cCharAt4);
                    }
                }
                String string4 = sb4.toString();
                if (string4.length() <= 0 || !AbstractC5868ln2.x(string3, string4, false)) {
                    break;
                    break;
                }
                return true;
            }
            char cCharAt5 = str2.charAt(i4);
            if (!Character.isDigit(cCharAt5)) {
                if (cCharAt5 != ' ' && cCharAt5 != '+' && cCharAt5 != '-' && cCharAt5 != '(' && cCharAt5 != ')' && cCharAt5 != '.') {
                    break;
                }
            } else {
                i5++;
            }
            i4++;
        }
        if (strB2.length() < ((double) strB.length()) * 0.9d) {
            return false;
        }
        if (strB2.length() > 2000 || strB.length() > 2000) {
            int iMin = Math.min(strB2.length(), strB.length());
            ArrayList<C5911ly1> arrayList = new ArrayList(iMin);
            for (int i8 = 0; i8 < iMin; i8++) {
                arrayList.add(new C5911ly1(Character.valueOf(strB2.charAt(i8)), Character.valueOf(strB.charAt(i8))));
            }
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                i = 0;
                for (C5911ly1 c5911ly1 : arrayList) {
                    if (((Character) c5911ly1.O).charValue() == ((Character) c5911ly1.P).charValue() && (i = i + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            if (i >= ((double) strB.length()) * 0.9d) {
                return true;
            }
        } else {
            int iMax = Math.max(strB2.length(), strB.length());
            if (strB2.length() == 0) {
                length = strB.length();
            } else if (strB.length() == 0) {
                length = strB2.length();
            } else {
                int length5 = strB.length() + 1;
                int[] iArr = new int[length5];
                for (int i9 = 0; i9 < length5; i9++) {
                    iArr[i9] = i9;
                }
                int[] iArr2 = new int[strB.length() + 1];
                int length6 = strB2.length();
                if (1 <= length6) {
                    int i10 = 1;
                    while (true) {
                        iArr2[0] = i10;
                        int length7 = strB.length();
                        if (1 <= length7) {
                            int i11 = 1;
                            while (true) {
                                int i12 = i11 - 1;
                                iArr2[i11] = Math.min(iArr2[i12] + 1, Math.min(iArr[i11] + 1, iArr[i12] + (strB2.charAt(i10 + (-1)) == strB.charAt(i12) ? 0 : 1)));
                                if (i11 == length7) {
                                    break;
                                }
                                i11++;
                            }
                        }
                        AbstractC0450Ei.o(0, 0, 14, iArr2, iArr);
                        if (i10 == length6) {
                            break;
                        }
                        i10++;
                    }
                }
                length = iArr[strB.length()];
            }
            if (1.0d - (((double) length) / ((double) iMax)) >= 0.9d) {
                return true;
            }
        }
        return false;
    }
}
