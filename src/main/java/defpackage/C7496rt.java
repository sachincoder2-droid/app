package defpackage;

import java.util.List;

/* JADX INFO: renamed from: rt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7496rt {
    public final List a;
    public final int b;

    public C7496rt(int i, List list) {
        this.a = list;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7496rt)) {
            return false;
        }
        C7496rt c7496rt = (C7496rt) obj;
        return AbstractC2894ag3.b(this.a, c7496rt.a) && this.b == c7496rt.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Session(tabs=" + this.a + ", active=" + this.b + ")";
    }
}
