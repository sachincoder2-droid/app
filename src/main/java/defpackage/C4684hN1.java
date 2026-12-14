package defpackage;

/* JADX INFO: renamed from: hN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4684hN1 extends AbstractC5218jN1 {
    public final String a;

    public C4684hN1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4684hN1) && AbstractC2894ag3.b(this.a, ((C4684hN1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(why="), this.a, ")");
    }
}
