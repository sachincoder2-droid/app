package defpackage;

/* JADX INFO: renamed from: vP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8441vP1 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final Boolean j;
    public final String k;
    public final String l;
    public final boolean m;

    public C8441vP1(String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, String str5, int i, Boolean bool, String str6, String str7, boolean z4) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = i;
        this.j = bool;
        this.k = str6;
        this.l = str7;
        this.m = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8441vP1)) {
            return false;
        }
        C8441vP1 c8441vP1 = (C8441vP1) obj;
        return AbstractC2894ag3.b(this.a, c8441vP1.a) && this.b == c8441vP1.b && this.c == c8441vP1.c && this.d == c8441vP1.d && AbstractC2894ag3.b(this.e, c8441vP1.e) && AbstractC2894ag3.b(this.f, c8441vP1.f) && AbstractC2894ag3.b(this.g, c8441vP1.g) && AbstractC2894ag3.b(this.h, c8441vP1.h) && this.i == c8441vP1.i && AbstractC2894ag3.b(this.j, c8441vP1.j) && AbstractC2894ag3.b(this.k, c8441vP1.k) && AbstractC2894ag3.b(this.l, c8441vP1.l) && this.m == c8441vP1.m;
    }

    public final int hashCode() {
        String str = this.a;
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.c), 31, this.d);
        String str2 = this.e;
        int iHashCode = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iQ = AbstractC0707Gu0.q(this.i, (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        Boolean bool = this.j;
        int iHashCode4 = (iQ + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.k;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.l;
        return Boolean.hashCode(this.m) + ((iHashCode5 + (str7 != null ? str7.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReelFrame(foregroundPkg=");
        sb.append(this.a);
        sb.append(", viewerVisible=");
        sb.append(this.b);
        sb.append(", reelsTabSelected=");
        sb.append(this.c);
        sb.append(", sheetOpen=");
        sb.append(this.d);
        sb.append(", reelLabel=");
        sb.append(this.e);
        sb.append(", author=");
        sb.append(this.f);
        sb.append(", likeCountText=");
        sb.append(this.g);
        sb.append(", commentCountText=");
        sb.append(this.h);
        sb.append(", likeButtons=");
        sb.append(this.i);
        sb.append(", likeSelected=");
        sb.append(this.j);
        sb.append(", likeDesc=");
        sb.append(this.k);
        sb.append(", videoDesc=");
        sb.append(this.l);
        sb.append(", adLabel=");
        return PU1.e(sb, this.m, ")");
    }
}
