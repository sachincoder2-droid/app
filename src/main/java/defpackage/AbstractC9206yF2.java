package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: yF2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9206yF2 {
    public static final Set a;
    public static final Set b;

    static {
        Collection collectionSingletonList;
        int length = ".,!?;:\"'()[]{}-".length();
        if (length == 0) {
            collectionSingletonList = Q50.O;
        } else if (length != 1) {
            collectionSingletonList = new ArrayList(".,!?;:\"'()[]{}-".length());
            for (int i = 0; i < ".,!?;:\"'()[]{}-".length(); i++) {
                collectionSingletonList.add(Character.valueOf(".,!?;:\"'()[]{}-".charAt(i)));
            }
        } else {
            collectionSingletonList = Collections.singletonList(Character.valueOf(".,!?;:\"'()[]{}-".charAt(0)));
        }
        a = AbstractC6552oM.t0(AbstractC6552oM.c0(AbstractC6820pM.i(8230, 2404), collectionSingletonList));
        b = B52.i("aur", "ki", "ke", "ka", "ko", "se", "to", "toh", "lekin", "magar", "par", "matlab", "ya", "jo", "jab", "kyunki", "kyuki", "agar", "phir", "fir", "ek", "wo", "woh", "main", "mein", "me", "yaani", "yani", "and", "but", "or", "so", "because", "the", "a", "of", "with", "that", "if", "when", "then", "actually", "basically", "um", "umm", "uh", "uhh", "hmm", "err", "like", new String(new int[]{2350, 2340, 2354, 2348}, 0, 4), new String(new int[]{2351, 2366, 2344, 2368}, 0, 4), new String(new int[]{2324, 2352}, 0, 2), new String(new int[]{2351, 2366}, 0, 2), new String(new int[]{2354, 2375, 2325, 2367, 2344}, 0, 5), new String(new int[]{2325, 2381, 2351, 2379, 2306, 2325, 2367}, 0, 7), new String(new int[]{2309, 2327, 2352}, 0, 3), new String(new int[]{2332, 2348}, 0, 2), new String(new int[]{2340, 2379}, 0, 2), new String(new int[]{2325, 2367}, 0, 2), new String(new int[]{2325, 2368}, 0, 2), new String(new int[]{2325, 2375}, 0, 2), new String(new int[]{2325, 2366}, 0, 2), new String(new int[]{2325, 2379}, 0, 2), new String(new int[]{2360, 2375}, 0, 2), new String(new int[]{2346, 2352}, 0, 2), new String(new int[]{2350, 2327, 2352}, 0, 3), new String(new int[]{2347, 2367, 2352}, 0, 3), new String(new int[]{2332, 2379}, 0, 2), new String(new int[]{2319, 2325}, 0, 2), new String(new int[]{2357, 2379}, 0, 2), new String(new int[]{2357, 2361}, 0, 2), new String(new int[]{2350, 2376, 2306}, 0, 3), new String(new int[]{2350, 2375, 2306}, 0, 3));
    }

    public static String a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zContains = a.contains(Character.valueOf(lowerCase.charAt(!z ? i : length)));
            if (z) {
                if (!zContains) {
                    break;
                }
                length--;
            } else if (zContains) {
                i++;
            } else {
                z = true;
            }
        }
        return lowerCase.subSequence(i, length + 1).toString();
    }

    public static boolean b(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return false;
        }
        if (AbstractC8011tn2.l(lowerCase, ",", false) || AbstractC8011tn2.l(lowerCase, "...", false) || AbstractC8011tn2.l(lowerCase, "…", false) || AbstractC8011tn2.l(lowerCase, "-", false)) {
            return true;
        }
        String str2 = (String) AbstractC6552oM.S(d(lowerCase));
        if (str2 == null) {
            return false;
        }
        return b.contains(str2);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0104 A[LOOP:3: B:26:0x0099->B:52:0x0104, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x0112 A[EDGE_INSN: B:75:0x0112->B:54:0x0112 BREAK  A[LOOP:3: B:26:0x0099->B:52:0x0104], SYNTHETIC] */
    public static String c(String str, String str2) {
        int[] iArr;
        int i;
        char c;
        boolean z;
        int iMax;
        int i2 = 1;
        String string = AbstractC5868ln2.s0(str2).toString();
        ArrayList arrayListD = d(str);
        char c2 = 3;
        boolean z2 = false;
        List listD0 = AbstractC5868ln2.d0(string, new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayListD.isEmpty() || arrayList.isEmpty()) {
            return string;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(a((String) it.next()));
        }
        if (((long) arrayListD.size()) * ((long) arrayList2.size()) > 40000) {
            return string;
        }
        int[] iArr2 = new int[arrayList2.size() + 1];
        int size = arrayListD.size();
        if (1 <= size) {
            int i3 = 1;
            while (true) {
                iArr = new int[arrayList2.size() + i2];
                int size2 = arrayList2.size();
                if (i2 <= size2) {
                    int i4 = i2;
                    while (true) {
                        String str3 = (String) arrayListD.get(i3 - 1);
                        int i5 = i4 - 1;
                        String str4 = (String) arrayList2.get(i5);
                        if (str3.length() == 0 || str4.length() == 0) {
                            i = i2;
                            boolean z3 = z2;
                            c = c2;
                            z = z3;
                        } else {
                            if (str3.equals(str4)) {
                                boolean z4 = z2;
                                c = c2;
                                z = z4;
                            } else {
                                String str5 = str3.length() <= str4.length() ? str3 : str4;
                                if (str3.length() <= str4.length()) {
                                    str3 = str4;
                                }
                                c = 3;
                                if (str5.length() >= 3) {
                                    z = false;
                                    if (AbstractC8011tn2.u(str3, str5, false)) {
                                    }
                                    iArr[i4] = iMax;
                                    if (i4 == size2) {
                                        break;
                                    }
                                    i4 += i;
                                    i2 = i;
                                    char c3 = c;
                                    z2 = z;
                                    c2 = c3;
                                } else {
                                    z = false;
                                }
                                i = 1;
                            }
                            i = 1;
                            iMax = iArr2[i5] + 1;
                            iArr[i4] = iMax;
                            if (i4 == size2) {
                                break;
                                break;
                            }
                            i4 += i;
                            i2 = i;
                            char c4 = c;
                            z2 = z;
                            c2 = c4;
                        }
                        iMax = Math.max(iArr2[i4], iArr[i5]);
                        iArr[i4] = iMax;
                        if (i4 == size2) {
                            break;
                            break;
                        }
                        i4 += i;
                        i2 = i;
                        char c5 = c;
                        z2 = z;
                        c2 = c5;
                    }
                } else {
                    i = i2;
                    boolean z5 = z2;
                    c = c2;
                    z = z5;
                }
                if (i3 == size) {
                    break;
                }
                i3 += i;
                iArr2 = iArr;
                i2 = i;
                char c6 = c;
                z2 = z;
                c2 = c6;
            }
            iArr2 = iArr;
        }
        int i6 = iArr2[arrayList2.size()];
        if (i6 * 100 < arrayListD.size() * 60) {
            return string;
        }
        int size3 = arrayList2.size();
        while (size3 > 0 && iArr2[size3 - 1] == i6) {
            size3--;
        }
        return AbstractC6552oM.Q(AbstractC6552oM.D(arrayList, size3), " ", null, null, null, 62);
    }

    public static ArrayList d(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(a((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
