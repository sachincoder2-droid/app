package defpackage;

/* JADX INFO: renamed from: rm2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7471rm2 implements RJ2 {
    public final Object a;

    public C7471rm2(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.RJ2
    public final Object a(AB1 ab1) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7471rm2) && AbstractC2894ag3.b(this.a, ((C7471rm2) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.a + ')';
    }
}
