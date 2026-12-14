package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: va2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8486va2 {
    public final C3724dn a;
    public final Set b;

    public C8486va2(C3724dn c3724dn, Set set) {
        this.a = c3724dn;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8486va2)) {
            return false;
        }
        C8486va2 c8486va2 = (C8486va2) obj;
        return AbstractC2894ag3.b(this.a, c8486va2.a) && AbstractC2894ag3.b(this.b, c8486va2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShownCharacter(character=" + this.a + ", clips=" + this.b + ")";
    }
}
