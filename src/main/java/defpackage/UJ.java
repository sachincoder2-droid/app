package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UJ implements WJ {
    public final String a;

    public UJ(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UJ) && AbstractC2894ag3.b(this.a, ((UJ) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Stray(path="), this.a, ")");
    }
}
