package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TR1 extends AbstractC5838lg3 {
    public final List a;

    public TR1(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TR1) && AbstractC2894ag3.b(this.a, ((TR1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Items(items="), this.a, ")");
    }
}
