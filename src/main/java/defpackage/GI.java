package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class GI extends AbstractC9058xh3 {
    public final Set b;

    public GI(Set set) {
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GI) && AbstractC2894ag3.b(this.b, ((GI) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "PlayOneOf(ucis=" + this.b + ")";
    }
}
