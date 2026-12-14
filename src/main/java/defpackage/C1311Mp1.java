package defpackage;

/* JADX INFO: renamed from: Mp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1311Mp1 extends AbstractC1727Qp1 {
    public final String a;

    public C1311Mp1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1311Mp1) {
            return AbstractC2894ag3.b(this.a, ((C1311Mp1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(1) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return NK.h(new StringBuilder("Heading(text="), this.a, ", level=1)");
    }
}
