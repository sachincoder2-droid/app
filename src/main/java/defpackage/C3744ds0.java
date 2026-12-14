package defpackage;

/* JADX INFO: renamed from: ds0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3744ds0 extends AbstractC2902ai1 implements InterfaceC9662zy1 {
    public W8 b0;

    @Override // defpackage.InterfaceC9662zy1
    public final Object J(GY gy, Object obj) {
        ZW1 zw1 = obj instanceof ZW1 ? (ZW1) obj : null;
        if (zw1 == null) {
            zw1 = new ZW1();
        }
        zw1.c = new C7927tV(this.b0);
        return zw1;
    }
}
