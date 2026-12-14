package defpackage;

import java.util.List;

/* JADX INFO: renamed from: gC2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4373gC2 {
    public final List a;
    public final boolean b;

    public C4373gC2(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4373gC2)) {
            return false;
        }
        C4373gC2 c4373gC2 = (C4373gC2) obj;
        return AbstractC2894ag3.b(this.a, c4373gC2.a) && this.b == c4373gC2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Match(hits=" + this.a + ", approximate=" + this.b + ")";
    }
}
