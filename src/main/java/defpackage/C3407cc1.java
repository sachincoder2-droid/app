package defpackage;

import java.util.List;

/* JADX INFO: renamed from: cc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3407cc1 implements InterfaceC6084mc1 {
    public final int a;
    public final List b;

    public C3407cc1(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3407cc1)) {
            return false;
        }
        C3407cc1 c3407cc1 = (C3407cc1) obj;
        return this.a == c3407cc1.a && AbstractC2894ag3.b(this.b, c3407cc1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LimitReached(max=" + this.a + ", sites=" + this.b + ")";
    }
}
