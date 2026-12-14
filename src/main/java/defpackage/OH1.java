package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OH1 extends AbstractC5016ic3 {
    public final String a;

    public OH1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OH1) && AbstractC2894ag3.b(this.a, ((OH1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ok(name="), this.a, ")");
    }
}
