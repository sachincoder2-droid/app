package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KB0 extends OB0 {
    public final String a;

    public KB0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KB0) && AbstractC2894ag3.b(this.a, ((KB0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Paid(price="), this.a, ")");
    }
}
