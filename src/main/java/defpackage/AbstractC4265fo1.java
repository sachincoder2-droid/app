package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: fo1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4265fo1 {
    public static final Map a = PU0.g(new C5911ly1('\'', '\''), new C5911ly1('\"', '\"'), new C5911ly1((char) 8220, (char) 8221), new C5911ly1((char) 8216, (char) 8217));

    public static boolean a(char c) {
        int type;
        return Character.isLetterOrDigit(c) || (type = Character.getType(c)) == 6 || type == 8;
    }

    public static final void b(StringBuilder sb, C4696hQ1 c4696hQ1, HashSet hashSet, ArrayList arrayList) {
        if (sb.length() == 0) {
            return;
        }
        if (c4696hQ1.O) {
            hashSet.add(Integer.valueOf(arrayList.size()));
            c4696hQ1.O = false;
        }
        arrayList.add(sb.toString().toLowerCase(Locale.ROOT));
        sb.setLength(0);
    }

    public static boolean c(int i, String str, ArrayList arrayList) {
        String strSubstring = str.substring(i == 0 ? 0 : ((C3997eo1) arrayList.get(i - 1)).c, ((C3997eo1) arrayList.get(i)).b);
        if (i == 0) {
            return true;
        }
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            char cCharAt = strSubstring.charAt(i2);
            if (cCharAt == '.' || cCharAt == '!' || cCharAt == '?' || cCharAt == '\n' || cCharAt == 2404) {
                return true;
            }
        }
        for (int i3 = 0; i3 < strSubstring.length(); i3++) {
            if (Character.isSurrogate(strSubstring.charAt(i3))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0199  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x01c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:138:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0203  */
    /* JADX WARN: Code duplicated, block: B:151:0x0233  */
    /* JADX WARN: Code duplicated, block: B:153:0x0236  */
    /* JADX WARN: Code duplicated, block: B:191:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:205:0x0238 A[EDGE_INSN: B:205:0x0238->B:154:0x0238 BREAK  A[LOOP:0: B:12:0x0029->B:125:0x01bc], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    public static C3729do1 d(String str, List list, boolean z) {
        boolean z2;
        char c;
        boolean z3;
        int i;
        int length;
        int length2;
        boolean zIsUpperCase;
        Iterator it;
        int i2;
        int i3;
        String str2;
        int i4 = 0;
        if (list.isEmpty() || AbstractC8011tn2.o(str)) {
            return new C3729do1(str, 0);
        }
        ArrayList arrayListE = e(str);
        if (arrayListE.size() < 3) {
            return new C3729do1(str, 0);
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        while (i5 < arrayListE.size()) {
            Iterator it2 = list.iterator();
            int i7 = i4;
            int i8 = i7;
            ?? r15 = i8;
            boolean zContains = r15 == true ? 1 : 0;
            while (it2.hasNext()) {
                C3462co1 c3462co1 = (C3462co1) it2.next();
                List list2 = c3462co1.a;
                int size = list2.size();
                int i9 = i4;
                while (i9 < size) {
                    if (AbstractC2894ag3.b(list2.get(i9), ((C3997eo1) arrayListE.get(i5)).a)) {
                        int i10 = 0;
                        while (true) {
                            i2 = i5 + i10;
                            if (i2 >= arrayListE.size()) {
                                it = it2;
                                break;
                            }
                            int i11 = i9 + i10;
                            it = it2;
                            if (i11 >= list2.size() || !AbstractC2894ag3.b(list2.get(i11), ((C3997eo1) arrayListE.get(i2)).a)) {
                                break;
                            }
                            i10++;
                            it2 = it;
                        }
                        int i12 = (i2 == arrayListE.size() || (z && i2 == arrayListE.size() - 1 && (i3 = i9 + i10) < list2.size() && (str2 = (String) list2.get(i3)) != null && AbstractC8011tn2.u(str2, ((C3997eo1) arrayListE.get(i2)).a, false))) ? 1 : 0;
                        Integer numValueOf = Integer.valueOf(i9);
                        Set set = c3462co1.b;
                        boolean zContains2 = set.contains(numValueOf);
                        r15 = r15;
                        r15 = r15;
                        r15 = r15;
                        if (i10 > i7 || (i10 == i7 && zContains2 && r15 == 0)) {
                            i7 = i10;
                            i8 = i12;
                            r15 = zContains2;
                            zContains = set.contains(Integer.valueOf(i9 - 1));
                        }
                    } else {
                        it = it2;
                        r15 = r15;
                    }
                    i9++;
                    it2 = it;
                    i4 = 0;
                }
            }
            int i13 = i5 + i7;
            int i14 = i13 - 1;
            boolean z4 = i7 > 0 && i8 != 0;
            if (i7 < 6) {
                if (i7 >= 3 && r15 != 0 && c(i5, str, arrayListE)) {
                    if (i13 >= arrayListE.size()) {
                        String strSubstring = str.substring(((C3997eo1) arrayListE.get(i14)).c);
                        if (AbstractC8011tn2.o(strSubstring)) {
                            zIsUpperCase = true;
                            break;
                        }
                        int i15 = 0;
                        while (true) {
                            if (i15 >= strSubstring.length()) {
                                zIsUpperCase = false;
                                break;
                            }
                            char cCharAt = strSubstring.charAt(i15);
                            if (cCharAt == '.' || cCharAt == '!' || cCharAt == '?' || cCharAt == '\n' || cCharAt == 2404) {
                                zIsUpperCase = true;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        String strSubstring2 = str.substring(((C3997eo1) arrayListE.get(i14)).c, ((C3997eo1) arrayListE.get(i13)).b);
                        int i16 = 0;
                        while (true) {
                            if (i16 >= strSubstring2.length()) {
                                zIsUpperCase = Character.isUpperCase(str.charAt(((C3997eo1) arrayListE.get(i13)).b));
                                break;
                            }
                            char cCharAt2 = strSubstring2.charAt(i16);
                            if (cCharAt2 == '.' || cCharAt2 == '!' || cCharAt2 == '?' || cCharAt2 == '\n' || cCharAt2 == 2404 || cCharAt2 == 8212) {
                                zIsUpperCase = true;
                                break;
                            }
                            i16++;
                        }
                    }
                    z2 = zIsUpperCase || (z4 && !z);
                }
            }
            if (z && z4 && !z2) {
                if (i7 < 2 || r15 == 0 || !c(i5, str, arrayListE)) {
                    c = 3;
                    if (i7 >= 3) {
                    }
                    if (!z2 || z3) {
                        if (z2 || !zContains || i5 <= 0) {
                            i = ((C3997eo1) arrayListE.get(i5)).b;
                        } else {
                            int i17 = i5 - 1;
                            if (c(i17, str, arrayListE)) {
                                i = ((C3997eo1) arrayListE.get(i17)).b;
                            } else {
                                i = ((C3997eo1) arrayListE.get(i5)).b;
                            }
                        }
                        if (z3) {
                            length = str.length();
                        } else {
                            length = ((C3997eo1) arrayListE.get(i14)).c;
                            if (i13 < arrayListE.size()) {
                                length2 = ((C3997eo1) arrayListE.get(i13)).b;
                            } else {
                                length2 = str.length();
                            }
                            while (length < length2 && !Character.isLetterOrDigit(str.charAt(length)) && !Character.isSurrogate(str.charAt(length)) && str.charAt(length) != '(' && str.charAt(length) != '\'') {
                                length++;
                            }
                        }
                        arrayList.add(new int[]{i, length});
                        if (z2) {
                            i6 += i7;
                        }
                        if (z3) {
                            break;
                        }
                        i5 = i13;
                    } else {
                        i5++;
                    }
                    i4 = 0;
                } else {
                    c = 3;
                }
                z3 = true;
                if (z2) {
                    if (z2) {
                        i = ((C3997eo1) arrayListE.get(i5)).b;
                    } else {
                        i = ((C3997eo1) arrayListE.get(i5)).b;
                    }
                    if (z3) {
                        length = str.length();
                    } else {
                        length = ((C3997eo1) arrayListE.get(i14)).c;
                        if (i13 < arrayListE.size()) {
                            length2 = ((C3997eo1) arrayListE.get(i13)).b;
                        } else {
                            length2 = str.length();
                        }
                        while (length < length2) {
                            length++;
                        }
                    }
                    arrayList.add(new int[]{i, length});
                    if (z2) {
                        i6 += i7;
                    }
                    if (z3) {
                        break;
                        break;
                    }
                    i5 = i13;
                } else {
                    if (z2) {
                        i = ((C3997eo1) arrayListE.get(i5)).b;
                    } else {
                        i = ((C3997eo1) arrayListE.get(i5)).b;
                    }
                    if (z3) {
                        length = str.length();
                    } else {
                        length = ((C3997eo1) arrayListE.get(i14)).c;
                        if (i13 < arrayListE.size()) {
                            length2 = ((C3997eo1) arrayListE.get(i13)).b;
                        } else {
                            length2 = str.length();
                        }
                        while (length < length2) {
                            length++;
                        }
                    }
                    arrayList.add(new int[]{i, length});
                    if (z2) {
                        i6 += i7;
                    }
                    if (z3) {
                        break;
                        break;
                    }
                    i5 = i13;
                }
                i4 = 0;
            } else {
                c = 3;
            }
            z3 = false;
            if (z2) {
                if (z2) {
                    i = ((C3997eo1) arrayListE.get(i5)).b;
                } else {
                    i = ((C3997eo1) arrayListE.get(i5)).b;
                }
                if (z3) {
                    length = str.length();
                } else {
                    length = ((C3997eo1) arrayListE.get(i14)).c;
                    if (i13 < arrayListE.size()) {
                        length2 = ((C3997eo1) arrayListE.get(i13)).b;
                    } else {
                        length2 = str.length();
                    }
                    while (length < length2) {
                        length++;
                    }
                }
                arrayList.add(new int[]{i, length});
                if (z2) {
                    i6 += i7;
                }
                if (z3) {
                    break;
                    break;
                }
                i5 = i13;
            } else {
                if (z2) {
                    i = ((C3997eo1) arrayListE.get(i5)).b;
                } else {
                    i = ((C3997eo1) arrayListE.get(i5)).b;
                }
                if (z3) {
                    length = str.length();
                } else {
                    length = ((C3997eo1) arrayListE.get(i14)).c;
                    if (i13 < arrayListE.size()) {
                        length2 = ((C3997eo1) arrayListE.get(i13)).b;
                    } else {
                        length2 = str.length();
                    }
                    while (length < length2) {
                        length++;
                    }
                }
                arrayList.add(new int[]{i, length});
                if (z2) {
                    i6 += i7;
                }
                if (z3) {
                    break;
                    break;
                }
                i5 = i13;
            }
            i4 = 0;
        }
        if (arrayList.isEmpty()) {
            return new C3729do1(str, 0);
        }
        char c2 = 0;
        StringBuilder sb = new StringBuilder(str.length());
        int iMax = 0;
        for (int[] iArr : arrayList) {
            int i18 = iArr[c2];
            if (i18 > iMax) {
                sb.append((CharSequence) str, iMax, i18);
            }
            iMax = Math.max(iMax, iArr[1]);
            c2 = 0;
        }
        if (iMax < str.length()) {
            sb.append((CharSequence) str, iMax, str.length());
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(string.length());
        int length3 = string.length();
        for (int i19 = 0; i19 < length3; i19++) {
            char cCharAt3 = string.charAt(i19);
            if (cCharAt3 != ' ' || (sb2.length() != 0 && (AbstractC5868ln2.N(sb2) != ' ' && AbstractC5868ln2.N(sb2) != '\n'))) {
                if (cCharAt3 != '.' && cCharAt3 != ',') {
                    if (cCharAt3 == '!' || cCharAt3 == '?') {
                    }
                    sb2.append(cCharAt3);
                }
                if (sb2.length() > 0 && AbstractC5868ln2.N(sb2) == ' ') {
                    sb2.setLength(sb2.length() - 1);
                }
                sb2.append(cCharAt3);
            }
        }
        return new C3729do1(AbstractC6494o8.l(sb2), i6);
    }

    public static ArrayList e(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str.length()) {
            if (a(str.charAt(i))) {
                int i2 = i;
                while (i2 < str.length() && a(str.charAt(i2))) {
                    i2++;
                }
                arrayList.add(new C3997eo1(str.substring(i, i2).toLowerCase(Locale.ROOT), i, i2));
                i = i2;
            } else {
                i++;
            }
        }
        return arrayList;
    }
}
