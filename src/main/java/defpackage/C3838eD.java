package defpackage;

/* JADX INFO: renamed from: eD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3838eD {
    public final String a;
    public final String b;
    public final C1849Ru c;

    public C3838eD(String str, String str2) {
        if ((!AbstractC8011tn2.u(str, "*.", false) || AbstractC5868ln2.L(str, "*", 1, false, 4) != -1) && ((!AbstractC8011tn2.u(str, "**.", false) || AbstractC5868ln2.L(str, "*", 2, false, 4) != -1) && AbstractC5868ln2.L(str, "*", 0, false, 6) != -1)) {
            throw new IllegalArgumentException("Unexpected pattern: ".concat(str).toString());
        }
        String strK = Ac3.k(str);
        if (strK == null) {
            throw new IllegalArgumentException("Invalid pattern: ".concat(str));
        }
        this.a = strK;
        if (AbstractC8011tn2.u(str2, "sha1/", false)) {
            this.b = "sha1";
            C1849Ru c1849RuK = C7191qj1.k(str2.substring(5));
            if (c1849RuK == null) {
                throw new IllegalArgumentException("Invalid pin hash: ".concat(str2));
            }
            this.c = c1849RuK;
            return;
        }
        if (!AbstractC8011tn2.u(str2, "sha256/", false)) {
            throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(str2));
        }
        this.b = "sha256";
        C1849Ru c1849RuK2 = C7191qj1.k(str2.substring(7));
        if (c1849RuK2 == null) {
            throw new IllegalArgumentException("Invalid pin hash: ".concat(str2));
        }
        this.c = c1849RuK2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3838eD)) {
            return false;
        }
        C3838eD c3838eD = (C3838eD) obj;
        return AbstractC2894ag3.b(this.a, c3838eD.a) && AbstractC2894ag3.b(this.b, c3838eD.b) && AbstractC2894ag3.b(this.c, c3838eD.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        return this.b + '/' + this.c.a();
    }
}
