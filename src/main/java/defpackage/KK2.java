package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KK2 extends AbstractC2902ai1 implements InterfaceC9662zy1 {
    public C1309Mp b0;

    @Override // defpackage.InterfaceC9662zy1
    public final Object J(GY gy, Object obj) {
        ZW1 zw1 = obj instanceof ZW1 ? (ZW1) obj : null;
        if (zw1 == null) {
            zw1 = new ZW1();
        }
        zw1.c = new C8195uV(this.b0);
        return zw1;
    }
}
