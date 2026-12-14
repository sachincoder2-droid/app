package defpackage;

/* JADX INFO: renamed from: hp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4804hp0 {
    public final String a;
    public final String b;
    public final long c;
    public final C8427vM d;
    public final String e;

    public C4804hp0(String str, String str2, long j, C8427vM c8427vM, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = c8427vM;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4804hp0)) {
            return false;
        }
        C4804hp0 c4804hp0 = (C4804hp0) obj;
        return AbstractC2894ag3.b(this.a, c4804hp0.a) && AbstractC2894ag3.b(this.b, c4804hp0.b) && C8427vM.c(this.c, c4804hp0.c) && AbstractC2894ag3.b(this.d, c4804hp0.d) && AbstractC2894ag3.b(this.e, c4804hp0.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        int i = C8427vM.i;
        int iB = PU1.b(this.c, iHashCode2, 31);
        C8427vM c8427vM = this.d;
        return this.e.hashCode() + ((iB + (c8427vM != null ? Long.hashCode(c8427vM.a) : 0)) * 31);
    }

    public final String toString() {
        String strI = C8427vM.i(this.c);
        StringBuilder sb = new StringBuilder("GzVersusPlayer(name=");
        sb.append(this.a);
        sb.append(", publicId=");
        AbstractC0707Gu0.p(sb, this.b, ", avatarColor=", strI, ", swatch=");
        sb.append(this.d);
        sb.append(", colourLine=");
        return NK.h(sb, this.e, ")");
    }
}
