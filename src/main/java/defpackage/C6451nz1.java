package defpackage;

/* JADX INFO: renamed from: nz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6451nz1 extends AbstractC8058tz1 {
    public final String a;

    public C6451nz1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6451nz1) && AbstractC2894ag3.b(this.a, ((C6451nz1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Answer(text="), this.a, ")");
    }
}
