package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: of3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6637of3 {
    public static HashMap a(Rect rect, boolean z, Rational rational, int i, int i2, int i3, HashMap map) {
        RectF rectF;
        boolean z2 = false;
        Re3.b("Cannot compute viewport crop rects zero sized sensor rect.", rect.width() > 0 && rect.height() > 0);
        RectF rectF2 = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF3 = new RectF(rect);
        for (Map.Entry entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF4 = new RectF(0.0f, 0.0f, ((C8540vm) entry.getValue()).a.getWidth(), ((C8540vm) entry.getValue()).a.getHeight());
            matrix.setRectToRect(rectF4, rectF2, Matrix.ScaleToFit.CENTER);
            map2.put((NI2) entry.getKey(), matrix);
            RectF rectF5 = new RectF();
            matrix.mapRect(rectF5, rectF4);
            rectF3.intersect(rectF5);
        }
        Rational rational2 = (i == 90 || i == 270) ? rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator()) : new Rational(rational.getNumerator(), rational.getDenominator());
        if (i2 != 3) {
            Matrix matrix2 = new Matrix();
            RectF rectF6 = new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
            if (i2 == 0) {
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.START);
            } else if (i2 == 1) {
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.CENTER);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException(AbstractC6494o8.j("Unexpected scale type: ", i2));
                }
                matrix2.setRectToRect(rectF6, rectF3, Matrix.ScaleToFit.END);
            }
            RectF rectF7 = new RectF();
            matrix2.mapRect(rectF7, rectF6);
            boolean z3 = (i3 == 1) ^ z;
            boolean z4 = i == 0 && !z3;
            boolean z5 = i == 90 && z3;
            if (z4 || z5) {
                rectF3 = rectF7;
            } else {
                boolean z6 = i == 0 && z3;
                boolean z7 = i == 270 && !z3;
                if (z6 || z7) {
                    float fCenterX = rectF3.centerX();
                    float f = fCenterX + fCenterX;
                    rectF = new RectF(f - rectF7.right, rectF7.top, f - rectF7.left, rectF7.bottom);
                } else {
                    boolean z8 = i == 90 && !z3;
                    boolean z9 = i == 180 && z3;
                    if (z8 || z9) {
                        float fCenterY = rectF3.centerY();
                        float f2 = fCenterY + fCenterY;
                        rectF = new RectF(rectF7.left, f2 - rectF7.bottom, rectF7.right, f2 - rectF7.top);
                    } else {
                        boolean z10 = i == 180 && !z3;
                        if (i == 270 && z3) {
                            z2 = true;
                        }
                        if (!z10 && !z2) {
                            throw new IllegalArgumentException("Invalid argument: mirrored " + z3 + " rotation " + i);
                        }
                        float fCenterY2 = rectF3.centerY();
                        float f3 = fCenterY2 + fCenterY2;
                        RectF rectF8 = new RectF(rectF7.left, f3 - rectF7.bottom, rectF7.right, f3 - rectF7.top);
                        float fCenterX2 = rectF3.centerX();
                        float f4 = fCenterX2 + fCenterX2;
                        rectF7 = new RectF(f4 - rectF8.right, rectF8.top, f4 - rectF8.left, rectF8.bottom);
                        rectF3 = rectF7;
                    }
                }
                rectF3 = rectF;
            }
        }
        HashMap map3 = new HashMap();
        RectF rectF9 = new RectF();
        Matrix matrix3 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix3);
            matrix3.mapRect(rectF9, rectF3);
            Rect rect2 = new Rect();
            rectF9.round(rect2);
            map3.put((NI2) entry2.getKey(), rect2);
        }
        return map3;
    }

    public static C7897tN1 b(String str, List list) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!AbstractC2894ag3.b(((C7897tN1) obj2).a, str)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C7897tN1 c7897tN1 = (C7897tN1) next;
            if (AbstractC2894ag3.b(c7897tN1.a, "com.google.android.gms") && AbstractC8011tn2.l(c7897tN1.b, ".nearby.sharing.ShareSheetActivity", false)) {
                break;
            }
        }
        C7897tN1 c7897tN2 = (C7897tN1) next;
        if (c7897tN2 != null) {
            return c7897tN2;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            C7897tN1 c7897tN3 = (C7897tN1) next2;
            if (AbstractC2894ag3.b(c7897tN3.a, "com.google.android.gms") && AbstractC5868ln2.x(c7897tN3.b, ".nearby.sharing.", false)) {
                break;
            }
        }
        C7897tN1 c7897tN4 = (C7897tN1) next2;
        if (c7897tN4 != null) {
            return c7897tN4;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (AbstractC2894ag3.b(((C7897tN1) obj3).a, "com.samsung.android.app.sharelive")) {
                arrayList2.add(obj3);
            }
        }
        Iterator it3 = arrayList2.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (!d(((C7897tN1) next3).c));
        C7897tN1 c7897tN5 = (C7897tN1) next3;
        if (c7897tN5 != null) {
            return c7897tN5;
        }
        C7897tN1 c7897tN6 = (C7897tN1) AbstractC6552oM.K(arrayList2);
        if (c7897tN6 != null) {
            return c7897tN6;
        }
        for (Object obj4 : arrayList) {
            if (d(((C7897tN1) obj4).c)) {
                obj = obj4;
                break;
            }
        }
        return (C7897tN1) obj;
    }

    public static boolean c(String str) {
        boolean z = true;
        if (str == null) {
            return false;
        }
        String strE = e(str);
        if (strE.length() == 0) {
            return false;
        }
        String strR = AbstractC8011tn2.r(strE, " ", "", false);
        if (AbstractC5868ln2.x(strR, "quickshare", false) || AbstractC5868ln2.x(strR, "nearbyshare", false) || AbstractC5868ln2.x(strR, "nearbysharing", false)) {
            return true;
        }
        int iHashCode = strE.hashCode();
        if (iHashCode == -1049482625 ? strE.equals("nearby") : !(iHashCode == 3618 ? !strE.equals("qs") : !(iHashCode == 107947501 && strE.equals("quick")))) {
            return true;
        }
        List listD0 = AbstractC5868ln2.d0(strE, new char[]{' '}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.isEmpty()) {
            return false;
        }
        for (String str2 : arrayList) {
            if (AbstractC2894ag3.b(str2, "phone") || AbstractC2894ag3.b(str2, "mobile") || AbstractC2894ag3.b(str2, "phon") || AbstractC2894ag3.b(str2, "fone")) {
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    for (String str3 : arrayList) {
                        if (AbstractC2894ag3.b(str3, "paas") || AbstractC2894ag3.b(str3, "pass") || AbstractC2894ag3.b(str3, "pas") || AbstractC2894ag3.b(str3, "nearby") || AbstractC2894ag3.b(str3, "bagal") || AbstractC2894ag3.b(str3, "next")) {
                        }
                    }
                    z = false;
                }
                return z;
            }
        }
        return false;
    }

    public static boolean d(String str) {
        String strE = e(str);
        return AbstractC5868ln2.x(strE, "quick share", false) || AbstractC5868ln2.x(AbstractC8011tn2.r(strE, " ", "", false), "quickshare", false) || AbstractC5868ln2.x(strE, "nearby", false);
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (cCharAt == '-' || cCharAt == '_' || cCharAt == '.' || cCharAt == ',' || Qg3.j(cCharAt)) {
                cCharAt = ' ';
            }
            if (cCharAt == ' ') {
                if (!z && sb.length() > 0) {
                    sb.append(' ');
                }
                z = true;
            } else {
                sb.append(cCharAt);
                z = false;
            }
        }
        return AbstractC6494o8.l(sb);
    }

    public static C1696Qh2 f(C5625ku c5625ku, int i) {
        String str;
        String str2;
        String strE;
        String strConcat;
        List listC = c5625ku.c();
        String str3 = (String) listC.get(Math.floorMod(i, listC.size()));
        String str4 = c5625ku.c;
        String strP0 = AbstractC5868ln2.p0(40, AbstractC6369nf3.f(AbstractC8011tn2.o(str4) ? c5625ku.b : str4));
        if (AbstractC8011tn2.o(strP0)) {
            strP0 = "business";
        }
        if (AbstractC8011tn2.o(str4)) {
            str4 = "this business";
        }
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        if (!AbstractC5868ln2.x(lowerCase, "educat", false) && !AbstractC5868ln2.x(lowerCase, "tip", false)) {
            if (AbstractC5868ln2.x(lowerCase, "promo", false) || AbstractC5868ln2.x(lowerCase, "offer", false)) {
                String str5 = (String) AbstractC6552oM.K(c5625ku.g);
                if (str5 == null || (strConcat = " - especially: ".concat(str5)) == null) {
                    strConcat = "";
                }
                strE = AbstractC1258Mc0.j("why choosing a good ", str4, " is worth it", strConcat);
            } else if (AbstractC5868ln2.x(lowerCase, "testimon", false) || AbstractC5868ln2.x(lowerCase, "proof", false) || AbstractC5868ln2.x(lowerCase, "review", false)) {
                str = "the relief a customer feels when a ";
                str2 = " gets it right";
            } else if (AbstractC5868ln2.x(lowerCase, "behind", false) || AbstractC5868ln2.x(lowerCase, "bts", false)) {
                strE = "the care and unseen work behind a good ".concat(str4);
            } else {
                strE = (AbstractC5868ln2.x(lowerCase, "faq", false) || AbstractC5868ln2.x(lowerCase, "question", false)) ? "clearing up the most common doubt people have about a ".concat(str4) : NK.g(str3, ", as it matters to customers of a ", str4);
            }
            return new C1696Qh2(strP0, strE);
        }
        str = "one genuinely useful tip a customer of a ";
        str2 = " would thank you for";
        strE = AbstractC6079mb1.e(str, str4, str2);
        return new C1696Qh2(strP0, strE);
    }
}
