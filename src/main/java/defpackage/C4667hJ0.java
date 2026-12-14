package defpackage;

/* JADX INFO: renamed from: hJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4667hJ0 implements MJ0 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0555Fi0 b;
    public final InterfaceC0139Bi0 c;
    public final InterfaceC0763Hi0 d;

    public C4667hJ0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0139Bi0 interfaceC0139Bi1, JN jn) {
        this.a = interfaceC0139Bi0;
        this.b = interfaceC0555Fi0;
        this.c = interfaceC0139Bi1;
        this.d = jn;
    }

    @Override // defpackage.MJ0
    public final InterfaceC0139Bi0 a() {
        return this.c;
    }

    @Override // defpackage.MJ0
    public final InterfaceC0139Bi0 getKey() {
        return this.a;
    }
}
