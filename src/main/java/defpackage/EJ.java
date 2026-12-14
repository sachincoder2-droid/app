package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EJ {
    public final String a;
    public final String b;

    public EJ(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EJ)) {
            return false;
        }
        EJ ej = (EJ) obj;
        return AbstractC2894ag3.b(this.a, ej.a) && AbstractC2894ag3.b(this.b, ej.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(slug=");
        sb.append(this.a);
        sb.append(", name=");
        return NK.h(sb, this.b, ")");
    }
}
