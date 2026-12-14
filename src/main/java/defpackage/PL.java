package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PL {
    public final String a;
    public final String b;

    public PL(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PL)) {
            return false;
        }
        PL pl = (PL) obj;
        return AbstractC2894ag3.b(this.a, pl.a) && AbstractC2894ag3.b(this.b, pl.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Write(path=");
        sb.append(this.a);
        sb.append(", content=");
        return NK.h(sb, this.b, ")");
    }
}
