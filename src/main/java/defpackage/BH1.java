package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BH1 extends AbstractC3944ec3 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public BH1(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BH1)) {
            return false;
        }
        BH1 bh1 = (BH1) obj;
        return AbstractC2894ag3.b(this.a, bh1.a) && AbstractC2894ag3.b(this.b, bh1.b) && AbstractC2894ag3.b(this.c, bh1.c) && AbstractC2894ag3.b(this.d, bh1.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iD = AbstractC9355yo2.d((str == null ? 0 : str.hashCode()) * 31, this.b, 31);
        String str2 = this.c;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomLeft(room=");
        sb.append(this.a);
        sb.append(", seat=");
        sb.append(this.b);
        sb.append(", turn=");
        sb.append(this.c);
        sb.append(", reason=");
        return NK.h(sb, this.d, ")");
    }
}
