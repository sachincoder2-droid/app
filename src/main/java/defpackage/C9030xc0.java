package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: xc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9030xc0 {
    public static final C9030xc0 a = new C9030xc0();
    public static final List b = AbstractC6820pM.i("password", "passcode", "पासवर्ड");
    public static final List c = AbstractC6820pM.i("code", "verification", "verify");
    public static final List d = AbstractC6820pM.i("promo", "coupon", "referral", "refer", "invite", "country", "area", "dial", "discount", "voucher", "gift", "product", "item", "hsn", "sac", "std", "isd", "branch", "employee", "student", "roll", "order", "tracking", "booking", "pnr", "reference", "pin code", "pincode", "postal", "zip", "zipcode", "postcode", "ifsc", "captcha");
    public static final LQ1 e = new LQ1("(?<![A-Za-z0-9])[A-Za-z]{3}[PCHFATBLJGpchfatbljg][A-Za-z][0-9]{4}[A-Za-z](?![A-Za-z0-9])");
    public static final LQ1 f = new LQ1("(?<![0-9])(?<![0-9][ -])[0-9](?:[ -]?[0-9]){12,18}(?![ -]?[0-9])");
    public static final LQ1 g = new LQ1("(?<![0-9])(?<![0-9][ -])[0-9](?:[ -]?[0-9]){11}(?![ -]?[0-9])");
    public static final LQ1 h = new LQ1("[2-9][0-9]{3}[ -][0-9]{4}[ -][0-9]{4}");
    public static final int[][] i = {new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new int[]{1, 2, 3, 4, 0, 6, 7, 8, 9, 5}, new int[]{2, 3, 4, 0, 1, 7, 8, 9, 5, 6}, new int[]{3, 4, 0, 1, 2, 8, 9, 5, 6, 7}, new int[]{4, 0, 1, 2, 3, 9, 5, 6, 7, 8}, new int[]{5, 9, 8, 7, 6, 0, 4, 3, 2, 1}, new int[]{6, 5, 9, 8, 7, 1, 0, 4, 3, 2}, new int[]{7, 6, 5, 9, 8, 2, 1, 0, 4, 3}, new int[]{8, 7, 6, 5, 9, 3, 2, 1, 0, 4}, new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1, 0}};
    public static final int[][] j = {new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9}, new int[]{1, 5, 7, 6, 2, 8, 3, 0, 9, 4}, new int[]{5, 8, 0, 3, 7, 9, 6, 1, 4, 2}, new int[]{8, 9, 1, 6, 0, 4, 3, 5, 2, 7}, new int[]{9, 4, 5, 3, 1, 2, 6, 8, 7, 0}, new int[]{4, 2, 8, 6, 5, 7, 3, 9, 0, 1}, new int[]{2, 7, 9, 3, 8, 0, 6, 4, 1, 5}, new int[]{7, 0, 4, 6, 9, 1, 3, 2, 5, 8}};

    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    public static EnumC8762wc0 b(C4973iS2 c4973iS2, List list) {
        boolean z;
        boolean z2;
        if (c4973iS2.c() != 1 && c4973iS2.c() != 3) {
            return null;
        }
        List list2 = C5037ih0.a;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                C4973iS2 c4973iS3 = (C4973iS2) it.next();
                if (c4973iS3.a != c4973iS2.a && a.a(c4973iS3)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String str = c4973iS2.c;
        boolean zB = AbstractC2894ag3.b(str, "email");
        if (c4973iS2.c() == 1 && c4973iS2.s == 1) {
            String str2 = c4973iS2.k;
            if (AbstractC2894ag3.b(str2, "numeric") || AbstractC2894ag3.b(str2, "decimal") || AbstractC2894ag3.b(str, "number") || AbstractC2894ag3.b(str, "tel")) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        EnumC4770hh0 enumC4770hh0B = C5037ih0.b(new C4502gh0(c4973iS2.g, c4973iS2.e, c4973iS2.i, c4973iS2.f, c4973iS2.j, c4973iS2.h, zB, z2, z));
        if (enumC4770hh0B != null) {
            return EnumC8762wc0.valueOf(enumC4770hh0B.name());
        }
        return null;
    }

    public static boolean c(C4973iS2 c4973iS2) {
        if (c4973iS2.c() != 1) {
            return false;
        }
        if (AbstractC2894ag3.b(c4973iS2.c, "password")) {
            return true;
        }
        String str = c4973iS2.j;
        if (AbstractC5868ln2.x(str, "current-password", false) || AbstractC5868ln2.x(str, "new-password", false)) {
            return true;
        }
        return AbstractC6642og3.a(AbstractC6642og3.g(c4973iS2.d()), b);
    }

    public final boolean a(C4973iS2 c4973iS2) {
        EnumC8762wc0 enumC8762wc0B = b(c4973iS2, Q50.O);
        return enumC8762wc0B == EnumC8762wc0.CARD || enumC8762wc0B == EnumC8762wc0.CVV;
    }
}
