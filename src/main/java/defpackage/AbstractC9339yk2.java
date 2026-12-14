package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: yk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9339yk2 {
    public static final Set a = B52.i("baje", "baja", "bje", "bajey", "bajay", "bajke", "bajkar", "bajne", "oclock");
    public static final Set b = B52.i("saadhe", "sadhe", "sade", "saade", "paune", "pone", "pauna", "sava", "sawa", "savva");
    public static final Set c = B52.i("dedh", "derh", "dhai", "dhaai", "dhaee", "adhai", "aadha", "aadhe", "adha", "adhe", "aadhaa", "half");
    public static final Set d = B52.i("a", "an", "one", "ek", "do", "few", "couple");
    public static final Set e = B52.i("subah", "subha", "savere", "sawere", "dopahar", "dupahar", "sham", "shaam", "raat", "rat", "morning", "evening", "night", "afternoon", "noon", "tonight");
    public static final Set f = B52.i("kal", "aaj", "parso", "parson", "parason", "tomorrow", "today");
    public static final Set g = B52.i("minute", "minutes", "minat", "minit", "mint", "min", "mins", "ghanta", "ghante", "ghanton", "ghanto", "ghnte", "hour", "hours", "hr", "hrs", "second", "seconds", "sec", "secs", "sekand", "sekend", "sekind");

    public static String a(ArrayList arrayList, boolean z) {
        Object next;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            next = it.next();
            String str = (String) next;
            if (z ? c(str).contains(EnumC9071xk2.O) : !c(str).isEmpty()) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public static boolean b(String str) {
        if (str.length() > 0 && str.length() <= 4) {
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isDigit(str.charAt(i))) {
                    if (!AbstractC8535vk2.d.containsKey(str)) {
                        break;
                    }
                    return false;
                }
            }
        } else if (!AbstractC8535vk2.d.containsKey(str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01a7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0140  */
    /* JADX WARN: Code duplicated, block: B:76:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x015a A[LOOP:4: B:78:0x0149->B:83:0x015a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x018c A[ADDED_TO_REGION] */
    public static Set c(String str) {
        EnumC9071xk2 enumC9071xk2;
        int i;
        int i2;
        boolean z = false;
        int i3 = 3;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return V50.O;
        }
        HashSet hashSet = new HashSet();
        int length = string.length() - 2;
        int i4 = 1;
        while (true) {
            enumC9071xk2 = EnumC9071xk2.O;
            if (i4 >= length) {
                break;
            }
            if ((string.charAt(i4) == ':' || string.charAt(i4) == '.') && Character.isDigit(string.charAt(i4 - 1)) && Character.isDigit(string.charAt(i4 + 1)) && Character.isDigit(string.charAt(i4 + 2)) && ((i2 = i4 + 3) >= string.length() || !Character.isDigit(string.charAt(i2)))) {
                hashSet.add(enumC9071xk2);
                break;
            }
            i4++;
        }
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(string)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            String str2 = (String) arrayList.get(i5);
            String str3 = (String) AbstractC6552oM.L(i5 - 1, arrayList);
            i5++;
            String str4 = (String) AbstractC6552oM.L(i5, arrayList);
            boolean zContains = a.contains(str2);
            Set set = c;
            if (zContains && str3 != null && (b(str3) || set.contains(str3))) {
                hashSet.add(enumC9071xk2);
            } else if (b.contains(str2) && str4 != null && b(str4)) {
                hashSet.add(enumC9071xk2);
            } else if (str2.length() >= i3 && (AbstractC8011tn2.l(str2, "am", z) || AbstractC8011tn2.l(str2, "pm", z))) {
                String strB = AbstractC5868ln2.B(2, str2);
                if (strB.length() > 0 && strB.length() <= 4) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= strB.length()) {
                            hashSet.add(enumC9071xk2);
                        } else if (Character.isDigit(strB.charAt(i6))) {
                            i6++;
                        } else if (str2.equals("pm")) {
                            i = 0;
                            while (true) {
                                if (i >= str3.length()) {
                                    hashSet.add(enumC9071xk2);
                                } else if (Character.isDigit(str3.charAt(i))) {
                                    i++;
                                } else if (!e.contains(str2)) {
                                    if (!g.contains(str2)) {
                                    }
                                } else if (!g.contains(str2)) {
                                }
                            }
                        } else {
                            i = 0;
                            while (true) {
                                if (i >= str3.length()) {
                                    hashSet.add(enumC9071xk2);
                                } else if (Character.isDigit(str3.charAt(i))) {
                                    i++;
                                } else if (!e.contains(str2)) {
                                    if (!g.contains(str2)) {
                                    }
                                } else if (!g.contains(str2)) {
                                }
                            }
                        }
                    }
                } else if (str2.equals("pm")) {
                    i = 0;
                    while (true) {
                        if (i >= str3.length()) {
                            hashSet.add(enumC9071xk2);
                        } else if (Character.isDigit(str3.charAt(i))) {
                            i++;
                        } else if (!e.contains(str2)) {
                            if (!g.contains(str2)) {
                            }
                        } else if (!g.contains(str2)) {
                        }
                    }
                } else {
                    i = 0;
                    while (true) {
                        if (i >= str3.length()) {
                            hashSet.add(enumC9071xk2);
                        } else if (Character.isDigit(str3.charAt(i))) {
                            i++;
                        } else if (!e.contains(str2)) {
                            if (!g.contains(str2)) {
                            }
                        } else if (!g.contains(str2)) {
                        }
                    }
                }
            } else if ((str2.equals("pm") || str2.equals("am")) && str3 != null) {
                i = 0;
                while (true) {
                    if (i >= str3.length()) {
                        hashSet.add(enumC9071xk2);
                    } else if (Character.isDigit(str3.charAt(i))) {
                        i++;
                    } else if (!e.contains(str2) && ((str3 != null && (b(str3) || f.contains(str3))) || (str4 != null && b(str4)))) {
                        hashSet.add(enumC9071xk2);
                    } else if (!g.contains(str2) && str3 != null && (b(str3) || set.contains(str3) || d.contains(str3))) {
                        hashSet.add(EnumC9071xk2.P);
                    }
                }
            } else if (!e.contains(str2)) {
                if (!g.contains(str2)) {
                }
            } else if (!g.contains(str2)) {
            }
            z = false;
            i3 = 3;
        }
        return hashSet;
    }
}
