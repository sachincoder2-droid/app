package defpackage;

/* JADX INFO: renamed from: lK0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5741lK0 implements MJ0 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0139Bi0 b;
    public final InterfaceC0763Hi0 c;

    public C5741lK0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, JN jn) {
        this.a = interfaceC0139Bi0;
        this.b = interfaceC0139Bi1;
        this.c = jn;
    }

    @Override // defpackage.MJ0
    public final InterfaceC0139Bi0 a() {
        return this.b;
    }

    @Override // defpackage.MJ0
    public final InterfaceC0139Bi0 getKey() {
        return this.a;
    }
}
