package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K40 extends AbstractC3543d63 {
    public final String c;

    public K40(String str) {
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof K40) && AbstractC2894ag3.b(this.c, ((K40) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("NewAsk(why="), this.c, ")");
    }
}
