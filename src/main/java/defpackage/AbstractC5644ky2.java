package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ky2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5644ky2 {
    public static final LQ1 a = new LQ1("\u001b\\[[0-9;?]*[ -/]*[@-~]|\u001b\\][^\u0007]*(?:\u0007|\u001b\\\\)|\u001b[@-Z\\\\-_]");
    public static final List b = AbstractC6820pM.i("npm ERR!", "E: ", "error:", "fatal:", "Traceback", "command not found", "No such file", "Permission denied", "cannot find", "Segmentation fault", "Killed", "Unable to locate");

    public static List a(String str) {
        List listE0 = AbstractC5868ln2.e0(str, new String[]{"\n"});
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listE0, 10));
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if (str2.length() > 0) {
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC5868ln2.x(str2, (String) it2.next(), true)) {
                            arrayList2.add(obj);
                            break;
                        }
                    }
                }
            }
        }
        return AbstractC6552oM.l0(AbstractC6552oM.C(arrayList2), 4);
    }

    public static String b(int i, String str) {
        C5376jy2 c5376jy2;
        if (str.length() <= i || (c5376jy2 = (C5376jy2) AbstractC6552oM.L(0, c(i, str))) == null) {
            return str;
        }
        StringBuilder sbH = AbstractC6079mb1.h("…(", c5376jy2.d - 1, " line pehle hain, 'aur padho' bolo)\n");
        sbH.append(c5376jy2.a);
        return sbH.toString();
    }

    public static List c(int i, String str) {
        int i2;
        if (str.length() == 0) {
            return Q50.O;
        }
        List listE0 = AbstractC5868ln2.e0(str, new String[]{"\n"});
        ArrayList arrayList = new ArrayList();
        int size = listE0.size();
        while (true) {
            i2 = 0;
            if (size <= 0) {
                break;
            }
            int i3 = size;
            while (i3 > 0) {
                int length = ((String) listE0.get(i3 - 1)).length() + 1;
                if (i2 > 0 && i2 + length > i) {
                    break;
                }
                i2 += length;
                i3--;
            }
            int i4 = i3 == size ? size - 1 : i3;
            arrayList.add(new C5911ly1(Integer.valueOf(i4), Integer.valueOf(size)));
            size = i4;
        }
        int size2 = arrayList.size();
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        for (Object obj : arrayList) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C5911ly1 c5911ly1 = (C5911ly1) obj;
            int iIntValue = ((Number) c5911ly1.O).intValue();
            int iIntValue2 = ((Number) c5911ly1.P).intValue();
            arrayList2.add(new C5376jy2(i5, size2, AbstractC6552oM.Q(listE0.subList(iIntValue, iIntValue2), "\n", null, null, null, 62), iIntValue + 1, iIntValue2, listE0.size()));
            i2 = i5;
        }
        return arrayList2;
    }

    public static String d(String str) {
        if (str.length() == 0) {
            return "";
        }
        String strG = a.g(str, "");
        StringBuilder sb = new StringBuilder(strG.length());
        while (true) {
            int i = 0;
            for (String strJ0 : AbstractC5868ln2.e0(strG, new String[]{"\n"})) {
                if (AbstractC5868ln2.K(strJ0, '\r', 0, false, 6) >= 0) {
                    strJ0 = AbstractC5868ln2.j0(strJ0, '\r', strJ0);
                }
                StringBuilder sb2 = new StringBuilder();
                int length = strJ0.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = strJ0.charAt(i2);
                    if (cCharAt == '\t' || ((' ' <= cCharAt && cCharAt < 127) || cCharAt > 159)) {
                        sb2.append(cCharAt);
                    }
                }
                String string = AbstractC5868ln2.u0(sb2.toString()).toString();
                if (AbstractC8011tn2.o(string)) {
                    i++;
                    if (i <= 1) {
                        sb.append('\n');
                    }
                } else {
                    sb.append(string);
                    sb.append('\n');
                }
            }
            return AbstractC5868ln2.t0(sb.toString(), '\n');
        }
    }
}
