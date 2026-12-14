package defpackage;

/* JADX INFO: renamed from: tV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7927tV extends AbstractC6726p03 {
    public final W8 b;

    public C7927tV(W8 w8) {
        this.b = w8;
    }

    @Override // defpackage.AbstractC6726p03
    public final int a(int i, EnumC8144uI0 enumC8144uI0) {
        return this.b.a(0, i, enumC8144uI0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7927tV) && AbstractC2894ag3.b(this.b, ((C7927tV) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.b + ')';
    }
}
