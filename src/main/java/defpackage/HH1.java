package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HH1 extends AbstractC4480gc3 {
    public final String b;

    public HH1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HH1) && AbstractC2894ag3.b(this.b, ((HH1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Malformed(why="), this.b, ")");
    }
}
