package defpackage;

import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class J41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ C0835Ia0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J41(MayaForegroundService mayaForegroundService, C0835Ia0 c0835Ia0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = c0835Ia0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((J41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new J41(this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:101:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:106:0x0203  */
    /* JADX WARN: Code duplicated, block: B:108:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x0224  */
    /* JADX WARN: Code duplicated, block: B:113:0x022d  */
    /* JADX WARN: Code duplicated, block: B:116:0x00c4 A[EDGE_INSN: B:116:0x00c4->B:50:0x00c4 BREAK  A[LOOP:0: B:32:0x008f->B:49:0x00bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:70:0x0119 A[PHI: r7
  0x0119: PHI (r7v8 KR2) = (r7v7 KR2), (r7v24 KR2) binds: [B:66:0x010c, B:68:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:74:0x012c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0139  */
    /* JADX WARN: Code duplicated, block: B:82:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x0157  */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:86:0x017a  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:91:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x01d9  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        List list;
        ArrayList arrayList;
        Iterator it;
        String str;
        Iterator it2;
        Object next;
        KR2 kr2;
        C1639Pt1 c1639Pt1;
        boolean z;
        boolean z2;
        String strI2;
        MayaForegroundService mayaForegroundService;
        String string;
        String strE;
        String str2;
        boolean zB;
        String str3;
        KR2 kr3;
        C3134bb0 c3134bb0;
        String str4;
        String str5;
        String str6;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.T;
        UG2 ug2 = UG2.a;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i == 2) {
                    Gg3.i(obj);
                    list = (List) obj;
                    if (list == null) {
                        return ug2;
                    }
                    this.V.a.edit().putLong("open_greet_at", System.currentTimeMillis()).apply();
                    arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                    it = list.iterator();
                    while (true) {
                        str = null;
                        if (it.hasNext()) {
                            break;
                        }
                        C3401cb0 c3401cb0 = ((P90) it.next()).b;
                        EnumC2866ab0 enumC2866ab0 = c3401cb0.a;
                        c3134bb0 = c3401cb0.b;
                        if (c3134bb0 != null) {
                            str4 = c3134bb0.a;
                        } else {
                            str4 = null;
                        }
                        if (c3134bb0 != null) {
                            str5 = c3134bb0.b;
                        } else {
                            str5 = null;
                        }
                        str6 = "";
                        if (str5 == null) {
                            str5 = "";
                        }
                        str = c3134bb0 != null ? c3134bb0.c : null;
                        if (str == null) {
                            str6 = str;
                        }
                        arrayList.add(new KR2(enumC2866ab0, str4, str5, str6));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        kr3 = (KR2) obj2;
                        if (kr3.a != EnumC2866ab0.O && (!AbstractC8011tn2.o(kr3.c))) {
                            arrayList2.add(obj2);
                        }
                    }
                    it2 = arrayList2.iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!AbstractC2894ag3.b(((KR2) next).d, "boss"));
                    kr2 = (KR2) next;
                    if (kr2 == null || (kr2 = (KR2) AbstractC6552oM.K(arrayList2)) != null) {
                        c1639Pt1 = new C1639Pt1(kr2.c, kr2.d);
                    } else {
                        c1639Pt1 = null;
                    }
                    File file = AbstractC3806e6.a;
                    int size = list.size();
                    if (c1639Pt1 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c1639Pt1 == null && AbstractC2894ag3.b(c1639Pt1.b, "boss")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb = new StringBuilder("GREET glance n=");
                    sb.append(size);
                    sb.append(" named=");
                    sb.append(z);
                    sb.append(" owner=");
                    AbstractC8442vP2.j(sb, z2);
                    if (c1639Pt1 == null) {
                        return ug2;
                    }
                    if (AbstractC2894ag3.b(c1639Pt1.b, "boss")) {
                        MayaForegroundService mayaForegroundService2 = this.U;
                        C5911ly1[] c5911ly1Arr = {new C5911ly1("name", c1639Pt1.a)};
                        GD0 gd0 = MayaForegroundService.T5;
                        mayaForegroundService2.getClass();
                        strI2 = MayaForegroundService.I2("serviceOpenGreetOwner", c5911ly1Arr);
                    } else {
                        MayaForegroundService mayaForegroundService3 = this.U;
                        C5911ly1[] c5911ly1Arr2 = {new C5911ly1("name", c1639Pt1.a), new C5911ly1("role", K73.h(c1639Pt1.b))};
                        GD0 gd1 = MayaForegroundService.T5;
                        mayaForegroundService3.getClass();
                        strI2 = MayaForegroundService.I2("serviceOpenGreetPerson", c5911ly1Arr2);
                    }
                    if (strI2 == null) {
                        zB = AbstractC2894ag3.b(c1639Pt1.b, "boss");
                        str3 = c1639Pt1.a;
                        if (zB) {
                            strI2 = AbstractC6079mb1.f("[SYSTEM EVENT — Boss ne nahi bheja] Boss ne abhi app kholi aur front camera ne unka chehra pehchana (", str3, "). Naam se pyaar se welcome karo — 'Arre ", str3, ", aa gaye!' jaisi ek chhoti line. Tool mat chalao, sirf bolo, fir sun-ne lago.");
                        } else {
                            strI2 = AbstractC6079mb1.f("[SYSTEM EVENT — Boss ne nahi bheja] App Boss ne nahi, unke saved ", K73.h(c1639Pt1.b), " ", str3, " ne kholi hai (chehra pehchana). Unhe naam se ek chhoti si hello bolo; Boss ki private baatein, yaadein ya romantic andaaz mat kholo. Tool mat chalao, sirf bolo.");
                        }
                    }
                    mayaForegroundService = this.U;
                    if (mayaForegroundService.P != null) {
                        this.S = strI2;
                        this.T = 3;
                        if (mayaForegroundService.B1(6000L, this) == xu) {
                            return xu;
                        }
                        str2 = strI2;
                    } else if (this.V.a.getBoolean("hello_talk", true) || this.U.K3()) {
                        P70 p70M2 = this.U.m2();
                        string = AbstractC5868ln2.s0(c1639Pt1.a).toString();
                        if (string.length() > 0 && !AbstractC5868ln2.x(string, "maya", true)) {
                            str = string;
                        }
                        if (str != null) {
                            strE = AbstractC6079mb1.e("Arre ", str, ", aa gaye!");
                        } else {
                            strE = "Arre, aa gaye!";
                        }
                        p70M2.e(strE);
                    } else {
                        this.U.b3 = strI2;
                        MayaForegroundService.G3(this.U, false, false, 3);
                    }
                    return ug2;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = this.S;
                Gg3.i(obj);
            }
            c3937eb1 = this.U.P;
            if (c3937eb1 != null) {
                C3937eb1.z0(c3937eb1, str2, false, false, 6);
            }
            return ug2;
        }
        Gg3.i(obj);
        this.T = 1;
        if (R03.b(1200L, this) == xu) {
            return xu;
        }
        C7324rE0 c7324rE0 = MainActivity.n0;
        if (MainActivity.o0 && AbstractC2894ag3.b(MainActivity.r0, "home")) {
            MayaForegroundService mayaForegroundService4 = this.U;
            GD0 gd2 = MayaForegroundService.T5;
            if (!mayaForegroundService4.n2() && !this.U.W4) {
                MayaForegroundService mayaForegroundService5 = this.U;
                this.T = 2;
                obj = MayaForegroundService.k0(mayaForegroundService5, this);
                if (obj == xu) {
                    return xu;
                }
                list = (List) obj;
                if (list == null) {
                    return ug2;
                }
                this.V.a.edit().putLong("open_greet_at", System.currentTimeMillis()).apply();
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (true) {
                    str = null;
                    if (it.hasNext()) {
                        break;
                        break;
                    }
                    C3401cb0 c3401cb1 = ((P90) it.next()).b;
                    EnumC2866ab0 enumC2866ab1 = c3401cb1.a;
                    c3134bb0 = c3401cb1.b;
                    if (c3134bb0 != null) {
                        str4 = c3134bb0.a;
                    } else {
                        str4 = null;
                    }
                    if (c3134bb0 != null) {
                        str5 = c3134bb0.b;
                    } else {
                        str5 = null;
                    }
                    str6 = "";
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (c3134bb0 != null) {
                    }
                    if (str == null) {
                        str6 = str;
                    }
                    arrayList.add(new KR2(enumC2866ab1, str4, str5, str6));
                }
                ArrayList arrayList3 = new ArrayList();
                while (r1.hasNext()) {
                    kr3 = (KR2) obj2;
                    if (kr3.a != EnumC2866ab0.O) {
                    }
                }
                it2 = arrayList3.iterator();
                do {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!AbstractC2894ag3.b(((KR2) next).d, "boss"));
                kr2 = (KR2) next;
                if (kr2 == null) {
                    c1639Pt1 = new C1639Pt1(kr2.c, kr2.d);
                } else {
                    c1639Pt1 = new C1639Pt1(kr2.c, kr2.d);
                }
                File file2 = AbstractC3806e6.a;
                int size2 = list.size();
                if (c1639Pt1 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (c1639Pt1 == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                StringBuilder sb2 = new StringBuilder("GREET glance n=");
                sb2.append(size2);
                sb2.append(" named=");
                sb2.append(z);
                sb2.append(" owner=");
                AbstractC8442vP2.j(sb2, z2);
                if (c1639Pt1 == null) {
                    return ug2;
                }
                if (AbstractC2894ag3.b(c1639Pt1.b, "boss")) {
                    MayaForegroundService mayaForegroundService6 = this.U;
                    C5911ly1[] c5911ly1Arr3 = {new C5911ly1("name", c1639Pt1.a)};
                    GD0 gd3 = MayaForegroundService.T5;
                    mayaForegroundService6.getClass();
                    strI2 = MayaForegroundService.I2("serviceOpenGreetOwner", c5911ly1Arr3);
                } else {
                    MayaForegroundService mayaForegroundService7 = this.U;
                    C5911ly1[] c5911ly1Arr4 = {new C5911ly1("name", c1639Pt1.a), new C5911ly1("role", K73.h(c1639Pt1.b))};
                    GD0 gd4 = MayaForegroundService.T5;
                    mayaForegroundService7.getClass();
                    strI2 = MayaForegroundService.I2("serviceOpenGreetPerson", c5911ly1Arr4);
                }
                if (strI2 == null) {
                    zB = AbstractC2894ag3.b(c1639Pt1.b, "boss");
                    str3 = c1639Pt1.a;
                    if (zB) {
                        strI2 = AbstractC6079mb1.f("[SYSTEM EVENT — Boss ne nahi bheja] Boss ne abhi app kholi aur front camera ne unka chehra pehchana (", str3, "). Naam se pyaar se welcome karo — 'Arre ", str3, ", aa gaye!' jaisi ek chhoti line. Tool mat chalao, sirf bolo, fir sun-ne lago.");
                    } else {
                        strI2 = AbstractC6079mb1.f("[SYSTEM EVENT — Boss ne nahi bheja] App Boss ne nahi, unke saved ", K73.h(c1639Pt1.b), " ", str3, " ne kholi hai (chehra pehchana). Unhe naam se ek chhoti si hello bolo; Boss ki private baatein, yaadein ya romantic andaaz mat kholo. Tool mat chalao, sirf bolo.");
                    }
                }
                mayaForegroundService = this.U;
                if (mayaForegroundService.P != null) {
                    this.S = strI2;
                    this.T = 3;
                    if (mayaForegroundService.B1(6000L, this) == xu) {
                        return xu;
                    }
                    str2 = strI2;
                    c3937eb1 = this.U.P;
                    if (c3937eb1 != null) {
                        C3937eb1.z0(c3937eb1, str2, false, false, 6);
                    }
                } else if (this.V.a.getBoolean("hello_talk", true)) {
                    P70 p70M3 = this.U.m2();
                    string = AbstractC5868ln2.s0(c1639Pt1.a).toString();
                    if (string.length() > 0) {
                        str = string;
                    }
                    if (str != null) {
                        strE = AbstractC6079mb1.e("Arre ", str, ", aa gaye!");
                    } else {
                        strE = "Arre, aa gaye!";
                    }
                    p70M3.e(strE);
                } else {
                    P70 p70M4 = this.U.m2();
                    string = AbstractC5868ln2.s0(c1639Pt1.a).toString();
                    if (string.length() > 0) {
                        str = string;
                    }
                    if (str != null) {
                        strE = AbstractC6079mb1.e("Arre ", str, ", aa gaye!");
                    } else {
                        strE = "Arre, aa gaye!";
                    }
                    p70M4.e(strE);
                }
            }
        }
        return ug2;
    }
}
