package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BB extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ FW1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C6879pa2 U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BB(FW1 fw1, String str, C6879pa2 c6879pa2, boolean z, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = fw1;
        this.T = str;
        this.U = c6879pa2;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((BB) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BB(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int iD;
        Integer num;
        Gg3.i(obj);
        FW1 fw1 = this.S;
        String str = this.T;
        boolean z = this.V;
        if (z) {
            iD = Bg3.d(fw1, str);
            if (iD == 0) {
                iD = fw1.d() ? 8 : 0;
            }
        } else {
            iD = Bg3.d(fw1, str);
        }
        if (iD != 0) {
            return new ZB(iD);
        }
        String strJ = fw1.j(str);
        C4513gj1 c4513gj1 = null;
        String string = strJ != null ? AbstractC5868ln2.s0(strJ).toString() : null;
        if (AbstractC2894ag3.b(string, "0")) {
            num = 0;
        } else {
            num = AbstractC2894ag3.b(string, "1") ? 1 : null;
        }
        if (num == null) {
            return new ZB(2);
        }
        int iIntValue = num.intValue();
        C3032bC c3032bCF = Bg3.f(fw1.a, fw1.g);
        if (!c3032bCF.b) {
            return new ZB(7);
        }
        C8387vC c8387vC = c3032bCF.a;
        int i = 3;
        if (c8387vC.b()) {
            return new ZB(3);
        }
        if (c8387vC.f != iIntValue) {
            return new ZB(4);
        }
        List list = C4906iC.a;
        C6879pa2 c6879pa2 = this.U;
        AbstractC4638hC abstractC4638hCA = C4906iC.a(c8387vC, iIntValue, c6879pa2, true);
        if (abstractC4638hCA instanceof C4102fC) {
            C4102fC c4102fC = (C4102fC) abstractC4638hCA;
            int i2 = fw1.f + 1;
            String string2 = new JSONObject().put("x", c6879pa2.a).put("angle", c6879pa2.b).put("power", c6879pa2.c).toString();
            C8387vC c8387vC2 = c4102fC.a;
            String strC = c8387vC2.c();
            int i3 = c8387vC2.g;
            if (i3 >= 0) {
                c4513gj1 = new C4513gj1(i3 == 1 ? "1" : "0", "pocketed");
            }
            return new YB(fw1.a, i2, string2, strC, c4513gj1, c8387vC2.f == 1 ? "1" : "0", c4102fC, z);
        }
        if (!(abstractC4638hCA instanceof C4370gC)) {
            throw new C6288nN();
        }
        int iC = AbstractC0094Ax.C(((C4370gC) abstractC4638hCA).a);
        if (iC != 0) {
            if (iC == 1) {
                i = 4;
            } else if (iC == 2) {
                i = 6;
            } else {
                if (iC != 3) {
                    throw new C6288nN();
                }
                i = 5;
            }
        }
        return new ZB(i);
    }
}
