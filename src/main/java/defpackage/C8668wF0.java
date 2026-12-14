package defpackage;

/* JADX INFO: renamed from: wF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8668wF0 extends AbstractC9204yF0 {
    public final EnumC8132uF0 a;

    public C8668wF0(EnumC8132uF0 enumC8132uF0) {
        this.a = enumC8132uF0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8668wF0) && this.a == ((C8668wF0) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Guide(reason=" + this.a + ")";
    }
}
