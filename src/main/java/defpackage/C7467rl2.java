package defpackage;

import java.util.List;

/* JADX INFO: renamed from: rl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7467rl2 implements InterfaceC8003tl2 {
    public final List a;

    public C7467rl2(List list) {
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7467rl2) && AbstractC2894ag3.b(this.a, ((C7467rl2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC3708dj.m(new StringBuilder("Needs(asks="), this.a, ")");
    }
}
