package defpackage;

/* JADX INFO: renamed from: Tx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2072Tx2 extends AbstractC2176Ux2 {
    public final String a;

    public C2072Tx2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2072Tx2) && AbstractC2894ag3.b(this.a, ((C2072Tx2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Ready(uri="), this.a, ")");
    }
}
