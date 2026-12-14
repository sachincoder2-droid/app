package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class B0 {
    public final String a;
    public final List b;

    public B0(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B0)) {
            return false;
        }
        B0 b0 = (B0) obj;
        return AbstractC2894ag3.b(this.a, b0.a) && "One-time payment. Yours for life.".equals("One-time payment. Yours for life.") && AbstractC2894ag3.b(this.b, b0.b) && "You can pay from any phone or computer. You get a license key. Type it here.".equals("You can pay from any phone or computer. You get a license key. Type it here.");
    }

    public final int hashCode() {
        String str = this.a;
        return ((this.b.hashCode() + ((((str == null ? 0 : str.hashCode()) * 31) - 1543799697) * 31)) * 31) + 1616250782;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(price=");
        sb.append(this.a);
        sb.append(", terms=One-time payment. Yours for life., points=");
        return AbstractC3708dj.m(sb, this.b, ", payNote=You can pay from any phone or computer. You get a license key. Type it here.)");
    }
}
