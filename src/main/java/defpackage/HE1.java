package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HE1 extends Bb3 {
    public final String b;

    public HE1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HE1) && AbstractC2894ag3.b(this.b, ((HE1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.Bb3
    public final String i() {
        return "suspended";
    }

    public final String toString() {
        return NK.h(new StringBuilder("Suspended(reason="), this.b, ")");
    }
}
