package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YI0 extends AbstractC2902ai1 implements InterfaceC9662zy1 {
    public float b0;
    public boolean c0;

    @Override // defpackage.InterfaceC9662zy1
    public final Object J(GY gy, Object obj) {
        ZW1 zw1 = obj instanceof ZW1 ? (ZW1) obj : null;
        if (zw1 == null) {
            zw1 = new ZW1();
        }
        zw1.a = this.b0;
        zw1.b = this.c0;
        return zw1;
    }
}
