package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7297r8 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C0772Hk1 S;
    public Context T;
    public String U;
    public int V;
    public boolean W;
    public int X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7297r8(Context context, int i, String str, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = context;
        this.Z = i;
        this.a0 = str;
        this.b0 = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7297r8) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7297r8(this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C0772Hk1 c0772Hk1;
        Context context;
        int i;
        String str;
        boolean z;
        XU xu = XU.O;
        int i2 = this.X;
        if (i2 == 0) {
            Gg3.i(obj);
            c0772Hk1 = C7833t8.h;
            this.S = c0772Hk1;
            context = this.Y;
            this.T = context;
            String str2 = this.a0;
            this.U = str2;
            i = this.Z;
            this.V = i;
            boolean z2 = this.b0;
            this.W = z2;
            this.X = 1;
            if (c0772Hk1.d(this, null) == xu) {
                return xu;
            }
            str = str2;
            z = z2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.W;
            i = this.V;
            str = this.U;
            context = this.T;
            c0772Hk1 = this.S;
            Gg3.i(obj);
        }
        try {
            return C7833t8.c(i, context, str, z);
        } finally {
            c0772Hk1.f(null);
        }
    }
}
