package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ja3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5272ja3 {
    public static final void a(TZ0 tz0, TZ0 tz1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0035Ai0 interfaceC0035Ai4, C7639sQ c7639sQ, int i) {
        int i2;
        int i3;
        InterfaceC4174fU interfaceC4174fU;
        c7639sQ.d0(-1275418129);
        int i4 = (i & 14) == 0 ? (c7639sQ.i(tz0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i4 |= c7639sQ.i(tz1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai3) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i4 |= c7639sQ.i(interfaceC0139Bi0) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i4 |= c7639sQ.i(interfaceC0139Bi1) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i4 |= c7639sQ.i(interfaceC0035Ai4) ? 67108864 : 33554432;
        }
        if ((i4 & 191739611) == 38347922 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C5730lH1 c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            H53.S.a(6, c7639sQ);
            A03.e(c7639sQ, new C0455Ej0(c5730lH1O, null), UG2.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1O.c, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1O.e, c7639sQ);
            InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c5730lH1O.g, c7639sQ);
            List list = ((C5998mH1) interfaceC6123mk1F2.getValue()).c;
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = list.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    if ((!((C5042ii0) it.next()).c) && (i2 = i2 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            List<ED0> list2 = (List) interfaceC6123mk1F3.getValue();
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i3 = 0;
            } else {
                i3 = 0;
                for (ED0 ed0 : list2) {
                    if (!ed0.c && !ed0.f.P && (i3 = i3 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            int i5 = i2 + i3;
            Iterator it2 = ((C5998mH1) interfaceC6123mk1F2.getValue()).e.values().iterator();
            int i6 = 0;
            while (it2.hasNext()) {
                i6 += ((F00) it2.next()).c;
            }
            int i7 = i5 + i6;
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) AbstractC6374ng3.d(new Object[0], null, C2618Ze0.U, c7639sQ, 3080, 6);
            c7639sQ.b0(-147607909);
            Object objQ = c7639sQ.Q();
            if (objQ == C6300nQ.a) {
                interfaceC4174fU = null;
                objQ = T03.h(null, H53.Y);
                c7639sQ.l0(objQ);
            } else {
                interfaceC4174fU = null;
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            boolean z = ((HF1) interfaceC6123mk1F.getValue()).a == 6;
            A03.e(c7639sQ, new C0559Fj0(z, c5730lH1O, interfaceC6123mk2, interfaceC4174fU), Boolean.valueOf(z));
            AbstractC9564zb3.e(null, false, null, ZF2.m(801034417, c7639sQ, new C0767Hj0(z, i7, tz1, interfaceC0035Ai4, interfaceC0035Ai3, AbstractC6820pM.i("ludo", "chess", "snakes", "carrom"), interfaceC6123mk1, interfaceC0139Bi0, tz0, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, interfaceC0139Bi1, interfaceC6123mk1F2, interfaceC6123mk1F, c5730lH1O, interfaceC6123mk2)), c7639sQ, 3072, 7);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C0351Dj0(tz0, tz1, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, interfaceC0035Ai3, interfaceC0139Bi0, interfaceC0139Bi1, interfaceC0035Ai4, i);
        }
    }

    public static boolean b(String str, String str2) {
        if (AbstractC2894ag3.b(str, str2) || AbstractC6673oo.c(str, str2) || AbstractC6673oo.c(str2, str)) {
            return true;
        }
        String strE = e(str);
        return strE.length() >= 2 && strE.equals(e(str2));
    }

    public static final void c(C7994tj1 c7994tj1, InterfaceC3024bA interfaceC3024bA, AbstractC8032tt abstractC8032tt, float f, B92 b92, C0521Ez2 c0521Ez2, AbstractC3525d30 abstractC3525d30, int i) {
        ArrayList arrayList = c7994tj1.h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i2);
            c6447ny1.a.g(interfaceC3024bA, abstractC8032tt, f, b92, c0521Ez2, abstractC3525d30, i);
            interfaceC3024bA.f(0.0f, c6447ny1.a.b());
        }
    }

    public static boolean d(String str, String str2, String str3) {
        int i;
        int size;
        ArrayList arrayListG = AbstractC6673oo.g(str);
        if (arrayListG.isEmpty()) {
            return false;
        }
        if (arrayListG.size() > 2) {
            if (arrayListG.size() < 3) {
                return false;
            }
            ArrayList arrayListG2 = AbstractC6673oo.g(str2);
            int size2 = arrayListG2.size();
            List listSubList = arrayListG2;
            if (size2 > 600) {
                listSubList = arrayListG2.subList(arrayListG2.size() - 600, arrayListG2.size());
            }
            if (f((int) Math.ceil(((double) arrayListG.size()) * 0.75d), arrayListG.size() + 2, arrayListG, listSubList)) {
                return true;
            }
            if (str3 == null || (i = AbstractC6673oo.a(str).a) == 2 || i == 3) {
                return false;
            }
            return f((int) Math.ceil(((double) arrayListG.size()) * 0.6666666666666666d), arrayListG.size() + 3, arrayListG, AbstractC6673oo.g(str3));
        }
        if (str3 == null || AbstractC6673oo.a(str).a == 2) {
            return false;
        }
        ArrayList arrayListG3 = AbstractC6673oo.g(str3);
        if (arrayListG.size() > arrayListG3.size() || (size = arrayListG3.size() - arrayListG.size()) < 0) {
            return false;
        }
        int i2 = 0;
        while (true) {
            int size3 = arrayListG.size();
            for (int i3 = 0; i3 < size3; i3++) {
                String str4 = (String) arrayListG.get(i3);
                String str5 = (String) arrayListG3.get(i2 + i3);
                if (!(AbstractC2894ag3.b(str4, str5) ? true : (str4.length() < 4 || str5.length() < 4) ? false : b(str4, str5))) {
                    if (i2 == size) {
                        return false;
                    }
                    i2++;
                }
            }
            return true;
        }
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!AbstractC5868ln2.y("aeiouhy", cCharAt) && (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[SYNTHETIC] */
    public static boolean f(int i, int i2, ArrayList arrayList, List list) {
        int iMin;
        if (list.size() < i) {
            return false;
        }
        for (int i3 = 0; i3 < list.size() && (iMin = Math.min(list.size(), i3 + i2) - i3) >= i; i3++) {
            int i4 = iMin + 1;
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int size = arrayList.size();
            if (1 <= size) {
                int i5 = 1;
                while (true) {
                    int[] iArr3 = iArr;
                    iArr = iArr2;
                    iArr2 = iArr3;
                    iArr[0] = 0;
                    if (1 <= iMin) {
                        int i6 = 1;
                        while (true) {
                            iArr[i6] = b((String) arrayList.get(i5 + (-1)), (String) list.get((i3 + i6) - 1)) ? iArr2[i6 - 1] + 1 : Math.max(iArr2[i6], iArr[i6 - 1]);
                            if (i6 == iMin) {
                                break;
                            }
                            i6++;
                        }
                    }
                    if ((arrayList.size() - i5) + iArr[iMin] < i) {
                        continue;
                    } else if (i5 != size) {
                        i5++;
                    } else if (iArr[iMin] >= i) {
                        return true;
                    }
                }
            } else if (iArr[iMin] >= i) {
                return true;
            }
        }
        return false;
    }
}
