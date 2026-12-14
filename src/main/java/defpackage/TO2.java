package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TO2 extends VO2 {
    public final String a;
    public final String b;

    public TO2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TO2)) {
            return false;
        }
        TO2 to2 = (TO2) obj;
        return AbstractC2894ag3.b(this.a, to2.a) && AbstractC2894ag3.b(this.b, to2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sent(chat=");
        sb.append(this.a);
        sb.append(", language=");
        return NK.h(sb, this.b, ")");
    }
}
