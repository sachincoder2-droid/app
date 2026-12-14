package defpackage;

import java.util.List;

/* JADX INFO: renamed from: dr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3740dr0 {
    public final List a;

    public C3740dr0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3740dr0) && AbstractC2894ag3.b(this.a, ((C3740dr0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Found(keys="), this.a, ")");
    }
}
