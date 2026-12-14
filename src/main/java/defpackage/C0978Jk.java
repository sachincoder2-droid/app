package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Jk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0978Jk {
    public static final LQ1 a = new LQ1("[^\\p{L}\\p{Nd}]+");
    public static final List b = AbstractC6820pM.i("password", "passcode", "passkey", "pattern lock", "aadhaar", "aadhar", "pan card", "pan number", "account number", "account no", "ifsc", "credit card", "debit card", "net banking", "bank", "salary", "income", "tankhwah", "loan", "udhaar", "udhar", "karz", "debt", "paisa", "paise", "rupee", "rupaye", "lakh", "crore", "address", "ghar ka pata", "lives at", "lives in", "rehta", "rehti", "location", "pin code", "pincode", "hospital", "doctor", "medicine", "dawai", "bimari", "disease", "diagnos", "therapy", "depress", "anxiety", "pregnan", "surgery", "girlfriend", "boyfriend", "affair", "breakup", "intimate", "license key", "licence key", "api key", "secret", "₹");
    public static final Set c = B52.i("otp", "pin", "cvv", "upi", "emi", "gf", "bf", "ex", "sex", "token", "rs");

    /* JADX WARN: Code duplicated, block: B:101:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    /* JADX WARN: Code duplicated, block: B:68:0x0131  */
    /* JADX WARN: Code duplicated, block: B:93:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[LOOP:2: B:34:0x00a3->B:99:?, LOOP_END, SYNTHETIC] */
    public static ArrayList a(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2;
        Iterator it;
        Integer numValueOf;
        Integer num;
        Integer numValueOf2;
        int iIntValue;
        boolean z2;
        int iK;
        Iterator it2;
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C0770Hk c0770Hk = (C0770Hk) it3.next();
            if (arrayList3.size() >= 10) {
                break;
            }
            String strReplace = AbstractC5868ln2.s0(c0770Hk.a).toString().replace('\n', ' ');
            if (strReplace.length() != 0 && !AbstractC2894ag3.b(c0770Hk.b, "device")) {
                String lowerCase = strReplace.toLowerCase(Locale.ROOT);
                List list = b;
                if ((list instanceof Collection) && list.isEmpty()) {
                    List listH = a.h(0, lowerCase);
                    arrayList2 = new ArrayList();
                    for (Object obj : listH) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        it = c(lowerCase).iterator();
                        if (it.hasNext()) {
                            numValueOf = Integer.valueOf(((String) it.next()).length());
                            while (it.hasNext()) {
                                numValueOf2 = Integer.valueOf(((String) it.next()).length());
                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                    numValueOf = numValueOf2;
                                }
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (iIntValue < 6) {
                            if (AbstractC5868ln2.x(lowerCase, "http://", false)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            z = z2;
                        }
                    } else {
                        it2 = arrayList2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                it = c(lowerCase).iterator();
                                if (it.hasNext()) {
                                    num = null;
                                } else {
                                    numValueOf = Integer.valueOf(((String) it.next()).length());
                                    while (it.hasNext()) {
                                        numValueOf2 = Integer.valueOf(((String) it.next()).length());
                                        if (numValueOf.compareTo(numValueOf2) < 0) {
                                            numValueOf = numValueOf2;
                                        }
                                    }
                                    num = numValueOf;
                                }
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if (iIntValue < 6) {
                                    if (AbstractC5868ln2.x(lowerCase, "http://", false)) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    if (z2) {
                                    }
                                }
                            } else if (c.contains((String) it2.next())) {
                            }
                        }
                    }
                } else {
                    Iterator it4 = list.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            List listH2 = a.h(0, lowerCase);
                            arrayList2 = new ArrayList();
                            while (r4.hasNext()) {
                                if (((String) obj).length() > 0) {
                                    arrayList2.add(obj);
                                }
                            }
                            if (arrayList2.isEmpty()) {
                                it = c(lowerCase).iterator();
                                if (it.hasNext()) {
                                    num = null;
                                } else {
                                    numValueOf = Integer.valueOf(((String) it.next()).length());
                                    while (it.hasNext()) {
                                        numValueOf2 = Integer.valueOf(((String) it.next()).length());
                                        if (numValueOf.compareTo(numValueOf2) < 0) {
                                            numValueOf = numValueOf2;
                                        }
                                    }
                                    num = numValueOf;
                                }
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if (iIntValue < 6) {
                                    if (AbstractC5868ln2.x(lowerCase, "http://", false) || AbstractC5868ln2.x(lowerCase, "https://", false) || AbstractC5868ln2.x(lowerCase, "www.", false) || ((iK = AbstractC5868ln2.K(lowerCase, '@', 0, false, 6)) > 0 && AbstractC5868ln2.y(lowerCase.substring(iK), '.'))) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                    }
                                }
                            } else {
                                it2 = arrayList2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        it = c(lowerCase).iterator();
                                        if (it.hasNext()) {
                                            num = null;
                                        } else {
                                            numValueOf = Integer.valueOf(((String) it.next()).length());
                                            while (it.hasNext()) {
                                                numValueOf2 = Integer.valueOf(((String) it.next()).length());
                                                if (numValueOf.compareTo(numValueOf2) < 0) {
                                                    numValueOf = numValueOf2;
                                                }
                                            }
                                            num = numValueOf;
                                        }
                                        if (num != null) {
                                            iIntValue = num.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        if (iIntValue < 6) {
                                            if (AbstractC5868ln2.x(lowerCase, "http://", false)) {
                                                z2 = true;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                            }
                                        }
                                    } else if (c.contains((String) it2.next())) {
                                    }
                                }
                            }
                        } else if (AbstractC5868ln2.x(lowerCase, (String) it4.next(), false)) {
                        }
                    }
                }
                if (!z && hashSet.add(d(strReplace))) {
                    if (strReplace.length() > 160) {
                        strReplace = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(160, strReplace)).toString(), "…");
                    }
                    arrayList3.add(strReplace);
                }
            }
        }
        return arrayList3;
    }

    public static boolean b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        for (String str3 : c(str)) {
            if (str3.length() >= 6 && !AbstractC5868ln2.x(string, str3, false)) {
                return true;
            }
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str2.toLowerCase(locale);
        Iterator it = AbstractC5868ln2.d0(lowerCase, new char[]{' ', '\n', '\t', ',', ';', '(', ')', '\"'}, 0, 6).iterator();
        while (it.hasNext()) {
            String strT0 = AbstractC5868ln2.t0((String) it.next(), '.', '!', '?', ':');
            if (strT0.length() != 0 && (AbstractC8011tn2.u(strT0, "http://", false) || AbstractC8011tn2.u(strT0, "https://", false) || AbstractC8011tn2.u(strT0, "www.", false) || (AbstractC5868ln2.y(strT0, '@') && AbstractC5868ln2.y(AbstractC5868ln2.h0(strT0, '@', strT0), '.') && !AbstractC8011tn2.u(strT0, "@", false)))) {
                if (!AbstractC5868ln2.x(lowerCase2, strT0, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList c(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            } else {
                if ((cCharAt == ' ' || cCharAt == '-' || cCharAt == '.') && sb.length() > 0 && !z) {
                    z = true;
                } else {
                    if (sb.length() > 0) {
                        arrayList.add(sb.toString());
                    }
                    sb.setLength(0);
                }
            }
            z = false;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static String d(String str) {
        List listD0 = AbstractC5868ln2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }
}
