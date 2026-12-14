package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OH0 {
    public final String a;
    public final String b;

    public OH0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        String str = this.b;
        boolean zO = AbstractC8011tn2.o(str);
        String str2 = this.a;
        if (zO) {
            return AbstractC3708dj.j(str2, ", written in its own script");
        }
        if (str.equalsIgnoreCase("Latin")) {
            return str2;
        }
        return AbstractC8011tn2.n(str2, "Urdu") ? AbstractC3708dj.j(str2, ", written in the Urdu (Perso-Arabic, Nastaliq) script") : AbstractC7055qD2.k(str2, ", written in the ", str, " script");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OH0)) {
            return false;
        }
        OH0 oh0 = (OH0) obj;
        return AbstractC2894ag3.b(this.a, oh0.a) && AbstractC2894ag3.b(this.b, oh0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(name=");
        sb.append(this.a);
        sb.append(", script=");
        return NK.h(sb, this.b, ")");
    }
}
