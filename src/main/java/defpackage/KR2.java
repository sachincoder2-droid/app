package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KR2 {
    public final EnumC2866ab0 a;
    public final String b;
    public final String c;
    public final String d;

    public KR2(EnumC2866ab0 enumC2866ab0, String str, String str2, String str3) {
        this.a = enumC2866ab0;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KR2)) {
            return false;
        }
        KR2 kr2 = (KR2) obj;
        return this.a == kr2.a && AbstractC2894ag3.b(this.b, kr2.b) && AbstractC2894ag3.b(this.c, kr2.c) && AbstractC2894ag3.b(this.d, kr2.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + AbstractC9355yo2.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Face(kind=");
        sb.append(this.a);
        sb.append(", personId=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", role=");
        return NK.h(sb, this.d, ")");
    }
}
