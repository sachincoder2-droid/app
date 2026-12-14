package defpackage;

import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: hW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4719hW0 implements InterfaceC3035bC2 {
    public final C3644dV0 a = new C3644dV0();
    public final List b = AbstractC6820pM.i("search_stock", "get_stock_quote", "get_stock_history", "get_market_snapshot", "get_crypto_price", "get_forex_rate", "get_stock_indicators", "compare_stocks", "get_market_news", "get_trending_stocks");

    public static JSONObject j(String str) {
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' ka data nahi mila. Naam thoda alag likh ke ya `search_stock` se sahi symbol nikaal ke dobara try karo — ya internet check karo."), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        String lowerCase;
        String string;
        switch (str.hashCode()) {
            case -1943672434:
                if (str.equals("get_trending_stocks")) {
                    String strOptString = jSONObject.optString("region");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = "IN";
                    }
                    return o(strOptString, interfaceC4174fU);
                }
                break;
            case -473373994:
                if (str.equals("get_stock_indicators")) {
                    return h(jSONObject.optString("symbol"), interfaceC4174fU);
                }
                break;
            case 10357930:
                if (str.equals("get_stock_quote")) {
                    return k(jSONObject.optString("symbol"), interfaceC4174fU);
                }
                break;
            case 463004095:
                if (str.equals("search_stock")) {
                    return m(jSONObject.optString("query"), interfaceC4174fU);
                }
                break;
            case 749621431:
                if (str.equals("compare_stocks")) {
                    return d(jSONObject.optString("symbols"), interfaceC4174fU);
                }
                break;
            case 1125421453:
                if (str.equals("get_market_news")) {
                    return i(jSONObject.optString("query"), interfaceC4174fU);
                }
                break;
            case 1233851532:
                if (str.equals("get_forex_rate")) {
                    return f(jSONObject.optString("pair"), interfaceC4174fU);
                }
                break;
            case 1458153108:
                if (str.equals("get_crypto_price")) {
                    return e(interfaceC4174fU, jSONObject.optString("coin"), jSONObject.optBoolean("in_inr", false));
                }
                break;
            case 1512435582:
                if (str.equals("get_market_snapshot")) {
                    return n(interfaceC4174fU);
                }
                break;
            case 1626595138:
                if (str.equals("get_stock_history")) {
                    String strOptString2 = jSONObject.optString("symbol");
                    C4273fq1 c4273fq1 = C3644dV0.a;
                    String strOptString3 = jSONObject.optString("range");
                    if (strOptString3 == null || (string = AbstractC5868ln2.s0(strOptString3).toString()) == null) {
                        lowerCase = "3mo";
                    } else {
                        lowerCase = string.toLowerCase(Locale.ROOT);
                        if (!C3644dV0.f.contains(lowerCase)) {
                            lowerCase = null;
                        }
                        if (lowerCase == null) {
                            lowerCase = "3mo";
                        }
                    }
                    return g(strOptString2, lowerCase, interfaceC4174fU);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("search_stock"), C7854tC2.a("get_stock_quote"), C7854tC2.a("get_stock_history"), C7854tC2.a("get_market_snapshot"), C7854tC2.a("get_crypto_price"), C7854tC2.a("get_forex_rate"), C7854tC2.a("get_stock_indicators"), C7854tC2.a("compare_stocks"), C7854tC2.a("get_market_news"), C7854tC2.a("get_trending_stocks"));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00dc -> B:36:0x00df). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.lang.String r25, defpackage.InterfaceC4174fU r26) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4719hW0.d(java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(InterfaceC4174fU interfaceC4174fU, String str, boolean z) {
        XV0 xv0;
        if (interfaceC4174fU instanceof XV0) {
            xv0 = (XV0) interfaceC4174fU;
            int i = xv0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                xv0.U = i - Integer.MIN_VALUE;
            } else {
                xv0 = new XV0(this, interfaceC4174fU);
            }
        } else {
            xv0 = new XV0(this, interfaceC4174fU);
        }
        Object objG = xv0.S;
        XU xu = XU.O;
        int i2 = xv0.U;
        if (i2 == 0) {
            Gg3.i(objG);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis coin ka rate chahiye?", false);
            }
            C4273fq1 c4273fq1 = C3644dV0.a;
            String string = AbstractC5868ln2.s0(str).toString();
            Map map = C3644dV0.e;
            Locale locale = Locale.ROOT;
            String strL0 = (String) map.get(string.toLowerCase(locale));
            if (strL0 == null) {
                String upperCase = string.toUpperCase(locale);
                strL0 = AbstractC5868ln2.l0(upperCase, '-', upperCase);
            }
            String strG = NK.g(strL0, "-", z ? "INR" : "USD");
            xv0.R = str;
            xv0.U = 1;
            objG = this.a.g(strG, xv0);
            if (objG == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = xv0.R;
            Gg3.i(objG);
        }
        C0029Ag2 c0029Ag2 = (C0029Ag2) objG;
        return c0029Ag2 == null ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' ka data nahi mila — coin ka naam ya ticker theek se batao (bitcoin, ETH, solana)."), false) : AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(c0029Ag2.b(), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, InterfaceC4174fU interfaceC4174fU) {
        YV0 yv0;
        if (interfaceC4174fU instanceof YV0) {
            yv0 = (YV0) interfaceC4174fU;
            int i = yv0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                yv0.U = i - Integer.MIN_VALUE;
            } else {
                yv0 = new YV0(this, interfaceC4174fU);
            }
        } else {
            yv0 = new YV0(this, interfaceC4174fU);
        }
        Object objG = yv0.S;
        XU xu = XU.O;
        int i2 = yv0.U;
        if (i2 == 0) {
            Gg3.i(objG);
            String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT), "/", "", false), "-", "", false);
            if (strR.length() < 6) {
                return AbstractC0094Ax.r("success", "message", "Pair aise do: USDINR ya EURUSD.", false);
            }
            if (AbstractC8011tn2.u(strR, "USD", false)) {
                strR = AbstractC5868ln2.A(3, strR);
            }
            String strConcat = strR.concat("=X");
            yv0.R = str;
            yv0.U = 1;
            objG = this.a.g(strConcat, yv0);
            if (objG == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = yv0.R;
            Gg3.i(objG);
        }
        C0029Ag2 c0029Ag2 = (C0029Ag2) objG;
        return c0029Ag2 == null ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' ka rate nahi mila — currency codes check karo."), false) : AbstractC0094Ax.r("success", "message", c0029Ag2.b(), true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3 A[LOOP:0: B:37:0x00bd->B:39:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00da  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0107  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01db  */
    /* JADX WARN: Code duplicated, block: B:91:0x021a  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x011e A[SYNTHETIC] */
    public final Object g(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        ZV0 zv0;
        String str3;
        Object objH;
        C4719hW0 c4719hW0;
        String str4;
        C4719hW0 c4719hW1;
        String str5;
        String str6;
        C0029Ag2 c0029Ag2;
        ArrayList arrayList;
        List list;
        Iterator it;
        int iMax;
        ArrayList<C2597Yz> arrayList2;
        Iterator it2;
        SimpleDateFormat simpleDateFormat;
        String str7;
        Double dValueOf;
        StringBuilder sb;
        double d;
        String str8;
        double dDoubleValue;
        String str9;
        String str10;
        Object next;
        int i;
        String str11 = str;
        if (interfaceC4174fU instanceof ZV0) {
            zv0 = (ZV0) interfaceC4174fU;
            int i2 = zv0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zv0.X = i2 - Integer.MIN_VALUE;
            } else {
                zv0 = new ZV0(this, interfaceC4174fU);
            }
        } else {
            zv0 = new ZV0(this, interfaceC4174fU);
        }
        Object obj = zv0.V;
        XU xu = XU.O;
        int i3 = zv0.X;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                String str12 = zv0.T;
                String str13 = zv0.S;
                c4719hW0 = zv0.R;
                Gg3.i(obj);
                str3 = str12;
                str11 = str13;
                objH = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str6 = zv0.U;
                str4 = zv0.T;
                str5 = zv0.S;
                c4719hW1 = zv0.R;
                Gg3.i(obj);
            }
            c0029Ag2 = (C0029Ag2) obj;
            if (c0029Ag2 == null) {
                c4719hW1.getClass();
                return j(str5);
            }
            list = c0029Ag2.j;
            arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Double(((C2597Yz) it.next()).e));
            }
            if (arrayList.isEmpty()) {
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str6, " ka price history nahi mila."), false);
            }
            iMax = Math.max(1, list.size() / 24);
            arrayList2 = new ArrayList();
            it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!AbstractC2894ag3.b(str4, "1d") || AbstractC2894ag3.b(str4, "5d")) {
                        str7 = "dd MMM HH:mm";
                    } else {
                        str7 = "dd MMM yy";
                    }
                    Locale locale = Locale.US;
                    simpleDateFormat = new SimpleDateFormat(str7, locale);
                    double dDoubleValue2 = ((Number) AbstractC6552oM.I(arrayList)).doubleValue();
                    dValueOf = dDoubleValue2 != 0.0d ? Double.valueOf(((((Number) AbstractC6552oM.R(arrayList)).doubleValue() - dDoubleValue2) / dDoubleValue2) * 100.0d) : null;
                    sb = new StringBuilder();
                    StringBuilder sbI = AbstractC6079mb1.i(str6, " (");
                    sbI.append(c0029Ag2.b);
                    sbI.append(") — ");
                    sbI.append(str4);
                    sb.append(sbI.toString());
                    if (dValueOf != null) {
                        dDoubleValue = dValueOf.doubleValue();
                        if (dDoubleValue >= 0.0d) {
                            str9 = "+";
                        } else {
                            str9 = "";
                        }
                        if (!Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                            str10 = "?";
                        } else {
                            str10 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        }
                        sb.append(", overall " + str9 + str10 + "%");
                    }
                    sb.append(":\n");
                    for (C2597Yz c2597Yz : arrayList2) {
                        sb.append(simpleDateFormat.format(new Date(c2597Yz.a * ((long) 1000))));
                        sb.append(": ");
                        d = c2597Yz.e;
                        if (!Double.isNaN(d) || Double.isInfinite(d)) {
                            str8 = "?";
                        } else {
                            str8 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        }
                        sb.append(str8);
                        sb.append('\n');
                    }
                    sb.append("(Sirf information — investment advice nahi; market me risk hota hai.)");
                    return AbstractC0094Ax.r("success", "message", sb.toString(), true);
                }
                next = it2.next();
                i = i4 + 1;
                if (i4 >= 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                if (i4 % iMax != 0 || i4 == AbstractC6820pM.f(list)) {
                    arrayList2.add(next);
                }
                i4 = i;
            }
        } else {
            Gg3.i(obj);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis stock ki history chahiye?", false);
            }
            zv0.R = this;
            zv0.S = str11;
            str3 = str2;
            zv0.T = str3;
            zv0.X = 1;
            objH = this.a.h(str11, zv0);
            if (objH == xu) {
                return xu;
            }
            c4719hW0 = this;
        }
        String str14 = (String) objH;
        if (str14 == null) {
            c4719hW0.getClass();
            return j(str11);
        }
        C3644dV0 c3644dV0 = c4719hW0.a;
        zv0.R = c4719hW0;
        zv0.S = str11;
        zv0.T = str3;
        zv0.U = str14;
        zv0.X = 2;
        Object objE = c3644dV0.e(str14, str3, zv0);
        if (objE == xu) {
            return xu;
        }
        str4 = str3;
        obj = objE;
        c4719hW1 = c4719hW0;
        str5 = str11;
        str6 = str14;
        c0029Ag2 = (C0029Ag2) obj;
        if (c0029Ag2 == null) {
            c4719hW1.getClass();
            return j(str5);
        }
        list = c0029Ag2.j;
        arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Double(((C2597Yz) it.next()).e));
        }
        if (arrayList.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str6, " ka price history nahi mila."), false);
        }
        iMax = Math.max(1, list.size() / 24);
        arrayList2 = new ArrayList();
        it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (AbstractC2894ag3.b(str4, "1d")) {
                    str7 = "dd MMM HH:mm";
                } else {
                    str7 = "dd MMM HH:mm";
                }
                Locale locale2 = Locale.US;
                simpleDateFormat = new SimpleDateFormat(str7, locale2);
                double dDoubleValue3 = ((Number) AbstractC6552oM.I(arrayList)).doubleValue();
                if (dDoubleValue3 != 0.0d) {
                }
                sb = new StringBuilder();
                StringBuilder sbI2 = AbstractC6079mb1.i(str6, " (");
                sbI2.append(c0029Ag2.b);
                sbI2.append(") — ");
                sbI2.append(str4);
                sb.append(sbI2.toString());
                if (dValueOf != null) {
                    dDoubleValue = dValueOf.doubleValue();
                    if (dDoubleValue >= 0.0d) {
                        str9 = "+";
                    } else {
                        str9 = "";
                    }
                    if (Double.isNaN(dDoubleValue)) {
                        str10 = "?";
                    } else {
                        str10 = "?";
                    }
                    sb.append(", overall " + str9 + str10 + "%");
                }
                sb.append(":\n");
                while (r4.hasNext()) {
                    sb.append(simpleDateFormat.format(new Date(c2597Yz.a * ((long) 1000))));
                    sb.append(": ");
                    d = c2597Yz.e;
                    if (Double.isNaN(d)) {
                        str8 = "?";
                    } else {
                        str8 = "?";
                    }
                    sb.append(str8);
                    sb.append('\n');
                }
                sb.append("(Sirf information — investment advice nahi; market me risk hota hai.)");
                return AbstractC0094Ax.r("success", "message", sb.toString(), true);
            }
            next = it2.next();
            i = i4 + 1;
            if (i4 >= 0) {
                AbstractC6820pM.q();
                throw null;
            }
            if (i4 % iMax != 0) {
                arrayList2.add(next);
            } else {
                arrayList2.add(next);
            }
            i4 = i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, InterfaceC4174fU interfaceC4174fU) {
        C2845aW0 c2845aW0;
        C4719hW0 c4719hW0;
        String str2;
        String str3;
        C4719hW0 c4719hW1;
        C0029Ag2 c0029Ag2;
        Object objG;
        String str4;
        C0029Ag2 c0029Ag3;
        C0029Ag2 c0029Ag4;
        C3495cw2 c3495cw2H;
        if (interfaceC4174fU instanceof C2845aW0) {
            c2845aW0 = (C2845aW0) interfaceC4174fU;
            int i = c2845aW0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2845aW0.W = i - Integer.MIN_VALUE;
            } else {
                c2845aW0 = new C2845aW0(this, interfaceC4174fU);
            }
        } else {
            c2845aW0 = new C2845aW0(this, interfaceC4174fU);
        }
        Object objH = c2845aW0.U;
        XU xu = XU.O;
        int i2 = c2845aW0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) c2845aW0.S;
                c4719hW0 = (C4719hW0) c2845aW0.R;
                Gg3.i(objH);
            } else if (i2 == 2) {
                str3 = c2845aW0.T;
                str2 = (String) c2845aW0.S;
                c4719hW1 = (C4719hW0) c2845aW0.R;
                Gg3.i(objH);
                c0029Ag2 = (C0029Ag2) objH;
                if (c0029Ag2 == null) {
                    c4719hW1.getClass();
                    return j(str2);
                }
                C3644dV0 c3644dV0 = c4719hW1.a;
                c2845aW0.R = str3;
                c2845aW0.S = c0029Ag2;
                c2845aW0.T = null;
                c2845aW0.W = 3;
                objG = c3644dV0.g(str3, c2845aW0);
                if (objG == xu) {
                    return xu;
                }
                str4 = str3;
                c0029Ag3 = c0029Ag2;
                objH = objG;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0029Ag3 = (C0029Ag2) c2845aW0.S;
                str4 = (String) c2845aW0.R;
                Gg3.i(objH);
            }
            c0029Ag4 = (C0029Ag2) objH;
            if (c0029Ag4 == null) {
                c0029Ag4 = c0029Ag3;
            }
            c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag3.j, c0029Ag4.f, c0029Ag4.g);
            if (c3495cw2H == null) {
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str4, " ke liye itne bars nahi mile ki indicators nikal sakein."), false);
            }
            ZoneId zoneId = C3911eV0.a;
            String strD = C3911eV0.d(str4, c0029Ag4.i);
            String strC = c3495cw2H.c();
            StringBuilder sb = new StringBuilder();
            AbstractC0707Gu0.p(sb, c0029Ag4.b, " (", str4, ") — technical read (");
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(sb, strD, "):\n", strC, "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
        }
        Gg3.i(objH);
        if (AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", "Kis stock ka chart dekhna hai?", false);
        }
        c2845aW0.R = this;
        c2845aW0.S = str;
        c2845aW0.W = 1;
        objH = this.a.h(str, c2845aW0);
        if (objH == xu) {
            return xu;
        }
        c4719hW0 = this;
        String str5 = (String) objH;
        if (str5 == null) {
            c4719hW0.getClass();
            return j(str);
        }
        C3644dV0 c3644dV1 = c4719hW0.a;
        c2845aW0.R = c4719hW0;
        c2845aW0.S = str;
        c2845aW0.T = str5;
        c2845aW0.W = 2;
        Object objD = c3644dV1.d(str5, "1y", c2845aW0);
        if (objD == xu) {
            return xu;
        }
        C4719hW0 c4719hW2 = c4719hW0;
        str2 = str;
        str3 = str5;
        objH = objD;
        c4719hW1 = c4719hW2;
        c0029Ag2 = (C0029Ag2) objH;
        if (c0029Ag2 == null) {
            c4719hW1.getClass();
            return j(str2);
        }
        C3644dV0 c3644dV2 = c4719hW1.a;
        c2845aW0.R = str3;
        c2845aW0.S = c0029Ag2;
        c2845aW0.T = null;
        c2845aW0.W = 3;
        objG = c3644dV2.g(str3, c2845aW0);
        if (objG == xu) {
            return xu;
        }
        str4 = str3;
        c0029Ag3 = c0029Ag2;
        objH = objG;
        c0029Ag4 = (C0029Ag2) objH;
        if (c0029Ag4 == null) {
            c0029Ag4 = c0029Ag3;
        }
        c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag3.j, c0029Ag4.f, c0029Ag4.g);
        if (c3495cw2H == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str4, " ke liye itne bars nahi mile ki indicators nikal sakein."), false);
        }
        ZoneId zoneId2 = C3911eV0.a;
        String strD2 = C3911eV0.d(str4, c0029Ag4.i);
        String strC2 = c3495cw2H.c();
        StringBuilder sb2 = new StringBuilder();
        AbstractC0707Gu0.p(sb2, c0029Ag4.b, " (", str4, ") — technical read (");
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(sb2, strD2, "):\n", strC2, "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, InterfaceC4174fU interfaceC4174fU) throws UnsupportedEncodingException {
        C3113bW0 c3113bW0;
        if (interfaceC4174fU instanceof C3113bW0) {
            c3113bW0 = (C3113bW0) interfaceC4174fU;
            int i = c3113bW0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3113bW0.U = i - Integer.MIN_VALUE;
            } else {
                c3113bW0 = new C3113bW0(this, interfaceC4174fU);
            }
        } else {
            c3113bW0 = new C3113bW0(this, interfaceC4174fU);
        }
        Object objF = c3113bW0.S;
        Object obj = XU.O;
        int i2 = c3113bW0.U;
        if (i2 == 0) {
            Gg3.i(objF);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis cheez ki market khabar chahiye?", false);
            }
            c3113bW0.R = str;
            c3113bW0.U = 1;
            C4273fq1 c4273fq1 = C3644dV0.a;
            objF = this.a.f(8, c3113bW0, str);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3113bW0.R;
            Gg3.i(objF);
        }
        List list = (List) objF;
        return list.isEmpty() ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' pe koi market headline nahi mili — search_web se general khabar dekh lo."), false) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Headlines for '", str, "':\n", AbstractC6552oM.Q(list, "\n", null, null, C3640dU0.a0, 30)), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, InterfaceC4174fU interfaceC4174fU) {
        C3380cW0 c3380cW0;
        C4719hW0 c4719hW0;
        if (interfaceC4174fU instanceof C3380cW0) {
            c3380cW0 = (C3380cW0) interfaceC4174fU;
            int i = c3380cW0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3380cW0.V = i - Integer.MIN_VALUE;
            } else {
                c3380cW0 = new C3380cW0(this, interfaceC4174fU);
            }
        } else {
            c3380cW0 = new C3380cW0(this, interfaceC4174fU);
        }
        Object objL = c3380cW0.T;
        XU xu = XU.O;
        int i2 = c3380cW0.V;
        if (i2 == 0) {
            Gg3.i(objL);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis stock ka bhav chahiye?", false);
            }
            c3380cW0.R = this;
            c3380cW0.S = str;
            c3380cW0.V = 1;
            objL = l(str, c3380cW0);
            if (objL == xu) {
                return xu;
            }
            c4719hW0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3380cW0.S;
            c4719hW0 = c3380cW0.R;
            Gg3.i(objL);
        }
        C0029Ag2 c0029Ag2 = (C0029Ag2) objL;
        if (c0029Ag2 != null) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(c0029Ag2.b(), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
        }
        c4719hW0.getClass();
        return j(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, InterfaceC4174fU interfaceC4174fU) {
        C3648dW0 c3648dW0;
        C4719hW0 c4719hW0;
        if (interfaceC4174fU instanceof C3648dW0) {
            c3648dW0 = (C3648dW0) interfaceC4174fU;
            int i = c3648dW0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3648dW0.U = i - Integer.MIN_VALUE;
            } else {
                c3648dW0 = new C3648dW0(this, interfaceC4174fU);
            }
        } else {
            c3648dW0 = new C3648dW0(this, interfaceC4174fU);
        }
        Object objH = c3648dW0.S;
        XU xu = XU.O;
        int i2 = c3648dW0.U;
        if (i2 != 0) {
            if (i2 == 1) {
                c4719hW0 = c3648dW0.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        c3648dW0.R = this;
        c3648dW0.U = 1;
        objH = this.a.h(str, c3648dW0);
        if (objH == xu) {
            return xu;
        }
        c4719hW0 = this;
        String str2 = (String) objH;
        if (str2 == null) {
            return null;
        }
        C3644dV0 c3644dV0 = c4719hW0.a;
        c3648dW0.R = null;
        c3648dW0.U = 2;
        objH = c3644dV0.g(str2, c3648dW0);
        return objH == xu ? xu : objH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, InterfaceC4174fU interfaceC4174fU) {
        C3915eW0 c3915eW0;
        if (interfaceC4174fU instanceof C3915eW0) {
            c3915eW0 = (C3915eW0) interfaceC4174fU;
            int i = c3915eW0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3915eW0.U = i - Integer.MIN_VALUE;
            } else {
                c3915eW0 = new C3915eW0(this, interfaceC4174fU);
            }
        } else {
            c3915eW0 = new C3915eW0(this, interfaceC4174fU);
        }
        Object objI = c3915eW0.S;
        XU xu = XU.O;
        int i2 = c3915eW0.U;
        if (i2 == 0) {
            Gg3.i(objI);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Kis company ka symbol dhoondhna hai?", false);
            }
            c3915eW0.R = str;
            c3915eW0.U = 1;
            C4273fq1 c4273fq1 = C3644dV0.a;
            objI = this.a.i(6, c3915eW0, str);
            if (objI == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3915eW0.R;
            Gg3.i(objI);
        }
        List list = (List) objI;
        return list.isEmpty() ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' se matching koi stock nahi mila."), false) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Matches for '", str, "':\n", AbstractC6552oM.Q(list, "\n", null, null, C3640dU0.b0, 30)), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object n(InterfaceC4174fU interfaceC4174fU) {
        C4183fW0 c4183fW0;
        String strK;
        if (interfaceC4174fU instanceof C4183fW0) {
            c4183fW0 = (C4183fW0) interfaceC4174fU;
            int i = c4183fW0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4183fW0.T = i - Integer.MIN_VALUE;
            } else {
                c4183fW0 = new C4183fW0(this, interfaceC4174fU);
            }
        } else {
            c4183fW0 = new C4183fW0(this, interfaceC4174fU);
        }
        Object objB = c4183fW0.R;
        XU xu = XU.O;
        int i2 = c4183fW0.T;
        if (i2 == 0) {
            Gg3.i(objB);
            List list = C3644dV0.c;
            c4183fW0.T = 1;
            objB = this.a.b(list, c4183fW0);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objB);
        }
        Map map = (Map) objB;
        if (map.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Market data nahi aaya — internet check karo, ya thodi der baad poocho.", false);
        }
        List<String> list2 = C3644dV0.c;
        ArrayList arrayList = new ArrayList();
        for (String str : list2) {
            C0029Ag2 c0029Ag2 = (C0029Ag2) map.get(str);
            if (c0029Ag2 == null) {
                strK = null;
            } else {
                String str2 = (String) C3644dV0.d.get(str);
                if (str2 != null) {
                    str = str2;
                }
                Double dA = c0029Ag2.a();
                double d = c0029Ag2.d;
                String str3 = "?";
                String str4 = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                String str5 = "";
                if (dA != null) {
                    double dDoubleValue = dA.doubleValue();
                    String str6 = dDoubleValue >= 0.0d ? "+" : "";
                    if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                        str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    }
                    String strJ = AbstractC1258Mc0.j(" (", str6, str3, "%)");
                    if (strJ != null) {
                        str5 = strJ;
                    }
                }
                strK = AbstractC7055qD2.k(str, ": ", str4, str5);
            }
            if (strK != null) {
                arrayList.add(strK);
            }
        }
        ZoneId zoneId = C3911eV0.a;
        return AbstractC0094Ax.r("success", "message", NK.g(C3911eV0.c(System.currentTimeMillis(), "^NSEI") ? "Indian market OPEN hai.\n" : "Indian market abhi BAND hai — ye last close hai.\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:63:0x013b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object o(String str, InterfaceC4174fU interfaceC4174fU) throws UnsupportedEncodingException {
        C4451gW0 c4451gW0;
        C4719hW0 c4719hW0;
        String str2;
        List list;
        Map map;
        ArrayList arrayList;
        C0029Ag2 c0029Ag2;
        double d;
        String str3;
        String str4;
        Double dA;
        String str5;
        double dDoubleValue;
        String str6;
        String strJ;
        String str7 = str;
        if (interfaceC4174fU instanceof C4451gW0) {
            c4451gW0 = (C4451gW0) interfaceC4174fU;
            int i = c4451gW0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4451gW0.V = i - Integer.MIN_VALUE;
            } else {
                c4451gW0 = new C4451gW0(this, interfaceC4174fU);
            }
        } else {
            c4451gW0 = new C4451gW0(this, interfaceC4174fU);
        }
        Object objJ = c4451gW0.T;
        XU xu = XU.O;
        int i2 = c4451gW0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                str7 = (String) c4451gW0.S;
                c4719hW0 = (C4719hW0) c4451gW0.R;
                Gg3.i(objJ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c4451gW0.S;
                str2 = (String) c4451gW0.R;
                Gg3.i(objJ);
            }
            map = (Map) objJ;
            List<String> listL0 = AbstractC6552oM.l0(list, 8);
            arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
            for (String strJ2 : listL0) {
                c0029Ag2 = (C0029Ag2) map.get(strJ2);
                if (c0029Ag2 == null) {
                    d = c0029Ag2.d;
                    str3 = "?";
                    if (!Double.isNaN(d) || Double.isInfinite(d)) {
                        str4 = "?";
                    } else {
                        str4 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                    }
                    dA = c0029Ag2.a();
                    str5 = "";
                    if (dA != null) {
                        dDoubleValue = dA.doubleValue();
                        if (dDoubleValue >= 0.0d) {
                            str6 = "+";
                        } else {
                            str6 = "";
                        }
                        if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                            str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        }
                        strJ = AbstractC1258Mc0.j(" ", str6, str3, "%");
                        if (strJ != null) {
                            str5 = strJ;
                        }
                    }
                    strJ2 = AbstractC1329Mu.j(AbstractC6079mb1.i(strJ2, " ("), c0029Ag2.b, "): ", str4, str5);
                }
                arrayList.add(strJ2);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Aaj ", str2, " me sabse zyada dekhe ja rahe tickers (popularity, performance nahi):\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
        }
        Gg3.i(objJ);
        String upperCase = AbstractC5868ln2.p0(2, str7).toUpperCase(Locale.ROOT);
        c4451gW0.R = this;
        c4451gW0.S = str7;
        c4451gW0.V = 1;
        C4273fq1 c4273fq1 = C3644dV0.a;
        objJ = this.a.j(10, c4451gW0, upperCase);
        if (objJ == xu) {
            return xu;
        }
        c4719hW0 = this;
        List list2 = (List) objJ;
        if (list2.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Trending list nahi aayi — thodi der baad try karo.", false);
        }
        C3644dV0 c3644dV0 = c4719hW0.a;
        List listL1 = AbstractC6552oM.l0(list2, 8);
        c4451gW0.R = str7;
        c4451gW0.S = list2;
        c4451gW0.V = 2;
        Object objB = c3644dV0.b(listL1, c4451gW0);
        if (objB == xu) {
            return xu;
        }
        str2 = str7;
        list = list2;
        objJ = objB;
        map = (Map) objJ;
        List<String> listL2 = AbstractC6552oM.l0(list, 8);
        arrayList = new ArrayList(AbstractC7088qM.r(listL2, 10));
        while (r1.hasNext()) {
            c0029Ag2 = (C0029Ag2) map.get(strJ2);
            if (c0029Ag2 == null) {
                d = c0029Ag2.d;
                str3 = "?";
                if (Double.isNaN(d)) {
                    str4 = "?";
                } else {
                    str4 = "?";
                }
                dA = c0029Ag2.a();
                str5 = "";
                if (dA != null) {
                    dDoubleValue = dA.doubleValue();
                    if (dDoubleValue >= 0.0d) {
                        str6 = "+";
                    } else {
                        str6 = "";
                    }
                    if (!Double.isNaN(dDoubleValue)) {
                        str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    }
                    strJ = AbstractC1258Mc0.j(" ", str6, str3, "%");
                    if (strJ != null) {
                        str5 = strJ;
                    }
                }
                strJ2 = AbstractC1329Mu.j(AbstractC6079mb1.i(strJ2, " ("), c0029Ag2.b, "): ", str4, str5);
            }
            arrayList.add(strJ2);
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Aaj ", str2, " me sabse zyada dekhe ja rahe tickers (popularity, performance nahi):\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
    }
}
