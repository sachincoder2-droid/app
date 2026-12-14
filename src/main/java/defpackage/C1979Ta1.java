package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ta1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1979Ta1 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ ArrayList T;
    public final /* synthetic */ C3937eb1 U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1979Ta1(String str, ArrayList arrayList, C3937eb1 c3937eb1, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.S = str;
        this.T = arrayList;
        this.U = c3937eb1;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C3937eb1 c3937eb1 = this.U;
        String str = this.V;
        return new C1979Ta1(this.S, this.T, c3937eb1, str, (InterfaceC4174fU) obj).u(UG2.a);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:120:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:126:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:129:0x0205  */
    /* JADX WARN: Code duplicated, block: B:131:0x0218  */
    /* JADX WARN: Code duplicated, block: B:132:0x021f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0229  */
    /* JADX WARN: Code duplicated, block: B:137:0x022b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0245  */
    /* JADX WARN: Code duplicated, block: B:149:0x025e A[LOOP:15: B:147:0x0258->B:149:0x025e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x0274  */
    /* JADX WARN: Code duplicated, block: B:156:0x027e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0292  */
    /* JADX WARN: Code duplicated, block: B:164:0x029c  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:179:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:181:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:185:0x02de  */
    /* JADX WARN: Code duplicated, block: B:187:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:193:0x030a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0311  */
    /* JADX WARN: Code duplicated, block: B:199:0x031b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0330  */
    /* JADX WARN: Code duplicated, block: B:207:0x033a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0357  */
    /* JADX WARN: Code duplicated, block: B:223:0x0374  */
    /* JADX WARN: Code duplicated, block: B:226:0x037a  */
    /* JADX WARN: Code duplicated, block: B:229:0x0384  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:256:0x0401  */
    /* JADX WARN: Code duplicated, block: B:262:0x0418  */
    /* JADX WARN: Code duplicated, block: B:264:0x0424  */
    /* JADX WARN: Code duplicated, block: B:272:0x0443  */
    /* JADX WARN: Code duplicated, block: B:280:0x046d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0472  */
    /* JADX WARN: Code duplicated, block: B:284:0x047d  */
    /* JADX WARN: Code duplicated, block: B:298:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:299:0x04aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:301:0x04af  */
    /* JADX WARN: Code duplicated, block: B:333:0x02cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:? A[LOOP:6: B:197:0x0315->B:335:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0334 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[LOOP:8: B:213:0x0351->B:345:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x04a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0390 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x0434 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0377 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0498 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x037e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x0460 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x0477 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x03af A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x01ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:? A[LOOP:16: B:154:0x0278->B:403:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:? A[LOOP:17: B:162:0x0296->B:408:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:? A[LOOP:18: B:127:0x01ff->B:414:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x023c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        boolean z;
        FU0 fu0;
        C0888In1 c0888In1;
        List list;
        Iterator it;
        String str;
        boolean z2;
        EnumC1096Kn1 enumC1096Kn1G;
        EnumC1096Kn1 enumC1096Kn1;
        int i;
        int iL;
        boolean zX;
        boolean z3;
        ArrayList arrayList;
        Iterator it2;
        Iterator it3;
        String str2;
        List list2;
        Iterator it4;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        C0888In1 c0888In2;
        String string;
        String lowerCase;
        ArrayList arrayListH;
        Iterator it5;
        String str4;
        boolean z7;
        String str5;
        ArrayList arrayListH2;
        ArrayList arrayList2;
        Iterator it6;
        String str6;
        Iterator it7;
        String str7;
        String str8;
        ArrayList arrayList3;
        List listC;
        Iterator it8;
        int i2;
        boolean z8;
        int i3;
        String str9;
        Iterator it9;
        String str10;
        List list3;
        Iterator it10;
        String str11;
        boolean z9;
        Iterator it11;
        String str12;
        char c;
        int i4;
        char cCharAt;
        C0784Hn1 c0784Hn1;
        boolean z10 = true;
        Gg3.i(obj);
        String strD = UH0.d(UH0.a, 0L, 3);
        if (strD == null) {
            return null;
        }
        FU0 fu1 = C1200Ln1.a;
        String str13 = this.S;
        ArrayList arrayList4 = this.T;
        String strS = C0675Gm0.S(3, 0L);
        String str14 = this.U.M.f;
        String str15 = this.V;
        C9238yN2 c9238yN2 = C9238yN2.a;
        if (C9238yN2.F() && C9238yN2.y()) {
            C8166uN2 c8166uN2L = C9238yN2.l();
            if (c8166uN2L.d && AbstractC2894ag3.b(c8166uN2L.b, "boss") && c8166uN2L.e == 1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        C6405no c6405no = C1799Rh1.a0;
        boolean z11 = c6405no != null && c6405no.a();
        if (!C1200Ln1.c(str13, str15)) {
            return new C0784Hn1("not-held", 1, "not-held");
        }
        C0992Jn1 c0992Jn1F = C1200Ln1.f(strD, str14);
        if (c0992Jn1F.a != 3) {
            String str16 = c0992Jn1F.b;
            return new C0784Hn1(str16, 2, str16);
        }
        if (z) {
            str12 = "owner";
        } else {
            boolean zIsEmpty = arrayList4.isEmpty();
            Set set = C1200Ln1.h;
            if (zIsEmpty) {
                fu0 = C1200Ln1.a;
                c0888In1 = (C0888In1) fu0.get(str13);
                if (c0888In1 == null) {
                    z6 = false;
                } else {
                    list = c0888In1.c;
                    if (!(list instanceof Collection) && list.isEmpty()) {
                        z3 = false;
                        break;
                    }
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z3 = false;
                            break;
                        }
                        str = (String) it.next();
                        z2 = false;
                        enumC1096Kn1G = C1200Ln1.g(str.charAt(0));
                        enumC1096Kn1 = EnumC1096Kn1.R;
                        if (enumC1096Kn1G != enumC1096Kn1) {
                            zX = AbstractC5868ln2.x(strD, str, false);
                        } else {
                            i = 0;
                            while (true) {
                                iL = AbstractC5868ln2.L(strD, str, i, z2, 4);
                                if (iL < 0) {
                                    zX = false;
                                    break;
                                }
                                if (iL != 0 || C1200Ln1.g(strD.charAt(iL - 1)) != enumC1096Kn1) {
                                    zX = true;
                                    break;
                                }
                                i = iL + 1;
                                z2 = false;
                            }
                        }
                        if (zX) {
                            z3 = true;
                            break;
                        }
                    }
                    if (!z3) {
                        ArrayList arrayListD = C1200Ln1.d(strD);
                        arrayList = new ArrayList(AbstractC7088qM.r(arrayListD, 10));
                        it2 = arrayListD.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(C1200Ln1.b((String) it2.next()));
                        }
                        if (!arrayList.isEmpty()) {
                            it3 = arrayList.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    str2 = (String) it3.next();
                                    list2 = c0888In1.b;
                                    if (!(list2 instanceof Collection) && list2.isEmpty()) {
                                        z5 = false;
                                        break;
                                        break;
                                    }
                                    it4 = list2.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            z5 = false;
                                            break;
                                        }
                                        str3 = (String) it4.next();
                                        if (!AbstractC2894ag3.b(str2, str3) || (str3.length() >= 4 && AbstractC8011tn2.u(str2, str3, false))) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (z4) {
                                            z5 = true;
                                            break;
                                        }
                                    }
                                    if (z5) {
                                    }
                                }
                            }
                        }
                        z6 = false;
                    }
                    z6 = true;
                }
                if (z6) {
                    str12 = "words";
                } else {
                    c0888In2 = (C0888In1) fu0.get(str13);
                    if (c0888In2 != null) {
                        if (strS != null) {
                            string = AbstractC5868ln2.s0(strS).toString();
                        } else {
                            string = null;
                        }
                        if (string == null) {
                            string = "";
                        }
                        if (string.length() == 0) {
                            z7 = false;
                            str4 = null;
                        } else {
                            Map map = AbstractC6392nk2.a;
                            lowerCase = AbstractC6392nk2.i(AbstractC5868ln2.q0(320, string)).toLowerCase(Locale.ROOT);
                            arrayListH = C1200Ln1.h(lowerCase);
                            if (AbstractC5868ln2.K(lowerCase, '?', 0, false, 6) < 0) {
                                if (!arrayListH.isEmpty()) {
                                    it11 = arrayListH.iterator();
                                    while (true) {
                                        if (it11.hasNext()) {
                                            if (C1200Ln1.c.contains((String) it11.next())) {
                                            }
                                        }
                                    }
                                }
                                z7 = false;
                                str4 = null;
                            }
                            if (arrayListH.isEmpty()) {
                                it5 = arrayList4.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        str5 = (String) it5.next();
                                        if (!AbstractC8011tn2.o(str5)) {
                                            arrayListH2 = C1200Ln1.h(AbstractC6392nk2.i(str5).toLowerCase(Locale.ROOT));
                                            if (str5.length() <= 40) {
                                                arrayList2 = new ArrayList();
                                                for (Object obj2 : arrayListH2) {
                                                    str8 = (String) obj2;
                                                    if (Character.isDigit(str8.charAt(0))) {
                                                        if (str8.length() >= 4) {
                                                            arrayList2.add(obj2);
                                                        }
                                                    } else if (str8.length() < 3 && !C1200Ln1.d.contains(str8) && !C1200Ln1.f.contains(str8) && !set.contains(str8)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                                if (arrayList2.isEmpty()) {
                                                    continue;
                                                } else {
                                                    it6 = arrayList2.iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            str6 = (String) it6.next();
                                                            if (arrayListH.isEmpty()) {
                                                                it7 = arrayListH.iterator();
                                                                while (true) {
                                                                    if (it7.hasNext()) {
                                                                        str7 = (String) it7.next();
                                                                        if (!AbstractC2894ag3.b(str7, str6) || (str6.length() >= 4 && AbstractC8011tn2.u(str7, str6, false))) {
                                                                            z7 = true;
                                                                            str4 = null;
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else {
                                                arrayList3 = new ArrayList();
                                                for (Object obj3 : arrayListH2) {
                                                    str9 = (String) obj3;
                                                    if (str9.length() >= 4 && !Character.isDigit(str9.charAt(0))) {
                                                        arrayList3.add(obj3);
                                                    }
                                                }
                                                listC = AbstractC6552oM.C(arrayList3);
                                                if (listC.isEmpty()) {
                                                    i2 = 0;
                                                    i3 = 4;
                                                    z8 = true;
                                                    str4 = null;
                                                } else {
                                                    it8 = listC.iterator();
                                                    i2 = 0;
                                                    while (it8.hasNext()) {
                                                        if (!arrayListH.contains((String) it8.next()) && (i2 = i2 + 1) < 0) {
                                                            AbstractC6820pM.p();
                                                            throw null;
                                                        }
                                                    }
                                                    z8 = true;
                                                    str4 = null;
                                                    i3 = 4;
                                                }
                                                if (i2 >= i3 && i2 * 2 >= listC.size()) {
                                                    z7 = z8;
                                                }
                                            }
                                        }
                                    } else {
                                        str4 = null;
                                        z7 = false;
                                    }
                                }
                            } else {
                                it9 = arrayListH.iterator();
                                while (true) {
                                    if (it9.hasNext()) {
                                        str10 = (String) it9.next();
                                        list3 = c0888In2.a;
                                        if ((list3 instanceof Collection) || !list3.isEmpty()) {
                                            it10 = list3.iterator();
                                            while (true) {
                                                if (it10.hasNext()) {
                                                    str11 = (String) it10.next();
                                                    if (!AbstractC2894ag3.b(str10, str11) || (str11.length() >= 4 && AbstractC8011tn2.u(str10, str11, false))) {
                                                        z9 = true;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                    if (z9) {
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else {
                                        it5 = arrayList4.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                str5 = (String) it5.next();
                                                if (!AbstractC8011tn2.o(str5)) {
                                                    arrayListH2 = C1200Ln1.h(AbstractC6392nk2.i(str5).toLowerCase(Locale.ROOT));
                                                    if (str5.length() <= 40) {
                                                        arrayList2 = new ArrayList();
                                                        while (r3.hasNext()) {
                                                            str8 = (String) obj2;
                                                            if (Character.isDigit(str8.charAt(0))) {
                                                                if (str8.length() >= 4) {
                                                                    arrayList2.add(obj2);
                                                                }
                                                            } else if (str8.length() < 3) {
                                                            }
                                                        }
                                                        if (arrayList2.isEmpty()) {
                                                            continue;
                                                        } else {
                                                            it6 = arrayList2.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    str6 = (String) it6.next();
                                                                    if (arrayListH.isEmpty()) {
                                                                        it7 = arrayListH.iterator();
                                                                        while (true) {
                                                                            if (it7.hasNext()) {
                                                                                str7 = (String) it7.next();
                                                                                if (!AbstractC2894ag3.b(str7, str6)) {
                                                                                }
                                                                            } else {
                                                                                continue;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        arrayList3 = new ArrayList();
                                                        while (r3.hasNext()) {
                                                            str9 = (String) obj3;
                                                            if (str9.length() >= 4) {
                                                                arrayList3.add(obj3);
                                                            }
                                                        }
                                                        listC = AbstractC6552oM.C(arrayList3);
                                                        if (listC.isEmpty()) {
                                                            i2 = 0;
                                                            i3 = 4;
                                                            z8 = true;
                                                            str4 = null;
                                                        } else {
                                                            it8 = listC.iterator();
                                                            i2 = 0;
                                                            while (it8.hasNext()) {
                                                                if (!arrayListH.contains((String) it8.next())) {
                                                                }
                                                            }
                                                            z8 = true;
                                                            str4 = null;
                                                            i3 = 4;
                                                        }
                                                        if (i2 >= i3) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else {
                                                str4 = null;
                                                z7 = false;
                                            }
                                        }
                                    }
                                    z7 = true;
                                    str4 = null;
                                }
                            }
                        }
                    } else {
                        z7 = false;
                        str4 = null;
                    }
                    if (z7) {
                        str12 = "asked";
                    } else if (z11) {
                        str12 = "habit";
                    } else {
                        str12 = str4;
                    }
                }
            } else {
                ArrayList arrayListD2 = C1200Ln1.d(strD);
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(arrayListD2, 10));
                Iterator it12 = arrayListD2.iterator();
                while (it12.hasNext()) {
                    arrayList5.add(C1200Ln1.b((String) it12.next()));
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj4 : arrayList5) {
                    String str17 = (String) obj4;
                    if (str17.length() >= 3 && !C1200Ln1.g.contains(str17) && !set.contains(str17)) {
                        arrayList6.add(obj4);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                StringBuilder sb = new StringBuilder();
                int i5 = 0;
                while (true) {
                    c = '0';
                    if (i5 >= strD.length()) {
                        break;
                    }
                    char cCharAt2 = strD.charAt(i5);
                    if ('0' <= cCharAt2 && cCharAt2 < ':') {
                        sb.append(cCharAt2);
                    } else if ((cCharAt2 != ' ' || sb.length() <= 0 || (i4 = i5 + 1) >= strD.length() || '0' > (cCharAt = strD.charAt(i4)) || cCharAt >= ':') && sb.length() > 0) {
                        AbstractC3708dj.q(sb, arrayList7, 0);
                    }
                    i5++;
                }
                if (sb.length() > 0) {
                    arrayList7.add(sb.toString());
                }
                Iterator it13 = arrayList4.iterator();
                while (true) {
                    if (it13.hasNext()) {
                        String str18 = (String) it13.next();
                        if (!AbstractC8011tn2.o(str18) && str18.length() <= 40) {
                            if (arrayList7.isEmpty() ^ z10) {
                                StringBuilder sb2 = new StringBuilder();
                                int length = str18.length();
                                int i6 = 0;
                                while (i6 < length) {
                                    char cCharAt3 = str18.charAt(i6);
                                    if (c <= cCharAt3 && cCharAt3 < ':') {
                                        sb2.append(cCharAt3);
                                    }
                                    i6++;
                                    c = '0';
                                }
                                String string2 = sb2.toString();
                                int i7 = 4;
                                if (string2.length() >= 4 && !arrayList7.isEmpty()) {
                                    Iterator it14 = arrayList7.iterator();
                                    while (true) {
                                        if (it14.hasNext()) {
                                            String str19 = (String) it14.next();
                                            if (str19.length() < i7 || (!AbstractC5868ln2.x(string2, str19, false) && !AbstractC5868ln2.x(str19, string2, false))) {
                                                i7 = 4;
                                            }
                                        } else {
                                            if (!arrayList6.isEmpty()) {
                                            }
                                            z10 = true;
                                            c = '0';
                                        }
                                    }
                                } else if ((!arrayList6.isEmpty()) || !AbstractC6392nk2.h(str18, arrayList6)) {
                                    z10 = true;
                                    c = '0';
                                }
                            } else {
                                if (!arrayList6.isEmpty()) {
                                }
                                z10 = true;
                                c = '0';
                            }
                            str12 = "named";
                        }
                    } else {
                        fu0 = C1200Ln1.a;
                        c0888In1 = (C0888In1) fu0.get(str13);
                        if (c0888In1 == null) {
                            z6 = false;
                        } else {
                            list = c0888In1.c;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    str = (String) it.next();
                                    z2 = false;
                                    enumC1096Kn1G = C1200Ln1.g(str.charAt(0));
                                    enumC1096Kn1 = EnumC1096Kn1.R;
                                    if (enumC1096Kn1G != enumC1096Kn1) {
                                        zX = AbstractC5868ln2.x(strD, str, false);
                                    } else {
                                        i = 0;
                                        while (true) {
                                            iL = AbstractC5868ln2.L(strD, str, i, z2, 4);
                                            if (iL < 0) {
                                                if (iL != 0) {
                                                }
                                                zX = true;
                                                break;
                                                break;
                                            }
                                            zX = false;
                                            break;
                                            break;
                                            i = iL + 1;
                                            z2 = false;
                                        }
                                    }
                                    if (zX) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    str = (String) it.next();
                                    z2 = false;
                                    enumC1096Kn1G = C1200Ln1.g(str.charAt(0));
                                    enumC1096Kn1 = EnumC1096Kn1.R;
                                    if (enumC1096Kn1G != enumC1096Kn1) {
                                        zX = AbstractC5868ln2.x(strD, str, false);
                                    } else {
                                        i = 0;
                                        while (true) {
                                            iL = AbstractC5868ln2.L(strD, str, i, z2, 4);
                                            if (iL < 0) {
                                                if (iL != 0) {
                                                }
                                                zX = true;
                                                break;
                                                break;
                                            }
                                            zX = false;
                                            break;
                                            break;
                                            i = iL + 1;
                                            z2 = false;
                                        }
                                    }
                                    if (zX) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            if (!z3) {
                                ArrayList arrayListD3 = C1200Ln1.d(strD);
                                arrayList = new ArrayList(AbstractC7088qM.r(arrayListD3, 10));
                                it2 = arrayListD3.iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(C1200Ln1.b((String) it2.next()));
                                }
                                if (!arrayList.isEmpty()) {
                                    it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            str2 = (String) it3.next();
                                            list2 = c0888In1.b;
                                            if (!(list2 instanceof Collection)) {
                                                it4 = list2.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        z5 = false;
                                                        break;
                                                        break;
                                                    }
                                                    str3 = (String) it4.next();
                                                    if (AbstractC2894ag3.b(str2, str3)) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = true;
                                                    }
                                                    if (z4) {
                                                        z5 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                it4 = list2.iterator();
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        z5 = false;
                                                        break;
                                                        break;
                                                    }
                                                    str3 = (String) it4.next();
                                                    if (AbstractC2894ag3.b(str2, str3)) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = true;
                                                    }
                                                    if (z4) {
                                                        z5 = true;
                                                        break;
                                                        break;
                                                    }
                                                }
                                            }
                                            if (z5) {
                                            }
                                        }
                                    }
                                }
                                z6 = false;
                            }
                            z6 = true;
                        }
                        if (z6) {
                            str12 = "words";
                        } else {
                            c0888In2 = (C0888In1) fu0.get(str13);
                            if (c0888In2 != null) {
                                if (strS != null) {
                                    string = AbstractC5868ln2.s0(strS).toString();
                                } else {
                                    string = null;
                                }
                                if (string == null) {
                                    string = "";
                                }
                                if (string.length() == 0) {
                                    z7 = false;
                                    str4 = null;
                                } else {
                                    Map map2 = AbstractC6392nk2.a;
                                    lowerCase = AbstractC6392nk2.i(AbstractC5868ln2.q0(320, string)).toLowerCase(Locale.ROOT);
                                    arrayListH = C1200Ln1.h(lowerCase);
                                    if (AbstractC5868ln2.K(lowerCase, '?', 0, false, 6) < 0) {
                                        if (!arrayListH.isEmpty()) {
                                            it11 = arrayListH.iterator();
                                            while (true) {
                                                if (it11.hasNext()) {
                                                    if (C1200Ln1.c.contains((String) it11.next())) {
                                                    }
                                                }
                                            }
                                        }
                                        z7 = false;
                                        str4 = null;
                                    }
                                    if (arrayListH.isEmpty()) {
                                        it5 = arrayList4.iterator();
                                        while (true) {
                                            if (it5.hasNext()) {
                                                str5 = (String) it5.next();
                                                if (!AbstractC8011tn2.o(str5)) {
                                                    arrayListH2 = C1200Ln1.h(AbstractC6392nk2.i(str5).toLowerCase(Locale.ROOT));
                                                    if (str5.length() <= 40) {
                                                        arrayList2 = new ArrayList();
                                                        while (r3.hasNext()) {
                                                            str8 = (String) obj2;
                                                            if (Character.isDigit(str8.charAt(0))) {
                                                                if (str8.length() >= 4) {
                                                                    arrayList2.add(obj2);
                                                                }
                                                            } else if (str8.length() < 3) {
                                                            }
                                                        }
                                                        if (arrayList2.isEmpty()) {
                                                            continue;
                                                        } else {
                                                            it6 = arrayList2.iterator();
                                                            while (true) {
                                                                if (it6.hasNext()) {
                                                                    str6 = (String) it6.next();
                                                                    if (arrayListH.isEmpty()) {
                                                                        it7 = arrayListH.iterator();
                                                                        while (true) {
                                                                            if (it7.hasNext()) {
                                                                                str7 = (String) it7.next();
                                                                                if (!AbstractC2894ag3.b(str7, str6)) {
                                                                                }
                                                                                z7 = true;
                                                                                str4 = null;
                                                                            } else {
                                                                                continue;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        arrayList3 = new ArrayList();
                                                        while (r3.hasNext()) {
                                                            str9 = (String) obj3;
                                                            if (str9.length() >= 4) {
                                                                arrayList3.add(obj3);
                                                            }
                                                        }
                                                        listC = AbstractC6552oM.C(arrayList3);
                                                        if (listC.isEmpty()) {
                                                            i2 = 0;
                                                            i3 = 4;
                                                            z8 = true;
                                                            str4 = null;
                                                        } else {
                                                            it8 = listC.iterator();
                                                            i2 = 0;
                                                            while (it8.hasNext()) {
                                                                if (!arrayListH.contains((String) it8.next())) {
                                                                }
                                                            }
                                                            z8 = true;
                                                            str4 = null;
                                                            i3 = 4;
                                                        }
                                                        if (i2 >= i3) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                            } else {
                                                str4 = null;
                                                z7 = false;
                                            }
                                        }
                                    } else {
                                        it9 = arrayListH.iterator();
                                        while (true) {
                                            if (it9.hasNext()) {
                                                str10 = (String) it9.next();
                                                list3 = c0888In2.a;
                                                if (list3 instanceof Collection) {
                                                }
                                                it10 = list3.iterator();
                                                while (true) {
                                                    if (it10.hasNext()) {
                                                        str11 = (String) it10.next();
                                                        if (AbstractC2894ag3.b(str10, str11)) {
                                                            z9 = true;
                                                        } else {
                                                            z9 = true;
                                                        }
                                                        if (z9) {
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            } else {
                                                it5 = arrayList4.iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        str5 = (String) it5.next();
                                                        if (!AbstractC8011tn2.o(str5)) {
                                                            arrayListH2 = C1200Ln1.h(AbstractC6392nk2.i(str5).toLowerCase(Locale.ROOT));
                                                            if (str5.length() <= 40) {
                                                                arrayList2 = new ArrayList();
                                                                while (r3.hasNext()) {
                                                                    str8 = (String) obj2;
                                                                    if (Character.isDigit(str8.charAt(0))) {
                                                                        if (str8.length() >= 4) {
                                                                            arrayList2.add(obj2);
                                                                        }
                                                                    } else if (str8.length() < 3) {
                                                                    }
                                                                }
                                                                if (arrayList2.isEmpty()) {
                                                                    continue;
                                                                } else {
                                                                    it6 = arrayList2.iterator();
                                                                    while (true) {
                                                                        if (it6.hasNext()) {
                                                                            str6 = (String) it6.next();
                                                                            if (arrayListH.isEmpty()) {
                                                                                it7 = arrayListH.iterator();
                                                                                while (true) {
                                                                                    if (it7.hasNext()) {
                                                                                        str7 = (String) it7.next();
                                                                                        if (!AbstractC2894ag3.b(str7, str6)) {
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                arrayList3 = new ArrayList();
                                                                while (r3.hasNext()) {
                                                                    str9 = (String) obj3;
                                                                    if (str9.length() >= 4) {
                                                                        arrayList3.add(obj3);
                                                                    }
                                                                }
                                                                listC = AbstractC6552oM.C(arrayList3);
                                                                if (listC.isEmpty()) {
                                                                    i2 = 0;
                                                                    i3 = 4;
                                                                    z8 = true;
                                                                    str4 = null;
                                                                } else {
                                                                    it8 = listC.iterator();
                                                                    i2 = 0;
                                                                    while (it8.hasNext()) {
                                                                        if (!arrayListH.contains((String) it8.next())) {
                                                                        }
                                                                    }
                                                                    z8 = true;
                                                                    str4 = null;
                                                                    i3 = 4;
                                                                }
                                                                if (i2 >= i3) {
                                                                    continue;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        str4 = null;
                                                        z7 = false;
                                                    }
                                                }
                                            }
                                            z7 = true;
                                            str4 = null;
                                        }
                                    }
                                }
                            } else {
                                z7 = false;
                                str4 = null;
                            }
                            if (z7) {
                                str12 = "asked";
                            } else if (z11) {
                                str12 = "habit";
                            } else {
                                str12 = str4;
                            }
                        }
                    }
                }
            }
        }
        if (str12 != null) {
            c0784Hn1 = new C0784Hn1(str12, 3, c0992Jn1F.b);
        } else {
            String str20 = c0992Jn1F.b;
            c0784Hn1 = new C0784Hn1(str20, 4, str20);
        }
        return c0784Hn1;
    }
}
