package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: jP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5225jP0 {
    public final List a;
    public final boolean b;

    public C5225jP0(ArrayList arrayList, boolean z) {
        this.a = arrayList;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5225jP0)) {
            return false;
        }
        C5225jP0 c5225jP0 = (C5225jP0) obj;
        return AbstractC2894ag3.b(this.a, c5225jP0.a) && this.b == c5225jP0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Sent(pids=" + this.a + ", scanOk=" + this.b + ")";
    }
}
