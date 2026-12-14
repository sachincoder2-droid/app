package defpackage;

/* JADX INFO: renamed from: oE0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6521oE0 extends AbstractC8517vg3 {
    public final String a;

    public C6521oE0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6521oE0) && AbstractC2894ag3.b(this.a, ((C6521oE0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Refused(why="), this.a, ")");
    }
}
