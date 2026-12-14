package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GE1 extends Bb3 {
    public final String b;

    public GE1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GE1) && AbstractC2894ag3.b(this.b, ((GE1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.Bb3
    public final String i() {
        return this.b;
    }

    public final String toString() {
        return NK.h(new StringBuilder("Rejected(word="), this.b, ")");
    }
}
