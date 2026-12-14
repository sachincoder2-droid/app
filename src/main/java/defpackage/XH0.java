package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class XH0 extends Kg3 {
    public final List a;

    public XH0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XH0) && AbstractC2894ag3.b(this.a, ((XH0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Tell(items="), this.a, ")");
    }
}
