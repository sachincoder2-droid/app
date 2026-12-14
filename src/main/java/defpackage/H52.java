package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class H52 {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;
    public final List e;
    public final String f;
    public final String g;
    public final N12 h;
    public final List i;
    public final String j;
    public final GB2 k;
    public final int l;
    public final GA0 m;
    public final EnumC8831wr2 n;
    public final int o;

    public H52(String str, int i, int i2, Integer num, List list, String str2, String str3, N12 n12, List list2, String str4, GB2 gb2, int i3, GA0 ga0, EnumC8831wr2 enumC8831wr2, int i4, int i5) {
        Integer num2 = (i5 & 8) != 0 ? null : num;
        List list3 = (i5 & 16) == 0 ? list : Q50.O;
        String str5 = (i5 & 32) != 0 ? null : str2;
        String str6 = (i5 & 64) != 0 ? null : str3;
        String str7 = (i5 & 512) != 0 ? null : str4;
        GB2 gb3 = (i5 & 1024) != 0 ? null : gb2;
        int i6 = (i5 & 2048) != 0 ? 1 : i3;
        GA0 ga1 = (i5 & 4096) != 0 ? null : ga0;
        EnumC8831wr2 enumC8831wr3 = (i5 & 8192) == 0 ? enumC8831wr2 : null;
        int i7 = (i5 & 16384) != 0 ? 0 : i4;
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = num2;
        this.e = list3;
        this.f = str5;
        this.g = str6;
        this.h = n12;
        this.i = list2;
        this.j = str7;
        this.k = gb3;
        this.l = i6;
        this.m = ga1;
        this.n = enumC8831wr3;
        this.o = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H52)) {
            return false;
        }
        H52 h52 = (H52) obj;
        return AbstractC2894ag3.b(this.a, h52.a) && this.b == h52.b && this.c == h52.c && AbstractC2894ag3.b(this.d, h52.d) && AbstractC2894ag3.b(this.e, h52.e) && AbstractC2894ag3.b(this.f, h52.f) && AbstractC2894ag3.b(this.g, h52.g) && this.h == h52.h && AbstractC2894ag3.b(this.i, h52.i) && AbstractC2894ag3.b(this.j, h52.j) && this.k == h52.k && this.l == h52.l && this.m == h52.m && this.n == h52.n && this.o == h52.o;
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.d;
        int iE = AbstractC9355yo2.e(this.e, (iQ + (num == null ? 0 : num.hashCode())) * 31, 31);
        String str = this.f;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iE2 = AbstractC9355yo2.e(this.i, (this.h.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31);
        String str3 = this.j;
        int iHashCode2 = (iE2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GB2 gb2 = this.k;
        int iJ = AbstractC0707Gu0.j(this.l, (iHashCode2 + (gb2 == null ? 0 : gb2.hashCode())) * 31, 31);
        GA0 ga0 = this.m;
        int iHashCode3 = (iJ + (ga0 == null ? 0 : ga0.hashCode())) * 31;
        EnumC8831wr2 enumC8831wr2 = this.n;
        int iHashCode4 = (iHashCode3 + (enumC8831wr2 == null ? 0 : enumC8831wr2.hashCode())) * 31;
        int i = this.o;
        return iHashCode4 + (i != 0 ? AbstractC0094Ax.C(i) : 0);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("SettingsEntry(key=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        if (i == 1) {
            str = "PAGE";
        } else if (i == 2) {
            str = "SETTING";
        } else if (i != 3) {
            str = i != 4 ? "null" : "SYSTEM";
        } else {
            str = "ACTION";
        }
        sb.append(str);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", summary=");
        sb.append(this.d);
        sb.append(", also=");
        sb.append(this.e);
        sb.append(", page=");
        sb.append(this.f);
        sb.append(", route=");
        sb.append(this.g);
        sb.append(", icon=");
        sb.append(this.h);
        sb.append(", keywords=");
        sb.append(this.i);
        sb.append(", policy=");
        sb.append(this.j);
        sb.append(", paid=");
        sb.append(this.k);
        sb.append(", hidden=");
        int i2 = this.l;
        if (i2 != 1) {
            str2 = i2 != 2 ? "null" : "AWARENESS";
        } else {
            str2 = "NEVER";
        }
        sb.append(str2);
        sb.append(", toggle=");
        sb.append(this.m);
        sb.append(", system=");
        sb.append(this.n);
        sb.append(", action=");
        sb.append(this.o != 1 ? "null" : "BROWSER");
        sb.append(")");
        return sb.toString();
    }
}
