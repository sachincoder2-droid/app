package defpackage;

/* JADX INFO: renamed from: tC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7853tC1 extends AbstractC8121uC1 {
    public final String a;

    public C7853tC1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7853tC1) && AbstractC2894ag3.b(this.a, ((C7853tC1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Threw(detail="), this.a, ")");
    }
}
