package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class D53 {
    public static final Object[] a = new Object[0];
    public static C6986pz0 b;

    public static boolean a(String str) {
        if (str.length() <= 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!f(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(String str) {
        int length;
        if (a(str)) {
            return str.length() <= 6 && (str.length() <= 1 || str.charAt(0) != '0');
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{','}, 0, 6);
        if (listD0.size() < 2 || !a((String) listD0.get(0)) || ((String) listD0.get(0)).length() > 3 || ((String) listD0.get(0)).charAt(0) == '0') {
            return false;
        }
        List<String> listD = AbstractC6552oM.D(listD0, 1);
        if (listD.isEmpty()) {
            return true;
        }
        for (String str2 : listD) {
            if (!a(str2) || 2 > (length = str2.length()) || length >= 4) {
                return false;
            }
        }
        return true;
    }

    public static int c(int i, String str) {
        int i2;
        if (i >= str.length() || !f(str.charAt(i))) {
            return i;
        }
        int i3 = i;
        while (i3 < str.length() && (f(str.charAt(i3)) || (str.charAt(i3) == ',' && (i2 = i3 + 1) < str.length() && f(str.charAt(i2))))) {
            i3++;
        }
        int i4 = i3 + 1;
        if (i4 < str.length() && str.charAt(i3) == '.' && f(str.charAt(i4))) {
            while (i4 < str.length() && f(str.charAt(i4))) {
                i4++;
            }
            if ((i4 - i3) - 1 <= 2) {
                i3 = i4;
            }
        }
        return (i3 < str.length() && Character.isLetter(str.charAt(i3)) && j(i3, str) == i3) ? i : i3;
    }

    public static String d(String str) {
        C1522Oq0 c1522Oq0 = AbstractC1730Qq0.a;
        return AbstractC1730Qq0.r(Long.parseLong(AbstractC8011tn2.r(str, ",", "", false)), true);
    }

    public static String e(String str) {
        int iK = AbstractC5868ln2.K(str, '.', 0, false, 6);
        if (iK > 0 && iK == AbstractC5868ln2.P(str, '.', 0, 6)) {
            String strSubstring = str.substring(0, iK);
            String strSubstring2 = str.substring(iK + 1);
            if (b(strSubstring) && a(strSubstring2) && strSubstring2.length() <= 4) {
                if (AbstractC5868ln2.K(strSubstring, ',', 0, false, 6) >= 0) {
                    for (int i = 0; i < strSubstring2.length(); i++) {
                        if (strSubstring2.charAt(i) == '0') {
                        }
                    }
                    return d(strSubstring);
                }
                return NK.g(d(strSubstring), " पॉइंट ", AbstractC1730Qq0.f(strSubstring2));
            }
        }
        return null;
    }

    public static boolean f(char c) {
        return '0' <= c && c < ':';
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    public static String g(String str) {
        int iJ;
        int iE = 0;
        for (int i = 0; i < str.length(); i++) {
            if (f(str.charAt(i))) {
                StringBuilder sb = new StringBuilder(str.length() + 4);
                while (iE < str.length()) {
                    if (iE == 0 || !l(str.charAt(iE - 1))) {
                        if (str.charAt(iE) == 8377) {
                            iJ = iE + 1;
                        } else if (!str.regionMatches(true, iE, "inr", 0, 3) || ((iJ = iE + 3) < str.length() && Character.isLetter(str.charAt(iJ)))) {
                            if (!AbstractC8011tn2.p(iE, 0, 2, str, "रु", false) || ((iJ = iE + 2) < str.length() && l(str.charAt(iJ)))) {
                                iJ = j(iE, str);
                                if (iJ <= iE) {
                                    iJ = iE;
                                }
                            } else if (iJ < str.length() && str.charAt(iJ) == '.') {
                                iJ = iE + 3;
                            }
                        }
                        if (iJ > iE) {
                            int i2 = iJ;
                            while (i2 < str.length() && str.charAt(i2) == ' ' && i2 - iJ < 2) {
                                i2++;
                            }
                            int iC = c(i2, str);
                            if (iC > i2) {
                                sb.append((char) 8377);
                                sb.append((CharSequence) str, i2, iC);
                                int i3 = iC + 1;
                                if (i3 < str.length() && str.charAt(iC) == '/' && str.charAt(i3) == '-') {
                                    iC += 2;
                                }
                            } else if (!f(str.charAt(iE)) && (iC = c(iE, str)) > iE) {
                                int i4 = (iC >= str.length() || str.charAt(iC) != ' ') ? iC : iC + 1;
                                int iJ2 = j(i4, str);
                                if (iJ2 > i4) {
                                    sb.append((char) 8377);
                                    sb.append((CharSequence) str, iE, iC);
                                    iE = iJ2;
                                } else {
                                    sb.append((CharSequence) str, iE, iC);
                                }
                            }
                            iE = iC;
                        } else if (!f(str.charAt(iE))) {
                        }
                    }
                    iE = AbstractC3708dj.e(str, iE, sb, iE, 1);
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static String h(String str) {
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '-' || cCharAt == 8211) {
                break;
            }
            i++;
        }
        if (i > 0 && i != str.length() - 1) {
            String strSubstring = str.substring(0, i);
            String strSubstring2 = str.substring(i + 1);
            if (!b(strSubstring) || !b(strSubstring2) || AbstractC5868ln2.K(strSubstring, ',', 0, false, 6) >= 0 || AbstractC5868ln2.K(strSubstring2, ',', 0, false, 6) >= 0 || Long.parseLong(strSubstring) >= Long.parseLong(strSubstring2)) {
                return null;
            }
            return NK.g(d(strSubstring), " से ", d(strSubstring2));
        }
        return null;
    }

    public static String i(String str) {
        String strM = AbstractC1730Qq0.m(str);
        for (int i = 0; i < strM.length(); i++) {
            char cCharAt = strM.charAt(i);
            if (2308 <= cCharAt && cCharAt < 2362) {
                for (int i2 = 0; i2 < strM.length(); i2++) {
                    if (Character.isDigit(strM.charAt(i2))) {
                        break;
                    }
                }
                return str;
            }
        }
        return null;
    }

    public static int j(int i, String str) {
        if (!str.regionMatches(true, i, "rs", 0, 2)) {
            return i;
        }
        int i2 = i + 2;
        if (i2 >= str.length() || str.charAt(i2) != '.') {
            return (i2 >= str.length() || !Character.isLetter(str.charAt(i2))) ? i2 : i;
        }
        return i + 3;
    }

    public static Bitmap k(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (72 == bitmapDrawable.getBitmap().getWidth() && 72 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), 72, 72, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i = bounds.left;
        int i2 = bounds.top;
        int i3 = bounds.right;
        int i4 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(72, 72, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, 72, 72);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i, i2, i3, i4);
        return bitmapCreateBitmap;
    }

    public static boolean l(char c) {
        int type;
        return AbstractC1730Qq0.i(c) || (type = Character.getType(c)) == 6 || type == 8;
    }
}
