package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: va0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8484va0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ InterfaceC2142Up0 U;
    public final /* synthetic */ C0835Ia0 V;
    public final /* synthetic */ VQ0 W;
    public final /* synthetic */ InterfaceC2232Vl2 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC2232Vl2 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ WU c0;
    public final /* synthetic */ Context d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8484va0(InterfaceC2142Up0 interfaceC2142Up0, C0835Ia0 c0835Ia0, VQ0 vq0, InterfaceC6123mk1 interfaceC6123mk1, String str, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, WU wu, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC2142Up0;
        this.V = c0835Ia0;
        this.W = vq0;
        this.X = interfaceC6123mk1;
        this.Y = str;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
        this.b0 = interfaceC6123mk4;
        this.c0 = wu;
        this.d0 = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8484va0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8484va0(this.U, this.V, this.W, (InterfaceC6123mk1) this.X, this.Y, (InterfaceC6123mk1) this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC2232Vl2 interfaceC2232Vl2 = this.X;
            int i2 = AbstractC0419Ea0.b;
            int iOrdinal = ((YQ0) interfaceC2232Vl2.getValue()).a.ordinal();
            if (iOrdinal == 3) {
                ((C3046bF1) this.U).a(0);
                this.T = 1;
                if (R03.b(450L, this) == xu) {
                    return xu;
                }
                AbstractC0419Ea0.d(this.Y, this.W, (InterfaceC6123mk1) this.Z, this.a0, this.b0, this.c0, this.d0, "face");
            } else if (iOrdinal == 4) {
                ((C3046bF1) this.U).a(0);
                if (((Long) this.b0.getValue()) == null && this.V.a.getBoolean("intruder_photos", true)) {
                    byte[] bArr = this.W.f;
                    VQ0 vq0 = this.W;
                    synchronized (vq0.a) {
                        str = vq0.b.g;
                    }
                    InterfaceC6123mk1 interfaceC6123mk2 = this.b0;
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C8216ua0 c8216ua0 = new C8216ua0(this.d0, this.Y, str, bArr, null);
                    this.S = interfaceC6123mk2;
                    this.T = 2;
                    Object objH = AbstractC5030if3.h(executorC8203uX, c8216ua0, this);
                    if (objH == xu) {
                        return xu;
                    }
                    interfaceC6123mk1 = interfaceC6123mk2;
                    obj = objH;
                    int i3 = AbstractC0419Ea0.b;
                    interfaceC6123mk1.setValue((Long) obj);
                }
            }
        } else if (i == 1) {
            Gg3.i(obj);
            AbstractC0419Ea0.d(this.Y, this.W, (InterfaceC6123mk1) this.Z, this.a0, this.b0, this.c0, this.d0, "face");
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
            int i4 = AbstractC0419Ea0.b;
            interfaceC6123mk1.setValue((Long) obj);
        }
        return UG2.a;
    }
}
