package defpackage;

import java.util.List;

/* JADX INFO: renamed from: rD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7321rD1 {
    public final C7857tD1 a;
    public final List b;

    public C7321rD1(C7857tD1 c7857tD1, List list) {
        this.a = c7857tD1;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7321rD1)) {
            return false;
        }
        C7321rD1 c7321rD1 = (C7321rD1) obj;
        return AbstractC2894ag3.b(this.a, c7321rD1.a) && AbstractC2894ag3.b(this.b, c7321rD1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Recipient(who=" + this.a + ", photos=" + this.b + ")";
    }
}
