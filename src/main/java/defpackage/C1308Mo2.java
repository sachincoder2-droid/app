package defpackage;

/* JADX INFO: renamed from: Mo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1308Mo2 extends O63 {
    public final EnumC0893Io2 c;

    public C1308Mo2(EnumC0893Io2 enumC0893Io2) {
        this.c = enumC0893Io2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1308Mo2) && this.c == ((C1308Mo2) obj).c;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Held(why=" + this.c + ")";
    }
}
