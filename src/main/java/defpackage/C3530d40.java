package defpackage;

/* JADX INFO: renamed from: d40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3530d40 implements RJ2 {
    public final InterfaceC6123mk1 a;

    public C3530d40(C9126xy1 c9126xy1) {
        this.a = c9126xy1;
    }

    @Override // defpackage.RJ2
    public final Object a(AB1 ab1) {
        return this.a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3530d40) && AbstractC2894ag3.b(this.a, ((C3530d40) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.a + ')';
    }
}
