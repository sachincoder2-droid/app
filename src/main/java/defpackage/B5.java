package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class B5 {
    public static final LQ1 a;
    public static final LQ1 b;
    public static final LQ1 c;
    public static final LQ1 d;
    public static final List e;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = new LQ1("^\\s*<{3,}\\s*SEARCH\\s*$", mq1);
        b = new LQ1("^\\s*={3,}\\s*$");
        c = new LQ1("^\\s*>{3,}\\s*REPLACE\\s*$", mq1);
        d = new LQ1("^\\s*```.*$");
        e = AbstractC6820pM.i("file:", "filename:", "path:", "edit:", "in file", "update", "file ");
    }

    public static String a(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0 || string.length() > 200) {
            return null;
        }
        String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.X("#", AbstractC5868ln2.X("#", AbstractC5868ln2.X("#", string)))).toString();
        for (String str2 : e) {
            if (AbstractC8011tn2.u(string2, str2, true)) {
                string2 = AbstractC5868ln2.s0(string2.substring(str2.length())).toString();
                break;
            }
        }
        String strT0 = AbstractC5868ln2.t0(string2, '`', '*', '\"', '\'', ':', ' ');
        if (strT0.length() == 0 || AbstractC5868ln2.y(strT0, ' ') || AbstractC8011tn2.u(strT0, "/", false) || AbstractC5868ln2.x(strT0, "..", false)) {
            return null;
        }
        if ((AbstractC5868ln2.y(strT0, '/') || AbstractC5868ln2.y(strT0, '.')) && !AbstractC8011tn2.l(strT0, "/", false)) {
            return strT0;
        }
        return null;
    }

    public static ArrayList b(String str) {
        boolean z;
        String strA;
        LQ1 lq1;
        LQ1 lq2;
        boolean z2;
        boolean z3;
        List listE0 = AbstractC5868ln2.e0(AbstractC8011tn2.r(str, "\r\n", "\n", false), new String[]{"\n"});
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        int i = 0;
        while (i < listE0.size()) {
            CharSequence charSequence = (CharSequence) listE0.get(i);
            LQ1 lq3 = a;
            if (lq3.e(charSequence)) {
                int i2 = i - 1;
                int i3 = 0;
                while (true) {
                    z = true;
                    if (i2 >= 0 && i - i2 <= 4) {
                        String str3 = (String) listE0.get(i2);
                        if (!AbstractC8011tn2.o(str3)) {
                            if (!d.e(str3)) {
                                strA = a(str3);
                                break;
                            }
                            i3++;
                            if (i3 > 1) {
                            }
                        }
                        i2--;
                    }
                    strA = null;
                    break;
                }
                if (strA == null) {
                    strA = str2;
                }
                i++;
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int size = listE0.size();
                    lq1 = c;
                    lq2 = b;
                    if (i >= size || lq2.e((CharSequence) listE0.get(i)) || lq1.e((CharSequence) listE0.get(i))) {
                        break;
                    }
                    sb.append((String) listE0.get(i));
                    sb.append('\n');
                    i++;
                }
                if (i >= listE0.size() || !lq2.e((CharSequence) listE0.get(i))) {
                    z2 = false;
                } else {
                    i++;
                    z2 = true;
                }
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    if (i < listE0.size()) {
                        if (lq1.e((CharSequence) listE0.get(i))) {
                            i++;
                            z3 = true;
                            break;
                        }
                        if (!lq3.e((CharSequence) listE0.get(i))) {
                            sb2.append((String) listE0.get(i));
                            sb2.append('\n');
                            i++;
                        }
                    }
                    z3 = false;
                    break;
                }
                if (strA != null && z2 && z3) {
                    String strC = c(sb.toString());
                    String strC2 = c(sb2.toString());
                    if (!AbstractC8011tn2.n(AbstractC5868ln2.s0(strC).toString(), "(new file)") && strC.length() != 0) {
                        z = false;
                    }
                    if (!z || AbstractC8011tn2.n(AbstractC5868ln2.s0(strC).toString(), "(new file)")) {
                        if (z) {
                            strC = "";
                        }
                        arrayList.add(new A5(strA, strC, strC2));
                        str2 = strA;
                    }
                }
            } else {
                String strA2 = a((String) listE0.get(i));
                if (strA2 != null) {
                    str2 = strA2;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static String c(String str) {
        List listE0 = AbstractC5868ln2.e0(str, new String[]{"\n"});
        while ((!listE0.isEmpty()) && AbstractC8011tn2.o((CharSequence) AbstractC6552oM.I(listE0))) {
            listE0 = AbstractC6552oM.D(listE0, 1);
        }
        while ((!listE0.isEmpty()) && AbstractC8011tn2.o((CharSequence) AbstractC6552oM.R(listE0))) {
            listE0 = AbstractC6552oM.E(listE0);
        }
        boolean z = !listE0.isEmpty();
        LQ1 lq1 = d;
        if (z && lq1.e((CharSequence) AbstractC6552oM.I(listE0))) {
            listE0 = AbstractC6552oM.D(listE0, 1);
        }
        if ((!listE0.isEmpty()) && lq1.e((CharSequence) AbstractC6552oM.R(listE0))) {
            listE0 = AbstractC6552oM.E(listE0);
        }
        while ((!listE0.isEmpty()) && AbstractC8011tn2.o((CharSequence) AbstractC6552oM.I(listE0))) {
            listE0 = AbstractC6552oM.D(listE0, 1);
        }
        List listE = listE0;
        while ((!listE.isEmpty()) && AbstractC8011tn2.o((CharSequence) AbstractC6552oM.R(listE))) {
            listE = AbstractC6552oM.E(listE);
        }
        return AbstractC6552oM.Q(listE, "\n", null, null, null, 62);
    }
}
