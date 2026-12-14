package defpackage;

import java.security.MessageDigest;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: kh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5575kh3 {
    public static Integer a(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC2894ag3.b(string, "0")) {
            return 0;
        }
        return AbstractC2894ag3.b(string, "1") ? 1 : null;
    }

    public static final int b(int i, SJ0 sj0, Object obj) {
        int iB;
        return (obj == null || sj0.a() == 0 || (i < sj0.a() && obj.equals(sj0.getKey(i))) || (iB = sj0.b(obj)) == -1) ? i : iB;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:86:0x010d  */
    public static String c(OJ1 oj1) {
        int[] iArr;
        int iE;
        StringBuilder sb = new StringBuilder();
        int i = 7;
        while (true) {
            iArr = oj1.a;
            iE = 0;
            if (-1 >= i) {
                break;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = iArr[(i * 8) + i3];
                if (i4 == 0) {
                    i2++;
                } else {
                    if (i2 > 0) {
                        sb.append(i2);
                        i2 = 0;
                    }
                    char cCharAt = " pnbrqk".charAt(i4 & 7);
                    if ((i4 >> 3) == 0) {
                        cCharAt = Character.toUpperCase(cCharAt);
                    }
                    sb.append(cCharAt);
                }
            }
            if (i2 > 0) {
                sb.append(i2);
            }
            if (i > 0) {
                sb.append('/');
            }
            i--;
        }
        sb.append(' ');
        sb.append(oj1.b == 0 ? 'w' : 'b');
        sb.append(' ');
        int i5 = oj1.c;
        StringBuilder sb2 = new StringBuilder();
        if ((i5 & 1) != 0 && iArr[4] == 6 && iArr[7] == 4) {
            sb2.append('K');
        }
        if ((i5 & 2) != 0 && iArr[4] == 6 && iArr[0] == 4) {
            sb2.append('Q');
        }
        if ((i5 & 4) != 0 && iArr[60] == 14 && iArr[63] == 12) {
            sb2.append('k');
        }
        if ((i5 & 8) != 0 && iArr[60] == 14 && iArr[56] == 12) {
            sb2.append('q');
        }
        String string = sb2.toString();
        String str = "-";
        if (string.length() == 0) {
            string = "-";
        }
        sb.append(string);
        sb.append(' ');
        int i6 = oj1.d;
        Integer numValueOf = null;
        if (i6 >= 0) {
            int i7 = oj1.b;
            int i8 = i6 >> 3;
            if ((i7 != 0 || i8 == 5) && (i7 != 1 || i8 == 2)) {
                int i9 = i7 == 0 ? i6 - 8 : i6 + 8;
                if (iArr[i9] == (((i7 ^ 1) << 3) | 1) && iArr[i6] == 0) {
                    int i10 = (i7 << 3) | 1;
                    int i11 = i6 & 7;
                    int i12 = i9 >> 3;
                    if (i11 > 0) {
                        if (iArr[(i12 * 8) + (i11 - 1)] == i10) {
                            numValueOf = Integer.valueOf(i6);
                        } else if (i11 < 7) {
                            if (iArr[(i12 * 8) + i11 + 1] == i10) {
                                numValueOf = Integer.valueOf(i6);
                            }
                        }
                    } else if (i11 < 7) {
                        if (iArr[(i12 * 8) + i11 + 1] == i10) {
                            numValueOf = Integer.valueOf(i6);
                        }
                    }
                }
            }
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            StringBuilder sb3 = new StringBuilder();
            sb3.append((char) ((iIntValue & 7) + 97));
            sb3.append((char) ((iIntValue >> 3) + 49));
            String string2 = sb3.toString();
            if (string2 != null) {
                str = string2;
            }
        }
        sb.append(str);
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes(SD.a));
        StringBuilder sb4 = new StringBuilder(16);
        while (iE < 8) {
            byte b = bArrDigest[iE];
            sb4.append("0123456789abcdef".charAt((b & 255) >> 4));
            iE = AbstractC3708dj.e("0123456789abcdef", b & 15, sb4, iE, 1);
        }
        return sb4.toString();
    }

    public static String d(String str) {
        Object nu1;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null) {
            return null;
        }
        String lowerCase = AbstractC0094Ax.j("uci", jSONObject).toLowerCase(Locale.ROOT);
        if ((lowerCase.length() != 4 && lowerCase.length() != 5) || Y43.b(lowerCase.substring(0, 2)) < 0 || Y43.b(lowerCase.substring(2, 4)) < 0) {
            return null;
        }
        if (lowerCase.length() != 5 || AbstractC5868ln2.y("qrbn", lowerCase.charAt(4))) {
            return lowerCase;
        }
        return null;
    }

    public static int e(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case TYPE_UINT32_VALUE:
                return 14;
            default:
                return 0;
        }
    }
}
