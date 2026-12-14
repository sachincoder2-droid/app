package defpackage;

/* JADX INFO: renamed from: fe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4220fe1 extends AbstractC4857i13 {
    public final String b;

    public C4220fe1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4220fe1) && AbstractC2894ag3.b(this.b, ((C4220fe1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Allow(type="), this.b, ")");
    }
}
