package defpackage;

/* JADX INFO: renamed from: En, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0470En {
    public final float a;
    public final EnumC6382ni1 b;
    public final EnumC5004ia1 c;

    public C0470En(float f, EnumC6382ni1 enumC6382ni1, EnumC5004ia1 enumC5004ia1) {
        this.a = f;
        this.b = enumC6382ni1;
        this.c = enumC5004ia1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0470En)) {
            return false;
        }
        C0470En c0470En = (C0470En) obj;
        return Float.compare(this.a, c0470En.a) == 0 && this.b == c0470En.b && this.c == c0470En.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "AvatarState(audioLevel=" + this.a + ", mood=" + this.b + ", state=" + this.c + ")";
    }
}
