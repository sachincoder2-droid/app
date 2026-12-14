package defpackage;

/* JADX INFO: renamed from: vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8532vk extends AbstractC9604zk {
    public final String a;

    public C8532vk(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8532vk) && AbstractC2894ag3.b(this.a, ((C8532vk) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return NK.h(new StringBuilder("Failed(detail="), this.a, ")");
    }
}
