package defpackage;

/* JADX INFO: renamed from: ek2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3982ek2 extends AbstractC4250fk2 {
    public final String a;

    public C3982ek2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3982ek2) && AbstractC2894ag3.b(this.a, ((C3982ek2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Unavailable(reason="), this.a, ")");
    }
}
