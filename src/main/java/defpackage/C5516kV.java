package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: kV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5516kV {
    public static final C5516kV a = new C5516kV();

    public static Set a(String str) {
        HashSet hashSet = new HashSet();
        Iterator it = AbstractC5868ln2.d0(AbstractC5868ln2.s0(str).toString(), new char[]{','}, 0, 6).iterator();
        while (it.hasNext()) {
            String string = AbstractC5868ln2.s0((String) it.next()).toString();
            if (string.length() != 0) {
                int iK = AbstractC5868ln2.K(string, '-', 0, false, 6);
                Integer numJ = AbstractC7743sn2.j(10, iK < 0 ? string : string.substring(0, iK));
                V50 v50 = V50.O;
                if (numJ != null) {
                    int iIntValue = numJ.intValue();
                    if (iK >= 0) {
                        string = string.substring(iK + 1);
                    }
                    Integer numJ2 = AbstractC7743sn2.j(10, string);
                    if (numJ2 != null) {
                        int iIntValue2 = numJ2.intValue();
                        if (iIntValue >= 0 && iIntValue2 >= iIntValue && iIntValue2 - iIntValue <= 1024) {
                            if (iIntValue <= iIntValue2) {
                                while (true) {
                                    hashSet.add(Integer.valueOf(iIntValue));
                                    if (iIntValue != iIntValue2) {
                                        iIntValue++;
                                    }
                                }
                            }
                        }
                    }
                }
                return v50;
            }
        }
        return hashSet;
    }
}
