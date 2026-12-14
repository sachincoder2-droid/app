package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AT0 extends AbstractC8292ur {
    public final List e;

    public AT0(List list) {
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AT0) && AbstractC2894ag3.b(this.e, ((AT0) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ambiguous(tokens="), this.e, ")");
    }
}
