package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: cw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3495cw2 {
    public final double a;
    public final Double b;
    public final Double c;
    public final Double d;
    public final Double e;
    public final ZT0 f;
    public final C1825Ro g;
    public final Double h;
    public final Double i;
    public final Double j;
    public final Double k;
    public final Double l;
    public final Double m;
    public final Double n;
    public final Double o;
    public final Double p;
    public final Double q;
    public final Double r;
    public final EnumC3849eF2 s;
    public final int t;

    public C3495cw2(double d, Double d2, Double d3, Double d4, Double d5, ZT0 zt0, C1825Ro c1825Ro, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, EnumC3849eF2 enumC3849eF2, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = zt0;
        this.g = c1825Ro;
        this.h = d6;
        this.i = d7;
        this.j = d8;
        this.k = d9;
        this.l = d10;
        this.m = d11;
        this.n = d12;
        this.o = d13;
        this.p = d14;
        this.q = d15;
        this.r = d16;
        this.s = enumC3849eF2;
        this.t = i;
    }

    public static String a(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static double b(double d, double d2) {
        if (d2 == 0.0d) {
            return 0.0d;
        }
        return ((d - d2) / d2) * 100.0d;
    }

    public static String d(double d) {
        return NK.g(d >= 0.0d ? "+" : "", (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), "%");
    }

    public final String c() {
        String str;
        Double d;
        String strE;
        String strE2;
        String str2;
        String strConcat;
        String str3;
        StringBuilder sb = new StringBuilder();
        double d2 = this.a;
        sb.append("last close: ".concat(a(d2)));
        sb.append('\n');
        StringBuilder sbB = AbstractC2868ab2.b("trend: ", this.s.O, " (from ");
        sbB.append(this.t);
        sbB.append(" bars)");
        sb.append(sbB.toString());
        sb.append('\n');
        Double d3 = this.b;
        if (d3 != null) {
            double dDoubleValue = d3.doubleValue();
            sb.append(AbstractC6079mb1.f("SMA20: ", a(dDoubleValue), " (price is ", d(b(d2, dDoubleValue)), " vs it)"));
            sb.append('\n');
        }
        Double d4 = this.c;
        if (d4 != null) {
            double dDoubleValue2 = d4.doubleValue();
            sb.append(AbstractC6079mb1.f("SMA50: ", a(dDoubleValue2), " (price is ", d(b(d2, dDoubleValue2)), " vs it)"));
            sb.append('\n');
        }
        Double d5 = this.d;
        if (d5 != null) {
            double dDoubleValue3 = d5.doubleValue();
            sb.append(AbstractC6079mb1.f("SMA200: ", a(dDoubleValue3), " (price is ", d(b(d2, dDoubleValue3)), " vs it)"));
            sb.append('\n');
        }
        Double d6 = this.e;
        if (d6 != null) {
            double dDoubleValue4 = d6.doubleValue();
            if (dDoubleValue4 >= 70.0d) {
                str3 = "overbought zone";
            } else {
                str3 = dDoubleValue4 <= 30.0d ? "oversold zone" : "neutral zone";
            }
            sb.append("RSI(14): " + a(dDoubleValue4) + " — " + str3);
            sb.append('\n');
        }
        String str4 = "";
        ZT0 zt0 = this.f;
        if (zt0 != null) {
            Double d7 = zt0.c;
            if (d7 == null) {
                str2 = "";
            } else {
                str2 = d7.doubleValue() > 0.0d ? ", MACD above signal (bullish cross)" : ", MACD below signal (bearish cross)";
            }
            String strA = a(zt0.a);
            Double d8 = zt0.b;
            if (d8 == null || (strConcat = ", signal ".concat(a(d8.doubleValue()))) == null) {
                strConcat = "";
            }
            sb.append("MACD: line " + strA + strConcat + str2);
            sb.append('\n');
        }
        C1825Ro c1825Ro = this.g;
        if (c1825Ro != null) {
            String strA2 = a(c1825Ro.a);
            String strA3 = a(c1825Ro.b);
            String strA4 = a(c1825Ro.c);
            StringBuilder sbN = AbstractC0094Ax.n("Bollinger(20,2): ", strA2, " / ", strA3, " / ");
            sbN.append(strA4);
            sb.append(sbN.toString());
            sb.append('\n');
        }
        Double d9 = this.h;
        if (d9 != null) {
            String strA5 = a(d9.doubleValue());
            Double d10 = this.i;
            if (d10 == null || (strE2 = AbstractC6079mb1.e(" (", a(d10.doubleValue()), "% of price)")) == null) {
                strE2 = "";
            }
            sb.append("ATR(14): " + strA5 + strE2);
            sb.append('\n');
        }
        Double d11 = this.j;
        if (d11 != null && (d = this.k) != null) {
            String strA6 = a(d.doubleValue());
            String strA7 = a(d11.doubleValue());
            Double d12 = this.l;
            if (d12 != null && (strE = AbstractC6079mb1.e(" — price sits at ", a(d12.doubleValue()), "% of that range")) != null) {
                str4 = strE;
            }
            sb.append(AbstractC6079mb1.f("52-week range: ", strA6, " to ", strA7, str4));
            sb.append('\n');
        }
        Double d13 = this.m;
        if (d13 != null) {
            sb.append("1-week change: " + d(d13.doubleValue()));
            sb.append('\n');
        }
        Double d14 = this.n;
        if (d14 != null) {
            sb.append("1-month change: " + d(d14.doubleValue()));
            sb.append('\n');
        }
        Double d15 = this.o;
        if (d15 != null) {
            sb.append("3-month change: " + d(d15.doubleValue()));
            sb.append('\n');
        }
        Double d16 = this.p;
        if (d16 != null) {
            sb.append("nearest support (recent swing low): ".concat(a(d16.doubleValue())));
            sb.append('\n');
        }
        Double d17 = this.q;
        if (d17 != null) {
            sb.append("nearest resistance (recent swing high): ".concat(a(d17.doubleValue())));
            sb.append('\n');
        }
        Double d18 = this.r;
        if (d18 != null) {
            double dDoubleValue5 = d18.doubleValue();
            if (dDoubleValue5 >= 2.0d) {
                str = "unusually heavy";
            } else if (dDoubleValue5 >= 1.3d) {
                str = "above average";
            } else {
                str = dDoubleValue5 <= 0.6d ? "thin" : "normal";
            }
            sb.append("volume vs 20-bar average: " + a(dDoubleValue5) + "x — " + str);
            sb.append('\n');
        }
        return AbstractC6494o8.l(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3495cw2)) {
            return false;
        }
        C3495cw2 c3495cw2 = (C3495cw2) obj;
        return Double.compare(this.a, c3495cw2.a) == 0 && AbstractC2894ag3.b(this.b, c3495cw2.b) && AbstractC2894ag3.b(this.c, c3495cw2.c) && AbstractC2894ag3.b(this.d, c3495cw2.d) && AbstractC2894ag3.b(this.e, c3495cw2.e) && AbstractC2894ag3.b(this.f, c3495cw2.f) && AbstractC2894ag3.b(this.g, c3495cw2.g) && AbstractC2894ag3.b(this.h, c3495cw2.h) && AbstractC2894ag3.b(this.i, c3495cw2.i) && AbstractC2894ag3.b(this.j, c3495cw2.j) && AbstractC2894ag3.b(this.k, c3495cw2.k) && AbstractC2894ag3.b(this.l, c3495cw2.l) && AbstractC2894ag3.b(this.m, c3495cw2.m) && AbstractC2894ag3.b(this.n, c3495cw2.n) && AbstractC2894ag3.b(this.o, c3495cw2.o) && AbstractC2894ag3.b(this.p, c3495cw2.p) && AbstractC2894ag3.b(this.q, c3495cw2.q) && AbstractC2894ag3.b(this.r, c3495cw2.r) && this.s == c3495cw2.s && this.t == c3495cw2.t;
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.e;
        int iHashCode5 = (iHashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        ZT0 zt0 = this.f;
        int iHashCode6 = (iHashCode5 + (zt0 == null ? 0 : zt0.hashCode())) * 31;
        C1825Ro c1825Ro = this.g;
        int iHashCode7 = (iHashCode6 + (c1825Ro == null ? 0 : c1825Ro.hashCode())) * 31;
        Double d5 = this.h;
        int iHashCode8 = (iHashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.i;
        int iHashCode9 = (iHashCode8 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.j;
        int iHashCode10 = (iHashCode9 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.k;
        int iHashCode11 = (iHashCode10 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.l;
        int iHashCode12 = (iHashCode11 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.m;
        int iHashCode13 = (iHashCode12 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.n;
        int iHashCode14 = (iHashCode13 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.o;
        int iHashCode15 = (iHashCode14 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.p;
        int iHashCode16 = (iHashCode15 + (d13 == null ? 0 : d13.hashCode())) * 31;
        Double d14 = this.q;
        int iHashCode17 = (iHashCode16 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.r;
        return Integer.hashCode(this.t) + ((this.s.hashCode() + ((iHashCode17 + (d15 != null ? d15.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TechRead(last=");
        sb.append(this.a);
        sb.append(", sma20=");
        sb.append(this.b);
        sb.append(", sma50=");
        sb.append(this.c);
        sb.append(", sma200=");
        sb.append(this.d);
        sb.append(", rsi14=");
        sb.append(this.e);
        sb.append(", macd=");
        sb.append(this.f);
        sb.append(", bands=");
        sb.append(this.g);
        sb.append(", atr14=");
        sb.append(this.h);
        sb.append(", atrPct=");
        sb.append(this.i);
        sb.append(", high52=");
        sb.append(this.j);
        sb.append(", low52=");
        sb.append(this.k);
        sb.append(", rangePos=");
        sb.append(this.l);
        sb.append(", chg1w=");
        sb.append(this.m);
        sb.append(", chg1m=");
        sb.append(this.n);
        sb.append(", chg3m=");
        sb.append(this.o);
        sb.append(", support=");
        sb.append(this.p);
        sb.append(", resistance=");
        sb.append(this.q);
        sb.append(", volumeVsAvg=");
        sb.append(this.r);
        sb.append(", trend=");
        sb.append(this.s);
        sb.append(", bars=");
        return AbstractC3708dj.l(sb, this.t, ")");
    }
}
