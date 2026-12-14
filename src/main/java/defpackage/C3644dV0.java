package defpackage;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: dV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3644dV0 {
    public static final C4273fq1 a;
    public static final LinkedHashMap b;
    public static final List c;
    public static final Map d;
    public static final Map e;
    public static final List f;

    static {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(12L, timeUnit);
        a = AbstractC0094Ax.c(c4005eq1, 20L, timeUnit, c4005eq1);
        b = new LinkedHashMap(64);
        c = AbstractC6820pM.i("^NSEI", "^BSESN", "^NSEBANK", "^INDIAVIX", "INR=X", "^GSPC");
        d = PU0.g(new C5911ly1("^NSEI", "NIFTY 50"), new C5911ly1("^BSESN", "SENSEX"), new C5911ly1("^NSEBANK", "BANK NIFTY"), new C5911ly1("^INDIAVIX", "INDIA VIX"), new C5911ly1("INR=X", "USD/INR"), new C5911ly1("^GSPC", "S&P 500"), new C5911ly1("^IXIC", "NASDAQ"), new C5911ly1("GC=F", "GOLD"));
        e = PU0.g(new C5911ly1("btc", "BTC"), new C5911ly1("bitcoin", "BTC"), new C5911ly1("eth", "ETH"), new C5911ly1("ether", "ETH"), new C5911ly1("ethereum", "ETH"), new C5911ly1("sol", "SOL"), new C5911ly1("solana", "SOL"), new C5911ly1("doge", "DOGE"), new C5911ly1("dogecoin", "DOGE"), new C5911ly1("xrp", "XRP"), new C5911ly1("ripple", "XRP"), new C5911ly1("ada", "ADA"), new C5911ly1("cardano", "ADA"), new C5911ly1("bnb", "BNB"), new C5911ly1("matic", "MATIC"), new C5911ly1("polygon", "MATIC"), new C5911ly1("usdt", "USDT"), new C5911ly1("tether", "USDT"), new C5911ly1("ltc", "LTC"), new C5911ly1("litecoin", "LTC"), new C5911ly1("trx", "TRX"), new C5911ly1("tron", "TRX"), new C5911ly1("shib", "SHIB"), new C5911ly1("pepe", "PEPE"));
        f = AbstractC6820pM.i("1d", "5d", "1mo", "3mo", "6mo", "1y", "5y");
    }

    public static final int a(C3644dV0 c3644dV0, C1109Kq2 c1109Kq2) {
        c3644dV0.getClass();
        String upperCase = c1109Kq2.c.toUpperCase(Locale.ROOT);
        String str = c1109Kq2.d;
        int i = 0;
        int i2 = (AbstractC2894ag3.b(str, "equity") || AbstractC2894ag3.b(str, "index") || AbstractC2894ag3.b(str, "cryptocurrency")) ? 0 : 1;
        if (!AbstractC5868ln2.x(upperCase, "NSE", false) && !upperCase.equals("NSI")) {
            if (AbstractC5868ln2.x(upperCase, "BSE", false) || upperCase.equals("BOM")) {
                i = 1;
            } else {
                i = (AbstractC5868ln2.x(upperCase, "NASDAQ", false) || AbstractC5868ln2.x(upperCase, "NYSE", false) || upperCase.equals("NMS") || upperCase.equals("NYQ")) ? 2 : 3;
            }
        }
        return (i2 * 10) + i;
    }

    public final Object b(List list, InterfaceC4174fU interfaceC4174fU) {
        return list.isEmpty() ? R50.O : F63.g(new WU0(list, A42.a(4), this, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:123:0x0200  */
    /* JADX WARN: Code duplicated, block: B:126:0x020d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0216  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e1 A[PHI: r8
  0x02e1: PHI (r8v17 java.lang.Double) = (r8v16 java.lang.Double), (r8v21 java.lang.Double) binds: [B:159:0x02c5, B:163:0x02de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        XU0 xu0;
        C0029Ag2 c0029Ag2;
        Object obj;
        C3644dV0 c3644dV0;
        String str4;
        String str5;
        Double d2;
        JSONArray jSONArray;
        C3348cO0 c3348cO0;
        int i;
        double dDoubleValue;
        C3348cO0 c3348cO1;
        double dMax;
        double dMin;
        long jOptLong;
        Double d3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONArray jSONArrayOptJSONArray2;
        if (interfaceC4174fU instanceof XU0) {
            xu0 = (XU0) interfaceC4174fU;
            int i2 = xu0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xu0.W = i2 - Integer.MIN_VALUE;
            } else {
                xu0 = new XU0(this, interfaceC4174fU);
            }
        } else {
            xu0 = new XU0(this, interfaceC4174fU);
        }
        Object obj2 = xu0.U;
        XU xu = XU.O;
        int i3 = xu0.W;
        int i4 = 0;
        if (i3 == 0) {
            Gg3.i(obj2);
            String upperCase = AbstractC5868ln2.s0(str).toString().toUpperCase(Locale.ROOT);
            if (upperCase.length() == 0) {
                return null;
            }
            String strK = AbstractC1258Mc0.k(upperCase, "|", str2, "|", str3);
            long j = AbstractC8011tn2.l(str3, "m", false) ? 30000L : 900000L;
            LinkedHashMap linkedHashMap = b;
            synchronized (linkedHashMap) {
                c0029Ag2 = (C0029Ag2) linkedHashMap.get(strK);
                if (c0029Ag2 == null) {
                    c0029Ag2 = null;
                } else if (System.currentTimeMillis() - c0029Ag2.k > j) {
                    linkedHashMap.remove(strK);
                    c0029Ag2 = null;
                }
            }
            if (c0029Ag2 != null) {
                return c0029Ag2;
            }
            StringBuilder sbN = AbstractC0094Ax.n("https://query1.finance.yahoo.com/v8/finance/chart/", URLEncoder.encode(upperCase, "UTF-8"), "?range=", str2, "&interval=");
            sbN.append(str3);
            String string = sbN.toString();
            xu0.R = this;
            xu0.S = upperCase;
            xu0.T = strK;
            xu0.W = 1;
            obj = null;
            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new YU0(string, this, null), xu0);
            if (objH == xu) {
                return xu;
            }
            c3644dV0 = this;
            str4 = upperCase;
            obj2 = objH;
            str5 = strK;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str5 = xu0.T;
            str4 = xu0.S;
            c3644dV0 = xu0.R;
            Gg3.i(obj2);
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj2;
        if (jSONObject == null) {
            return obj;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("chart");
        JSONObject jSONObjectOptJSONObject3 = (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("result")) == null) ? null : jSONArrayOptJSONArray2.optJSONObject(0);
        if (jSONObjectOptJSONObject3 == null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("chart");
            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("error")) != null && (strOptString = jSONObjectOptJSONObject.optString("description")) != null && AbstractC8011tn2.o(strOptString)) {
            }
            c3644dV0.getClass();
            return null;
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject3.optJSONObject("meta");
        if (jSONObjectOptJSONObject5 == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3.optJSONObject("indicators");
        JSONObject jSONObjectOptJSONObject7 = (jSONObjectOptJSONObject6 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject6.optJSONArray("quote")) == null) ? null : jSONArrayOptJSONArray.optJSONObject(0);
        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("timestamp");
        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONArray("close") : null;
        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONArray("open") : null;
        JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONArray("high") : null;
        JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONArray("low") : null;
        JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.optJSONArray("volume") : null;
        C3348cO0 c3348cO2 = new C3348cO0();
        int iMin = Math.min(jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.length() : 0, jSONArrayOptJSONArray4 != null ? jSONArrayOptJSONArray4.length() : 0);
        while (i4 < iMin) {
            double dOptDouble = jSONArrayOptJSONArray4.optDouble(i4);
            String str6 = str4;
            if (Double.isNaN(dOptDouble)) {
                jSONArray = jSONArrayOptJSONArray5;
                c3348cO0 = c3348cO2;
                i = iMin;
            } else {
                if (jSONArrayOptJSONArray5 != null) {
                    Double d4 = new Double(jSONArrayOptJSONArray5.optDouble(i4));
                    if (!(!Double.isNaN(d4.doubleValue()))) {
                        d4 = null;
                    }
                    if (d4 != null) {
                        dDoubleValue = d4.doubleValue();
                    } else {
                        dDoubleValue = dOptDouble;
                    }
                } else {
                    dDoubleValue = dOptDouble;
                }
                if (jSONArrayOptJSONArray6 != null) {
                    c3348cO1 = c3348cO2;
                    i = iMin;
                    jSONArray = jSONArrayOptJSONArray5;
                    Double d5 = new Double(jSONArrayOptJSONArray6.optDouble(i4));
                    if (!(!Double.isNaN(d5.doubleValue()))) {
                        d5 = null;
                    }
                    if (d5 != null) {
                        dMax = d5.doubleValue();
                    }
                    double d6 = dMax;
                    if (jSONArrayOptJSONArray7 != null) {
                        d3 = new Double(jSONArrayOptJSONArray7.optDouble(i4));
                        if (!(!Double.isNaN(d3.doubleValue()))) {
                            d3 = null;
                        }
                        if (d3 != null) {
                            dMin = d3.doubleValue();
                        } else {
                            dMin = Math.min(dDoubleValue, dOptDouble);
                        }
                    } else {
                        dMin = Math.min(dDoubleValue, dOptDouble);
                    }
                    double d7 = dMin;
                    long jOptLong2 = jSONArrayOptJSONArray3.optLong(i4);
                    if (jSONArrayOptJSONArray8 != null) {
                        jOptLong = jSONArrayOptJSONArray8.optLong(i4, 0L);
                    } else {
                        jOptLong = 0;
                    }
                    C2597Yz c2597Yz = new C2597Yz(jOptLong2, dDoubleValue, d6, d7, dOptDouble, jOptLong);
                    c3348cO0 = c3348cO1;
                    c3348cO0.add(c2597Yz);
                } else {
                    jSONArray = jSONArrayOptJSONArray5;
                    c3348cO1 = c3348cO2;
                    i = iMin;
                }
                dMax = Math.max(dDoubleValue, dOptDouble);
                double d8 = dMax;
                if (jSONArrayOptJSONArray7 != null) {
                    d3 = new Double(jSONArrayOptJSONArray7.optDouble(i4));
                    if (!(!Double.isNaN(d3.doubleValue()))) {
                        d3 = null;
                    }
                    if (d3 != null) {
                        dMin = d3.doubleValue();
                    } else {
                        dMin = Math.min(dDoubleValue, dOptDouble);
                    }
                } else {
                    dMin = Math.min(dDoubleValue, dOptDouble);
                }
                double d9 = dMin;
                long jOptLong3 = jSONArrayOptJSONArray3.optLong(i4);
                if (jSONArrayOptJSONArray8 != null) {
                    jOptLong = jSONArrayOptJSONArray8.optLong(i4, 0L);
                } else {
                    jOptLong = 0;
                }
                C2597Yz c2597Yz2 = new C2597Yz(jOptLong3, dDoubleValue, d8, d9, dOptDouble, jOptLong);
                c3348cO0 = c3348cO1;
                c3348cO0.add(c2597Yz2);
            }
            i4++;
            str4 = str6;
            c3348cO2 = c3348cO0;
            iMin = i;
            jSONArrayOptJSONArray5 = jSONArray;
        }
        String str7 = str4;
        C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO2);
        Double d10 = new Double(jSONObjectOptJSONObject5.optDouble("regularMarketPrice"));
        if (!(!Double.isNaN(d10.doubleValue()))) {
            d10 = null;
        }
        if (d10 == null) {
            C2597Yz c2597Yz3 = (C2597Yz) AbstractC6552oM.S(c3348cO0C);
            d10 = c2597Yz3 != null ? new Double(c2597Yz3.e) : null;
            if (d10 == null) {
                return null;
            }
        }
        double dDoubleValue2 = d10.doubleValue();
        String strOptString2 = jSONObjectOptJSONObject5.optString("symbol");
        String str8 = AbstractC8011tn2.o(strOptString2) ? str7 : strOptString2;
        String strOptString3 = jSONObjectOptJSONObject5.optString("longName");
        if (AbstractC8011tn2.o(strOptString3)) {
            strOptString3 = jSONObjectOptJSONObject5.optString("shortName");
        }
        String str9 = AbstractC8011tn2.o(strOptString3) ? str7 : strOptString3;
        String strOptString4 = jSONObjectOptJSONObject5.optString("currency");
        Double d11 = new Double(jSONObjectOptJSONObject5.optDouble("chartPreviousClose"));
        double dDoubleValue3 = d11.doubleValue();
        if (Double.isNaN(dDoubleValue3) || dDoubleValue3 == 0.0d) {
            d11 = null;
        }
        if (d11 == null) {
            d11 = new Double(jSONObjectOptJSONObject5.optDouble("previousClose"));
            double dDoubleValue4 = d11.doubleValue();
            if (Double.isNaN(dDoubleValue4) || dDoubleValue4 == 0.0d) {
                d2 = null;
            } else {
                d2 = d11;
            }
        } else {
            d2 = d11;
        }
        Double d12 = new Double(jSONObjectOptJSONObject5.optDouble("fiftyTwoWeekHigh"));
        Double d13 = Double.isNaN(d12.doubleValue()) ^ true ? d12 : null;
        Double d14 = new Double(jSONObjectOptJSONObject5.optDouble("fiftyTwoWeekLow"));
        Double d15 = Double.isNaN(d14.doubleValue()) ^ true ? d14 : null;
        Long l = new Long(jSONObjectOptJSONObject5.optLong("regularMarketVolume", -1L));
        Long l2 = l.longValue() > 0 ? l : null;
        Long l3 = new Long(jSONObjectOptJSONObject5.optLong("regularMarketTime", 0L));
        C0029Ag2 c0029Ag3 = new C0029Ag2(str8, str9, strOptString4, dDoubleValue2, d2, d13, d15, l2, l3.longValue() > 0 ? l3 : null, c3348cO0C, System.currentTimeMillis());
        LinkedHashMap linkedHashMap2 = b;
        synchronized (linkedHashMap2) {
            linkedHashMap2.put(str5, c0029Ag3);
            while (true) {
                LinkedHashMap linkedHashMap3 = b;
                if (linkedHashMap3.size() > 200) {
                    linkedHashMap3.remove(AbstractC6552oM.H(linkedHashMap3.keySet()));
                }
            }
        }
        return c0029Ag3;
    }

    public final Object d(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        return c(str, str2, (str2.equals("5y") || str2.equals("max")) ? "1wk" : "1d", interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    public final Object e(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        int iHashCode = str2.hashCode();
        String str3 = "1d";
        if (iHashCode != 1619) {
            if (iHashCode != 1640) {
                if (iHashCode != 1743) {
                    if (iHashCode != 50579) {
                    }
                } else if (str2.equals("5d")) {
                    str3 = "30m";
                } else {
                    str3 = "1wk";
                }
            } else if (!str2.equals("1y")) {
                str3 = "1wk";
            }
        } else if (str2.equals("1d")) {
            str3 = "5m";
        } else {
            str3 = "1wk";
        }
        return c(str, str2, str3, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable f(int i, InterfaceC4174fU interfaceC4174fU, String str) throws UnsupportedEncodingException {
        ZU0 zu0;
        JSONArray jSONArrayOptJSONArray;
        C7474rn1 c7474rn1;
        if (interfaceC4174fU instanceof ZU0) {
            zu0 = (ZU0) interfaceC4174fU;
            int i2 = zu0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zu0.T = i2 - Integer.MIN_VALUE;
            } else {
                zu0 = new ZU0(this, interfaceC4174fU);
            }
        } else {
            zu0 = new ZU0(this, interfaceC4174fU);
        }
        Object objH = zu0.R;
        XU xu = XU.O;
        int i3 = zu0.T;
        if (i3 == 0) {
            Gg3.i(objH);
            String str2 = "https://query1.finance.yahoo.com/v1/finance/search?q=" + URLEncoder.encode(str, "UTF-8") + "&quotesCount=0&newsCount=" + AbstractC9316yf3.i(i, 1, 20);
            zu0.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new YU0(str2, this, null), zu0);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        JSONObject jSONObject = (JSONObject) objH;
        Q50 q50 = Q50.O;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("news")) == null) {
            return q50;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
            if (jSONObjectOptJSONObject == null) {
                c7474rn1 = null;
            } else {
                String strJ = AbstractC0094Ax.j("title", jSONObjectOptJSONObject);
                if (strJ.length() == 0) {
                    c7474rn1 = null;
                } else {
                    c7474rn1 = new C7474rn1(strJ, jSONObjectOptJSONObject.optLong("providerPublishTime"), jSONObjectOptJSONObject.optString("publisher"), jSONObjectOptJSONObject.optString("link"));
                }
            }
            if (c7474rn1 != null) {
                arrayList.add(c7474rn1);
            }
        }
        return arrayList;
    }

    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) {
        return c(str, "1d", "5m", interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, InterfaceC4174fU interfaceC4174fU) {
        C2841aV0 c2841aV0;
        C3644dV0 c3644dV0;
        String str2;
        String str3;
        int length;
        C1109Kq2 c1109Kq2;
        if (interfaceC4174fU instanceof C2841aV0) {
            c2841aV0 = (C2841aV0) interfaceC4174fU;
            int i = c2841aV0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2841aV0.W = i - Integer.MIN_VALUE;
            } else {
                c2841aV0 = new C2841aV0(this, interfaceC4174fU);
            }
        } else {
            c2841aV0 = new C2841aV0(this, interfaceC4174fU);
        }
        Object objG = c2841aV0.U;
        XU xu = XU.O;
        int i2 = c2841aV0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str3 = c2841aV0.T;
                str2 = c2841aV0.S;
                c3644dV0 = c2841aV0.R;
                Gg3.i(objG);
            } else if (i2 == 2) {
                str3 = c2841aV0.T;
                str2 = c2841aV0.S;
                c3644dV0 = c2841aV0.R;
                Gg3.i(objG);
                if (objG != null) {
                    return AbstractC3708dj.j(str3, ".NS");
                }
                c2841aV0.R = null;
                c2841aV0.S = null;
                c2841aV0.T = null;
                c2841aV0.W = 3;
                objG = c3644dV0.i(6, c2841aV0, str2);
                if (objG == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objG);
            }
            c1109Kq2 = (C1109Kq2) AbstractC6552oM.K((List) objG);
            if (c1109Kq2 != null) {
                return c1109Kq2.a;
            }
            return null;
        }
        Gg3.i(objG);
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        String upperCase = string.toUpperCase(Locale.ROOT);
        c2841aV0.R = this;
        c2841aV0.S = string;
        c2841aV0.T = upperCase;
        c2841aV0.W = 1;
        Object objG2 = g(upperCase, c2841aV0);
        if (objG2 == xu) {
            return xu;
        }
        c3644dV0 = this;
        str2 = string;
        str3 = upperCase;
        objG = objG2;
        if (objG != null) {
            return str3;
        }
        if (!AbstractC5868ln2.y(str3, '.') && !AbstractC5868ln2.y(str3, '-') && !AbstractC5868ln2.y(str3, '=') && !AbstractC8011tn2.u(str3, "^", false) && 2 <= (length = str3.length()) && length < 13) {
            String strConcat = str3.concat(".NS");
            c2841aV0.R = c3644dV0;
            c2841aV0.S = str2;
            c2841aV0.T = str3;
            c2841aV0.W = 2;
            objG = c3644dV0.g(strConcat, c2841aV0);
            if (objG == xu) {
                return xu;
            }
            if (objG != null) {
                return AbstractC3708dj.j(str3, ".NS");
            }
        }
        c2841aV0.R = null;
        c2841aV0.S = null;
        c2841aV0.T = null;
        c2841aV0.W = 3;
        objG = c3644dV0.i(6, c2841aV0, str2);
        if (objG == xu) {
            return xu;
        }
        c1109Kq2 = (C1109Kq2) AbstractC6552oM.K((List) objG);
        if (c1109Kq2 != null) {
            return c1109Kq2.a;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i, InterfaceC4174fU interfaceC4174fU, String str) {
        C3109bV0 c3109bV0;
        C3644dV0 c3644dV0;
        JSONArray jSONArrayOptJSONArray;
        C1109Kq2 c1109Kq2;
        if (interfaceC4174fU instanceof C3109bV0) {
            c3109bV0 = (C3109bV0) interfaceC4174fU;
            int i2 = c3109bV0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3109bV0.U = i2 - Integer.MIN_VALUE;
            } else {
                c3109bV0 = new C3109bV0(this, interfaceC4174fU);
            }
        } else {
            c3109bV0 = new C3109bV0(this, interfaceC4174fU);
        }
        Object objH = c3109bV0.S;
        XU xu = XU.O;
        int i3 = c3109bV0.U;
        if (i3 == 0) {
            Gg3.i(objH);
            String strI = AbstractC0094Ax.i("https://query1.finance.yahoo.com/v1/finance/search?q=", URLEncoder.encode(str, "UTF-8"), "&quotesCount=", AbstractC9316yf3.i(i, 1, 15), "&newsCount=0");
            c3109bV0.R = this;
            c3109bV0.U = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new YU0(strI, this, null), c3109bV0);
            if (objH == xu) {
                return xu;
            }
            c3644dV0 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3644dV0 = c3109bV0.R;
            Gg3.i(objH);
        }
        JSONObject jSONObject = (JSONObject) objH;
        Q50 q50 = Q50.O;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("quotes")) == null) {
            return q50;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it.a());
            if (jSONObjectOptJSONObject == null) {
                c1109Kq2 = null;
            } else {
                String strJ = AbstractC0094Ax.j("symbol", jSONObjectOptJSONObject);
                if (strJ.length() == 0) {
                    c1109Kq2 = null;
                } else {
                    String strOptString = jSONObjectOptJSONObject.optString("shortname");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = jSONObjectOptJSONObject.optString("longname");
                    }
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = strJ;
                    }
                    String strOptString2 = jSONObjectOptJSONObject.optString("exchDisp");
                    if (AbstractC8011tn2.o(strOptString2)) {
                        strOptString2 = jSONObjectOptJSONObject.optString("exchange");
                    }
                    c1109Kq2 = new C1109Kq2(strJ, strOptString, strOptString2, jSONObjectOptJSONObject.optString("quoteType").toLowerCase(Locale.ROOT));
                }
            }
            if (c1109Kq2 != null) {
                arrayList.add(c1109Kq2);
            }
        }
        return AbstractC6552oM.k0(arrayList, new G30(c3644dV0, 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable j(int i, InterfaceC4174fU interfaceC4174fU, String str) throws UnsupportedEncodingException {
        C3376cV0 c3376cV0;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        if (interfaceC4174fU instanceof C3376cV0) {
            c3376cV0 = (C3376cV0) interfaceC4174fU;
            int i2 = c3376cV0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3376cV0.T = i2 - Integer.MIN_VALUE;
            } else {
                c3376cV0 = new C3376cV0(this, interfaceC4174fU);
            }
        } else {
            c3376cV0 = new C3376cV0(this, interfaceC4174fU);
        }
        Object objH = c3376cV0.R;
        XU xu = XU.O;
        int i3 = c3376cV0.T;
        if (i3 == 0) {
            Gg3.i(objH);
            String str2 = "https://query1.finance.yahoo.com/v1/finance/trending/" + URLEncoder.encode(str, "UTF-8") + "?count=" + AbstractC9316yf3.i(i, 1, 20);
            c3376cV0.T = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new YU0(str2, this, null), c3376cV0);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        JSONObject jSONObject = (JSONObject) objH;
        Q50 q50 = Q50.O;
        if (jSONObject == null) {
            return q50;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("finance");
        JSONArray jSONArrayOptJSONArray2 = (jSONObjectOptJSONObject2 == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("result")) == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) ? null : jSONObjectOptJSONObject.optJSONArray("quotes");
        if (jSONArrayOptJSONArray2 == null) {
            return q50;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(it.a());
            if (jSONObjectOptJSONObject3 == null || (strOptString = jSONObjectOptJSONObject3.optString("symbol")) == null || !(!AbstractC8011tn2.o(strOptString))) {
                strOptString = null;
            }
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }
}
