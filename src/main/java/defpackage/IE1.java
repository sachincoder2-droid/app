package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IE1 extends Bb3 {
    public final int b;
    public final String c;

    public IE1(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IE1)) {
            return false;
        }
        IE1 ie1 = (IE1) obj;
        return this.b == ie1.b && AbstractC2894ag3.b(this.c, ie1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (AbstractC0094Ax.C(this.b) * 31);
    }

    @Override // defpackage.Bb3
    public final String i() {
        return "unreachable";
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(AbstractC7055qD2.y(this.b));
        sb.append(", detail=");
        return NK.h(sb, this.c, ")");
    }
}
