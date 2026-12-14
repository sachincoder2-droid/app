package defpackage;

import java.util.List;

/* JADX INFO: renamed from: gs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4549gs1 implements InterfaceC5084is1 {
    public final List a;

    public C4549gs1(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4549gs1) && AbstractC2894ag3.b(this.a, ((C4549gs1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("NeedsDevanagari(words="), this.a, ")");
    }
}
