package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: pA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6774pA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ NR1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6774pA1(NR1 nr1, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = nr1;
        this.U = context;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6774pA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6774pA1(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        String strH;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0((String) this.V.getValue()).toString();
            this.S = 1;
            obj = this.T.f(string, "pc", 45000L, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC8058tz1 abstractC8058tz1 = (AbstractC8058tz1) obj;
        boolean z = abstractC8058tz1 instanceof C7255qz1;
        Context context = this.U;
        if (z) {
            strH = NK.g(((C7255qz1) abstractC8058tz1).a, "\n\n", AbstractC8765wc3.h(context, R.string.toolsui_pcwork_ask_running, new Object[0]));
        } else if (abstractC8058tz1 instanceof C6987pz1) {
            strH = AbstractC8765wc3.h(context, R.string.toolsui_pcwork_ask_running, new Object[0]);
        } else if (abstractC8058tz1 instanceof C6451nz1) {
            strH = ((C6451nz1) abstractC8058tz1).a;
        } else if (abstractC8058tz1 instanceof C6719oz1) {
            strH = ((C6719oz1) abstractC8058tz1).a;
        } else if (abstractC8058tz1 instanceof C7790sz1) {
            strH = ((C7790sz1) abstractC8058tz1).a;
        } else {
            if (!(abstractC8058tz1 instanceof C7522rz1)) {
                throw new C6288nN();
            }
            ((C7522rz1) abstractC8058tz1).getClass();
            strH = "PC ne time pe jawab nahi diya.";
        }
        this.W.setValue(AbstractC5868ln2.s0(strH).toString());
        this.X.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
