package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SO2 extends VO2 {
    public final String a;
    public final String b;

    public SO2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SO2)) {
            return false;
        }
        SO2 so2 = (SO2) obj;
        return AbstractC2894ag3.b(this.a, so2.a) && AbstractC2894ag3.b(this.b, so2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refused(message=");
        sb.append(this.a);
        sb.append(", reason=");
        return NK.h(sb, this.b, ")");
    }
}
