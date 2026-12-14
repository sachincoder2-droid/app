package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UZ1 implements WZ1 {
    public final String a;

    public UZ1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UZ1) && AbstractC2894ag3.b(this.a, ((UZ1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Missing(reason="), this.a, ")");
    }
}
