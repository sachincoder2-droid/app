package defpackage;

/* JADX INFO: renamed from: Dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0354Dk extends AbstractC0562Fk {
    public final EnumC0250Ck a;

    public C0354Dk(EnumC0250Ck enumC0250Ck) {
        this.a = enumC0250Ck;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0354Dk) && this.a == ((C0354Dk) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Hold(why=" + this.a + ")";
    }
}
