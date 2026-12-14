package defpackage;

/* JADX INFO: renamed from: Xk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2435Xk1 extends AbstractC2643Zk1 {
    public final String a;

    public C2435Xk1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2435Xk1) && AbstractC2894ag3.b(this.a, ((C2435Xk1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Invalid(reason="), this.a, ")");
    }
}
