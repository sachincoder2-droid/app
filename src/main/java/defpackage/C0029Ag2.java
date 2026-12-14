package defpackage;

import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Ag2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0029Ag2 {
    public final String a;
    public final String b;
    public final String c;
    public final double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final Long h;
    public final Long i;
    public final List j;
    public final long k;

    public C0029Ag2(String str, String str2, String str3, double d, Double d2, Double d3, Double d4, Long l, Long l2, C3348cO0 c3348cO0, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = l;
        this.i = l2;
        this.j = c3348cO0;
        this.k = j;
    }

    public final Double a() {
        Double d = this.e;
        if (d == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        if (dDoubleValue == 0.0d) {
            return null;
        }
        return Double.valueOf(((this.d - dDoubleValue) / dDoubleValue) * 100.0d);
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        String str = this.b;
        boolean zO = AbstractC8011tn2.o(str);
        String str2 = this.a;
        if (zO) {
            str = str2;
        }
        AbstractC0707Gu0.p(sb, str, " (", str2, "): ");
        double d = this.d;
        String str3 = "?";
        sb.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
        sb.append(' ');
        String str4 = this.c;
        if (AbstractC8011tn2.o(str4)) {
            str4 = "";
        }
        sb.append(str4);
        sb.append(' ');
        Double dA = a();
        if (dA != null) {
            double dDoubleValue = dA.doubleValue();
            sb.append(dDoubleValue >= 0.0d ? "+" : "");
            if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
            }
            sb.append(str3);
            sb.append("% today");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneId = C3911eV0.a;
        int iC = AbstractC0094Ax.C(C3911eV0.a(str2, this.i, jCurrentTimeMillis));
        if (iC == 1) {
            sb.append(" — market closed, this is the last close");
        } else if (iC == 2) {
            sb.append(" — feed hasn't updated (likely a market holiday)");
        }
        return AbstractC5868ln2.s0(AbstractC8011tn2.r(sb.toString(), "  ", " ", false)).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0029Ag2)) {
            return false;
        }
        C0029Ag2 c0029Ag2 = (C0029Ag2) obj;
        return AbstractC2894ag3.b(this.a, c0029Ag2.a) && AbstractC2894ag3.b(this.b, c0029Ag2.b) && AbstractC2894ag3.b(this.c, c0029Ag2.c) && Double.compare(this.d, c0029Ag2.d) == 0 && AbstractC2894ag3.b(this.e, c0029Ag2.e) && AbstractC2894ag3.b(this.f, c0029Ag2.f) && AbstractC2894ag3.b(this.g, c0029Ag2.g) && AbstractC2894ag3.b(this.h, c0029Ag2.h) && AbstractC2894ag3.b(this.i, c0029Ag2.i) && AbstractC2894ag3.b(this.j, c0029Ag2.j) && this.k == c0029Ag2.k;
    }

    public final int hashCode() {
        int iH = AbstractC7055qD2.h(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
        Double d = this.e;
        int iHashCode = (iH + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.g;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Long l = this.h;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.i;
        return Long.hashCode(this.k) + AbstractC9355yo2.e(this.j, (iHashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", currency=");
        sb.append(this.c);
        sb.append(", price=");
        sb.append(this.d);
        sb.append(", prevClose=");
        sb.append(this.e);
        sb.append(", high52=");
        sb.append(this.f);
        sb.append(", low52=");
        sb.append(this.g);
        sb.append(", volume=");
        sb.append(this.h);
        sb.append(", asOfSec=");
        sb.append(this.i);
        sb.append(", candles=");
        sb.append(this.j);
        sb.append(", fetchedAt=");
        return AbstractC3708dj.i(this.k, ")", sb);
    }
}
