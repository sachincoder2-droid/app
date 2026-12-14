package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ZS extends AbstractC9331yi3 {
    public final List a;

    public ZS(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZS) && AbstractC2894ag3.b(this.a, ((ZS) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ambiguous(options="), this.a, ")");
    }
}
