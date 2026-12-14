package defpackage;

import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* JADX INFO: renamed from: jE2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5183jE2 {
    public final WU a;
    public final C2240Vn2 b;
    public final S12 c;
    public final WD2 d;
    public final VV0 e;
    public final C3644dV0 f;
    public final InterfaceC0555Fi0 g;
    public final InterfaceC0139Bi0 h;
    public final InterfaceC0659Gi0 i;
    public C2020Tk2 j;
    public volatile String k;

    public C5183jE2(C3639dU c3639dU, C2240Vn2 c2240Vn2, S12 s12, WD2 wd2, VV0 vv0, R71 r71, C11 c11, C8098u71 c8098u71) {
        C3644dV0 c3644dV0 = new C3644dV0();
        this.a = c3639dU;
        this.b = c2240Vn2;
        this.c = s12;
        this.d = wd2;
        this.e = vv0;
        this.f = c3644dV0;
        this.g = r71;
        this.h = c11;
        this.i = c8098u71;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0500  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final Object a(C5183jE2 c5183jE2, EnumC5159j9 enumC5159j9, InterfaceC4174fU interfaceC4174fU) {
        C3310cE2 c3310cE2;
        List list;
        ArrayList arrayList;
        C5183jE2 c5183jE3;
        String str;
        EnumC5159j9 enumC5159j10;
        C4357g9 c4357g9;
        UG2 ug2;
        C4357g9 c4357g10;
        Q50 q50;
        C5183jE2 c5183jE4;
        String str2;
        String str3;
        char c;
        Object next;
        String strJ;
        XU xu;
        UG2 ug3;
        Object next2;
        C5911ly1 c5911ly1;
        C0029Ag2 c0029Ag2;
        String strD;
        c5183jE2.getClass();
        if (interfaceC4174fU instanceof C3310cE2) {
            c3310cE2 = (C3310cE2) interfaceC4174fU;
            int i = c3310cE2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3310cE2.Y = i - Integer.MIN_VALUE;
            } else {
                c3310cE2 = new C3310cE2(c5183jE2, interfaceC4174fU);
            }
        } else {
            c3310cE2 = new C3310cE2(c5183jE2, interfaceC4174fU);
        }
        C3310cE2 c3310cE3 = c3310cE2;
        Object objG = c3310cE3.W;
        XU xu2 = XU.O;
        int i2 = c3310cE3.Y;
        Q50 q51 = Q50.O;
        UG2 ug4 = UG2.a;
        EnumC5159j9 enumC5159j11 = EnumC5159j9.S;
        String str4 = "";
        if (i2 != 0) {
            if (i2 == 1) {
                C4357g9 c4357g11 = c3310cE3.V;
                String str5 = c3310cE3.U;
                list = (List) c3310cE3.T;
                enumC5159j10 = (EnumC5159j9) c3310cE3.S;
                c5183jE3 = c3310cE3.R;
                Gg3.i(objG);
                c4357g9 = c4357g11;
                str = str5;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = c3310cE3.U;
                C4357g9 c4357g12 = (C4357g9) c3310cE3.T;
                str2 = (String) c3310cE3.S;
                c5183jE4 = c3310cE3.R;
                Gg3.i(objG);
                c4357g10 = c4357g12;
                q50 = q51;
                ug2 = ug4;
            }
            strD = (String) objG;
            if (strD == null) {
                c5183jE4.getClass();
                strD = d(str2, str3, q50);
            }
            c5183jE4.e(c4357g10.a, str2, strD, true);
            return ug2;
        }
        Gg3.i(objG);
        VV0 vv0 = c5183jE2.e;
        vv0.e();
        list = (List) vv0.e.getValue();
        if (YD2.a[enumC5159j9.ordinal()] == 1) {
            arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C2354Wq0) it.next()).a);
            }
        } else {
            VV0 vv1 = c5183jE2.e;
            vv1.e();
            Iterable iterable = (Iterable) vv1.c.getValue();
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(iterable, 10));
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C5771lR2) it2.next()).a);
            }
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            c5183jE2.i.i(Boolean.FALSE, enumC5159j9.P, AbstractC6079mb1.e("Tumhara ", enumC5159j9 == enumC5159j11 ? "portfolio" : "watchlist", " khali hai — pehle kuch symbol add karo (bol do 'Reliance ko watchlist me daal do')."));
        } else {
            String str6 = enumC5159j9 == enumC5159j11 ? "Portfolio review" : "Watchlist scan";
            C4357g9 c4357g9C = c5183jE2.d.c(enumC5159j9, "", str6);
            c5183jE2.k = c4357g9C.a;
            c5183jE2.d.g(c4357g9C.a, arrayList);
            c5183jE2.h.k(arrayList.size() + " symbol ka data le rahi hoon…");
            C3845eE2 c3845eE2 = new C3845eE2(arrayList, c5183jE2, null);
            c3310cE3.R = c5183jE2;
            c3310cE3.S = enumC5159j9;
            c3310cE3.T = list;
            c3310cE3.U = str6;
            c3310cE3.V = c4357g9C;
            c3310cE3.Y = 1;
            objG = F63.g(c3845eE2, c3310cE3);
            if (objG == xu2) {
                return xu2;
            }
            c5183jE3 = c5183jE2;
            str = str6;
            enumC5159j10 = enumC5159j9;
            c4357g9 = c4357g9C;
        }
        return ug4;
        List list2 = (List) objG;
        if (list2.isEmpty()) {
            c5183jE3.e(c4357g9.a, str, "Kisi bhi symbol ka data nahi aaya — internet check karo.", false);
            return ug4;
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            C2354Wq0 c2354Wq0 = (C2354Wq0) it3.next();
            String str7 = c2354Wq0.a;
            String str8 = str4;
            Iterator it4 = it3;
            double d = c2354Wq0.c;
            C3310cE2 c3310cE4 = c3310cE3;
            Q50 q52 = q51;
            double d2 = c2354Wq0.d;
            Iterator it5 = list2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    xu = xu2;
                    ug3 = ug4;
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                ug3 = ug4;
                xu = xu2;
                if (AbstractC2894ag3.b(((C5911ly1) next2).O, c2354Wq0.a)) {
                    break;
                }
                ug4 = ug3;
                xu2 = xu;
            }
            C5911ly1 c5911ly2 = (C5911ly1) next2;
            arrayList3.add(new MJ1(str7, d, d2, (c5911ly2 == null || (c5911ly1 = (C5911ly1) c5911ly2.P) == null || (c0029Ag2 = (C0029Ag2) c5911ly1.O) == null) ? null : new Double(c0029Ag2.d)));
            it3 = it4;
            str = str;
            c4357g9 = c4357g9;
            str4 = str8;
            c3310cE3 = c3310cE4;
            q51 = q52;
            ug4 = ug3;
            xu2 = xu;
        }
        C4357g9 c4357g13 = c4357g9;
        XU xu3 = xu2;
        String str9 = str4;
        C3310cE2 c3310cE5 = c3310cE3;
        Q50 q53 = q51;
        ug2 = ug4;
        String str10 = str;
        NJ1 nj1H = Cc3.h(arrayList3);
        StringBuilder sb = new StringBuilder();
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            C5911ly1 c5911ly3 = (C5911ly1) it6.next();
            String str11 = (String) c5911ly3.O;
            C5911ly1 c5911ly4 = (C5911ly1) c5911ly3.P;
            C0029Ag2 c0029Ag3 = (C0029Ag2) c5911ly4.O;
            C3495cw2 c3495cw2 = (C3495cw2) c5911ly4.P;
            Iterator it7 = it6;
            sb.append("### " + str11 + " — " + c0029Ag3.b);
            sb.append('\n');
            sb.append(c0029Ag3.b());
            sb.append('\n');
            Iterator it8 = list.iterator();
            do {
                if (!it8.hasNext()) {
                    next = null;
                    break;
                }
                next = it8.next();
            } while (!AbstractC2894ag3.b(((C2354Wq0) next).a, str11));
            C2354Wq0 c2354Wq1 = (C2354Wq0) next;
            if (c2354Wq1 != null) {
                double d3 = c2354Wq1.c;
                double d4 = c2354Wq1.d * d3;
                double d5 = d3 * c0029Ag3.d;
                double d6 = d5 - d4;
                Double dC = AbstractC6369nf3.c(d4, d5);
                String strE = AbstractC6369nf3.e(c2354Wq1.c);
                String strE2 = AbstractC6369nf3.e(c2354Wq1.d);
                String strE3 = AbstractC6369nf3.e(d4);
                String strE4 = AbstractC6369nf3.e(d5);
                String strE5 = AbstractC6369nf3.e(d6);
                if (dC != null) {
                    double dDoubleValue = dC.doubleValue();
                    strJ = AbstractC1258Mc0.j(" (", dDoubleValue < 0.0d ? str9 : "+", AbstractC6369nf3.e(dDoubleValue), "%)");
                    if (strJ == null) {
                        strJ = str9;
                    }
                } else {
                    strJ = str9;
                }
                StringBuilder sbN = AbstractC0094Ax.n("position: ", strE, " @ avg ", strE2, " — invested ");
                AbstractC0707Gu0.p(sbN, strE3, ", now ", strE4, ", P&L ");
                sbN.append(strE5);
                sbN.append(strJ);
                sb.append(sbN.toString());
                sb.append('\n');
            }
            sb.append(c3495cw2.c());
            sb.append("\n\n");
            it6 = it7;
            list = list;
            c4357g13 = c4357g13;
            c5183jE3 = c5183jE3;
            enumC5159j10 = enumC5159j10;
        }
        C4357g9 c4357g14 = c4357g13;
        C5183jE2 c5183jE5 = c5183jE3;
        if (enumC5159j10 == enumC5159j11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AbstractC1329Mu.e(nj1H.d.size(), nj1H.e.size() + nj1H.d.size(), "### PORTFOLIO TOTAL (", " of ", " positions - only the ones with a live price)"));
            sb2.append('\n');
            sb2.append("invested (priced positions): ".concat(AbstractC6369nf3.e(nj1H.a)));
            sb2.append('\n');
            sb2.append("current value (priced positions): ".concat(AbstractC6369nf3.e(nj1H.b)));
            sb2.append('\n');
            Double d7 = nj1H.c;
            if (d7 != null) {
                double dDoubleValue2 = d7.doubleValue();
                String str12 = dDoubleValue2 < 0.0d ? str9 : "+";
                sb2.append("overall P&L: " + str12 + AbstractC6369nf3.e(dDoubleValue2) + "%");
                sb2.append('\n');
            }
            if (!nj1H.e.isEmpty()) {
                sb2.append(AbstractC6079mb1.f("NOT PRICED (excluded from every total above): ", AbstractC6552oM.Q(nj1H.e, ", ", null, null, null, 62), " - invested ", AbstractC6369nf3.e(nj1H.f), ", no quote came back. Do not treat these as flat and do not add them in at cost."));
                c = '\n';
                sb2.append('\n');
            } else {
                c = '\n';
            }
            sb.append(AbstractC5868ln2.s0(sb2.toString()).toString());
            sb.append(c);
        }
        String string = sb.toString();
        if (enumC5159j10 == enumC5159j11) {
            List list3 = nj1H.d;
            if (!list3.isEmpty()) {
                if (list3.size() * 2 >= nj1H.e.size() + nj1H.d.size()) {
                }
                return ug2;
            }
            c5183jE5.e(c4357g14.a, str10, NK.h(AbstractC1329Mu.k(nj1H.e.size() + nj1H.d.size(), nj1H.d.size(), "Portfolio ka hisaab nahi bana paayi: ", " me se sirf ", " positions ka price aaya ("), AbstractC6552oM.Q(AbstractC6552oM.l0(nj1H.e, 6), ", ", null, null, null, 62), " ka nahi). Aadhe se kam price ke saath total nikalna andaaza hoga - internet ya symbol check karke dobara bolo."), false);
            return ug2;
        }
        c4357g10 = c4357g14;
        Iterator it9 = list2.iterator();
        while (it9.hasNext()) {
            C5911ly1 c5911ly5 = (C5911ly1) it9.next();
            String str13 = (String) c5911ly5.O;
            C5911ly1 c5911ly6 = (C5911ly1) c5911ly5.P;
            WD2 wd2 = c5183jE5.d;
            String str14 = c4357g10.a;
            C3495cw2 c3495cw3 = (C3495cw2) c5911ly6.P;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(c3495cw3.s.O);
            Double d8 = c3495cw3.e;
            if (d8 != null) {
                sb3.append(" · RSI ".concat(C3495cw2.a(d8.doubleValue())));
            }
            Double d9 = c3495cw3.c;
            if (d9 != null) {
                AbstractC2951au1.i(" · ", C3495cw2.d(C3495cw2.b(c3495cw3.a, d9.doubleValue())), " vs SMA50", sb3);
            }
            Q50 q54 = q53;
            wd2.b(str14, new C4893i9(str13, sb3.toString(), q54));
            it9 = it9;
            q53 = q54;
            string = string;
        }
        String str15 = string;
        q50 = q53;
        c5183jE5.h.k("Report likh rahi hoon…");
        String str16 = enumC5159j10 == enumC5159j11 ? "This is a PORTFOLIO review of positions the user typed in themselves (there is no broker connection). Lead with the overall P&L, then which positions are carrying it and which are dragging, then concentration or risk observations. Quote the P&L numbers exactly as given. Do NOT suggest buying, selling, averaging down, or booking profit — describe the state of the book only." : "This is a WATCHLIST scan, so organise the report by what stands out: which symbols are moving, which are quiet, which look stretched, which are near a level. Use one '## ' section per theme (not per symbol) and name symbols inside the points. End with a 'Kis pe nazar rakhni hai' section listing symbols worth watching and the specific reason for each.";
        c3310cE5.R = c5183jE5;
        c3310cE5.S = str10;
        c3310cE5.T = c4357g10;
        c3310cE5.U = str15;
        c3310cE5.V = null;
        c3310cE5.Y = 2;
        Object objG2 = c5183jE5.g(str10, str15, q50, str16, c3310cE5);
        if (objG2 == xu3) {
            return xu3;
        }
        c5183jE4 = c5183jE5;
        str2 = str10;
        objG = objG2;
        str3 = str15;
        strD = (String) objG;
        if (strD == null) {
            c5183jE4.getClass();
            strD = d(str2, str3, q50);
        }
        c5183jE4.e(c4357g10.a, str2, strD, true);
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0112  */
    /* JADX WARN: Code duplicated, block: B:40:0x011d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0120 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x0351  */
    /* JADX WARN: Code duplicated, block: B:83:0x035f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0380  */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public static final Object b(C5183jE2 c5183jE2, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C4113fE2 c4113fE2;
        boolean z2;
        C5183jE2 c5183jE3;
        boolean z3;
        String str2;
        String str3;
        C0029Ag2 c0029Ag2;
        Object objG;
        C5183jE2 c5183jE4;
        String str4;
        C0029Ag2 c0029Ag3;
        C0029Ag2 c0029Ag4;
        String str5;
        String str6;
        C4357g9 c4357g9;
        C5183jE2 c5183jE5;
        String str7;
        ArrayList arrayList;
        C4357g9 c4357g10;
        String str8;
        C5183jE2 c5183jE6;
        List list;
        C5183jE2 c5183jE7 = c5183jE2;
        String str9 = str;
        c5183jE2.getClass();
        if (interfaceC4174fU instanceof C4113fE2) {
            c4113fE2 = (C4113fE2) interfaceC4174fU;
            int i = c4113fE2.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4113fE2.Z = i - Integer.MIN_VALUE;
            } else {
                c4113fE2 = new C4113fE2(c5183jE7, interfaceC4174fU);
            }
        } else {
            c4113fE2 = new C4113fE2(c5183jE7, interfaceC4174fU);
        }
        C4113fE2 c4113fE3 = c4113fE2;
        Object objH = c4113fE3.X;
        XU xu = XU.O;
        int i2 = c4113fE3.Z;
        UG2 ug2 = UG2.a;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z4 = c4113fE3.W;
                str9 = c4113fE3.S;
                C5183jE2 c5183jE8 = c4113fE3.R;
                Gg3.i(objH);
                z2 = z4;
                c5183jE7 = c5183jE8;
            } else {
                if (i2 == 2) {
                    z3 = c4113fE3.W;
                    str3 = (String) c4113fE3.T;
                    String str10 = c4113fE3.S;
                    C5183jE2 c5183jE9 = c4113fE3.R;
                    Gg3.i(objH);
                    c5183jE3 = c5183jE9;
                    str2 = str10;
                    c0029Ag2 = (C0029Ag2) objH;
                    C3644dV0 c3644dV0 = c5183jE3.f;
                    c4113fE3.R = c5183jE3;
                    c4113fE3.S = str2;
                    c4113fE3.T = str3;
                    c4113fE3.U = c0029Ag2;
                    c4113fE3.W = z3;
                    c4113fE3.Z = 3;
                    objG = c3644dV0.g(str3, c4113fE3);
                    if (objG == xu) {
                        return xu;
                    }
                    c5183jE4 = c5183jE3;
                    str4 = str3;
                    c0029Ag3 = c0029Ag2;
                    objH = objG;
                    c0029Ag4 = (C0029Ag2) objH;
                    if (c0029Ag4 == null) {
                        c0029Ag4 = c0029Ag3;
                    }
                    if (c0029Ag3 != null) {
                    }
                    c5183jE4.i.i(Boolean.FALSE, str2, str4 + " ka price data nahi mila (ya bahut kam bars hain) — thodi der baad try karo.");
                    return ug2;
                }
                if (i2 == 3) {
                    z3 = c4113fE3.W;
                    c0029Ag3 = (C0029Ag2) c4113fE3.U;
                    str4 = (String) c4113fE3.T;
                    str2 = c4113fE3.S;
                    C5183jE2 c5183jE10 = c4113fE3.R;
                    Gg3.i(objH);
                    c5183jE4 = c5183jE10;
                    c0029Ag4 = (C0029Ag2) objH;
                    if (c0029Ag4 == null) {
                        c0029Ag4 = c0029Ag3;
                    }
                    if (c0029Ag3 != null || c0029Ag4 == null || c0029Ag3.j.size() < 20) {
                        c5183jE4.i.i(Boolean.FALSE, str2, str4 + " ka price data nahi mila (ya bahut kam bars hain) — thodi der baad try karo.");
                    } else {
                        C3495cw2 c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag3.j, c0029Ag4.f, c0029Ag4.g);
                        String strK = AbstractC7055qD2.k(c0029Ag4.b, " (", str4, ")");
                        C4357g9 c4357g9C = c5183jE4.d.c(EnumC5159j9.Q, str4, strK);
                        c5183jE4.k = c4357g9C.a;
                        C3348cO0 c3348cO0 = new C3348cO0();
                        c3348cO0.add(new XD2("Price action & technicals", null));
                        c3348cO0.add(new XD2("Recent news & what moved it", AbstractC7055qD2.k(c0029Ag4.b, " ", str4, " share price news latest")));
                        c3348cO0.add(new XD2("Business & latest results", AbstractC3708dj.j(c0029Ag4.b, " latest quarterly results revenue profit margin")));
                        c3348cO0.add(new XD2("Risks & the bear case", AbstractC3708dj.j(c0029Ag4.b, " stock risks concerns downgrade overvalued")));
                        if (z3) {
                            c3348cO0.add(new XD2("Peers & valuation", AbstractC3708dj.j(c0029Ag4.b, " vs peers valuation PE comparison sector")));
                        }
                        C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
                        WD2 wd2 = c5183jE4.d;
                        String str11 = c4357g9C.a;
                        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(c3348cO0C, 10));
                        ListIterator listIterator = c3348cO0C.listIterator(0);
                        while (true) {
                            C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                            if (!c2042Tq0.hasNext()) {
                                break;
                            }
                            arrayList2.add(((XD2) c2042Tq0.next()).a);
                        }
                        wd2.g(str11, arrayList2);
                        File file = AbstractC3806e6.a;
                        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(c3348cO0C, 10));
                        ListIterator listIterator2 = c3348cO0C.listIterator(0);
                        while (true) {
                            C2042Tq0 c2042Tq1 = (C2042Tq0) listIterator2;
                            if (!c2042Tq1.hasNext()) {
                                break;
                            }
                            arrayList3.add(((XD2) c2042Tq1.next()).a);
                        }
                        AbstractC3806e6.c("==== ANALYSIS " + str4 + " (deep=" + z3 + ") angles=" + arrayList3);
                        InterfaceC0139Bi0 interfaceC0139Bi0 = c5183jE4.h;
                        int iD = c3348cO0C.d();
                        StringBuilder sb = new StringBuilder();
                        sb.append(iD);
                        sb.append(" angle pe kaam chalu…");
                        interfaceC0139Bi0.k(sb.toString());
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(c0029Ag4.b());
                        sb2.append('\n');
                        ZoneId zoneId = C3911eV0.a;
                        sb2.append("session: " + C3911eV0.d(c0029Ag4.a, c0029Ag4.i));
                        sb2.append('\n');
                        Long l = c0029Ag4.h;
                        if (l != null) {
                            sb2.append("today's volume: " + l.longValue());
                            sb2.append('\n');
                        }
                        if (c3495cw2H != null) {
                            sb2.append(c3495cw2H.c());
                            sb2.append('\n');
                        }
                        List listM0 = AbstractC6552oM.m0(10, c0029Ag4.j);
                        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(listM0, 10));
                        Iterator it = listM0.iterator();
                        while (it.hasNext()) {
                            double d = ((C2597Yz) it.next()).e;
                            arrayList4.add((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
                        }
                        if (arrayList4.size() >= 3) {
                            sb2.append("last " + arrayList4.size() + " closes: " + AbstractC6552oM.Q(arrayList4, ", ", null, null, null, 62));
                            sb2.append('\n');
                        }
                        String strL = AbstractC6494o8.l(sb2);
                        String str12 = c4357g9C.a;
                        c4113fE3.R = c5183jE4;
                        c4113fE3.S = str4;
                        c4113fE3.T = strK;
                        c4113fE3.U = c4357g9C;
                        c4113fE3.V = strL;
                        c4113fE3.Z = 4;
                        C5183jE2 c5183jE11 = c5183jE4;
                        objH = F63.g(new C3043bE2(c3348cO0C, c5183jE4, strL, str12, null), c4113fE3);
                        if (objH == xu) {
                            return xu;
                        }
                        str5 = strL;
                        str6 = str4;
                        c4357g9 = c4357g9C;
                        c5183jE5 = c5183jE11;
                        str7 = strK;
                        arrayList = new ArrayList((Collection) objH);
                        if (arrayList.isEmpty()) {
                            c5183jE5.e(c4357g9.a, str7, AbstractC3708dj.j(str6, " pe kuch useful nahi mila — internet check karo ya thodi der baad try karo."), false);
                        } else {
                            c5183jE5.h.k("Report likh rahi hoon…");
                            c4113fE3.R = c5183jE5;
                            c4113fE3.S = str7;
                            c4113fE3.T = c4357g9;
                            c4113fE3.U = str5;
                            c4113fE3.V = arrayList;
                            c4113fE3.Z = 5;
                            objH = c5183jE5.g(str7, str5, arrayList, "", c4113fE3);
                            if (objH == xu) {
                                return xu;
                            }
                            c4357g10 = c4357g9;
                            str8 = str7;
                            c5183jE6 = c5183jE5;
                            list = arrayList;
                        }
                    }
                    return ug2;
                }
                if (i2 == 4) {
                    String str13 = (String) c4113fE3.V;
                    C4357g9 c4357g11 = (C4357g9) c4113fE3.U;
                    String str14 = (String) c4113fE3.T;
                    str6 = c4113fE3.S;
                    C5183jE2 c5183jE12 = c4113fE3.R;
                    Gg3.i(objH);
                    str7 = str14;
                    c5183jE5 = c5183jE12;
                    str5 = str13;
                    c4357g9 = c4357g11;
                    arrayList = new ArrayList((Collection) objH);
                    if (arrayList.isEmpty()) {
                        c5183jE5.e(c4357g9.a, str7, AbstractC3708dj.j(str6, " pe kuch useful nahi mila — internet check karo ya thodi der baad try karo."), false);
                    } else {
                        c5183jE5.h.k("Report likh rahi hoon…");
                        c4113fE3.R = c5183jE5;
                        c4113fE3.S = str7;
                        c4113fE3.T = c4357g9;
                        c4113fE3.U = str5;
                        c4113fE3.V = arrayList;
                        c4113fE3.Z = 5;
                        objH = c5183jE5.g(str7, str5, arrayList, "", c4113fE3);
                        if (objH == xu) {
                            return xu;
                        }
                        c4357g10 = c4357g9;
                        str8 = str7;
                        c5183jE6 = c5183jE5;
                        list = arrayList;
                    }
                    return ug2;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c4113fE3.V;
                str5 = (String) c4113fE3.U;
                c4357g10 = (C4357g9) c4113fE3.T;
                str8 = c4113fE3.S;
                c5183jE6 = c4113fE3.R;
                Gg3.i(objH);
            }
            String strD = (String) objH;
            if (strD == null) {
                c5183jE6.getClass();
                strD = d(str8, str5, list);
            }
            c5183jE6.e(c4357g10.a, str8, strD, true);
            return ug2;
        }
        Gg3.i(objH);
        c5183jE7.h.k("Symbol dhoondh rahi hoon…");
        C3644dV0 c3644dV1 = c5183jE7.f;
        c4113fE3.R = c5183jE7;
        c4113fE3.S = str9;
        z2 = z;
        c4113fE3.W = z2;
        c4113fE3.Z = 1;
        objH = c3644dV1.h(str9, c4113fE3);
        if (objH == xu) {
            return xu;
        }
        String str15 = (String) objH;
        if (str15 == null) {
            c5183jE7.i.i(Boolean.FALSE, str9, AbstractC6079mb1.e("'", str9, "' ka symbol nahi mila — company ka poora naam ya ticker batao."));
        } else {
            C3644dV0 c3644dV2 = c5183jE7.f;
            c4113fE3.R = c5183jE7;
            c4113fE3.S = str9;
            c4113fE3.T = str15;
            c4113fE3.W = z2;
            c4113fE3.Z = 2;
            Object objD = c3644dV2.d(str15, "1y", c4113fE3);
            if (objD == xu) {
                return xu;
            }
            c5183jE3 = c5183jE7;
            z3 = z2;
            str2 = str9;
            str3 = str15;
            objH = objD;
            c0029Ag2 = (C0029Ag2) objH;
            C3644dV0 c3644dV3 = c5183jE3.f;
            c4113fE3.R = c5183jE3;
            c4113fE3.S = str2;
            c4113fE3.T = str3;
            c4113fE3.U = c0029Ag2;
            c4113fE3.W = z3;
            c4113fE3.Z = 3;
            objG = c3644dV3.g(str3, c4113fE3);
            if (objG == xu) {
                return xu;
            }
            c5183jE4 = c5183jE3;
            str4 = str3;
            c0029Ag3 = c0029Ag2;
            objH = objG;
            c0029Ag4 = (C0029Ag2) objH;
            if (c0029Ag4 == null) {
                c0029Ag4 = c0029Ag3;
            }
            if (c0029Ag3 != null) {
            }
            c5183jE4.i.i(Boolean.FALSE, str2, str4 + " ka price data nahi mila (ya bahut kam bars hain) — thodi der baad try karo.");
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0235  */
    /* JADX WARN: Code duplicated, block: B:107:0x0240  */
    /* JADX WARN: Code duplicated, block: B:111:0x025f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0269  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:86:0x01de  */
    /* JADX WARN: Code duplicated, block: B:92:0x0206  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x022b -> B:94:0x0214). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0206 -> B:139:0x0212). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.C5183jE2 r20, defpackage.XD2 r21, java.lang.String r22, defpackage.InterfaceC4174fU r23) {
        /*
            Method dump skipped, instruction units count: 822
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5183jE2.c(jE2, XD2, java.lang.String, fU):java.lang.Object");
    }

    public static String d(String str, String str2, List list) {
        StringBuilder sbB = AbstractC2868ab2.b("# ", str, "\n\n## Numbers\n");
        C8767wd0 c8767wd0 = new C8767wd0(Z42.f(AbstractC5868ln2.R(str2), C2288Vz2.k0));
        while (c8767wd0.hasNext()) {
            String strConcat = (String) c8767wd0.next();
            if (!AbstractC8011tn2.u(strConcat, "#", false)) {
                strConcat = "- ".concat(strConcat);
            }
            sbB.append(strConcat);
            sbB.append('\n');
        }
        sbB.append('\n');
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4893i9 c4893i9 = (C4893i9) it.next();
            sbB.append("## ");
            sbB.append(c4893i9.a);
            sbB.append('\n');
            sbB.append(c4893i9.b);
            sbB.append("\n\n");
        }
        sbB.append("---\n## Ye advice nahi hai\n- Ye sirf information hai, investment advice nahi — market me risk hota hai, apna research zaroor karo.\n");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC8159uM.u(((C4893i9) it2.next()).c, arrayList);
        }
        List<String> listC = AbstractC6552oM.C(arrayList);
        if (!listC.isEmpty()) {
            sbB.append("\n## Sources\n");
            for (String str3 : listC) {
                sbB.append("- ");
                sbB.append(str3);
                sbB.append('\n');
            }
        }
        return sbB.toString();
    }

    public final void e(String str, String str2, String str3, boolean z) {
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("ANALYSIS FINISH success=" + z + ": " + AbstractC5868ln2.p0(200, str3));
        this.d.e(str, z ? "done" : "failed", str3);
        this.k = null;
        if (AbstractC8746wY2.j(this.a)) {
            this.i.i(Boolean.valueOf(z), str2, str3);
        }
    }

    public final boolean f() {
        C2020Tk2 c2020Tk2 = this.j;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, String str2, List list, String str3, InterfaceC4174fU interfaceC4174fU) {
        C4649hE2 c4649hE2;
        String string;
        if (interfaceC4174fU instanceof C4649hE2) {
            c4649hE2 = (C4649hE2) interfaceC4174fU;
            int i = c4649hE2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4649hE2.T = i - Integer.MIN_VALUE;
            } else {
                c4649hE2 = new C4649hE2(this, interfaceC4174fU);
            }
        } else {
            c4649hE2 = new C4649hE2(this, interfaceC4174fU);
        }
        Object objQ = c4649hE2.R;
        XU xu = XU.O;
        int i2 = c4649hE2.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            StringBuilder sb = new StringBuilder();
            sb.append("HEADING: " + str);
            sb.append("\n\nMEASURED DATA (computed on-device — quote these numbers, never recompute):\n");
            sb.append(str2);
            sb.append('\n');
            if (!list.isEmpty()) {
                sb.append("\nWHAT THE WORKERS FOUND:\n");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C4893i9 c4893i9 = (C4893i9) it.next();
                    sb.append("## " + c4893i9.a);
                    sb.append('\n');
                    sb.append(c4893i9.b);
                    sb.append('\n');
                    if (!c4893i9.c.isEmpty()) {
                        sb.append("Sources: ".concat(AbstractC6552oM.Q(c4893i9.c, ", ", null, null, null, 62)));
                        sb.append('\n');
                    }
                    sb.append('\n');
                }
            }
            if (!AbstractC8011tn2.o(str3)) {
                sb.append('\n');
                sb.append(str3);
                sb.append('\n');
            }
            String string2 = sb.toString();
            c4649hE2.T = 1;
            objQ = C2240Vn2.q(this.b, "You are Maya writing up a market read for her user. Produce a report in this exact board-script format, nothing else:\n  '# <heading>' as the first line\n  '## <section>' for each section\n  '- <point>' for points, one per line\n  '---' before the final sections\n  '## Ye advice nahi hai' with one '- ' line\n  '## Sources' then '- <url>' lines (skip the section if there are none)\nSections to use, in this order, skipping any you have nothing real for: 'Ab kya haal hai', 'Chart kya keh raha hai', 'Khabrein', 'Business', 'Risk aur bear case', 'Levels jo dekhne layak hain'.\nRules: write the POINTS in simple Hinglish (Roman script) like you're explaining to a friend, but keep every symbol, number, date and technical term in English. Quote the measured numbers exactly as given — never recompute or round them differently. Lead with what actually matters. Say honestly where evidence was thin or missing.\nHARD BANS: never write buy, sell, hold, kharido, becho, 'target', 'guaranteed', or any recommendation. Never predict a price. You describe what the data shows and what would change the picture — nothing more. No LaTeX, no markdown bold, no emoji. Keep it under 40 lines.", string2, c4649hE2);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        String str4 = (String) objQ;
        if (str4 == null || (string = AbstractC5868ln2.s0(str4).toString()) == null || AbstractC8011tn2.o(string)) {
            return null;
        }
        return string;
    }
}
