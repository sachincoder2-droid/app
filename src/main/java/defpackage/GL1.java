package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class GL1 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final Set d;

    static {
        List listI = AbstractC6820pM.i(new C5911ly1("name", "Name"), new C5911ly1("phone", "Phone"), new C5911ly1("email", "Email"), new C5911ly1("dob", "Birthday"), new C5911ly1("gender", "Gender"), new C5911ly1("city", "City"), new C5911ly1("address", "Address"), new C5911ly1("education", "Education"), new C5911ly1("current_company", "Current company"), new C5911ly1("current_role", "Current role"), new C5911ly1("total_experience", "Total experience"), new C5911ly1("work_history", "Work history"), new C5911ly1("skills", "Skills"), new C5911ly1("certifications", "Certifications"), new C5911ly1("projects", "Projects"), new C5911ly1("current_salary", "Current salary"), new C5911ly1("expected_salary", "Expected salary"), new C5911ly1("notice_period", "Notice period"), new C5911ly1("languages", "Languages"), new C5911ly1("family", "Family"), new C5911ly1("preferences", "Preferences"), new C5911ly1("linkedin", "LinkedIn"), new C5911ly1("website", "Website"), new C5911ly1("aadhaar", "Aadhaar"), new C5911ly1("pan", "PAN"), new C5911ly1("bank_account", "Bank account"), new C5911ly1("passport", "Passport"));
        a = listI;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((C5911ly1) it.next()).O);
        }
        b = AbstractC6552oM.t0(arrayList);
        c = B52.i("aadhaar", "pan", "bank_account", "passport");
        d = B52.i("phone", "address", "current_salary", "expected_salary");
    }

    public static String a(String str) {
        Object next;
        String str2;
        Iterator it = a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C5911ly1) next).O, str));
        C5911ly1 c5911ly1 = (C5911ly1) next;
        return (c5911ly1 == null || (str2 = (String) c5911ly1.P) == null) ? str : str2;
    }

    public static Set b(BL1 bl1) {
        String str;
        CL1 cl1 = (CL1) bl1.a.get("name");
        if (cl1 == null || (str = cl1.b) == null) {
            return V50.O;
        }
        LQ1 lq1 = C7043qA2.a;
        ArrayList arrayListH = C7043qA2.h(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListH) {
            if (((String) obj).length() >= 3) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }

    public static String c(BL1 bl1, int i) {
        Map map = bl1.a;
        if (map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (C5911ly1 c5911ly1 : a) {
            String str = (String) c5911ly1.O;
            String str2 = (String) c5911ly1.P;
            CL1 cl1 = (CL1) map.get(str);
            if (cl1 != null) {
                boolean zContains = c.contains(str);
                String strConcat = cl1.b;
                if (zContains) {
                    StringBuilder sb2 = new StringBuilder();
                    int length = strConcat.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        char cCharAt = strConcat.charAt(i2);
                        if (Character.isLetterOrDigit(cCharAt)) {
                            sb2.append(cCharAt);
                        }
                    }
                    String strQ0 = AbstractC5868ln2.q0(4, sb2.toString());
                    strConcat = strQ0.length() == 0 ? "saved" : "saved, ends ".concat(strQ0);
                }
                String strG = NK.g(str2, ": ", strConcat);
                if (strG.length() + sb.length() + 1 > i) {
                    break;
                }
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(strG);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        if (r7.equalsIgnoreCase(r11.toString()) != false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.AbstractC2889af3 d(defpackage.BL1 r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, long r21, boolean r23) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.GL1.d(BL1, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, boolean):af3");
    }
}
