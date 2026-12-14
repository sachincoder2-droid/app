package defpackage;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: renamed from: Eb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0425Eb2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C7955tb2 U;
    public final /* synthetic */ C3671db2 V;
    public final /* synthetic */ InterfaceC2604Za2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0425Eb2(Context context, C7955tb2 c7955tb2, C3671db2 c3671db2, C2500Ya2 c2500Ya2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = c7955tb2;
        this.V = c3671db2;
        this.W = c2500Ya2;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0425Eb2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0425Eb2(this.T, this.U, this.V, (C2500Ya2) this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        InterfaceC2604Za2 interfaceC2604Za2 = this.W;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.V.a;
            C2500Ya2 c2500Ya2 = (C2500Ya2) interfaceC2604Za2;
            String str2 = c2500Ya2.a;
            String str3 = c2500Ya2.c;
            this.S = 1;
            obj = AbstractC1984Tb2.j(this.T, this.U, str, str2, str3, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        InterfaceC2604Za2 interfaceC2604Za3 = (InterfaceC2604Za2) obj;
        C2175Ux1 c2175Ux1 = AbstractC1984Tb2.a;
        this.X.setValue(Boolean.FALSE);
        if (interfaceC2604Za3 instanceof C2500Ya2) {
            C2500Ya2 c2500Ya3 = (C2500Ya2) interfaceC2604Za2;
            C2500Ya2 c2500Ya4 = (C2500Ya2) interfaceC2604Za3;
            this.Y.setValue(new C2500Ya2(c2500Ya3.a, c2500Ya4.c, AbstractC6552oM.c0(c2500Ya4.b, c2500Ya3.b)));
        } else {
            boolean z = interfaceC2604Za3 instanceof C2188Va2;
            Context context = this.T;
            if (z) {
                Toast.makeText(context, ((C2188Va2) interfaceC2604Za3).a, 0).show();
            } else if (interfaceC2604Za3 instanceof C2396Xa2) {
                Toast.makeText(context, ((C2396Xa2) interfaceC2604Za3).a, 0).show();
            }
        }
        return UG2.a;
    }
}
