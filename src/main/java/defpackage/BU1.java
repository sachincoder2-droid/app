package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BU1 {
    public final String a;

    public BU1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BU1) && AbstractC2894ag3.b(this.a, ((BU1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Rejected(why="), this.a, ")");
    }
}
