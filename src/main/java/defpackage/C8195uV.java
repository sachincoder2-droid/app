package defpackage;

/* JADX INFO: renamed from: uV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8195uV extends AbstractC6726p03 {
    public final C1309Mp b;

    public C8195uV(C1309Mp c1309Mp) {
        this.b = c1309Mp;
    }

    @Override // defpackage.AbstractC6726p03
    public final int a(int i, EnumC8144uI0 enumC8144uI0) {
        return this.b.a(0, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8195uV) && AbstractC2894ag3.b(this.b, ((C8195uV) obj).b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a);
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + this.b + ')';
    }
}
