package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CW1 {
    public final String a;
    public final String b;
    public final Integer c;
    public final String d;

    public CW1(Integer num, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = num;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CW1)) {
            return false;
        }
        CW1 cw1 = (CW1) obj;
        return AbstractC2894ag3.b(this.a, cw1.a) && AbstractC2894ag3.b(this.b, cw1.b) && AbstractC2894ag3.b(this.c, cw1.c) && AbstractC2894ag3.b(this.d, cw1.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = AbstractC9355yo2.d((str == null ? 0 : str.hashCode()) * 31, this.b, 31);
        Integer num = this.c;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomResult(winner=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", seq=");
        sb.append(this.c);
        sb.append(", by=");
        return NK.h(sb, this.d, ")");
    }
}
