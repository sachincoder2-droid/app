package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ht0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0807Ht0 {
    public final List a;

    public C0807Ht0(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0807Ht0) && AbstractC2894ag3.b(this.a, ((C0807Ht0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Subscribed(boards="), this.a, ")");
    }
}
