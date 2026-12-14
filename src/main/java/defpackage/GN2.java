package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GN2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ CG2 U;
    public final /* synthetic */ C2628Zg2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ C2628Zg2 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GN2(Context context, CG2 cg2, C2628Zg2 c2628Zg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = cg2;
        this.V = c2628Zg2;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = c2628Zg3;
        this.Z = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((GN2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new GN2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            List list = AbstractC0575Fn0.a;
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C0471En0(this.T, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C8545vn0 c8545vn0 = (C8545vn0) obj;
        this.W.setValue(Boolean.FALSE);
        float[] fArr = c8545vn0.a;
        UG2 ug2 = UG2.a;
        CG2 cg2 = this.U;
        InterfaceC6123mk1 interfaceC6123mk1 = this.X;
        String str = c8545vn0.c;
        if (fArr == null || str != null) {
            interfaceC6123mk1.setValue(cg2.a(new Object[]{String.valueOf(str)}, R.string.settings_voice_enroll_retry_take));
            return ug2;
        }
        List list2 = AbstractC0575Fn0.a;
        C2628Zg2 c2628Zg2 = this.V;
        float fE = AbstractC0575Fn0.e(AbstractC6552oM.d0(fArr, c2628Zg2));
        if ((!c2628Zg2.isEmpty()) && fE < 0.45f) {
            interfaceC6123mk1.setValue(cg2.a(new Object[]{String.valueOf((int) (fE * 100))}, R.string.settings_voice_enroll_mismatch));
            return ug2;
        }
        c2628Zg2.add(fArr);
        float[] fArr2 = c8545vn0.d;
        if (fArr2 != null) {
            this.Y.add(fArr2);
        }
        InterfaceC6123mk1 interfaceC6123mk2 = this.Z;
        interfaceC6123mk2.setValue(Integer.valueOf(Bf3.b(interfaceC6123mk2) + 1));
        interfaceC6123mk1.setValue(cg2.a(new Object[]{String.format("%.1f", Arrays.copyOf(new Object[]{new Float(c8545vn0.b)}, 1))}, R.string.settings_voice_enroll_take_saved));
        return ug2;
    }
}
