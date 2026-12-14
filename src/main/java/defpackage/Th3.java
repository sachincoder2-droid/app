package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Th3 {
    public static C4682hN a() {
        return new C4682hN(null);
    }

    public static final void b(HP0 hp0, List list, List list2, PP0 pp0, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1459542003);
        c7639sQ.b0(1130146012);
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = new C3166bh2();
            c7639sQ.l0(objQ);
        }
        C3166bh2 c3166bh2 = (C3166bh2) objQ;
        c7639sQ.r(false);
        A03.e(c7639sQ, new JP0(c3166bh2, list2, null), list2);
        AbstractC9564zb3.b(AbstractC5952m63.i(R.string.toolsui_plobby_pick_title, c7639sQ), interfaceC0035Ai0, AbstractC5952m63.i(R.string.toolsui_plobby_pick_done, c7639sQ), ZF2.m(70944952, c7639sQ, new QZ(list, list2, hp0, pp0, c3166bh2, 3)), null, null, false, c7639sQ, ((i >> 9) & 112) | 3072, 112);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc((Object) hp0, (Object) list, (Object) list2, (HH0) pp0, interfaceC0035Ai0, i, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0131  */
    /* JADX WARN: Code duplicated, block: B:59:0x0158  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        InterfaceC0035Ai0 interfaceC0035Ai1;
        int i4;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C5730lH1 c5730lH1O;
        Object objQ;
        Object obj;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objQ2;
        InterfaceC3170bi1 interfaceC3170bi2;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        Object objQ3;
        InterfaceC6123mk1 interfaceC6123mk2;
        boolean zG;
        Object objQ4;
        boolean z;
        boolean zG2;
        Object objQ5;
        BO1 bo1V;
        c7639sQ.d0(-1749216264);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 896) == 0) {
                interfaceC0035Ai1 = interfaceC0035Ai0;
                i5 |= c7639sQ.i(interfaceC0035Ai1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i5;
            if ((i4 & 731) == 146 || !c7639sQ.F()) {
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                if (i6 != 0) {
                    interfaceC0035Ai1 = null;
                }
                interfaceC0035Ai2 = interfaceC0035Ai1;
                interfaceC0139Bi0 = (InterfaceC0139Bi0) c7639sQ.l(AbstractC4191fY0.a);
                c5730lH1O = AbstractC6622oc3.o(c7639sQ);
                c7639sQ.b0(1665268372);
                objQ = c7639sQ.Q();
                obj = C6300nQ.a;
                if (objQ == obj) {
                    objQ = T03.h(Boolean.FALSE, H53.Y);
                    c7639sQ.l0(objQ);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                c7639sQ.r(false);
                String strI = AbstractC5952m63.i(R.string.toolsui_plobby_with_friends, c7639sQ);
                c7639sQ.b0(1665271745);
                objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = new C1151Lb0(interfaceC6123mk1, 24);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                AbstractC7956tb3.r(strI, (InterfaceC0035Ai0) objQ2, c2527Yh1, AbstractC6726p03.L(), null, false, c7639sQ, ((i4 << 3) & 896) | 48, 48);
                if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                    c7639sQ.b0(1665277218);
                    objQ3 = c7639sQ.Q();
                    if (objQ3 == obj) {
                        interfaceC6123mk2 = interfaceC6123mk1;
                        objQ3 = new C1151Lb0(interfaceC6123mk2, 25);
                        c7639sQ.l0(objQ3);
                    } else {
                        interfaceC6123mk2 = interfaceC6123mk1;
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai4 = (InterfaceC0035Ai0) objQ3;
                    c7639sQ.r(false);
                    c7639sQ.b0(1665278497);
                    zG = c7639sQ.g(interfaceC0139Bi0);
                    objQ4 = c7639sQ.Q();
                    if (zG || objQ4 == obj) {
                        objQ4 = new C1250Ma0(interfaceC0139Bi0, interfaceC6123mk2, 2);
                        c7639sQ.l0(objQ4);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai5 = (InterfaceC0035Ai0) objQ4;
                    c7639sQ.r(false);
                    c7639sQ.b0(1665280859);
                    if ((i4 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zG2 = c7639sQ.g(interfaceC0139Bi0) | z;
                    objQ5 = c7639sQ.Q();
                    if (zG2 || objQ5 == obj) {
                        objQ5 = new KP0(interfaceC0035Ai2, interfaceC0139Bi0, interfaceC6123mk2);
                        c7639sQ.l0(objQ5);
                    }
                    c7639sQ.r(false);
                    f(str, c5730lH1O, interfaceC0035Ai4, interfaceC0035Ai5, (InterfaceC0035Ai0) objQ5, c7639sQ, (i4 & 14) | 448);
                }
                interfaceC3170bi2 = c2527Yh1;
                interfaceC0035Ai3 = interfaceC0035Ai2;
            } else {
                c7639sQ.V();
                interfaceC3170bi2 = interfaceC3170bi1;
                interfaceC0035Ai3 = interfaceC0035Ai1;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C2185Va((Object) str, (Object) interfaceC3170bi2, interfaceC0035Ai3, i, i2, 8);
            }
        }
        i5 = i3 | 432;
        interfaceC0035Ai1 = interfaceC0035Ai0;
        i4 = i5;
        if ((i4 & 731) == 146) {
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            if (i6 != 0) {
                interfaceC0035Ai1 = null;
            }
            interfaceC0035Ai2 = interfaceC0035Ai1;
            interfaceC0139Bi0 = (InterfaceC0139Bi0) c7639sQ.l(AbstractC4191fY0.a);
            c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            c7639sQ.b0(1665268372);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_plobby_with_friends, c7639sQ);
            c7639sQ.b0(1665271745);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C1151Lb0(interfaceC6123mk1, 24);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.r(strI2, (InterfaceC0035Ai0) objQ2, c2527Yh2, AbstractC6726p03.L(), null, false, c7639sQ, ((i4 << 3) & 896) | 48, 48);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                c7639sQ.b0(1665277218);
                objQ3 = c7639sQ.Q();
                if (objQ3 == obj) {
                    interfaceC6123mk2 = interfaceC6123mk1;
                    objQ3 = new C1151Lb0(interfaceC6123mk2, 25);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk1;
                }
                InterfaceC0035Ai0 interfaceC0035Ai6 = (InterfaceC0035Ai0) objQ3;
                c7639sQ.r(false);
                c7639sQ.b0(1665278497);
                zG = c7639sQ.g(interfaceC0139Bi0);
                objQ4 = c7639sQ.Q();
                if (zG) {
                    objQ4 = new C1250Ma0(interfaceC0139Bi0, interfaceC6123mk2, 2);
                    c7639sQ.l0(objQ4);
                } else {
                    objQ4 = new C1250Ma0(interfaceC0139Bi0, interfaceC6123mk2, 2);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC0035Ai0 interfaceC0035Ai7 = (InterfaceC0035Ai0) objQ4;
                c7639sQ.r(false);
                c7639sQ.b0(1665280859);
                if ((i4 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                zG2 = c7639sQ.g(interfaceC0139Bi0) | z;
                objQ5 = c7639sQ.Q();
                if (zG2) {
                    objQ5 = new KP0(interfaceC0035Ai2, interfaceC0139Bi0, interfaceC6123mk2);
                    c7639sQ.l0(objQ5);
                } else {
                    objQ5 = new KP0(interfaceC0035Ai2, interfaceC0139Bi0, interfaceC6123mk2);
                    c7639sQ.l0(objQ5);
                }
                c7639sQ.r(false);
                f(str, c5730lH1O, interfaceC0035Ai6, interfaceC0035Ai7, (InterfaceC0035Ai0) objQ5, c7639sQ, (i4 & 14) | 448);
            }
            interfaceC3170bi2 = c2527Yh2;
            interfaceC0035Ai3 = interfaceC0035Ai2;
        } else {
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            if (i6 != 0) {
                interfaceC0035Ai1 = null;
            }
            interfaceC0035Ai2 = interfaceC0035Ai1;
            interfaceC0139Bi0 = (InterfaceC0139Bi0) c7639sQ.l(AbstractC4191fY0.a);
            c5730lH1O = AbstractC6622oc3.o(c7639sQ);
            c7639sQ.b0(1665268372);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = T03.h(Boolean.FALSE, H53.Y);
                c7639sQ.l0(objQ);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            c7639sQ.r(false);
            String strI3 = AbstractC5952m63.i(R.string.toolsui_plobby_with_friends, c7639sQ);
            c7639sQ.b0(1665271745);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C1151Lb0(interfaceC6123mk1, 24);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.r(strI3, (InterfaceC0035Ai0) objQ2, c2527Yh3, AbstractC6726p03.L(), null, false, c7639sQ, ((i4 << 3) & 896) | 48, 48);
            if (((Boolean) interfaceC6123mk1.getValue()).booleanValue()) {
                c7639sQ.b0(1665277218);
                objQ3 = c7639sQ.Q();
                if (objQ3 == obj) {
                    interfaceC6123mk2 = interfaceC6123mk1;
                    objQ3 = new C1151Lb0(interfaceC6123mk2, 25);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk1;
                }
                InterfaceC0035Ai0 interfaceC0035Ai8 = (InterfaceC0035Ai0) objQ3;
                c7639sQ.r(false);
                c7639sQ.b0(1665278497);
                zG = c7639sQ.g(interfaceC0139Bi0);
                objQ4 = c7639sQ.Q();
                if (zG) {
                    objQ4 = new C1250Ma0(interfaceC0139Bi0, interfaceC6123mk2, 2);
                    c7639sQ.l0(objQ4);
                } else {
                    objQ4 = new C1250Ma0(interfaceC0139Bi0, interfaceC6123mk2, 2);
                    c7639sQ.l0(objQ4);
                }
                InterfaceC0035Ai0 interfaceC0035Ai9 = (InterfaceC0035Ai0) objQ4;
                c7639sQ.r(false);
                c7639sQ.b0(1665280859);
                if ((i4 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                zG2 = c7639sQ.g(interfaceC0139Bi0) | z;
                objQ5 = c7639sQ.Q();
                if (zG2) {
                    objQ5 = new KP0(interfaceC0035Ai2, interfaceC0139Bi0, interfaceC6123mk2);
                    c7639sQ.l0(objQ5);
                } else {
                    objQ5 = new KP0(interfaceC0035Ai2, interfaceC0139Bi0, interfaceC6123mk2);
                    c7639sQ.l0(objQ5);
                }
                c7639sQ.r(false);
                f(str, c5730lH1O, interfaceC0035Ai8, interfaceC0035Ai9, (InterfaceC0035Ai0) objQ5, c7639sQ, (i4 & 14) | 448);
            }
            interfaceC3170bi2 = c2527Yh3;
            interfaceC0035Ai3 = interfaceC0035Ai2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2185Va((Object) str, (Object) interfaceC3170bi2, interfaceC0035Ai3, i, i2, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:275:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    public static final void d(FW1 fw1, C5730lH1 c5730lH1, String str, C5734lI1 c5734lI1, C7639sQ c7639sQ, int i) {
        String str2;
        int i2;
        Iterator it;
        Object next;
        boolean zEquals;
        String str3;
        WU wu;
        boolean z;
        HP0 hp0;
        C7639sQ c7639sQ2;
        ?? r10;
        boolean z2;
        float f;
        Object next2;
        String str4;
        c7639sQ.d0(-1502368004);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1.g, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1.e, c7639sQ);
        List list = IP0.a;
        List list2 = (List) interfaceC6123mk1F.getValue();
        String str5 = "0";
        String str6 = fw1.w;
        String str7 = str6 == null ? "0" : str6;
        ArrayList<C8201uW1> arrayList = new ArrayList();
        List list3 = fw1.c;
        for (Object obj : list3) {
            if (!AbstractC8011tn2.o(((C8201uW1) obj).a)) {
                arrayList.add(obj);
            }
        }
        Integer num = fw1.v;
        int i3 = AbstractC9316yf3.i(num != null ? num.intValue() : 4, 2, 4);
        int size = arrayList.size();
        int i4 = size <= 4 ? size : 4;
        if (i3 >= i4) {
            i4 = i3;
        }
        HashMap map = new HashMap();
        ArrayList<C8201uW1> arrayList2 = new ArrayList();
        for (C8201uW1 c8201uW1 : arrayList) {
            Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(c8201uW1.c).toString());
            if (numJ != null) {
                str4 = str5;
                if (AbstractC9316yf3.o(0, i4).e(numJ.intValue()) && !map.containsKey(numJ)) {
                    map.put(numJ, c8201uW1);
                }
                str5 = str4;
            } else {
                str4 = str5;
            }
            arrayList2.add(c8201uW1);
            str5 = str4;
        }
        String str8 = str5;
        for (C8201uW1 c8201uW2 : arrayList2) {
            YB0 it2 = AbstractC9316yf3.o(0, i4).iterator();
            do {
                if (!it2.Q) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!(!map.containsKey(Integer.valueOf(((Number) next2).intValue()))));
            Integer num2 = (Integer) next2;
            if (num2 == null) {
                break;
            } else {
                map.put(num2, c8201uW2);
            }
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, i4);
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(zb0O, 10));
        YB0 it3 = zb0O.iterator();
        while (it3.Q) {
            int iA = it3.a();
            C8201uW1 c8201uW3 = (C8201uW1) map.get(Integer.valueOf(iA));
            YB0 yb0 = it3;
            arrayList3.add(new GP0(iA, c8201uW3, c8201uW3 != null && AbstractC2894ag3.b(c8201uW3.c, str7), c8201uW3 != null && AbstractC2894ag3.b(c8201uW3.a, str)));
            it3 = yb0;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = list2.iterator();
        while (true) {
            boolean zHasNext = it4.hasNext();
            str2 = fw1.a;
            if (!zHasNext) {
                break;
            }
            Object next3 = it4.next();
            ED0 ed0 = (ED0) next3;
            if (ed0.c && AbstractC2894ag3.b(ed0.g, str2)) {
                arrayList4.add(next3);
            }
        }
        if (arrayList4.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it5 = arrayList4.iterator();
            i2 = 0;
            while (it5.hasNext()) {
                ED0 ed1 = (ED0) it5.next();
                if (ed1.f.P) {
                    it = it5;
                } else if (list3.isEmpty()) {
                    it = it5;
                    i2++;
                    if (i2 >= 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                } else {
                    Iterator it6 = list3.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            it = it5;
                            Iterator it7 = it6;
                            if (!AbstractC2894ag3.b(((C8201uW1) it6.next()).a, ed1.d.a)) {
                                it6 = it7;
                                it5 = it;
                            }
                        } else {
                            it = it5;
                            i2++;
                            if (i2 >= 0) {
                                AbstractC6820pM.p();
                                throw null;
                            }
                        }
                    }
                }
                it5 = it;
            }
        }
        int size2 = map.size();
        Iterator it8 = list3.iterator();
        do {
            if (!it8.hasNext()) {
                next = null;
                break;
            }
            next = it8.next();
        } while (!AbstractC2894ag3.b(((C8201uW1) next).c, str7));
        C8201uW1 c8201uW4 = (C8201uW1) next;
        String strJ = fw1.j(str);
        if (strJ == null) {
            zEquals = false;
        } else {
            if (str6 == null) {
                str6 = str8;
            }
            zEquals = strJ.equals(str6);
        }
        if (c8201uW4 == null || (str3 = c8201uW4.b) == null) {
            str3 = null;
        } else if (AbstractC8011tn2.o(str3)) {
            str3 = c8201uW4.a;
        }
        if (str3 == null) {
            str3 = "";
        }
        String str9 = str3;
        int i5 = (i4 - size2) - i2;
        HP0 hp1 = new HP0(fw1.a, fw1.b, i4, arrayList3, size2, zEquals, str9, arrayList4, i5 < 0 ? 0 : i5);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu2 = ((DQ) objQ).O;
        c7639sQ.b0(236077883);
        Object objQ2 = c7639sQ.Q();
        H53 h53 = H53.Y;
        if (objQ2 == c6536oI) {
            objQ2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        Object objI = AbstractC9355yo2.i(236079771, c7639sQ, false);
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(236081531, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
        Object objI3 = AbstractC9355yo2.i(236083259, c7639sQ, false);
        if (objI3 == c6536oI) {
            objI3 = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI3);
        }
        InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
        c7639sQ.r(false);
        c7639sQ.b0(236084952);
        boolean zG = c7639sQ.g(str2);
        Object objQ3 = c7639sQ.Q();
        if (zG || objQ3 == c6536oI) {
            objQ3 = T03.h(null, h53);
            c7639sQ.l0(objQ3);
        }
        InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objQ3;
        c7639sQ.r(false);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        float f2 = 1.0f;
        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, C8289uq0.b0, ZF2.m(12056557, c7639sQ, new C3410cd(hp1, 13)), c7639sQ, 14155782, 62);
        c7639sQ.b0(236104988);
        Iterator it9 = AbstractC6552oM.u0(arrayList3, 2, 2, true).iterator();
        while (it9.hasNext()) {
            List list4 = (List) it9.next();
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, f2);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(8), C8289uq0.X, c7639sQ, 6);
            int i6 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            InterfaceC6123mk1 interfaceC6123mk6 = interfaceC6123mk2;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(503939559);
            Iterator it10 = list4.iterator();
            while (it10.hasNext()) {
                GP0 gp0 = (GP0) it10.next();
                Iterator it11 = it10;
                Iterator it12 = it9;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                g(gp0, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c7639sQ, 0);
                it9 = it12;
                it10 = it11;
            }
            Iterator it13 = it9;
            c7639sQ.r(false);
            c7639sQ.b0(503941478);
            if (list4.size() == 1) {
                f = 1.0f;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC4857i13.a(c7639sQ, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true));
            } else {
                f = 1.0f;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            f2 = f;
            interfaceC6123mk2 = interfaceC6123mk6;
            it9 = it13;
        }
        InterfaceC6123mk1 interfaceC6123mk7 = interfaceC6123mk2;
        c7639sQ.r(false);
        c7639sQ.b0(236116059);
        List<ED0> list5 = hp1.h;
        if (!list5.isEmpty()) {
            wu = wu2;
            AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_plobby_invites, c7639sQ), null, 0L, c7639sQ, 0);
            for (ED0 ed2 : list5) {
                e(ed2, new C4595h3((C3639dU) wu, c5730lH1, ed2, 26), new C7988ti0(c5730lH1, ed2, 1), c7639sQ, 0);
            }
        } else {
            wu = wu2;
        }
        c7639sQ.r(false);
        c7639sQ.b0(236125101);
        boolean z3 = hp1.f;
        if (z3) {
            String strI = AbstractC5952m63.i(R.string.toolsui_plobby_invite, c7639sQ);
            c7639sQ.b0(236127019);
            Object objQ4 = c7639sQ.Q();
            if (objQ4 == c6536oI) {
                objQ4 = new C1151Lb0(interfaceC6123mk1, 28);
                c7639sQ.l0(objQ4);
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ4;
            c7639sQ.r(false);
            z = z3;
            C7639sQ c7639sQ3 = c7639sQ;
            AbstractC7956tb3.r(strI, interfaceC0035Ai0, null, AbstractC6726p03.L(), AbstractC4532go0.r, hp1.i > 0, c7639sQ, 24624, 4);
            c7639sQ3.b0(236130425);
            hp0 = hp1;
            int i7 = hp0.c;
            int i8 = hp0.e;
            if (i8 >= i7) {
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_plobby_full, c7639sQ3), null, false, false, null, null, c7639sQ, 0, 62);
            }
            c7639sQ3.r(false);
            AbstractC7956tb3.q(AbstractC5952m63.i(R.string.toolsui_ludo_start, c7639sQ3), new C2397Xb((C3639dU) wu, interfaceC6123mk3, interfaceC6123mk5, c5730lH1, fw1, 13), null, null, z && i8 >= 2 && !((Boolean) interfaceC6123mk3.getValue()).booleanValue(), c7639sQ, 0, 12);
            if (((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                c7639sQ3.b0(236146513);
                r10 = 0;
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_plobby_starting, c7639sQ3), null, false, false, null, null, c7639sQ, 0, 62);
                c7639sQ3.r(false);
                c7639sQ2 = c7639sQ3;
            } else {
                r10 = 0;
                r10 = 0;
                if (!z || i8 < 2) {
                    c7639sQ3.b0(236149203);
                    AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_plobby_start_need, c7639sQ3), null, false, false, null, null, c7639sQ, 0, 62);
                    c7639sQ3.r(false);
                    c7639sQ2 = c7639sQ3;
                } else {
                    c7639sQ3.b0(-1269243639);
                    c7639sQ3.r(false);
                    c7639sQ2 = c7639sQ3;
                }
            }
        } else {
            z = z3;
            hp0 = hp1;
            c7639sQ2 = c7639sQ;
            r10 = 0;
        }
        c7639sQ2.r(r10);
        SF1 sf1 = (SF1) interfaceC6123mk5.getValue();
        c7639sQ2.b0(236151947);
        if (sf1 == null) {
            z2 = true;
        } else {
            z2 = true;
            AbstractC6622oc3.c(i(sf1, c7639sQ2), true, c7639sQ2, 48, r10);
        }
        c7639sQ2.r(r10);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_plobby_leave, c7639sQ2);
        c7639sQ2.b0(236155600);
        Object objQ5 = c7639sQ.Q();
        if (objQ5 == 
        /*  JADX ERROR: Method code generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r29v1 java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            */
        /*
            Method dump skipped, instruction units count: 1778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Th3.d(FW1, lH1, java.lang.String, lI1, sQ, int):void");
    }

    public static final void e(ED0 ed0, C4595h3 c4595h3, C7988ti0 c7988ti0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(2142509761);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(ed0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c4595h3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c7988ti0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Bb3.d(d.d(C2527Yh1.b, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(-2051420496, c7639sQ, new C0858Ig((Object) ed0, (Object) c4595h3, (Object) c7988ti0, 12, false)), c7639sQ, 12582918, 126);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new B1((Object) ed0, (InterfaceC0035Ai0) c4595h3, (InterfaceC0347Di0) c7988ti0, i, 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    public static final void f(String str, C5730lH1 c5730lH1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2, C7639sQ c7639sQ, int i) {
        FW1 fw1;
        boolean z;
        c7639sQ.d0(1098932049);
        AbstractC6622oc3.b(c5730lH1, c7639sQ, 8);
        A03.e(c7639sQ, new QP0(c5730lH1, null), UG2.a);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1.i, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1.c, c7639sQ);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
        }
        WU wu = ((DQ) objQ).O;
        c7639sQ.b0(240353272);
        Object objQ2 = c7639sQ.Q();
        if (objQ2 == c6536oI) {
            objQ2 = R03.d(4);
            c7639sQ.l0(objQ2);
        }
        C8322uy1 c8322uy1 = (C8322uy1) objQ2;
        Object objI = AbstractC9355yo2.i(240355403, c7639sQ, false);
        H53 h53 = H53.Y;
        if (objI == c6536oI) {
            objI = T03.h(Boolean.FALSE, h53);
            c7639sQ.l0(objI);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objI;
        Object objI2 = AbstractC9355yo2.i(240357117, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = T03.h(null, h53);
            c7639sQ.l0(objI2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
        c7639sQ.r(false);
        InterfaceC6123mk1 interfaceC6123mk1F3 = I2.f(c5730lH1.e, c7639sQ);
        FW1 fw2 = (FW1) interfaceC6123mk1F.getValue();
        if (fw2 == null) {
            fw1 = null;
        } else {
            XI1 xi1 = ((C5998mH1) interfaceC6123mk1F3.getValue()).a;
            String str2 = xi1 != null ? xi1.a : null;
            if (str2 == null) {
                str2 = "";
            }
            if (fw2.f(str2)) {
                fw1 = fw2;
            } else {
                fw1 = null;
            }
        }
        SF1 sf1 = (SF1) interfaceC6123mk2.getValue();
        OF1 of1 = sf1 instanceof OF1 ? (OF1) sf1 : null;
        if (of1 != null) {
            List list = IP0.a;
            if (IP0.a(of1.a, of1.b, of1.c) == 1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        String strI = AbstractC5952m63.i(R.string.toolsui_plobby_size_title, c7639sQ);
        String strI2 = AbstractC5952m63.i(R.string.toolsui_proom_cancel, c7639sQ);
        JN jnM = ZF2.m(-1619981828, c7639sQ, new RP0(fw1, interfaceC0035Ai1, z, interfaceC0035Ai2, interfaceC6123mk1F2, c5730lH1, c8322uy1, interfaceC6123mk1, interfaceC6123mk2));
        c7639sQ.b0(240427373);
        String strI3 = (fw1 != null || z || ((Boolean) interfaceC6123mk1.getValue()).booleanValue()) ? null : AbstractC5952m63.i(R.string.toolsui_plobby_open, c7639sQ);
        c7639sQ.r(false);
        AbstractC9564zb3.b(strI, interfaceC0035Ai0, strI2, jnM, strI3, new FR((C3639dU) wu, interfaceC6123mk1, interfaceC6123mk2, (Object) c5730lH1, (Object) str, (Object) interfaceC0035Ai1, (InterfaceC6123mk1) c8322uy1, 6), false, c7639sQ, ((i >> 3) & 112) | 3072, 64);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1881Sc(str, c5730lH1, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, i, 10);
        }
    }

    public static final void g(GP0 gp0, InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-2138662408);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(gp0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC7956tb3.m(gp0.d, C0247Cj0.q, interfaceC3170bi1, ZF2.m(1085533603, c7639sQ, new C4064f4(12, gp0.b, gp0)), c7639sQ, ((i2 << 3) & 896) | 3072);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C8602w1(gp0, interfaceC3170bi1, i, 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    public static final String h(String str, C7639sQ c7639sQ) {
        int i;
        int i2;
        String strW;
        c7639sQ.b0(594158027);
        int iHashCode = str.hashCode();
        if (iHashCode != -875170884) {
            if (iHashCode != -800744605) {
                if (iHashCode == -717509570 && str.equals("host_left")) {
                    i = 1344977769;
                    i2 = R.string.toolsui_plobby_reason_host_left;
                    strW = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                } else {
                    c7639sQ.b0(1344984995);
                    strW = AbstractC6086mc3.w(str, c7639sQ);
                    c7639sQ.r(false);
                }
            } else if (str.equals("others_left")) {
                i = 1344982763;
                i2 = R.string.toolsui_plobby_reason_others_left;
                strW = PU1.c(c7639sQ, i, i2, c7639sQ, false);
            } else {
                c7639sQ.b0(1344984995);
                strW = AbstractC6086mc3.w(str, c7639sQ);
                c7639sQ.r(false);
            }
        } else if (str.equals("lobby_expired")) {
            i = 1344980327;
            i2 = R.string.toolsui_plobby_reason_expired;
            strW = PU1.c(c7639sQ, i, i2, c7639sQ, false);
        } else {
            c7639sQ.b0(1344984995);
            strW = AbstractC6086mc3.w(str, c7639sQ);
            c7639sQ.r(false);
        }
        c7639sQ.r(false);
        return strW;
    }

    public static final String i(SF1 sf1, C7639sQ c7639sQ) {
        c7639sQ.b0(959071045);
        c7639sQ.b0(-1750172346);
        if (sf1 instanceof OF1) {
            List list = IP0.a;
            OF1 of1 = (OF1) sf1;
            switch (AbstractC0094Ax.C(IP0.a(of1.a, of1.b, of1.c))) {
                case 0:
                    String strC = PU1.c(c7639sQ, 1579334920, R.string.toolsui_plobby_unsupported, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC;
                case 1:
                    String strC2 = PU1.c(c7639sQ, 1579430090, R.string.toolsui_plobby_have_room, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC2;
                case 2:
                    String strC3 = PU1.c(c7639sQ, 1579524423, R.string.toolsui_plobby_err_not_host, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC3;
                case 3:
                    String strC4 = PU1.c(c7639sQ, 1579620616, R.string.toolsui_plobby_err_too_few, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC4;
                case 4:
                    String strC5 = PU1.c(c7639sQ, 1579712655, R.string.toolsui_plobby_full, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC5;
                case 5:
                    String strC6 = PU1.c(c7639sQ, 1579801160, R.string.toolsui_plobby_err_started, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC6;
                case 6:
                    String strC7 = PU1.c(c7639sQ, 1579990601, R.string.toolsui_plobby_err_closed, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC7;
                case 7:
                    String strC8 = PU1.c(c7639sQ, 1579896392, R.string.toolsui_plobby_inv_old_app, c7639sQ, false);
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    return strC8;
                case 8:
                    c7639sQ.b0(1580081152);
                    c7639sQ.r(false);
                    break;
                default:
                    c7639sQ.b0(1580092994);
                    c7639sQ.r(false);
                    break;
            }
        }
        c7639sQ.r(false);
        String strP = AbstractC6622oc3.p(sf1, c7639sQ);
        c7639sQ.r(false);
        return strP;
    }

    public static final InterfaceC3170bi1 j(InterfaceC3170bi1 interfaceC3170bi1, String str, C7639sQ c7639sQ) {
        long jA;
        AbstractC2439Xl1 abstractC2439Xl1;
        c7639sQ.b0(802997392);
        if (str.length() == 0) {
            c7639sQ.r(false);
            return interfaceC3170bi1;
        }
        InterfaceC6123mk1 interfaceC6123mk1B = T03.b(J52.c, c7639sQ);
        InterfaceC4413gM2 interfaceC4413gM2A = AbstractC8980xQ0.a(c7639sQ);
        String str2 = null;
        C1192Ll1 c1192Ll1 = interfaceC4413gM2A instanceof C1192Ll1 ? (C1192Ll1) interfaceC4413gM2A : null;
        if (c1192Ll1 != null && (abstractC2439Xl1 = c1192Ll1.P) != null) {
            str2 = abstractC2439Xl1.V;
        }
        c7639sQ.b0(-1835572362);
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = new C0490Es();
            c7639sQ.l0(objQ);
        }
        C0490Es c0490Es = (C0490Es) objQ;
        Object objI = AbstractC9355yo2.i(-1835570644, c7639sQ, false);
        if (objI == c6536oI) {
            objI = PU0.a(0.0f);
            c7639sQ.l0(objI);
        }
        C2505Yc c2505Yc = (C2505Yc) objI;
        Object objI2 = AbstractC9355yo2.i(-1835569271, c7639sQ, false);
        if (objI2 == c6536oI) {
            objI2 = new int[2];
            c7639sQ.l0(objI2);
        }
        int[] iArr = (int[]) objI2;
        c7639sQ.r(false);
        C7204qm2 c7204qm2 = CQ.f;
        float fC = ((GY) c7639sQ.l(c7204qm2)).C(56);
        I52 i52 = (I52) interfaceC6123mk1B.getValue();
        boolean z = i52 != null && AbstractC2894ag3.b(i52.b, str) && (str2 == null || str2.equals(i52.a));
        boolean z2 = z;
        A03.e(c7639sQ, new F52(z, i52, c0490Es, fC, iArr, c2505Yc, null), Long.valueOf(z ? i52.c : -1L));
        if (AbstractC6647oh3.g()) {
            jA = AbstractC8407vH.a();
        } else {
            C4506gi.a.a();
            jA = C4506gi.c().k;
        }
        InterfaceC3170bi1 interfaceC3170bi1C = a.c(androidx.compose.foundation.relocation.a.a(androidx.compose.ui.layout.a.e(interfaceC3170bi1, new C7320rD0(iArr, 1)), c0490Es), new G52(c2505Yc, z2, jA, ((GY) c7639sQ.l(c7204qm2)).C(18)));
        c7639sQ.r(false);
        return interfaceC3170bi1C;
    }
}
