package defpackage;

/* JADX INFO: renamed from: tE1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7861tE1 extends AbstractC9564zb3 {
    public final Bb3 a;

    public C7861tE1(Bb3 bb3) {
        this.a = bb3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7861tE1) && AbstractC2894ag3.b(this.a, ((C7861tE1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "None(outcome=" + this.a + ")";
    }
}
