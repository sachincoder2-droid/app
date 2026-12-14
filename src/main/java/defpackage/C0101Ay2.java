package defpackage;

/* JADX INFO: renamed from: Ay2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0101Ay2 extends AbstractC0517Ey2 {
    public final String a;

    public C0101Ay2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0101Ay2) && AbstractC2894ag3.b(this.a, ((C0101Ay2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("StartFailed(why="), this.a, ")");
    }
}
