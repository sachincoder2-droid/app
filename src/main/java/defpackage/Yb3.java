package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Yb3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static boolean a(int i, String str, byte[] bArr) {
        if (str.length() + i > bArr.length) {
            return false;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if ((bArr[i + i2] & 255) != str.charAt(i2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[PHI: r3
  0x0041: PHI (r3v1 xj) = (r3v0 xj), (r3v2 xj), (r3v2 xj) binds: [B:8:0x0025, B:25:0x0045, B:22:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    public static C8796wj b(int i, ArrayList arrayList, boolean z) {
        EnumC9064xj enumC9064xj;
        EnumC9064xj enumC9064xj2;
        EnumC9064xj enumC9064xj3;
        EnumC9064xj enumC9064xj4;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            enumC9064xj = EnumC9064xj.R;
            enumC9064xj2 = EnumC9064xj.Q;
            enumC9064xj3 = EnumC9064xj.P;
            enumC9064xj4 = EnumC9064xj.O;
            if (!zHasNext) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    enumC9064xj = enumC9064xj2;
                } else if (iIntValue == 3 || iIntValue == 4) {
                    enumC9064xj = enumC9064xj3;
                } else {
                    if (iIntValue != 7) {
                        if (iIntValue != 22) {
                            enumC9064xj2 = null;
                            if ((iIntValue != 23 && iIntValue != 26 && iIntValue != 27) || i < 31) {
                                enumC9064xj = enumC9064xj2;
                            }
                        } else {
                            enumC9064xj = enumC9064xj3;
                        }
                    }
                    enumC9064xj = enumC9064xj4;
                }
            }
            if (enumC9064xj != null) {
                arrayList2.add(enumC9064xj);
            }
        }
        Set setT0 = AbstractC6552oM.t0(arrayList2);
        return new C8796wj(setT0.contains(enumC9064xj4) && !z, setT0.contains(enumC9064xj3), setT0.contains(enumC9064xj2), setT0.contains(enumC9064xj));
    }

    public static EnumC9064xj c(boolean z, C8796wj c8796wj) {
        EnumC9064xj enumC9064xj = EnumC9064xj.Q;
        boolean z2 = c8796wj.c;
        if (z && z2) {
            return enumC9064xj;
        }
        if (c8796wj.a) {
            return EnumC9064xj.O;
        }
        if (c8796wj.b) {
            return EnumC9064xj.P;
        }
        EnumC9064xj enumC9064xj2 = EnumC9064xj.R;
        boolean z3 = c8796wj.d;
        return (!z3 && (z2 || !z3)) ? enumC9064xj : enumC9064xj2;
    }
}
