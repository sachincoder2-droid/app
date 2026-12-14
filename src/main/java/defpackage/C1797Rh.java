package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Rh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1797Rh extends AbstractC1901Sh {
    public final List a;

    public C1797Rh(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1797Rh) && AbstractC2894ag3.b(this.a, ((C1797Rh) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Miss(near="), this.a, ")");
    }
}
