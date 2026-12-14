package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: a62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2739a62 {
    public final List a;
    public final long b;

    public C2739a62(long j, ArrayList arrayList) {
        this.a = arrayList;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2739a62)) {
            return false;
        }
        C2739a62 c2739a62 = (C2739a62) obj;
        return AbstractC2894ag3.b(this.a, c2739a62.a) && this.b == c2739a62.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Decoded(entries=" + this.a + ", savedAt=" + this.b + ")";
    }
}
