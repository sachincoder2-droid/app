package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GS extends KS {
    public final List a;

    public GS(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GS) && AbstractC2894ag3.b(this.a, ((GS) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ambiguous(options="), this.a, ")");
    }
}
