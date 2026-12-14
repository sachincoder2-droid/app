package defpackage;

/* JADX INFO: renamed from: ch1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3432ch1 extends P53 {
    public final C1068Kg1 c;

    public C3432ch1(C1068Kg1 c1068Kg1) {
        this.c = c1068Kg1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3432ch1) && AbstractC2894ag3.b(this.c, ((C3432ch1) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "AlreadyRunning(mission=" + this.c + ")";
    }
}
