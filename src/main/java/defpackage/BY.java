package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class BY extends X03 {
    public final List b;

    public BY(List list) {
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BY) && AbstractC2894ag3.b(this.b, ((BY) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Ok(chosen="), this.b, ")");
    }
}
