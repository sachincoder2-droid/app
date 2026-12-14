package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: aY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2855aY2 {
    public static final List a = AbstractC6820pM.i("\"adSlotRenderer\"", "\"promotedVideoRenderer\"", "\"searchPyvRenderer\"", "\"promotedSparklesWebRenderer\"", "\"inFeedAdLayoutRenderer\"");
    public static final List b = AbstractC6820pM.i("BADGE_STYLE_TYPE_AD", "\"isAd\":true");

    /* JADX WARN: Code duplicated, block: B:103:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[LOOP:3: B:46:0x00af->B:108:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x0138  */
    /* JADX WARN: Code duplicated, block: B:83:0x0140  */
    /* JADX WARN: Code duplicated, block: B:96:0x014f A[EDGE_INSN: B:96:0x014f->B:87:0x014f BREAK  A[LOOP:1: B:15:0x003c->B:25:0x0058], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    public static ArrayList a(String str) {
        int iL;
        int i;
        int iK;
        List list;
        Iterator it;
        int iL2;
        String str2;
        int i2;
        StringBuilder sb;
        String string;
        char cCharAt;
        int i3;
        Integer numJ;
        ArrayList arrayList = new ArrayList(10);
        int iL3 = AbstractC5868ln2.L(str, "ytInitialData", 0, false, 6);
        if (iL3 < 0) {
            iL3 = 0;
        }
        int i4 = iL3;
        for (?? r4 = 0; arrayList.size() < 10 && (iL = AbstractC5868ln2.L(str, "\"videoRenderer\":{\"videoId\":\"", i4, r4, 4)) >= 0 && (iK = AbstractC5868ln2.K(str, '\"', (i = iL + 28), r4, 4)) >= 0; r4 = 0) {
            ?? Substring = str.substring(i, iK);
            if (Substring.length() == 11) {
                ?? r12 = r4;
                while (true) {
                    if (r12 >= Substring.length()) {
                        int iL4 = AbstractC5868ln2.L(str, "\"videoRenderer\":{\"videoId\":\"", iK, r4, 4);
                        if (iL4 < 0) {
                            iL4 = str.length();
                        }
                        String strSubstring = str.substring(iK, Math.min(iL4, iK + 12000));
                        String strSubstring2 = str.substring(Math.max(iL3, iL - 1500), iL);
                        List list2 = a;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (AbstractC5868ln2.x(strSubstring2, (String) it2.next(), r4)) {
                                        break;
                                    }
                                } else {
                                    list = b;
                                    if (!(list instanceof Collection) && list.isEmpty()) {
                                        iL2 = AbstractC5868ln2.L(strSubstring, "\"title\":{\"runs\":[{\"text\":\"", r4, r4, 6);
                                        str2 = null;
                                        if (iL2 >= 0) {
                                            i2 = iL2 + 26;
                                            sb = new StringBuilder();
                                            while (true) {
                                                if (i2 >= strSubstring.length()) {
                                                    cCharAt = strSubstring.charAt(i2);
                                                    if (cCharAt == '\"') {
                                                        string = sb.toString();
                                                        break;
                                                    }
                                                    if (cCharAt == '\\') {
                                                        sb.append(cCharAt);
                                                        i2++;
                                                    } else {
                                                        sb.append(cCharAt);
                                                        i2++;
                                                    }
                                                }
                                                string = null;
                                                break;
                                            }
                                            if (string != null) {
                                                str2 = string;
                                            }
                                        }
                                        arrayList.add(new ZX2(Substring, str2));
                                        break;
                                        break;
                                    }
                                    it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            iL2 = AbstractC5868ln2.L(strSubstring, "\"title\":{\"runs\":[{\"text\":\"", r4, r4, 6);
                                            str2 = null;
                                            if (iL2 >= 0) {
                                                i2 = iL2 + 26;
                                                sb = new StringBuilder();
                                                while (true) {
                                                    if (i2 >= strSubstring.length()) {
                                                        cCharAt = strSubstring.charAt(i2);
                                                        if (cCharAt == '\"') {
                                                            string = sb.toString();
                                                            break;
                                                        }
                                                        if (cCharAt == '\\' || (i3 = i2 + 1) >= strSubstring.length()) {
                                                            sb.append(cCharAt);
                                                            i2++;
                                                        } else {
                                                            char cCharAt2 = strSubstring.charAt(i3);
                                                            if (cCharAt2 == 'n') {
                                                                sb.append('\n');
                                                            } else if (cCharAt2 == 't') {
                                                                sb.append('\t');
                                                            } else if (cCharAt2 == 'u') {
                                                                int i5 = i2 + 6;
                                                                if (i5 <= strSubstring.length() && (numJ = AbstractC7743sn2.j(16, strSubstring.substring(i2 + 2, i5))) != null) {
                                                                    sb.append((char) numJ.intValue());
                                                                    i2 += 4;
                                                                }
                                                            } else {
                                                                sb.append(cCharAt2);
                                                            }
                                                            i2 += 2;
                                                        }
                                                    }
                                                    string = null;
                                                    break;
                                                }
                                                if (string != null && (!AbstractC8011tn2.o(string))) {
                                                    str2 = string;
                                                }
                                            }
                                            arrayList.add(new ZX2(Substring, str2));
                                            break;
                                        }
                                        if (AbstractC5868ln2.x(strSubstring, (String) it.next(), r4)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            list = b;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        iL2 = AbstractC5868ln2.L(strSubstring, "\"title\":{\"runs\":[{\"text\":\"", r4, r4, 6);
                                        str2 = null;
                                        if (iL2 >= 0) {
                                            i2 = iL2 + 26;
                                            sb = new StringBuilder();
                                            while (true) {
                                                if (i2 >= strSubstring.length()) {
                                                    cCharAt = strSubstring.charAt(i2);
                                                    if (cCharAt == '\"') {
                                                        string = sb.toString();
                                                        break;
                                                    }
                                                    if (cCharAt == '\\') {
                                                        sb.append(cCharAt);
                                                        i2++;
                                                    } else {
                                                        sb.append(cCharAt);
                                                        i2++;
                                                    }
                                                }
                                                string = null;
                                                break;
                                            }
                                            if (string != null) {
                                                str2 = string;
                                            }
                                        }
                                        arrayList.add(new ZX2(Substring, str2));
                                        break;
                                        break;
                                    }
                                    if (AbstractC5868ln2.x(strSubstring, (String) it.next(), r4)) {
                                        break;
                                        break;
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        iL2 = AbstractC5868ln2.L(strSubstring, "\"title\":{\"runs\":[{\"text\":\"", r4, r4, 6);
                                        str2 = null;
                                        if (iL2 >= 0) {
                                            i2 = iL2 + 26;
                                            sb = new StringBuilder();
                                            while (true) {
                                                if (i2 >= strSubstring.length()) {
                                                    cCharAt = strSubstring.charAt(i2);
                                                    if (cCharAt == '\"') {
                                                        string = sb.toString();
                                                        break;
                                                    }
                                                    if (cCharAt == '\\') {
                                                        sb.append(cCharAt);
                                                        i2++;
                                                    } else {
                                                        sb.append(cCharAt);
                                                        i2++;
                                                    }
                                                }
                                                string = null;
                                                break;
                                            }
                                            if (string != null) {
                                                str2 = string;
                                            }
                                        }
                                        arrayList.add(new ZX2(Substring, str2));
                                        break;
                                        break;
                                    }
                                    if (AbstractC5868ln2.x(strSubstring, (String) it.next(), r4)) {
                                        break;
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        char cCharAt3 = Substring.charAt(r12);
                        if ((!Character.isLetterOrDigit(cCharAt3) || cCharAt3 >= 128) && cCharAt3 != '_' && cCharAt3 != '-') {
                            break;
                        }
                        r12++;
                    }
                }
            }
            i4 = iK;
        }
        return arrayList;
    }
}
