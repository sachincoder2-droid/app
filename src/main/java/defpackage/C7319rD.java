package defpackage;

import java.util.List;

/* JADX INFO: renamed from: rD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7319rD {
    public final List a;
    public final EnumC7052qD b;

    public C7319rD(List list, EnumC7052qD enumC7052qD) {
        this.a = list;
        this.b = enumC7052qD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7319rD)) {
            return false;
        }
        C7319rD c7319rD = (C7319rD) obj;
        return AbstractC2894ag3.b(this.a, c7319rD.a) && this.b == c7319rD.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Phrase(digits=" + this.a + ", colour=" + this.b + ")";
    }
}
