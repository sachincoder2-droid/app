package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Oh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1485Oh extends AbstractC1901Sh {
    public final List a;

    public C1485Oh(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1485Oh) && AbstractC2894ag3.b(this.a, ((C1485Oh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ambiguous(candidates="), this.a, ")");
    }
}
