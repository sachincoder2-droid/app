package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class K92 extends N92 {
    public final List a;

    public K92(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K92) && AbstractC2894ag3.b(this.a, ((K92) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ambiguous(candidates="), this.a, ")");
    }
}
