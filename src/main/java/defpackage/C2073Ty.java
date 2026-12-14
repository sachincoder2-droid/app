package defpackage;

/* JADX INFO: renamed from: Ty, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2073Ty extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C6014mL1 S;
    public C1865Ry T;
    public int U;
    public final /* synthetic */ C5109iz V;
    public final /* synthetic */ String W = "front";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2073Ty(C5109iz c5109iz, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5109iz;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2073Ty) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2073Ty(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C6014mL1 c6014mL1;
        C1865Ry c1865Ry;
        XU xu = XU.O;
        int i = this.U;
        C5109iz c5109iz = this.V;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1865Ry = this.T;
                c6014mL1 = this.S;
                Gg3.i(obj);
            }
            byte[] bArr = (byte[]) obj;
            c6014mL1.e();
            c1865Ry.c();
            return bArr;
        }
        Gg3.i(obj);
        this.U = 1;
        obj = C5109iz.a(c5109iz, this);
        if (obj == xu) {
            return xu;
        }
        C6014mL1 c6014mL2 = (C6014mL1) obj;
        if (c6014mL2 == null) {
            return null;
        }
        C1865Ry c1865Ry2 = new C1865Ry(0);
        c1865Ry2.P.g(EnumC3344cN0.S);
        C8849ww0 c8849ww0 = new C8849ww0(0);
        c8849ww0.b.p(C0091Aw0.P, 1);
        C9653zw0 c9653zw0C = c8849ww0.c();
        try {
            c6014mL2.e();
            c6014mL2.a(c1865Ry2, C5109iz.b(c5109iz, this.W), c9653zw0C);
            this.S = c6014mL2;
            this.T = c1865Ry2;
            this.U = 2;
            C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(this));
            c2181Uz.w();
            c9653zw0C.I(AbstractC4986iW.i(c5109iz.a), new C1969Sy(c2181Uz));
            Object objU = c2181Uz.u();
            if (objU == xu) {
                return xu;
            }
            c6014mL1 = c6014mL2;
            obj = objU;
            c1865Ry = c1865Ry2;
            byte[] bArr2 = (byte[]) obj;
            c6014mL1.e();
            c1865Ry.c();
            return bArr2;
        } catch (Exception unused) {
            c1865Ry2.c();
            return null;
        }
    }
}
