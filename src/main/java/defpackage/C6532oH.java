package defpackage;

/* JADX INFO: renamed from: oH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6532oH extends AbstractC6379nh3 {
    public final EnumC8603w10 a;
    public final String b;
    public final String c;

    public C6532oH(EnumC8603w10 enumC8603w10, String str, String str2) {
        this.a = enumC8603w10;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6532oH)) {
            return false;
        }
        C6532oH c6532oH = (C6532oH) obj;
        return this.a == c6532oH.a && AbstractC2894ag3.b(this.b, c6532oH.b) && AbstractC2894ag3.b(this.c, c6532oH.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unbacked(kind=");
        sb.append(this.a);
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }
}
