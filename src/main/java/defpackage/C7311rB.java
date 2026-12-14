package defpackage;

/* JADX INFO: renamed from: rB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7311rB extends AbstractC9321yg3 {
    public final String a;

    public C7311rB(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7311rB) && AbstractC2894ag3.b(this.a, ((C7311rB) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Server(code="), this.a, ")");
    }
}
