package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: y03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9137y03 {
    public static final HY a = new HY(1.0f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:74:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void a(long j, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        InterfaceC6123mk1 interfaceC6123mk1;
        int i3;
        InterfaceC6123mk1 interfaceC6123mk2;
        BO1 bo1V;
        int i4 = i;
        c7639sQ.d0(-769996146);
        if ((i4 & 14) == 0) {
            i2 = (c7639sQ.f(j) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        if ((i2 & 11) != 2 || !c7639sQ.F()) {
            c7639sQ.X();
            if ((i4 & 1) != 0 && !c7639sQ.D()) {
                c7639sQ.V();
            }
            c7639sQ.s();
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(896115203);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = C4724hX1.e.f(context);
                c7639sQ.l0(objQ);
            }
            C4724hX1 c4724hX1 = (C4724hX1) objQ;
            Object objI = AbstractC9355yo2.i(896116966, c7639sQ, false);
            Object obj2 = objI;
            if (objI == obj) {
                C2628Zg2 c2628Zg2 = new C2628Zg2();
                c2628Zg2.addAll(c4724hX1.b());
                c7639sQ.l0(c2628Zg2);
                obj2 = c2628Zg2;
            }
            C2628Zg2 c2628Zg3 = (C2628Zg2) obj2;
            Object objI2 = AbstractC9355yo2.i(896119914, c7639sQ, false);
            H53 h53 = H53.Y;
            if (objI2 == obj) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(896121994, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(896124000, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            c7639sQ.r(false);
            FillElement fillElement = d.c;
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            C8427vM c8427vM = new C8427vM(C4506gi.c().f);
            c4506gi.a();
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(fillElement, C0675Gm0.d0(AbstractC6820pM.i(c8427vM, new C8427vM(C4506gi.c().s)), 0.0f, 0.0f, 14), null, 6);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            float f = 16;
            i4 = i4;
            Zg3.a(fillElement, null, new C2175Ux1(f, f, f, f), false, AbstractC8255ui.g(12), null, null, false, new M91(c2628Zg3, j, interfaceC6123mk5, c4724hX1, interfaceC6123mk3, interfaceC6123mk4), c7639sQ, 24966, 234);
            if (((Boolean) AbstractC6494o8.h(c7639sQ, true, 896201487, interfaceC6123mk5)).booleanValue()) {
                String strI = AbstractC5952m63.i(R.string.shell_rules_new_title, c7639sQ);
                c7639sQ.b0(896206832);
                Object objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = new YS0(interfaceC6123mk5, 27);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                z = false;
                b(strI, "", j, (InterfaceC0035Ai0) objQ2, new C7081qK0(c4724hX1, c2628Zg3, interfaceC6123mk5, 8), c7639sQ, ((i2 << 6) & 896) | 3120);
            } else {
                z = false;
            }
            c7639sQ.r(z);
            J91 j91 = (J91) interfaceC6123mk3.getValue();
            c7639sQ.b0(896216873);
            if (j91 != null) {
                String strI2 = AbstractC5952m63.i(R.string.shell_rules_edit_title, c7639sQ);
                c7639sQ.b0(1448163823);
                Object objQ3 = c7639sQ.Q();
                if (objQ3 == obj) {
                    interfaceC6123mk2 = interfaceC6123mk3;
                    objQ3 = new YS0(interfaceC6123mk2, 28);
                    c7639sQ.l0(objQ3);
                } else {
                    interfaceC6123mk2 = interfaceC6123mk3;
                }
                c7639sQ.r(z);
                b(strI2, j91.b, j, (InterfaceC0035Ai0) objQ3, new C5670l4((Object) c4724hX1, (Object) j91, (Object) c2628Zg3, interfaceC6123mk2, 19), c7639sQ, ((i2 << 6) & 896) | 3072);
            }
            c7639sQ.r(z);
            J91 j92 = (J91) interfaceC6123mk4.getValue();
            if (j92 != null) {
                c7639sQ.b0(1448176112);
                Object objQ4 = c7639sQ.Q();
                if (objQ4 == 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r6v4 java.lang.Object
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 737
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC9137y03.a(long, sQ, int):void");
            }

            public static final void b(String str, String str2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(584178368);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.g(str) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.g(str2) ? 32 : 16;
                }
                if ((i & 896) == 0) {
                    i2 |= c7639sQ.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i & 7168) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
                }
                if ((57344 & i) == 0) {
                    i2 |= c7639sQ.i(interfaceC0139Bi0) ? 16384 : 8192;
                }
                int i3 = i2;
                if ((i3 & 46811) == 9362 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(-87299302);
                    boolean z = (i3 & 112) == 32;
                    Object objQ = c7639sQ.Q();
                    if (z || objQ == C6300nQ.a) {
                        objQ = T03.h(str2, H53.Y);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                    c7639sQ.r(false);
                    Q93.a(interfaceC0035Ai0, ZF2.m(-289885432, c7639sQ, new CH(interfaceC6123mk1, interfaceC0139Bi0, interfaceC0035Ai0, j)), null, ZF2.m(1109068170, c7639sQ, new C5933m3(19, interfaceC0035Ai0)), null, ZF2.m(-1786945524, c7639sQ, new C2237Vn(str, 7)), ZF2.m(1060014925, c7639sQ, new S91(j, interfaceC6123mk1)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, ((i3 >> 9) & 14) | 1772592, 0, 16276);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new R91(str, str2, j, interfaceC0035Ai0, interfaceC0139Bi0, i);
                }
            }

            public static final void c(String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(707997181);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.g(str) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.f(j) ? 32 : 16;
                }
                if ((i & 896) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i2 & 731) == 146 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(a.e(AbstractC7183qh3.a(C2527Yh1.b, RW1.b(14)), false, null, null, interfaceC0035Ai0, 7), 12, 8);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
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
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    DA2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, (i2 & 14) | ((i2 << 3) & 896), 0, 65530);
                    c7639sQ.r(true);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new P91(str, j, interfaceC0035Ai0, i, 0);
                }
            }

            public static final void d(J91 j91, long j, C7081qK0 c7081qK0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
                int i2;
                c7639sQ.d0(-454556932);
                if ((i & 14) == 0) {
                    i2 = (c7639sQ.g(j91) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 112) == 0) {
                    i2 |= c7639sQ.f(j) ? 32 : 16;
                }
                if ((i & 896) == 0) {
                    i2 |= c7639sQ.i(c7081qK0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                }
                if ((i & 7168) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
                }
                if ((57344 & i) == 0) {
                    i2 |= c7639sQ.i(interfaceC0035Ai1) ? 16384 : 8192;
                }
                if ((46811 & i2) == 9362 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    float f = 14;
                    AbstractC4743hb3.a(d.d(C2527Yh1.b, 1.0f), j, 18, new C2175Ux1(f, f, f, f), ZF2.m(1511064169, c7639sQ, new Q91(j91, c7081qK0, j, interfaceC0035Ai0, interfaceC0035Ai1, 0)), c7639sQ, (i2 & 112) | 28038, 0);
                }
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new R91(j91, j, c7081qK0, interfaceC0035Ai0, interfaceC0035Ai1, i, 0);
                }
            }

            public static final int e(Cursor cursor, String str) {
                String strF;
                int columnIndex = cursor.getColumnIndex(str);
                if (columnIndex < 0) {
                    columnIndex = cursor.getColumnIndex("`" + str + '`');
                    if (columnIndex < 0) {
                        columnIndex = -1;
                    }
                }
                if (columnIndex >= 0) {
                    return columnIndex;
                }
                try {
                    strF = AbstractC0450Ei.F(cursor.getColumnNames(), null, 63);
                } catch (Exception unused) {
                    strF = "unknown";
                }
                throw new IllegalArgumentException(AbstractC1258Mc0.j("column '", str, "' does not exist. Available columns: ", strF));
            }

            /* JADX WARN: Code duplicated, block: B:112:0x0166  */
            /* JADX WARN: Code duplicated, block: B:151:0x025a  */
            /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
            /* JADX WARN: Multi-variable type inference failed */
            public static C2893ag2 f(FW1 fw1, String str) {
                Integer numB;
                String str2;
                List list;
                boolean z;
                C2624Zf2 c2624Zf2;
                int i;
                int i2;
                Integer numD;
                String str3;
                String str4;
                String str5;
                String str6;
                Object next;
                String str7;
                String strValueOf = null;
                if (!AbstractC2894ag3.b(fw1.b, "snakes") || (numB = AbstractC8784wg2.b(fw1)) == null) {
                    return null;
                }
                int iIntValue = numB.intValue();
                String strJ = fw1.j(str);
                Integer numD2 = strJ != null ? AbstractC8784wg2.d(strJ) : null;
                int iIntValue2 = 0;
                ZB0 zb0O = AbstractC9316yf3.o(0, iIntValue);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                YB0 it = zb0O.iterator();
                while (true) {
                    boolean z2 = it.Q;
                    str2 = "";
                    list = fw1.c;
                    if (!z2) {
                        break;
                    }
                    int iA = it.a();
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        LQ1 lq1 = AbstractC8784wg2.a;
                        Integer numD3 = AbstractC8784wg2.d(((C8201uW1) next).c);
                        if (numD3 != null && numD3.intValue() == iA) {
                            break;
                        }
                    }
                    C8201uW1 c8201uW1 = (C8201uW1) next;
                    if (c8201uW1 != null) {
                        str7 = c8201uW1.b;
                        if (AbstractC8011tn2.o(str7)) {
                            str7 = c8201uW1.a;
                        }
                    } else {
                        str7 = null;
                    }
                    if (str7 != null) {
                        str2 = str7;
                    }
                    arrayList.add(str2);
                }
                C2520Yf2 c2520Yf2G = AbstractC8333v03.g(iIntValue, fw1.g, AbstractC8333v03.d(fw1));
                GW1 gw1 = GW1.PLAYING;
                GW1 gw2 = fw1.h;
                boolean z3 = c2520Yf2G.d;
                C4499gg2 c4499gg2 = c2520Yf2G.a;
                if (gw2 != gw1 || numD2 == null || !z3 || c4499gg2.b()) {
                    z = false;
                } else if (c4499gg2.c != numD2.intValue() || c4499gg2.g.contains(numD2)) {
                    z = false;
                } else {
                    String str8 = fw1.e;
                    if (str8.length() != 0) {
                        LQ1 lq2 = AbstractC8784wg2.a;
                        if (!str8.equals(String.valueOf(numD2.intValue()))) {
                            z = false;
                        }
                    }
                    z = true;
                }
                int iOrdinal = gw2.ordinal();
                int i3 = 2;
                String str9 = "hundred";
                if (iOrdinal != 0) {
                    String str10 = fw1.j;
                    CW1 cw1 = fw1.o;
                    if (iOrdinal == 1) {
                        if (cw1 == null || (str5 = cw1.a) == null || (numD = AbstractC8784wg2.d(str5)) == null) {
                            numD = c4499gg2.e;
                        }
                        if (numD != null) {
                            i3 = numD.equals(numD2) ? 1 : 2;
                            if (cw1 != null && (str4 = cw1.b) != null) {
                                str9 = str4;
                            }
                            c2624Zf2 = new C2624Zf2(i3, str9, numD, false);
                        } else {
                            if (cw1 != null && (str3 = cw1.b) != null) {
                                str2 = str3;
                            } else if (str10 != null) {
                                str2 = str10;
                            }
                            c2624Zf2 = new C2624Zf2(4, str2, null, false);
                            iIntValue2 = 0;
                        }
                    } else if (iOrdinal == 2) {
                        if (cw1 != null && (str6 = cw1.b) != null) {
                            str2 = str6;
                        } else if (str10 != null) {
                            str2 = str10;
                        }
                        c2624Zf2 = new C2624Zf2(3, str2, null, false);
                    } else {
                        if (iOrdinal != 3) {
                            throw new C6288nN();
                        }
                        c2624Zf2 = null;
                    }
                    iIntValue2 = 0;
                } else {
                    Integer num = c4499gg2.e;
                    if (num == null) {
                        c2624Zf2 = null;
                    } else {
                        if (!z3) {
                            num = null;
                        }
                        if (num != null) {
                            int iIntValue3 = num.intValue();
                            if (numD2 != null && iIntValue3 == numD2.intValue()) {
                                i3 = 1;
                            }
                            c2624Zf2 = new C2624Zf2(i3, "hundred", Integer.valueOf(iIntValue3), true);
                        } else {
                            c2624Zf2 = null;
                        }
                    }
                }
                ArrayList<C8201uW1> arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (!AbstractC2894ag3.b(((C8201uW1) obj).a, str)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (C8201uW1 c8201uW2 : arrayList2) {
                    LQ1 lq3 = AbstractC8784wg2.a;
                    Integer numD4 = AbstractC8784wg2.d(c8201uW2.c);
                    if (numD4 != null) {
                        arrayList3.add(numD4);
                    }
                }
                Set setT0 = AbstractC6552oM.t0(arrayList3);
                Set set = fw1.l;
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = set.iterator();
                while (it3.hasNext()) {
                    Integer numD5 = AbstractC8784wg2.d((String) it3.next());
                    if (numD5 != null) {
                        arrayList4.add(numD5);
                    }
                }
                Set setT1 = AbstractC6552oM.t0(arrayList4);
                List list2 = c2520Yf2G.c;
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(list2, 10));
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(Boolean.valueOf(((C7397rW1) it4.next()).e));
                }
                Set set2 = setT0;
                ArrayList arrayList6 = new ArrayList();
                Iterator it5 = set2.iterator();
                while (it5.hasNext()) {
                    int iIntValue4 = ((Number) it5.next()).intValue();
                    LQ1 lq4 = AbstractC8784wg2.a;
                    Long l = (Long) fw1.u.get(String.valueOf(iIntValue4));
                    if (l != null) {
                        arrayList6.add(l);
                    }
                }
                Long l2 = (Long) AbstractC6552oM.Y(arrayList6);
                long jLongValue = l2 != null ? l2.longValue() : 0L;
                Set set3 = fw1.q;
                if (numD2 != null) {
                    LQ1 lq5 = AbstractC8784wg2.a;
                    if (set3.contains(String.valueOf(numD2.intValue()))) {
                        i = 1;
                    } else {
                        i = iIntValue2;
                    }
                } else {
                    i = iIntValue2;
                }
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it6 = set2.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            i2 = iIntValue2;
                            break;
                        }
                        int iIntValue5 = ((Number) it6.next()).intValue();
                        LQ1 lq6 = AbstractC8784wg2.a;
                        if (set3.contains(String.valueOf(iIntValue5))) {
                            i2 = 1;
                            break;
                        }
                    }
                } else {
                    i2 = iIntValue2;
                    break;
                }
                boolean zD = fw1.d();
                Set set4 = c4499gg2.g;
                if (z) {
                    if (numD2 != null) {
                        int iIntValue6 = numD2.intValue();
                        LQ1 lq7 = AbstractC8784wg2.a;
                        strValueOf = String.valueOf(iIntValue6);
                    }
                    Integer numI = fw1.i(strValueOf);
                    if (numI != null) {
                        iIntValue2 = numI.intValue();
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it7 = set3.iterator();
                while (it7.hasNext()) {
                    Integer numD6 = AbstractC8784wg2.d((String) it7.next());
                    if (numD6 != null) {
                        arrayList7.add(numD6);
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                for (Object obj2 : arrayList7) {
                    if (((Number) obj2).intValue() < iIntValue) {
                        arrayList8.add(obj2);
                    }
                }
                return new C2893ag2(fw1.a, fw1.h, iIntValue, numD2, arrayList, c4499gg2, (ArrayList) c2520Yf2G.b, arrayList5, z, c2520Yf2G.d, c2624Zf2, setT1, jLongValue, i, i2, fw1.r, zD, set4, iIntValue2, AbstractC6552oM.t0(arrayList8));
            }
        }
