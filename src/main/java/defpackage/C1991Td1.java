package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Td1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1991Td1 {
    public final String a;
    public final List b;

    public C1991Td1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1991Td1)) {
            return false;
        }
        C1991Td1 c1991Td1 = (C1991Td1) obj;
        return AbstractC2894ag3.b(this.a, c1991Td1.a) && AbstractC2894ag3.b(this.b, c1991Td1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Rendered(text=" + this.a + ", included=" + this.b + ")";
    }
}
