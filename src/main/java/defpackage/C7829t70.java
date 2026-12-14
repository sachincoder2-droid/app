package defpackage;

import java.util.List;

/* JADX INFO: renamed from: t70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7829t70 {
    public final List a;
    public final int b;

    public C7829t70(int i, List list) {
        this.a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7829t70)) {
            return false;
        }
        C7829t70 c7829t70 = (C7829t70) obj;
        return AbstractC2894ag3.b(this.a, c7829t70.a) && this.b == c7829t70.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Plan(evict=" + this.a + ", unconsumed=" + this.b + ")";
    }
}
