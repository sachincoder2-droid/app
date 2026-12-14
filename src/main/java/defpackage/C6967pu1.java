package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: pu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6967pu1 {
    public static final List a = AbstractC6820pM.i("(You)", "(आप)");

    /* JADX WARN: Code duplicated, block: B:119:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f5 A[EDGE_INSN: B:120:0x01f5->B:131:0x021b BREAK  A[LOOP:2: B:104:0x019a->B:108:0x01b3]] */
    /* JADX WARN: Code duplicated, block: B:121:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:128:0x020a  */
    /* JADX WARN: Code duplicated, block: B:132:0x021d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x0221  */
    /* JADX WARN: Code duplicated, block: B:137:0x0227 A[EDGE_INSN: B:137:0x0227->B:144:0x0248 BREAK  A[LOOP:5: B:139:0x022d->B:211:?]] */
    /* JADX WARN: Code duplicated, block: B:138:0x0229  */
    /* JADX WARN: Code duplicated, block: B:141:0x0233  */
    /* JADX WARN: Code duplicated, block: B:145:0x024a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:149:0x0253  */
    /* JADX WARN: Code duplicated, block: B:152:0x026c A[LOOP:6: B:150:0x0266->B:152:0x026c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:164:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:172:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f8 A[EDGE_INSN: B:181:0x02f8->B:188:0x0311 BREAK  A[LOOP:9: B:183:0x02fe->B:223:?]] */
    /* JADX WARN: Code duplicated, block: B:182:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:185:0x0304  */
    /* JADX WARN: Code duplicated, block: B:190:0x0314 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:191:0x0315 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:206:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:? A[LOOP:4: B:126:0x0204->B:208:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[LOOP:5: B:139:0x022d->B:211:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:? A[LOOP:9: B:183:0x02fe->B:223:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:? A[LOOP:10: B:48:0x00dc->B:228:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0090  */
    /* JADX WARN: Code duplicated, block: B:27:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5 A[EDGE_INSN: B:46:0x00d5->B:89:0x0169 BREAK  A[LOOP:10: B:48:0x00dc->B:228:?]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0160  */
    /* JADX WARN: Code duplicated, block: B:85:0x0163  */
    /* JADX WARN: Code duplicated, block: B:86:0x0165  */
    /* JADX WARN: Code duplicated, block: B:90:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0173  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a A[EDGE_INSN: B:99:0x018a->B:131:0x021b BREAK  A[LOOP:2: B:104:0x019a->B:108:0x01b3]] */
    public static int a(String str, List list, String str2, boolean z, List list2) {
        boolean z2;
        boolean z3;
        int iCodePointBefore;
        boolean z4;
        List listQ;
        ArrayList arrayListD0;
        Iterator it;
        String str3;
        boolean z5;
        boolean z6;
        List listE;
        boolean zC;
        String strB;
        ArrayList arrayList;
        Iterator it2;
        Set setT0;
        HashSet hashSet;
        HashSet hashSet2;
        Iterator it3;
        Iterator it4;
        boolean z7;
        C6699ou1 c6699ou1;
        String str4;
        int length;
        int i;
        String strQ0;
        String strB2;
        char cCharAt;
        Iterator it5;
        boolean z8;
        boolean z9;
        Iterator it6;
        int type;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (true ^ AbstractC8011tn2.o((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String string = AbstractC5868ln2.s0(str).toString();
        Iterator it7 = a.iterator();
        while (true) {
            z2 = false;
            if (!it7.hasNext()) {
                break;
            }
            String str5 = (String) it7.next();
            if (string.length() > str5.length() && AbstractC8011tn2.l(string, str5, true)) {
                string = AbstractC5868ln2.u0(string.substring(0, string.length() - str5.length())).toString();
                break;
            }
        }
        if (!AbstractC8011tn2.l(string, "…", false)) {
            if (AbstractC8011tn2.l(string, "...", false)) {
                string = string.substring(0, string.length() - 3);
            } else {
                z3 = false;
            }
            if (string.length() == 0) {
                iCodePointBefore = -1;
            } else {
                iCodePointBefore = string.codePointBefore(string.length());
            }
            if (z3 || iCodePointBefore < 0 || (!Character.isLetterOrDigit(iCodePointBefore) && ((65024 <= iCodePointBefore && iCodePointBefore < 65040) || !((type = Character.getType(iCodePointBefore)) == 6 || type == 8)))) {
                z4 = false;
            } else {
                z4 = true;
            }
            String string2 = AbstractC5868ln2.s0(string).toString();
            listQ = AbstractC8538vl1.q(string);
            arrayListD0 = AbstractC6552oM.d0(str2, arrayList2);
            if (arrayListD0.isEmpty()) {
                z6 = false;
                break;
            }
            it = arrayListD0.iterator();
            while (true) {
                if (it.hasNext()) {
                    z6 = false;
                    break;
                }
                str3 = (String) it.next();
                if (!AbstractC8011tn2.o(str3)) {
                    if (z4 && AbstractC3969eh3.c(string2, str3)) {
                        zC = true;
                    } else {
                        if (z4) {
                            listE = AbstractC6552oM.E(listQ);
                        } else {
                            listE = listQ;
                        }
                        List listQ2 = AbstractC8538vl1.q(str3);
                        if (!listE.isEmpty() || listQ2.isEmpty()) {
                            zC = false;
                        } else {
                            if (z4) {
                                if (listQ2.size() > listE.size() || !c(listQ2, AbstractC6552oM.l0(listE, listQ2.size()))) {
                                    zC = false;
                                }
                            } else if (!AbstractC8538vl1.k(listE, listQ2, true) || !d(listE, listQ2)) {
                                List list3 = listE.size() <= listQ2.size() ? listE : listQ2;
                                if (listE.size() <= listQ2.size()) {
                                    listE = listQ2;
                                }
                                zC = c(list3, AbstractC6552oM.l0(listE, list3.size()));
                            }
                            zC = true;
                        }
                    }
                    if (zC) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    z6 = true;
                    break;
                }
            }
            if (z6) {
                return 1;
            }
            if (!AbstractC8011tn2.o(str2)) {
                if (!z3 || listQ.isEmpty()) {
                    z9 = false;
                    break;
                }
                List listQ3 = AbstractC8538vl1.q(str2);
                if (listQ3.size() < listQ.size()) {
                    z9 = false;
                    break;
                }
                List listE2 = z4 ? AbstractC6552oM.E(listQ) : listQ;
                int size = listE2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        Iterator it8 = listE2.iterator();
                        int length2 = 0;
                        while (it8.hasNext()) {
                            length2 += ((C8270ul1) it8.next()).b.length();
                        }
                        if (z4) {
                            String str6 = ((C8270ul1) AbstractC6552oM.R(listQ)).b;
                            if (!AbstractC8011tn2.u(((C8270ul1) listQ3.get(listE2.size())).b, str6, false)) {
                                break;
                            }
                            length2 += str6.length();
                            if (z) {
                                if (length2 >= 3) {
                                    z9 = true;
                                    break;
                                }
                            } else if (length2 >= 6 && !arrayList2.isEmpty()) {
                                it6 = arrayList2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (AbstractC8538vl1.k(AbstractC8538vl1.q((String) it6.next()), listQ3, true)) {
                                            z9 = true;
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (z) {
                            if (length2 >= 3) {
                                z9 = true;
                                break;
                            }
                        } else if (length2 >= 6) {
                            it6 = arrayList2.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    if (AbstractC8538vl1.k(AbstractC8538vl1.q((String) it6.next()), listQ3, true)) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    } else if (AbstractC2894ag3.b(((C8270ul1) listE2.get(i2)).b, ((C8270ul1) listQ3.get(i2)).b)) {
                        i2++;
                    }
                    z9 = false;
                    break;
                }
                if (z9) {
                    return 1;
                }
            }
            if (z) {
                if (arrayList2.isEmpty()) {
                    z8 = false;
                    break;
                }
                it5 = arrayList2.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        z8 = false;
                        break;
                    }
                    if (b((String) it5.next()).equals(b(str2))) {
                        z8 = true;
                        break;
                    }
                }
                if (z8) {
                    return 2;
                }
            }
            if (!list2.isEmpty()) {
                strB = b(str);
                arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(b((String) it2.next()));
                }
                setT0 = AbstractC6552oM.t0(arrayList);
                if (strB.length() != 0 && !setT0.isEmpty()) {
                    hashSet = new HashSet();
                    hashSet2 = new HashSet();
                    it3 = list2.iterator();
                    while (it3.hasNext()) {
                        c6699ou1 = (C6699ou1) it3.next();
                        str4 = c6699ou1.b;
                        StringBuilder sb = new StringBuilder();
                        length = str4.length();
                        for (i = 0; i < length; i++) {
                            cCharAt = str4.charAt(i);
                            if ('0' > cCharAt && cCharAt < ':') {
                                sb.append(cCharAt);
                            }
                        }
                        strQ0 = AbstractC5868ln2.q0(10, sb.toString());
                        if (strQ0.length() >= 7) {
                            strB2 = b(c6699ou1.a);
                            if (strB2.equals(strB)) {
                                hashSet.add(strQ0);
                            }
                            if (setT0.contains(strB2)) {
                                hashSet2.add(strQ0);
                            }
                        }
                    }
                    if (hashSet.isEmpty()) {
                        z7 = false;
                        break;
                    }
                    it4 = hashSet.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            z7 = false;
                            break;
                        }
                        if (hashSet2.contains((String) it4.next())) {
                            z7 = true;
                            break;
                        }
                    }
                    z2 = z7;
                }
            }
            if (z2) {
                return 2;
            }
            return 3;
        }
        string = string.substring(0, string.length() - 1);
        z3 = true;
        if (string.length() == 0) {
            iCodePointBefore = -1;
        } else {
            iCodePointBefore = string.codePointBefore(string.length());
        }
        if (z3) {
            z4 = false;
        } else {
            z4 = false;
        }
        String string3 = AbstractC5868ln2.s0(string).toString();
        listQ = AbstractC8538vl1.q(string);
        arrayListD0 = AbstractC6552oM.d0(str2, arrayList2);
        if (arrayListD0.isEmpty()) {
            z6 = false;
            break;
        }
        it = arrayListD0.iterator();
        while (true) {
            if (it.hasNext()) {
                z6 = false;
                break;
            }
            str3 = (String) it.next();
            if (!AbstractC8011tn2.o(str3)) {
                z5 = false;
            } else {
                if (z4) {
                    if (z4) {
                        listE = AbstractC6552oM.E(listQ);
                    } else {
                        listE = listQ;
                    }
                    List listQ4 = AbstractC8538vl1.q(str3);
                    if (listE.isEmpty()) {
                        zC = false;
                    } else {
                        zC = false;
                    }
                } else {
                    if (z4) {
                        listE = AbstractC6552oM.E(listQ);
                    } else {
                        listE = listQ;
                    }
                    List listQ5 = AbstractC8538vl1.q(str3);
                    if (listE.isEmpty()) {
                        zC = false;
                    } else {
                        zC = false;
                    }
                }
                if (zC) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (z5) {
                z6 = true;
                break;
            }
        }
        if (z6) {
            return 1;
        }
        if (!AbstractC8011tn2.o(str2)) {
            if (!z3) {
                z9 = false;
                break;
            }
            z9 = false;
            break;
            if (z9) {
                return 1;
            }
        }
        if (z) {
            if (arrayList2.isEmpty()) {
                z8 = false;
                break;
            }
            it5 = arrayList2.iterator();
            while (true) {
                if (it5.hasNext()) {
                    z8 = false;
                    break;
                }
                if (b((String) it5.next()).equals(b(str2))) {
                    z8 = true;
                    break;
                }
            }
            if (z8) {
                return 2;
            }
        }
        if (!list2.isEmpty()) {
            strB = b(str);
            arrayList = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(b((String) it2.next()));
            }
            setT0 = AbstractC6552oM.t0(arrayList);
            if (strB.length() != 0) {
                hashSet = new HashSet();
                hashSet2 = new HashSet();
                it3 = list2.iterator();
                while (it3.hasNext()) {
                    c6699ou1 = (C6699ou1) it3.next();
                    str4 = c6699ou1.b;
                    StringBuilder sb2 = new StringBuilder();
                    length = str4.length();
                    while (i < length) {
                        cCharAt = str4.charAt(i);
                        if ('0' > cCharAt) {
                        }
                    }
                    strQ0 = AbstractC5868ln2.q0(10, sb2.toString());
                    if (strQ0.length() >= 7) {
                        strB2 = b(c6699ou1.a);
                        if (strB2.equals(strB)) {
                            hashSet.add(strQ0);
                        }
                        if (setT0.contains(strB2)) {
                            hashSet2.add(strQ0);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    z7 = false;
                    break;
                }
                it4 = hashSet.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        z7 = false;
                        break;
                    }
                    if (hashSet2.contains((String) it4.next())) {
                        z7 = true;
                        break;
                    }
                }
                z2 = z7;
            }
        }
        if (z2) {
            return 2;
        }
        return 3;
    }

    public static String b(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static boolean c(List list, List list2) {
        return list.size() == list2.size() && !list.isEmpty() && AbstractC8538vl1.i(list, list2) && d(list, list2);
    }

    public static boolean d(List list, List list2) {
        if (list.size() == list2.size()) {
            Iterable iterableE = AbstractC6820pM.e(list);
            if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                YB0 it = iterableE.iterator();
                while (it.Q) {
                    int iA = it.a();
                    if (((C8270ul1) list.get(iA)).d != ((C8270ul1) list2.get(iA)).d) {
                        Iterator it2 = list.iterator();
                        int length = 0;
                        while (it2.hasNext()) {
                            length += ((C8270ul1) it2.next()).c.length();
                        }
                        if (length >= 3) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
