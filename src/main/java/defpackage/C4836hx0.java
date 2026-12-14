package defpackage;

/* JADX INFO: renamed from: hx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4836hx0 extends AbstractC5370jx0 {
    public final String a;

    public C4836hx0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4836hx0) && AbstractC2894ag3.b(this.a, ((C4836hx0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Fail(detail="), this.a, ")");
    }
}
