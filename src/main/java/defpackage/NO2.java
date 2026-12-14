package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NO2 {
    public final String a;
    public final int b;

    public NO2(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NO2)) {
            return false;
        }
        NO2 no2 = (NO2) obj;
        return AbstractC2894ag3.b(this.a, no2.a) && this.b == no2.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Pick(key=");
        sb.append(this.a);
        sb.append(", match=");
        int i = this.b;
        if (i == 1) {
            str = "SAME";
        } else if (i != 2) {
            str = i != 3 ? "null" : "OTHER";
        } else {
            str = "SAME_NAME";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
