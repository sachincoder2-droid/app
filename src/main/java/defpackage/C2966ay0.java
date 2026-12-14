package defpackage;

import java.util.List;

/* JADX INFO: renamed from: ay0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2966ay0 extends AbstractC4304fy0 {
    public final List a;

    public C2966ay0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2966ay0) && AbstractC2894ag3.b(this.a, ((C2966ay0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Items(items="), this.a, ")");
    }
}
