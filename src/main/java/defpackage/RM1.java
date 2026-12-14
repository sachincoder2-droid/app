package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RM1 extends AbstractC5833lf3 {
    public final String b;

    public RM1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RM1) && AbstractC2894ag3.b(this.b, ((RM1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Bad(why="), this.b, ")");
    }
}
