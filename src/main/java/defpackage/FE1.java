package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FE1 extends Bb3 {
    public final String b;

    public FE1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FE1) && AbstractC2894ag3.b(this.b, ((FE1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.Bb3
    public final String i() {
        return "not_licensed";
    }

    public final String toString() {
        return NK.h(new StringBuilder("NotLicensed(reason="), this.b, ")");
    }
}
