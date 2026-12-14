package defpackage;

/* JADX INFO: renamed from: Wu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2372Wu2 extends AbstractC4624h83 {
    public final int b;

    public C2372Wu2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2372Wu2) && this.b == ((C2372Wu2) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return AbstractC3708dj.l(new StringBuilder("Prepare(fileCount="), this.b, ")");
    }
}
