package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3324cI0 extends Lg3 {
    public final List b;

    public C3324cI0(List list) {
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3324cI0) && AbstractC2894ag3.b(this.b, ((C3324cI0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Nudge(items="), this.b, ")");
    }
}
