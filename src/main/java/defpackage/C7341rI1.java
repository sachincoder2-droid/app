package defpackage;

/* JADX INFO: renamed from: rI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7341rI1 {
    public final EnumC7877tI1 a;
    public final C7609sI1 b;

    public C7341rI1(EnumC7877tI1 enumC7877tI1, C7609sI1 c7609sI1) {
        this.a = enumC7877tI1;
        this.b = c7609sI1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7341rI1)) {
            return false;
        }
        C7341rI1 c7341rI1 = (C7341rI1) obj;
        return this.a == c7341rI1.a && AbstractC2894ag3.b(this.b, c7341rI1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Action(kind=" + this.a + ", button=" + this.b + ")";
    }
}
