package defpackage;

/* JADX INFO: renamed from: Ow0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1546Ow0 extends AbstractC3959ef3 {
    public final String a;

    public C1546Ow0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1546Ow0) && AbstractC2894ag3.b(this.a, ((C1546Ow0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Image(b64="), this.a, ")");
    }
}
