package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BS1 extends AbstractC7713sg3 {
    public final String a;

    public BS1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BS1) && AbstractC2894ag3.b(this.a, ((BS1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unknown(raw="), this.a, ")");
    }
}
