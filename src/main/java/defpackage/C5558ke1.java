package defpackage;

/* JADX INFO: renamed from: ke1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5558ke1 extends AbstractC6731p13 {
    public final C3952ee1 b;

    public C5558ke1(C3952ee1 c3952ee1) {
        this.b = c3952ee1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5558ke1) && AbstractC2894ag3.b(this.b, ((C5558ke1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Saved(entry=" + this.b + ")";
    }
}
