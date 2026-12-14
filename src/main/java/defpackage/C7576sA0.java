package defpackage;

/* JADX INFO: renamed from: sA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7576sA0 extends AbstractC8780wf3 {
    public final String a;

    public C7576sA0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7576sA0) && AbstractC2894ag3.b(this.a, ((C7576sA0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unreachable(cause="), this.a, ")");
    }
}
