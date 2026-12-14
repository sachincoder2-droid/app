package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DW0 {
    public final int a;
    public final String b;
    public final EnumC4438gT c;
    public final YS d;
    public final String e;
    public final int f;
    public final String g;
    public final String h;
    public final long i;
    public final int j;
    public final int k;
    public final String l;
    public final List m;
    public final int n;
    public final String o;

    public DW0(int i, String str, EnumC4438gT enumC4438gT, YS ys, String str2, int i2, String str3, String str4, long j, int i3, int i4, String str5, List list, int i5, String str6, int i6) {
        EnumC4438gT enumC4438gT2 = (i6 & 4) != 0 ? EnumC4438gT.R : enumC4438gT;
        YS ys2 = (i6 & 8) != 0 ? YS.R : ys;
        String str7 = (i6 & 16) != 0 ? "" : str2;
        int i7 = (i6 & 32) != 0 ? 0 : i2;
        String str8 = (i6 & 64) != 0 ? "" : str3;
        String str9 = (i6 & 128) != 0 ? "" : str4;
        long j2 = (i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j;
        int i8 = (i6 & 512) != 0 ? 30 : i3;
        int i9 = (i6 & 1024) != 0 ? 6 : i4;
        String str10 = (i6 & 2048) != 0 ? "" : str5;
        List list2 = (i6 & 4096) != 0 ? Q50.O : list;
        int i10 = (i6 & 8192) != 0 ? 0 : i5;
        String str11 = (i6 & 16384) == 0 ? str6 : "";
        this.a = i;
        this.b = str;
        this.c = enumC4438gT2;
        this.d = ys2;
        this.e = str7;
        this.f = i7;
        this.g = str8;
        this.h = str9;
        this.i = j2;
        this.j = i8;
        this.k = i9;
        this.l = str10;
        this.m = list2;
        this.n = i10;
        this.o = str11;
    }

    public final String a() {
        String strL;
        int i = this.a;
        int iC = AbstractC0094Ax.C(i);
        String strP0 = this.b;
        if (iC == 4) {
            if (AbstractC8011tn2.o(strP0)) {
                strP0 = AbstractC5868ln2.p0(40, this.h);
            }
            strL = "Repurpose: " + ((Object) strP0);
        } else if (iC == 5) {
            strL = AbstractC3708dj.l(new StringBuilder(), this.f, " din ka content calendar");
        } else if (iC != 10) {
            strL = iC != 11 ? NK.g(AbstractC0707Gu0.e(i), ": ", strP0) : "Trend ideas";
        } else {
            strL = "Competitor research: ".concat(AbstractC5868ln2.p0(50, AbstractC6552oM.Q(this.m, ", ", null, null, null, 62)));
        }
        return AbstractC5868ln2.p0(90, strL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DW0)) {
            return false;
        }
        DW0 dw0 = (DW0) obj;
        return this.a == dw0.a && AbstractC2894ag3.b(this.b, dw0.b) && this.c == dw0.c && this.d == dw0.d && AbstractC2894ag3.b(this.e, dw0.e) && this.f == dw0.f && AbstractC2894ag3.b(this.g, dw0.g) && AbstractC2894ag3.b(this.h, dw0.h) && this.i == dw0.i && this.j == dw0.j && this.k == dw0.k && AbstractC2894ag3.b(this.l, dw0.l) && AbstractC2894ag3.b(this.m, dw0.m) && this.n == dw0.n && AbstractC2894ag3.b(this.o, dw0.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + AbstractC0707Gu0.q(this.n, AbstractC9355yo2.e(this.m, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.k, AbstractC0707Gu0.q(this.j, PU1.b(this.i, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.f, AbstractC9355yo2.d((this.d.hashCode() + ((this.c.hashCode() + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31)) * 31)) * 31, this.e, 31), 31), this.g, 31), this.h, 31), 31), 31), 31), this.l, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarketingJob(kind=");
        sb.append(AbstractC0707Gu0.u(this.a));
        sb.append(", topic=");
        sb.append(this.b);
        sb.append(", platform=");
        sb.append(this.c);
        sb.append(", contentKind=");
        sb.append(this.d);
        sb.append(", pillar=");
        sb.append(this.e);
        sb.append(", days=");
        sb.append(this.f);
        sb.append(", budget=");
        sb.append(this.g);
        sb.append(", source=");
        sb.append(this.h);
        sb.append(", itemId=");
        sb.append(this.i);
        sb.append(", reelSeconds=");
        sb.append(this.j);
        sb.append(", slideCount=");
        sb.append(this.k);
        sb.append(", location=");
        sb.append(this.l);
        sb.append(", targets=");
        sb.append(this.m);
        sb.append(", rating=");
        sb.append(this.n);
        sb.append(", tone=");
        return NK.h(sb, this.o, ")");
    }
}
