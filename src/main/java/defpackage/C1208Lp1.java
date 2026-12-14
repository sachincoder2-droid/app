package defpackage;

/* JADX INFO: renamed from: Lp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1208Lp1 extends AbstractC1727Qp1 {
    public final String a;

    public C1208Lp1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1208Lp1) && AbstractC2894ag3.b(this.a, ((C1208Lp1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Bullet(text="), this.a, ")");
    }
}
