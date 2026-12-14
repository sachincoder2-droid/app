package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UW2 extends Og3 {
    public final String b;
    public final String c;

    public UW2(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UW2)) {
            return false;
        }
        UW2 uw2 = (UW2) obj;
        return AbstractC2894ag3.b(this.b, uw2.b) && AbstractC2894ag3.b(this.c, uw2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refuse(code=");
        sb.append(this.b);
        sb.append(", reason=");
        return NK.h(sb, this.c, ")");
    }
}
