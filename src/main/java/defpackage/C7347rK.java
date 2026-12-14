package defpackage;

/* JADX INFO: renamed from: rK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7347rK extends AbstractC7615sK {
    public final String a;

    public C7347rK(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7347rK) && AbstractC2894ag3.b(this.a, ((C7347rK) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
